package expo.modules.av;

import expo.modules.core.Promise;
import kotlin.Metadata;

/* JADX INFO: compiled from: AVModule.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0014\u0010\u0004\u001a\u00060\u0003j\u0002`\u0005*\u00060\u0001j\u0002`\u0006H\u0002*\f\b\u0002\u0010\u0000\"\u00020\u00012\u00020\u0001*\f\b\u0002\u0010\u0002\"\u00020\u00032\u00020\u0003¨\u0006\u0007"}, d2 = {"KotlinPromise", "Lexpo/modules/kotlin/Promise;", "LegacyPromise", "Lexpo/modules/core/Promise;", "toLegacyPromise", "Lexpo/modules/av/LegacyPromise;", "Lexpo/modules/av/KotlinPromise;", "expo-av_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class AVModuleKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Promise toLegacyPromise(final expo.modules.kotlin.Promise promise) {
        return new Promise() { // from class: expo.modules.av.AVModuleKt.toLegacyPromise.1
            @Override // expo.modules.core.Promise
            public void resolve(Object value) {
                promise.resolve(value);
            }

            @Override // expo.modules.core.Promise
            public void reject(String c, String m, Throwable e) {
                expo.modules.kotlin.Promise promise2 = promise;
                if (c == null) {
                    c = "unknown";
                }
                promise2.reject(c, m, e);
            }
        };
    }
}
