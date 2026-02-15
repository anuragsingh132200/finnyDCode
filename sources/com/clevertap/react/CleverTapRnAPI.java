package com.clevertap.react;

import android.content.Context;
import android.net.Uri;
import com.clevertap.android.sdk.CleverTapAPI;
import expo.modules.av.player.PlayerData;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CleverTapRnAPI.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0012\u0010\b\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0007¨\u0006\u000b"}, d2 = {"Lcom/clevertap/react/CleverTapRnAPI;", "", "<init>", "()V", "initReactNativeIntegration", "", "context", "Landroid/content/Context;", "setInitialUri", PlayerData.STATUS_URI_KEY_PATH, "Landroid/net/Uri;", "clevertap-react-native_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CleverTapRnAPI {
    public static final CleverTapRnAPI INSTANCE = new CleverTapRnAPI();

    private CleverTapRnAPI() {
    }

    @JvmStatic
    public static final void initReactNativeIntegration(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        CleverTapAPI defaultInstance = CleverTapAPI.getDefaultInstance(context);
        if (defaultInstance != null) {
            CleverTapListenerProxy.INSTANCE.attachToInstance(defaultInstance);
        }
    }

    @JvmStatic
    public static final void setInitialUri(Uri uri) {
        CleverTapModuleImpl.setInitialUri(uri);
    }
}
