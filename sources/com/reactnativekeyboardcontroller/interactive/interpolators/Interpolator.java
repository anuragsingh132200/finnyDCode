package com.reactnativekeyboardcontroller.interactive.interpolators;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import kotlin.Metadata;

/* JADX INFO: compiled from: Interpolator.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0003H&¨\u0006\b"}, d2 = {"Lcom/reactnativekeyboardcontroller/interactive/interpolators/Interpolator;", "", "interpolate", "", "dy", "absoluteFingerPosition", "keyboardPosition", TypedValues.CycleType.S_WAVE_OFFSET, "react-native-keyboard-controller_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface Interpolator {
    int interpolate(int dy, int absoluteFingerPosition, int keyboardPosition, int offset);
}
