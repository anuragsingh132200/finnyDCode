package expo.modules.kotlin.types;

import io.sentry.protocol.Request;
import kotlin.Metadata;

/* JADX INFO: compiled from: Either.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lexpo/modules/kotlin/types/IncompatibleValue;", "Lexpo/modules/kotlin/types/DeferredValue;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "expo-modules-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class IncompatibleValue extends DeferredValue {
    public static final IncompatibleValue INSTANCE = new IncompatibleValue();

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IncompatibleValue)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return 1921661369;
    }

    public String toString() {
        return "IncompatibleValue";
    }

    private IncompatibleValue() {
        super(null);
    }
}
