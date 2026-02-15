package com.clevertap.android.sdk.pushnotification.fcm;

import android.os.Bundle;
import com.clevertap.android.sdk.Logger;
import com.clevertap.android.sdk.interfaces.INotificationParser;
import com.clevertap.android.sdk.pushnotification.PushConstants;
import com.google.firebase.messaging.RemoteMessage;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
class FcmNotificationParser implements INotificationParser<RemoteMessage> {
    FcmNotificationParser() {
    }

    @Override // com.clevertap.android.sdk.interfaces.INotificationParser
    public Bundle toBundle(RemoteMessage remoteMessage) {
        try {
            Bundle bundle = new Bundle();
            for (Map.Entry<String, String> entry : remoteMessage.getData().entrySet()) {
                bundle.putString(entry.getKey(), entry.getValue());
            }
            Logger.d(PushConstants.LOG_TAG, "FCMFound Valid Notification Message ");
            return bundle;
        } catch (Throwable th) {
            th.printStackTrace();
            Logger.d(PushConstants.LOG_TAG, "FCMInvalid Notification Message ", th);
            return null;
        }
    }
}
