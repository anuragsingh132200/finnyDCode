package com.mixpanel.android.mpmetrics;

/* JADX INFO: loaded from: classes4.dex */
public class MixpanelFlagVariant {
    public final String experimentID;
    public final Boolean isExperimentActive;
    public final Boolean isQATester;
    public final String key;
    public final Object value;

    public MixpanelFlagVariant(String str, Object obj) {
        this.key = str;
        this.value = obj;
        this.experimentID = null;
        this.isExperimentActive = null;
        this.isQATester = null;
    }

    public MixpanelFlagVariant(String str, Object obj, String str2, Boolean bool, Boolean bool2) {
        this.key = str;
        this.value = obj;
        this.experimentID = str2;
        this.isExperimentActive = bool;
        this.isQATester = bool2;
    }

    public MixpanelFlagVariant(String str) {
        this.key = str;
        this.value = str;
        this.experimentID = null;
        this.isExperimentActive = null;
        this.isQATester = null;
    }

    public MixpanelFlagVariant(Object obj) {
        this.key = "";
        this.value = obj;
        this.experimentID = null;
        this.isExperimentActive = null;
        this.isQATester = null;
    }

    MixpanelFlagVariant() {
        this.key = "";
        this.value = null;
        this.experimentID = null;
        this.isExperimentActive = null;
        this.isQATester = null;
    }
}
