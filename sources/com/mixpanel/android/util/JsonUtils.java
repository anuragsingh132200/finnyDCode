package com.mixpanel.android.util;

import com.mixpanel.android.mpmetrics.MixpanelFlagVariant;
import com.mixpanel.android.util.MPConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class JsonUtils {
    private static final String LOGTAG = "MixpanelAPI.JsonUtils";

    public static Object parseJsonValue(Object obj) throws JSONException {
        if (obj == null || obj == JSONObject.NULL) {
            return null;
        }
        if ((obj instanceof Boolean) || (obj instanceof String) || (obj instanceof Integer) || (obj instanceof Long) || (obj instanceof Double) || (obj instanceof Float) || (obj instanceof Number)) {
            return obj;
        }
        if (obj instanceof JSONObject) {
            return jsonObjectToMap((JSONObject) obj);
        }
        if (obj instanceof JSONArray) {
            return jsonArrayToList((JSONArray) obj);
        }
        MPLog.w(LOGTAG, "Could not parse JSON value of type: " + obj.getClass().getSimpleName());
        throw new JSONException("Unsupported JSON type encountered: " + obj.getClass().getSimpleName());
    }

    private static Map<String, Object> jsonObjectToMap(JSONObject jSONObject) throws JSONException {
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            map.put(next, parseJsonValue(jSONObject.get(next)));
        }
        return map;
    }

    private static List<Object> jsonArrayToList(JSONArray jSONArray) throws JSONException {
        ArrayList arrayList = new ArrayList(jSONArray.length());
        for (int i = 0; i < jSONArray.length(); i++) {
            arrayList.add(parseJsonValue(jSONArray.get(i)));
        }
        return arrayList;
    }

    public static Map<String, MixpanelFlagVariant> parseFlagsResponse(JSONObject jSONObject) {
        Object jsonValue;
        HashMap map = new HashMap();
        if (jSONObject == null) {
            MPLog.e(LOGTAG, "Cannot parse null flags response");
            return map;
        }
        try {
            if (!jSONObject.has("flags") || jSONObject.isNull("flags")) {
                MPLog.w(LOGTAG, "Flags response JSON does not contain 'flags' key or it's null.");
                return map;
            }
            JSONObject jSONObject2 = jSONObject.getJSONObject("flags");
            Iterator<String> itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                try {
                    if (jSONObject2.isNull(next)) {
                        MPLog.w(LOGTAG, "Flag definition is null for key: " + next);
                    } else {
                        JSONObject jSONObject3 = jSONObject2.getJSONObject(next);
                        if (!jSONObject3.has(MPConstants.Flags.VARIANT_KEY) || jSONObject3.isNull(MPConstants.Flags.VARIANT_KEY)) {
                            MPLog.w(LOGTAG, "Flag definition missing 'variant_key' for key: " + next);
                        } else {
                            String string = jSONObject3.getString(MPConstants.Flags.VARIANT_KEY);
                            if (!jSONObject3.has(MPConstants.Flags.VARIANT_VALUE)) {
                                MPLog.w(LOGTAG, "Flag definition missing 'variant_value' for key: " + next + ". Assuming null value.");
                                jsonValue = null;
                            } else {
                                jsonValue = parseJsonValue(jSONObject3.get(MPConstants.Flags.VARIANT_VALUE));
                            }
                            map.put(next, new MixpanelFlagVariant(string, jsonValue, (!jSONObject3.has(MPConstants.Flags.EXPERIMENT_ID) || jSONObject3.isNull(MPConstants.Flags.EXPERIMENT_ID)) ? null : jSONObject3.getString(MPConstants.Flags.EXPERIMENT_ID), (!jSONObject3.has(MPConstants.Flags.IS_EXPERIMENT_ACTIVE) || jSONObject3.isNull(MPConstants.Flags.IS_EXPERIMENT_ACTIVE)) ? null : Boolean.valueOf(jSONObject3.getBoolean(MPConstants.Flags.IS_EXPERIMENT_ACTIVE)), (!jSONObject3.has(MPConstants.Flags.IS_QA_TESTER) || jSONObject3.isNull(MPConstants.Flags.IS_QA_TESTER)) ? null : Boolean.valueOf(jSONObject3.getBoolean(MPConstants.Flags.IS_QA_TESTER))));
                        }
                    }
                } catch (JSONException e) {
                    MPLog.e(LOGTAG, "Error parsing individual flag definition for key: " + next, e);
                }
            }
        } catch (JSONException e2) {
            MPLog.e(LOGTAG, "Error parsing outer 'flags' object in response", e2);
        }
        return map;
    }
}
