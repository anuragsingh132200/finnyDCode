package com.mixpanel.android.mpmetrics;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
interface FeatureFlagDelegate {
    String getAnonymousId();

    String getDistinctId();

    MPConfig getMPConfig();

    String getToken();

    void track(String str, JSONObject jSONObject);
}
