package io.sentry.react.replay;

import com.facebook.react.uimanager.ThemedReactContext;

/* JADX INFO: loaded from: classes4.dex */
public final class RNSentryReplayMaskManagerImpl {
    public static final String REACT_CLASS = "RNSentryReplayMask";

    private RNSentryReplayMaskManagerImpl() {
    }

    public static RNSentryReplayMask createViewInstance(ThemedReactContext themedReactContext) {
        return new RNSentryReplayMask(themedReactContext);
    }
}
