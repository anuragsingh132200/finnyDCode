package expo.modules.av;

import expo.modules.kotlin.exception.CodedException;
import kotlin.Metadata;

/* JADX INFO: compiled from: AVModule.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lexpo/modules/av/AVManagerModuleNotFound;", "Lexpo/modules/kotlin/exception/CodedException;", "<init>", "()V", "expo-av_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class AVManagerModuleNotFound extends CodedException {
    public AVManagerModuleNotFound() {
        super("AVManagerInterface not found", null, 2, null);
    }
}
