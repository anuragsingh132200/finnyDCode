package io.sentry.backpressure;

/* JADX INFO: loaded from: classes.dex */
public interface IBackpressureMonitor {
    void close();

    int getDownsampleFactor();

    void start();
}
