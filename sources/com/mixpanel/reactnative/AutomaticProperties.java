package com.mixpanel.reactnative;

import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class AutomaticProperties {
    private static JSONObject sAutomaticProperties;

    public static void setAutomaticProperties(JSONObject jSONObject) {
        sAutomaticProperties = jSONObject;
    }

    public static void appendLibraryProperties(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        JSONObject jSONObject2 = sAutomaticProperties;
        if (jSONObject2 != null) {
            Iterator<String> itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject.put(next, sAutomaticProperties.get(next));
            }
        }
    }
}
