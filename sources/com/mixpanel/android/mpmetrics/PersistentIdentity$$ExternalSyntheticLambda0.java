package com.mixpanel.android.mpmetrics;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class PersistentIdentity$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ PersistentIdentity f$0;

    public /* synthetic */ PersistentIdentity$$ExternalSyntheticLambda0(PersistentIdentity persistentIdentity) {
        this.f$0 = persistentIdentity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f$0.loadTimeEventsCache();
    }
}
