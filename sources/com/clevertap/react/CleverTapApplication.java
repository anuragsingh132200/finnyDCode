package com.clevertap.react;

import com.clevertap.android.sdk.ActivityLifecycleCallback;
import com.clevertap.android.sdk.Application;
import kotlin.Metadata;

/* JADX INFO: compiled from: CleverTapApplication.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"Lcom/clevertap/react/CleverTapApplication;", "Lcom/clevertap/android/sdk/Application;", "<init>", "()V", "onCreate", "", "clevertap-react-native_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class CleverTapApplication extends Application {
    @Override // com.clevertap.android.sdk.Application, android.app.Application
    public void onCreate() {
        ActivityLifecycleCallback.register(this);
        super.onCreate();
        CleverTapRnAPI.initReactNativeIntegration(this);
    }
}
