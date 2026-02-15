package com.finny.finnyapp;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.telephony.SmsMessage;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SmsListenerModule.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007H\u0002J\b\u0010\f\u001a\u00020\tH\u0002J\b\u0010\r\u001a\u00020\tH\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/finny/finnyapp/SmsListenerModule;", "Lcom/facebook/react/bridge/ReactContextBaseJavaModule;", "reactContext", "Lcom/facebook/react/bridge/ReactApplicationContext;", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "getName", "", "sendEvent", "", "eventName", "message", "registerSMSReceiver", "startListeningToSMS", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SmsListenerModule extends ReactContextBaseJavaModule {
    private final ReactApplicationContext reactContext;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmsListenerModule(ReactApplicationContext reactContext) {
        super(reactContext);
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        this.reactContext = reactContext;
        registerSMSReceiver();
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "SmsListenerModule";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendEvent(String eventName, String message) {
        ((DeviceEventManagerModule.RCTDeviceEventEmitter) this.reactContext.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit(eventName, message);
    }

    private final void registerSMSReceiver() {
        this.reactContext.registerReceiver(new BroadcastReceiver() { // from class: com.finny.finnyapp.SmsListenerModule$registerSMSReceiver$smsReceiver$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(intent, "intent");
                Bundle extras = intent.getExtras();
                if (extras != null) {
                    Object[] objArr = (Object[]) extras.get("pdus");
                    Intrinsics.checkNotNull(objArr);
                    for (Object obj : objArr) {
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.ByteArray");
                        SmsMessage smsMessageCreateFromPdu = SmsMessage.createFromPdu((byte[]) obj);
                        String messageBody = smsMessageCreateFromPdu.getMessageBody();
                        String originatingAddress = smsMessageCreateFromPdu.getOriginatingAddress();
                        long timestampMillis = smsMessageCreateFromPdu.getTimestampMillis();
                        WritableMap writableMapCreateMap = Arguments.createMap();
                        writableMapCreateMap.putString("messageBody", messageBody);
                        writableMapCreateMap.putString("senderPhoneNumber", originatingAddress);
                        writableMapCreateMap.putDouble("timestamp", timestampMillis);
                        this.this$0.sendEvent("onSMSReceived", writableMapCreateMap.toString());
                    }
                }
            }
        }, new IntentFilter("android.provider.Telephony.SMS_RECEIVED"));
    }

    @ReactMethod
    public final void startListeningToSMS() {
        registerSMSReceiver();
    }
}
