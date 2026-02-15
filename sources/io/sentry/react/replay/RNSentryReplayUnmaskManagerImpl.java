package io.sentry.react.replay;

import com.facebook.react.uimanager.ThemedReactContext;

/* JADX INFO: loaded from: classes4.dex */
public final class RNSentryReplayUnmaskManagerImpl {
    public static final String REACT_CLASS = "RNSentryReplayUnmask";

    private RNSentryReplayUnmaskManagerImpl() {
    }

    public RNSentryReplayUnmask createViewInstance(ThemedReactContext themedReactContext) {
        return new RNSentryReplayUnmask(themedReactContext);
    }
}
