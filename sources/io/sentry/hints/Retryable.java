package io.sentry.hints;

/* JADX INFO: loaded from: classes.dex */
public interface Retryable {
    boolean isRetry();

    void setRetry(boolean z);
}
