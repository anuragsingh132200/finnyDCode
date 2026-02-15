package io.sentry.hints;

/* JADX INFO: loaded from: classes.dex */
public interface AbnormalExit {
    boolean ignoreCurrentThread();

    String mechanism();

    Long timestamp();
}
