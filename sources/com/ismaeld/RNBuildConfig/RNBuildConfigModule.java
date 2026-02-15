package com.ismaeld.RNBuildConfig;

import android.util.Log;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class RNBuildConfigModule extends ReactContextBaseJavaModule {
    private String NAME;
    private Class buildConfigClass;

    public RNBuildConfigModule(ReactApplicationContext reactApplicationContext, Class cls) {
        super(reactApplicationContext);
        this.NAME = "RNBuildConfig";
        this.buildConfigClass = cls;
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return this.NAME;
    }

    @Override // com.facebook.react.bridge.BaseJavaModule
    public Map<String, Object> getConstants() {
        HashMap map = new HashMap();
        for (Field field : this.buildConfigClass.getDeclaredFields()) {
            try {
                map.put(field.getName(), field.get(null));
            } catch (IllegalAccessException unused) {
                Log.d(this.NAME, "Could not access BuildConfig field " + field.getName());
            }
        }
        return map;
    }
}
