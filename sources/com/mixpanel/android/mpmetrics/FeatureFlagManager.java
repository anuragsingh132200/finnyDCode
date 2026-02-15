package com.mixpanel.android.mpmetrics;

import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.google.firebase.messaging.Constants;
import com.mixpanel.android.mpmetrics.FeatureFlagManager;
import com.mixpanel.android.mpmetrics.MixpanelAPI;
import com.mixpanel.android.util.Base64Coder;
import com.mixpanel.android.util.JsonUtils;
import com.mixpanel.android.util.MPLog;
import com.mixpanel.android.util.RemoteService;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.net.MalformedURLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
class FeatureFlagManager implements MixpanelAPI.Flags {
    private static final String LOGTAG = "MixpanelAPI.FeatureFlagManager";
    private static final int MSG_COMPLETE_FETCH = 1;
    private static final int MSG_FETCH_FLAGS_IF_NEEDED = 0;
    private final WeakReference<FeatureFlagDelegate> mDelegate;
    private final FlagsConfig mFlagsConfig;
    private final String mFlagsEndpoint;
    private final FeatureFlagHandler mHandler;
    private final RemoteService mHttpService;
    private final ExecutorService mNetworkExecutor;
    private final Object mLock = new Object();
    private volatile Map<String, MixpanelFlagVariant> mFlags = null;
    private final Set<String> mTrackedFlags = new HashSet();
    private boolean mIsFetching = false;
    private List<FlagCompletionCallback<Boolean>> mFetchCompletionCallbacks = new ArrayList();
    private volatile FetchTiming mFetchTiming = FetchTiming.neverFetched();

    private static class FetchTiming {
        private static final long NEVER_FETCHED = -1;
        final long fetchLatencyMs;
        final long timeLastFetched;

        private FetchTiming(long j, long j2) {
            this.timeLastFetched = j;
            this.fetchLatencyMs = j2;
        }

        static FetchTiming neverFetched() {
            return new FetchTiming(-1L, -1L);
        }

        boolean hasBeenFetched() {
            return this.timeLastFetched != -1;
        }
    }

    public FeatureFlagManager(FeatureFlagDelegate featureFlagDelegate, RemoteService remoteService, FlagsConfig flagsConfig) {
        this.mDelegate = new WeakReference<>(featureFlagDelegate);
        this.mFlagsEndpoint = featureFlagDelegate.getMPConfig().getFlagsEndpoint();
        this.mHttpService = remoteService;
        this.mFlagsConfig = flagsConfig;
        HandlerThread handlerThread = new HandlerThread("com.mixpanel.android.FeatureFlagManagerWorker", 1);
        handlerThread.start();
        this.mHandler = new FeatureFlagHandler(handlerThread.getLooper());
        this.mNetworkExecutor = Executors.newSingleThreadExecutor();
    }

    @Override // com.mixpanel.android.mpmetrics.MixpanelAPI.Flags
    public void loadFlags() {
        FeatureFlagHandler featureFlagHandler = this.mHandler;
        featureFlagHandler.sendMessage(featureFlagHandler.obtainMessage(0));
    }

    @Override // com.mixpanel.android.mpmetrics.MixpanelAPI.Flags
    public boolean areFlagsReady() {
        boolean z;
        synchronized (this.mLock) {
            z = this.mFlags != null;
        }
        return z;
    }

