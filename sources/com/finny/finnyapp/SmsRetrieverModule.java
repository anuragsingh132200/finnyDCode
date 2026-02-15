package com.finny.finnyapp;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import android.os.Bundle;
import android.util.Base64;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.google.android.exoplayer2.C;
import com.google.android.gms.auth.api.phone.SmsRetriever;
import com.google.android.gms.auth.api.phone.SmsRetrieverClient;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* JADX INFO: compiled from: SmsRetrieverModule.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007J\u0010\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007J\b\u0010\u000f\u001a\u00020\u000bH\u0002J\u0010\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\tH\u0002J\b\u0010\u0012\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/finny/finnyapp/SmsRetrieverModule;", "Lcom/facebook/react/bridge/ReactContextBaseJavaModule;", "reactContext", "Lcom/facebook/react/bridge/ReactApplicationContext;", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "smsBroadcastReceiver", "Landroid/content/BroadcastReceiver;", "getName", "", "getAppHash", "", BaseJavaModule.METHOD_TYPE_PROMISE, "Lcom/facebook/react/bridge/Promise;", "startSmsListener", "registerReceiver", "emitMessageToJS", "message", "invalidate", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SmsRetrieverModule extends ReactContextBaseJavaModule {
    private final ReactApplicationContext reactContext;
    private BroadcastReceiver smsBroadcastReceiver;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmsRetrieverModule(ReactApplicationContext reactContext) {
        super(reactContext);
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        this.reactContext = reactContext;
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "SmsRetrieverModule";
    }

    @ReactMethod
    public final void getAppHash(Promise promise) {
        Signature[] apkContentsSigners;
        String strSubstring;
        Intrinsics.checkNotNullParameter(promise, "promise");
        try {
            String packageName = this.reactContext.getPackageName();
            PackageManager packageManager = this.reactContext.getPackageManager();
            if (Build.VERSION.SDK_INT >= 28) {
                SigningInfo signingInfo = packageManager.getPackageInfo(packageName, C.BUFFER_FLAG_FIRST_SAMPLE).signingInfo;
                if (signingInfo == null) {
                    apkContentsSigners = new Signature[0];
                } else if (signingInfo.hasMultipleSigners()) {
                    apkContentsSigners = signingInfo.getApkContentsSigners();
                    if (apkContentsSigners == null) {
                        apkContentsSigners = new Signature[0];
                    }
                } else if (signingInfo.getSigningCertificateHistory() != null) {
                    apkContentsSigners = signingInfo.getSigningCertificateHistory();
                    Intrinsics.checkNotNullExpressionValue(apkContentsSigners, "getSigningCertificateHistory(...)");
                } else {
                    apkContentsSigners = signingInfo.getApkContentsSigners();
                    if (apkContentsSigners == null) {
                        apkContentsSigners = new Signature[0];
                    }
                }
            } else {
                apkContentsSigners = packageManager.getPackageInfo(packageName, 64).signatures;
                if (apkContentsSigners == null) {
                    apkContentsSigners = new Signature[0];
                }
            }
            ArrayList arrayList = new ArrayList();
            for (Signature signature : apkContentsSigners) {
                try {
                    byte[] byteArray = signature.toByteArray();
                    MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256);
                    messageDigest.update(byteArray);
                    Intrinsics.checkNotNull(packageName);
                    Charset UTF_8 = StandardCharsets.UTF_8;
                    Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
                    byte[] bytes = packageName.getBytes(UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                    messageDigest.update(bytes);
                    byte[] bArrDigest = messageDigest.digest();
                    Intrinsics.checkNotNull(bArrDigest);
                    String strEncodeToString = Base64.encodeToString(ArraysKt.copyOfRange(bArrDigest, 0, 9), 3);
                    Intrinsics.checkNotNull(strEncodeToString);
                    strSubstring = strEncodeToString.substring(0, 11);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                } catch (Exception unused) {
                    strSubstring = null;
                }
                if (strSubstring != null) {
                    arrayList.add(strSubstring);
                }
            }
            String str = (String) CollectionsKt.firstOrNull((List) arrayList);
            if (str == null) {
                str = "";
            }
            promise.resolve(str);
        } catch (Exception e) {
            promise.reject("HASH_GENERATION_FAILED", e);
        }
    }

    @ReactMethod
    public final void startSmsListener(final Promise promise) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        SmsRetrieverClient client = SmsRetriever.getClient(this.reactContext);
        Intrinsics.checkNotNullExpressionValue(client, "getClient(...)");
        Task<Void> taskStartSmsRetriever = client.startSmsRetriever();
        Intrinsics.checkNotNullExpressionValue(taskStartSmsRetriever, "startSmsRetriever(...)");
        final Function1 function1 = new Function1() { // from class: com.finny.finnyapp.SmsRetrieverModule$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SmsRetrieverModule.startSmsListener$lambda$1(this.f$0, promise, (Void) obj);
            }
        };
        taskStartSmsRetriever.addOnSuccessListener(new OnSuccessListener() { // from class: com.finny.finnyapp.SmsRetrieverModule$$ExternalSyntheticLambda1
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                function1.invoke(obj);
            }
        });
        taskStartSmsRetriever.addOnFailureListener(new OnFailureListener() { // from class: com.finny.finnyapp.SmsRetrieverModule$$ExternalSyntheticLambda2
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                SmsRetrieverModule.startSmsListener$lambda$3(promise, exc);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startSmsListener$lambda$1(SmsRetrieverModule smsRetrieverModule, Promise promise, Void r2) {
        smsRetrieverModule.registerReceiver();
        promise.resolve("SMS Retriever started");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startSmsListener$lambda$3(Promise promise, Exception it) {
        Intrinsics.checkNotNullParameter(it, "it");
        promise.reject("SMS_RETRIEVER_FAILED", "Failed to start SMS Retriever");
    }

    private final void registerReceiver() {
        if (this.smsBroadcastReceiver != null) {
            return;
        }
        this.smsBroadcastReceiver = new BroadcastReceiver() { // from class: com.finny.finnyapp.SmsRetrieverModule.registerReceiver.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(intent, "intent");
                if (Intrinsics.areEqual(SmsRetriever.SMS_RETRIEVED_ACTION, intent.getAction())) {
                    Bundle extras = intent.getExtras();
                    Object obj = extras != null ? extras.get("com.google.android.gms.auth.api.phone.EXTRA_STATUS") : null;
                    Status status = obj instanceof Status ? (Status) obj : null;
                    Integer numValueOf = status != null ? Integer.valueOf(status.getStatusCode()) : null;
                    if (numValueOf == null || numValueOf.intValue() != 0) {
                        if (numValueOf == null) {
                            return;
                        }
                        numValueOf.intValue();
                    } else {
                        Object obj2 = extras.get(SmsRetriever.EXTRA_SMS_MESSAGE);
                        String str = obj2 instanceof String ? (String) obj2 : null;
                        if (str != null) {
                            SmsRetrieverModule.this.emitMessageToJS(str);
                        }
                    }
                }
            }
        };
        IntentFilter intentFilter = new IntentFilter(SmsRetriever.SMS_RETRIEVED_ACTION);
        if (Build.VERSION.SDK_INT >= 33) {
            this.reactContext.registerReceiver(this.smsBroadcastReceiver, intentFilter, 2);
        } else {
            this.reactContext.registerReceiver(this.smsBroadcastReceiver, intentFilter);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void emitMessageToJS(String message) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("message", message);
        ((DeviceEventManagerModule.RCTDeviceEventEmitter) this.reactContext.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit("onSmsReceived", writableMapCreateMap);
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void invalidate() {
        super.invalidate();
        BroadcastReceiver broadcastReceiver = this.smsBroadcastReceiver;
        if (broadcastReceiver != null) {
            this.reactContext.unregisterReceiver(broadcastReceiver);
            this.smsBroadcastReceiver = null;
        }
    }
}
