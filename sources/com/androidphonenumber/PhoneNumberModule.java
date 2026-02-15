package com.androidphonenumber;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Intent;
import com.facebook.react.bridge.ActivityEventListener;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.BaseActivityEventListener;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.WritableMap;
import com.google.android.gms.auth.api.Auth;
import com.google.android.gms.auth.api.credentials.Credential;
import com.google.android.gms.auth.api.credentials.HintRequest;
import com.google.android.gms.auth.api.identity.GetPhoneNumberHintIntentRequest;
import com.google.android.gms.auth.api.identity.Identity;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.tasks.OnCanceledListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class PhoneNumberModule extends ReactContextBaseJavaModule {
    private static final int HINT_PHONE_NUMBER_REQUEST_CODE = 2;
    private static final int PHONE_NUMBER_REQUEST_CODE = 1;
    private Callback callback;
    private GoogleApiClient googleApiClient;
    private final ActivityEventListener mActivityEventListener;

    PhoneNumberModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        BaseActivityEventListener baseActivityEventListener = new BaseActivityEventListener() { // from class: com.androidphonenumber.PhoneNumberModule.1
            @Override // com.facebook.react.bridge.BaseActivityEventListener, com.facebook.react.bridge.ActivityEventListener
            public void onActivityResult(Activity activity, int i, int i2, Intent intent) {
                if (i == 1) {
                    Arguments.createMap();
                    if (i2 != -1) {
                        if (i2 == 0) {
                            PhoneNumberModule.this.sendMessageToJS(PhoneNumberConstants.CANCELLED, PhoneNumberConstants.CANCEL_MESSAGE);
                            return;
                        } else {
                            PhoneNumberModule.this.sendMessageToJS(PhoneNumberConstants.ERROR, PhoneNumberConstants.GENERIC_ERROR);
                            return;
                        }
                    }
                    try {
                        PhoneNumberModule.this.sendMessageToJS(PhoneNumberConstants.SUCCESS, Identity.getSignInClient(activity).getPhoneNumberFromIntent(intent));
                        return;
                    } catch (ApiException e) {
                        PhoneNumberModule.this.sendMessageToJS(PhoneNumberConstants.ERROR, e.toString());
                        return;
                    }
                }
                if (i == 2) {
                    Arguments.createMap();
                    if (i2 == -1) {
                        Credential parcelableExtra = intent.getParcelableExtra("com.google.android.gms.credentials.Credential");
                        if (PhoneNumberModule.this.callback != null) {
                            PhoneNumberModule.this.sendMessageToJS(PhoneNumberConstants.SUCCESS, parcelableExtra.getId());
                            return;
                        }
                        return;
                    }
                    if (i2 == 0) {
                        PhoneNumberModule.this.sendMessageToJS(PhoneNumberConstants.CANCELLED, PhoneNumberConstants.CANCEL_MESSAGE);
                    } else {
                        PhoneNumberModule.this.sendMessageToJS(PhoneNumberConstants.ERROR, PhoneNumberConstants.GENERIC_ERROR);
                    }
                }
            }
        };
        this.mActivityEventListener = baseActivityEventListener;
        reactApplicationContext.addActivityEventListener(baseActivityEventListener);
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return PhoneNumberConstants.PACKAGE_NAME;
    }

    @ReactMethod
    public void requestPhoneNumber(Callback callback) {
        this.callback = callback;
        final Activity currentActivity = getCurrentActivity();
        Identity.getSignInClient(currentActivity).getPhoneNumberHintIntent(GetPhoneNumberHintIntentRequest.builder().build()).addOnSuccessListener(new OnSuccessListener() { // from class: com.androidphonenumber.PhoneNumberModule$$ExternalSyntheticLambda0
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                this.f$0.lambda$requestPhoneNumber$0(currentActivity, (PendingIntent) obj);
            }
        }).addOnFailureListener(new OnFailureListener() { // from class: com.androidphonenumber.PhoneNumberModule$$ExternalSyntheticLambda1
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                this.f$0.lambda$requestPhoneNumber$1(exc);
            }
        }).addOnCanceledListener(new OnCanceledListener() { // from class: com.androidphonenumber.PhoneNumberModule$$ExternalSyntheticLambda2
            @Override // com.google.android.gms.tasks.OnCanceledListener
            public final void onCanceled() {
                this.f$0.lambda$requestPhoneNumber$2();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$requestPhoneNumber$0(Activity activity, PendingIntent pendingIntent) {
        try {
            activity.startIntentSenderForResult(pendingIntent.getIntentSender(), 1, null, 0, 0, 0);
        } catch (Exception e) {
            sendMessageToJS(PhoneNumberConstants.ERROR, e.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$requestPhoneNumber$1(Exception exc) {
        sendMessageToJS(PhoneNumberConstants.ERROR, exc.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$requestPhoneNumber$2() {
        sendMessageToJS(PhoneNumberConstants.CANCELLED, PhoneNumberConstants.CANCEL_MESSAGE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendMessageToJS(String str, String str2) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("status", str);
        writableMapCreateMap.putString("data", str2);
        this.callback.invoke(writableMapCreateMap);
        this.callback = null;
    }

    @Override // com.facebook.react.bridge.BaseJavaModule
    public Map<String, Object> getConstants() {
        HashMap map = new HashMap();
        map.put(PhoneNumberConstants.RN_SUCCESS, PhoneNumberConstants.SUCCESS);
        map.put(PhoneNumberConstants.RN_ERROR, PhoneNumberConstants.ERROR);
        map.put(PhoneNumberConstants.RN_CANCELLED, PhoneNumberConstants.CANCELLED);
        return map;
    }

    @ReactMethod
    public void hintRequestPhoneNumber(Callback callback) {
        Activity currentActivity = getCurrentActivity();
        this.googleApiClient = new GoogleApiClient.Builder(currentActivity).addApi(Auth.CREDENTIALS_API).build();
        this.callback = callback;
        try {
            currentActivity.startIntentSenderForResult(Auth.CredentialsApi.getHintPickerIntent(this.googleApiClient, new HintRequest.Builder().setPhoneNumberIdentifierSupported(true).build()).getIntentSender(), 2, null, 0, 0, 0);
        } catch (Exception e) {
            sendMessageToJS(PhoneNumberConstants.ERROR, e.toString());
        }
    }
}