    @Override // com.mixpanel.android.mpmetrics.MixpanelAPI.Flags
    public MixpanelFlagVariant getVariantSync(final String str, MixpanelFlagVariant mixpanelFlagVariant) {
        if (!areFlagsReady()) {
            MPLog.w(LOGTAG, "Flags not ready for getVariantSync call for '" + str + "'. Returning fallback.");
            return mixpanelFlagVariant;
        }
        final AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        this.mHandler.runAndWait(new Runnable() { // from class: com.mixpanel.android.mpmetrics.FeatureFlagManager$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$getVariantSync$0(str, anonymousClass1);
            }
        });
        if (anonymousClass1.flagVariant != null) {
            if (anonymousClass1.tracked) {
                _performTrackingDelegateCall(str, anonymousClass1.flagVariant);
            }
            return anonymousClass1.flagVariant;
        }
        MPLog.i(LOGTAG, "Flag '" + str + "' not found sync. Returning fallback.");
        return mixpanelFlagVariant;
    }

    /* JADX INFO: renamed from: com.mixpanel.android.mpmetrics.FeatureFlagManager$1, reason: invalid class name */
    class AnonymousClass1 {
        MixpanelFlagVariant flagVariant = null;
        boolean tracked = false;

        AnonymousClass1() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getVariantSync$0(String str, AnonymousClass1 anonymousClass1) {
        if (this.mFlags == null) {
            MPLog.w(LOGTAG, "Flags became null unexpectedly in getVariantSync runnable.");
            return;
        }
        MixpanelFlagVariant mixpanelFlagVariant = this.mFlags.get(str);
        if (mixpanelFlagVariant != null) {
            anonymousClass1.flagVariant = mixpanelFlagVariant;
            anonymousClass1.tracked = _checkAndSetTrackedFlag(str);
        }
    }

    @Override // com.mixpanel.android.mpmetrics.MixpanelAPI.Flags
    public Object getVariantValueSync(String str, Object obj) {
        return getVariantSync(str, new MixpanelFlagVariant("", obj)).value;
    }

    @Override // com.mixpanel.android.mpmetrics.MixpanelAPI.Flags
    public boolean isEnabledSync(String str, boolean z) {
        return _evaluateBooleanFlag(str, getVariantValueSync(str, Boolean.valueOf(z)), z);
    }

    @Override // com.mixpanel.android.mpmetrics.MixpanelAPI.Flags
    public void getVariant(final String str, final MixpanelFlagVariant mixpanelFlagVariant, final FlagCompletionCallback<MixpanelFlagVariant> flagCompletionCallback) {
        this.mHandler.post(new Runnable() { // from class: com.mixpanel.android.mpmetrics.FeatureFlagManager$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$getVariant$5(str, mixpanelFlagVariant, flagCompletionCallback);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getVariant$5(final String str, final MixpanelFlagVariant mixpanelFlagVariant, final FlagCompletionCallback flagCompletionCallback) {
        if (this.mFlags != null) {
            MPLog.v(LOGTAG, "Flags ready. Checking for flag '" + str + "'");
            final MixpanelFlagVariant mixpanelFlagVariant2 = this.mFlags.get(str);
            final boolean z_checkAndSetTrackedFlag = mixpanelFlagVariant2 != null ? _checkAndSetTrackedFlag(str) : false;
            final MixpanelFlagVariant mixpanelFlagVariant3 = mixpanelFlagVariant2 != null ? mixpanelFlagVariant2 : mixpanelFlagVariant;
            MPLog.v(LOGTAG, "Found flag variant (or fallback): " + mixpanelFlagVariant3.key + " -> " + mixpanelFlagVariant3.value);
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.mixpanel.android.mpmetrics.FeatureFlagManager$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$getVariant$1(flagCompletionCallback, mixpanelFlagVariant3, mixpanelFlagVariant2, z_checkAndSetTrackedFlag, str);
                }
            });
            return;
        }
        MPLog.i(LOGTAG, "Flags not ready, attempting fetch for getVariant call '" + str + "'...");
        _fetchFlagsIfNeeded(new FlagCompletionCallback() { // from class: com.mixpanel.android.mpmetrics.FeatureFlagManager$$ExternalSyntheticLambda2
            @Override // com.mixpanel.android.mpmetrics.FlagCompletionCallback
            public final void onComplete(Object obj) {
                this.f$0.lambda$getVariant$4(str, mixpanelFlagVariant, flagCompletionCallback, (Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getVariant$1(FlagCompletionCallback flagCompletionCallback, MixpanelFlagVariant mixpanelFlagVariant, MixpanelFlagVariant mixpanelFlagVariant2, boolean z, String str) {
        flagCompletionCallback.onComplete(mixpanelFlagVariant);
        if (mixpanelFlagVariant2 == null || !z) {
            return;
        }
        MPLog.v(LOGTAG, "Tracking needed for '" + str + "'.");
        _performTrackingDelegateCall(str, mixpanelFlagVariant);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getVariant$4(final String str, final MixpanelFlagVariant mixpanelFlagVariant, final FlagCompletionCallback flagCompletionCallback, Boolean bool) {
        MPLog.v(LOGTAG, "Fetch completion received on main thread for '" + str + "'. Success: " + bool);
        if (bool.booleanValue()) {
            this.mHandler.post(new Runnable() { // from class: com.mixpanel.android.mpmetrics.FeatureFlagManager$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$getVariant$3(str, mixpanelFlagVariant, flagCompletionCallback);
                }
            });
        } else {
            MPLog.w(LOGTAG, "Fetch failed for '" + str + "'. Returning fallback.");
            flagCompletionCallback.onComplete(mixpanelFlagVariant);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getVariant$3(final String str, MixpanelFlagVariant mixpanelFlagVariant, final FlagCompletionCallback flagCompletionCallback) {
        MPLog.v(LOGTAG, "Processing successful fetch result for '" + str + "' on handler thread.");
        final MixpanelFlagVariant mixpanelFlagVariant2 = this.mFlags != null ? this.mFlags.get(str) : null;
        final boolean z_checkAndSetTrackedFlag = mixpanelFlagVariant2 != null ? _checkAndSetTrackedFlag(str) : false;
        final MixpanelFlagVariant mixpanelFlagVariant3 = mixpanelFlagVariant2 != null ? mixpanelFlagVariant2 : mixpanelFlagVariant;
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.mixpanel.android.mpmetrics.FeatureFlagManager$$ExternalSyntheticLambda9
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$getVariant$2(flagCompletionCallback, mixpanelFlagVariant3, mixpanelFlagVariant2, z_checkAndSetTrackedFlag, str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getVariant$2(FlagCompletionCallback flagCompletionCallback, MixpanelFlagVariant mixpanelFlagVariant, MixpanelFlagVariant mixpanelFlagVariant2, boolean z, String str) {
        flagCompletionCallback.onComplete(mixpanelFlagVariant);
        if (mixpanelFlagVariant2 == null || !z) {
            return;
        }
        _performTrackingDelegateCall(str, mixpanelFlagVariant);
    }

    @Override // com.mixpanel.android.mpmetrics.MixpanelAPI.Flags
    public void getVariantValue(String str, Object obj, final FlagCompletionCallback<Object> flagCompletionCallback) {
        getVariant(str, new MixpanelFlagVariant("", obj), new FlagCompletionCallback() { // from class: com.mixpanel.android.mpmetrics.FeatureFlagManager$$ExternalSyntheticLambda10
            @Override // com.mixpanel.android.mpmetrics.FlagCompletionCallback
            public final void onComplete(Object obj2) {
                flagCompletionCallback.onComplete(((MixpanelFlagVariant) obj2).value);
            }
        });
    }

    @Override // com.mixpanel.android.mpmetrics.MixpanelAPI.Flags
    public void isEnabled(final String str, final boolean z, final FlagCompletionCallback<Boolean> flagCompletionCallback) {
        getVariantValue(str, Boolean.valueOf(z), new FlagCompletionCallback() { // from class: com.mixpanel.android.mpmetrics.FeatureFlagManager$$ExternalSyntheticLambda6
            @Override // com.mixpanel.android.mpmetrics.FlagCompletionCallback
            public final void onComplete(Object obj) {
                this.f$0.lambda$isEnabled$7(str, z, flagCompletionCallback, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$isEnabled$7(String str, boolean z, FlagCompletionCallback flagCompletionCallback, Object obj) {
        flagCompletionCallback.onComplete(Boolean.valueOf(_evaluateBooleanFlag(str, obj, z)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    class FeatureFlagHandler extends Handler {
        public FeatureFlagHandler(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            JSONObject jSONObject = null;
            if (i == 0) {
                FeatureFlagManager.this._fetchFlagsIfNeeded(null);
                return;
            }
            if (i == 1) {
                Bundle data = message.getData();
                boolean z = data.getBoolean("success");
                String string = data.getString("responseJson");
                String string2 = data.getString("errorMessage");
                if (z && string != null) {
                    try {
                        jSONObject = new JSONObject(string);
                    } catch (JSONException e) {
                        MPLog.e(FeatureFlagManager.LOGTAG, "Could not parse response JSON string in completeFetch", e);
                        z = false;
                        string2 = "Failed to parse flags response JSON.";
                    }
                }
                if (!z && string2 != null) {
                    MPLog.w(FeatureFlagManager.LOGTAG, "Flag fetch failed: " + string2);
                }
                FeatureFlagManager.this._completeFetch(z, jSONObject);
                return;
            }
            MPLog.e(FeatureFlagManager.LOGTAG, "Unknown message type " + message.what);
        }

        public void runAndWait(final Runnable runnable) {
            if (Thread.currentThread() == getLooper().getThread()) {
                runnable.run();
                return;
            }
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            post(new Runnable() { // from class: com.mixpanel.android.mpmetrics.FeatureFlagManager$FeatureFlagHandler$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    FeatureFlagManager.FeatureFlagHandler.lambda$runAndWait$0(runnable, countDownLatch);
                }
            });
            try {
                countDownLatch.await();
            } catch (InterruptedException e) {
                MPLog.e(FeatureFlagManager.LOGTAG, "Interrupted waiting for handler task", e);
                Thread.currentThread().interrupt();
            }
        }

        static /* synthetic */ void lambda$runAndWait$0(Runnable runnable, CountDownLatch countDownLatch) {
            try {
                runnable.run();
            } finally {
                countDownLatch.countDown();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void _fetchFlagsIfNeeded(FlagCompletionCallback<Boolean> flagCompletionCallback) {
        if (!this.mFlagsConfig.enabled) {
            MPLog.i(LOGTAG, "Feature flags are disabled, not fetching.");
            postCompletion(flagCompletionCallback, false);
            return;
        }
        if (!this.mIsFetching) {
            this.mIsFetching = true;
            if (flagCompletionCallback != null) {
                this.mFetchCompletionCallbacks.add(flagCompletionCallback);
            }
            MPLog.d(LOGTAG, "Starting flag fetch (dispatching network request)...");
            this.mNetworkExecutor.execute(new Runnable() { // from class: com.mixpanel.android.mpmetrics.FeatureFlagManager$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0._performFetchRequest();
                }
            });
            return;
        }
        MPLog.d(LOGTAG, "Fetch already in progress, queueing completion handler.");
        if (flagCompletionCallback != null) {
            this.mFetchCompletionCallbacks.add(flagCompletionCallback);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r11v17, types: [java.lang.Object, java.util.HashMap, java.util.Map] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r11v24 */
    /* JADX WARN: Type inference failed for: r11v26 */
    /* JADX WARN: Type inference failed for: r11v27 */
    /* JADX WARN: Type inference failed for: r11v28 */
    /* JADX WARN: Type inference failed for: r11v29 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v30 */
    /* JADX WARN: Type inference failed for: r11v31 */
    /* JADX WARN: Type inference failed for: r11v32 */
    /* JADX WARN: Type inference failed for: r11v33 */
    /* JADX WARN: Type inference failed for: r11v34 */
    /* JADX WARN: Type inference failed for: r11v35 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r26v0, types: [com.mixpanel.android.mpmetrics.FeatureFlagManager] */
    /* JADX WARN: Type inference failed for: r4v4, types: [com.mixpanel.android.util.RemoteService] */
    public void _performFetchRequest() {
        ?? map;
        String str;
        ?? r11;
        String str2;
        boolean z;
        ?? r112;
        String token;
        JSONObject jSONObject;
        long jNanoTime = System.nanoTime();
        System.currentTimeMillis();
        MPLog.v(LOGTAG, "Performing fetch request on thread: " + Thread.currentThread().getName());
        FeatureFlagDelegate featureFlagDelegate = this.mDelegate.get();
        String str3 = "Delegate or config not available";
        if (featureFlagDelegate == null) {
            MPLog.w(LOGTAG, "Delegate became null before network request could start.");
            postResultToHandler(false, null, "Delegate or config not available");
            return;
        }
        MPConfig mPConfig = featureFlagDelegate.getMPConfig();
        String distinctId = featureFlagDelegate.getDistinctId();
        String anonymousId = featureFlagDelegate.getAnonymousId();
        if (distinctId == null) {
            MPLog.w(LOGTAG, "Distinct ID is null. Cannot fetch flags.");
            postResultToHandler(false, null, "Distinct ID is null.");
            return;
        }
        try {
            try {
                JSONObject jSONObject2 = new JSONObject(this.mFlagsConfig.context.toString());
                jSONObject2.put("distinct_id", distinctId);
                if (anonymousId != null) {
                    jSONObject2.put("device_id", anonymousId);
                }
                map = new HashMap();
                map.put("context", jSONObject2.toString());
                map.put(MPDbAdapter.KEY_TOKEN, featureFlagDelegate.getToken());
                map.put("mp_lib", "android");
                map.put("$lib_version", "8.2.5");
                MPLog.v(LOGTAG, "Request query parameters: " + map.toString());
                token = featureFlagDelegate.getToken();
            } catch (RemoteService.ServiceUnavailableException e) {
                e = e;
                map = 0;
            } catch (MalformedURLException e2) {
                e = e2;
                map = 0;
            } catch (IOException e3) {
                e = e3;
                map = 0;
            } catch (Exception e4) {
                e = e4;
                map = 0;
            }
        } catch (JSONException e5) {
            e = e5;
            map = 0;
        }
        if (token == null || token.trim().isEmpty()) {
            throw new IOException("Mixpanel token is missing or empty.");
        }
        String strEncodeString = Base64Coder.encodeString(token + ":");
        HashMap map2 = new HashMap();
        map2.put("Authorization", "Basic " + strEncodeString);
        byte[] response = this.mHttpService.performRequest(RemoteService.HttpMethod.GET, this.mFlagsEndpoint, mPConfig.getProxyServerInteractor(), map, map2, null, mPConfig.getSSLSocketFactory()).getResponse();
        try {
            if (response == null) {
                str2 = "Received non-successful HTTP status or null response from flags endpoint.";
                MPLog.w(LOGTAG, "Received non-successful HTTP status or null response from flags endpoint.");
                z = false;
                r112 = 0;
            } else {
                try {
                    String str4 = new String(response, "UTF-8");
                    MPLog.v(LOGTAG, "Flags response: ".concat(str4));
                    JSONObject jSONObject3 = new JSONObject(str4);
                    try {
                        if (jSONObject3.has(Constants.IPC_BUNDLE_KEY_SEND_ERROR)) {
                            str3 = "Mixpanel API returned error: " + jSONObject3.getString(Constants.IPC_BUNDLE_KEY_SEND_ERROR);
                            MPLog.e(LOGTAG, str3);
                            z = false;
                        } else {
                            z = true;
                        }
                        r112 = jSONObject3;
                        str2 = str3;
                    } catch (RemoteService.ServiceUnavailableException e6) {
                        e = e6;
                        map = jSONObject3;
                        str = "Mixpanel service unavailable";
                        MPLog.w(LOGTAG, "Mixpanel service unavailable", e);
                        r11 = map;
                        str2 = str;
                        z = false;
                        r112 = r11;
                    } catch (UnsupportedEncodingException e7) {
                        e = e7;
                        throw new RuntimeException("UTF-8 not supported on this platform?", e);
                    } catch (MalformedURLException e8) {
                        e = e8;
                        map = jSONObject3;
                        str = "Flags endpoint URL is malformed: " + this.mFlagsEndpoint;
                        MPLog.e(LOGTAG, str, e);
                        r11 = map;
                        str2 = str;
                        z = false;
                        r112 = r11;
                    } catch (IOException e9) {
                        e = e9;
                        map = jSONObject3;
                        str = "Network error while fetching flags";
                        MPLog.e(LOGTAG, "Network error while fetching flags", e);
                        r11 = map;
                        str2 = str;
                        z = false;
                        r112 = r11;
                    } catch (JSONException e10) {
                        e = e10;
                        jSONObject = jSONObject3;
                        str = "Could not parse Mixpanel flags response";
                        MPLog.e(LOGTAG, "Could not parse Mixpanel flags response", e);
                        r11 = jSONObject;
                        str2 = str;
                        z = false;
                        r112 = r11;
                    } catch (Exception e11) {
                        e = e11;
                        map = jSONObject3;
                        str = "Unexpected error during flag fetch";
                        MPLog.e(LOGTAG, "Unexpected error during flag fetch", e);
                        r11 = map;
                        str2 = str;
                        z = false;
                        r112 = r11;
                    }
                } catch (UnsupportedEncodingException e12) {
                    e = e12;
                } catch (JSONException e13) {
                    e = e13;
                    jSONObject = null;
                }
            }
        } catch (RemoteService.ServiceUnavailableException e14) {
            e = e14;
        } catch (MalformedURLException e15) {
            e = e15;
        } catch (IOException e16) {
            e = e16;
        } catch (JSONException e17) {
            e = e17;
            str = "Failed to construct request JSON";
            MPLog.e(LOGTAG, "Failed to construct request JSON", e);
            r11 = map;
            str2 = str;
            z = false;
            r112 = r11;
            this.mFetchTiming = new FetchTiming(System.currentTimeMillis(), (System.nanoTime() - jNanoTime) / 1000000);
            postResultToHandler(z, r112, str2);
        } catch (Exception e18) {
            e = e18;
        }
        this.mFetchTiming = new FetchTiming(System.currentTimeMillis(), (System.nanoTime() - jNanoTime) / 1000000);
        postResultToHandler(z, r112, str2);
    }

    private void postResultToHandler(boolean z, JSONObject jSONObject, String str) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("success", z);
        if (z && jSONObject != null) {
            bundle.putString("responseJson", jSONObject.toString());
        } else if (!z && str != null) {
            bundle.putString("errorMessage", str);
        }
        Message messageObtainMessage = this.mHandler.obtainMessage(1);
        messageObtainMessage.setData(bundle);
        this.mHandler.sendMessage(messageObtainMessage);
    }

    void _completeFetch(boolean z, JSONObject jSONObject) {
        MPLog.d(LOGTAG, "Completing fetch request. Success: " + z);
        this.mIsFetching = false;
        List<FlagCompletionCallback<Boolean>> list = this.mFetchCompletionCallbacks;
        this.mFetchCompletionCallbacks = new ArrayList();
        if (z && jSONObject != null) {
            Map<String, MixpanelFlagVariant> flagsResponse = JsonUtils.parseFlagsResponse(jSONObject);
            synchronized (this.mLock) {
                this.mFlags = Collections.unmodifiableMap(flagsResponse);
            }
            MPLog.v(LOGTAG, "Flags updated: " + this.mFlags.size() + " flags loaded.");
        } else {
            MPLog.w(LOGTAG, "Flag fetch failed or response missing/invalid. Keeping existing flags (if any).");
        }
        if (!list.isEmpty()) {
            MPLog.d(LOGTAG, "Calling " + list.size() + " fetch completion handlers.");
            Iterator<FlagCompletionCallback<Boolean>> it = list.iterator();
            while (it.hasNext()) {
                postCompletion(it.next(), Boolean.valueOf(z));
            }
            return;
        }
        MPLog.d(LOGTAG, "No fetch completion handlers to call.");
    }

    private boolean _checkAndSetTrackedFlag(String str) {
        if (this.mTrackedFlags.contains(str)) {
            return false;
        }
        this.mTrackedFlags.add(str);
        return true;
    }

    private void _performTrackingDelegateCall(final String str, MixpanelFlagVariant mixpanelFlagVariant) {
        if (this.mDelegate.get() == null) {
            MPLog.w(LOGTAG, "Delegate is null, cannot track $experiment_started.");
            return;
        }
        final JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("Experiment name", str);
            jSONObject.put("Variant name", mixpanelFlagVariant.key);
            jSONObject.put("$experiment_type", "feature_flag");
            FetchTiming fetchTiming = this.mFetchTiming;
            if (fetchTiming.hasBeenFetched()) {
                jSONObject.put("timeLastFetched", fetchTiming.timeLastFetched);
                jSONObject.put("fetchLatencyMs", fetchTiming.fetchLatencyMs);
            }
            if (mixpanelFlagVariant.experimentID != null) {
                jSONObject.put("$experiment_id", mixpanelFlagVariant.experimentID);
            }
            if (mixpanelFlagVariant.isExperimentActive != null) {
                jSONObject.put("$is_experiment_active", mixpanelFlagVariant.isExperimentActive);
            }
            if (mixpanelFlagVariant.isQATester != null) {
                jSONObject.put("$is_qa_tester", mixpanelFlagVariant.isQATester);
            }
            MPLog.v(LOGTAG, "Queueing $experiment_started event for dispatch: " + jSONObject.toString());
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.mixpanel.android.mpmetrics.FeatureFlagManager$$ExternalSyntheticLambda8
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$_performTrackingDelegateCall$8(jSONObject, str);
                }
            });
        } catch (JSONException e) {
            MPLog.e(LOGTAG, "Failed to create JSON properties for $experiment_started event", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$_performTrackingDelegateCall$8(JSONObject jSONObject, String str) {
        FeatureFlagDelegate featureFlagDelegate = this.mDelegate.get();
        if (featureFlagDelegate == null) {
            MPLog.w(LOGTAG, "Delegate was null when track call executed on main thread.");
        } else {
            featureFlagDelegate.track("$experiment_started", jSONObject);
            MPLog.v(LOGTAG, "Tracked $experiment_started for " + str + " (dispatched to main)");
        }
    }

    private <T> void postCompletion(final FlagCompletionCallback<T> flagCompletionCallback, final T t) {
        if (flagCompletionCallback != null) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.mixpanel.android.mpmetrics.FeatureFlagManager$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    flagCompletionCallback.onComplete(t);
                }
            });
        }
    }

    private boolean _evaluateBooleanFlag(String str, Object obj, boolean z) {
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        MPLog.w(LOGTAG, "Flag value for " + str + " not boolean: " + obj);
        return z;
    }
}
