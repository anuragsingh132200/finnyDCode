package com.zoontek.rnedgetoedge;

import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import javax.annotation.Nonnull;

/* JADX INFO: loaded from: classes4.dex */
public abstract class NativeEdgeToEdgeModuleSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "RNEdgeToEdge";

    @ReactMethod
    public abstract void onColorSchemeChange();

    @ReactMethod
    public abstract void setNavigationBarHidden(boolean z);

    @ReactMethod
    public abstract void setNavigationBarStyle(String str);

    @ReactMethod
    public abstract void setStatusBarHidden(boolean z);

    @ReactMethod
    public abstract void setStatusBarStyle(String str);

    public NativeEdgeToEdgeModuleSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @Override // com.facebook.react.bridge.NativeModule
    @Nonnull
    public String getName() {
        return "RNEdgeToEdge";
    }
}
