package expo.modules.kotlin.functions;

import com.clevertap.android.sdk.Constants;
import expo.modules.interfaces.permissions.PermissionsResponse;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: BaseAsyncFunctionComponent.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lexpo/modules/kotlin/functions/CustomQueue;", "Lexpo/modules/kotlin/functions/FunctionQueue;", PermissionsResponse.SCOPE_KEY, "Lkotlinx/coroutines/CoroutineScope;", "<init>", "(Lkotlinx/coroutines/CoroutineScope;)V", "getScope", "()Lkotlinx/coroutines/CoroutineScope;", "component1", Constants.COPY_TYPE, "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "expo-modules-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CustomQueue implements FunctionQueue {
    private final CoroutineScope scope;

    public static /* synthetic */ CustomQueue copy$default(CustomQueue customQueue, CoroutineScope coroutineScope, int i, Object obj) {
        if ((i & 1) != 0) {
            coroutineScope = customQueue.scope;
        }
        return customQueue.copy(coroutineScope);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CoroutineScope getScope() {
        return this.scope;
    }

    public final CustomQueue copy(CoroutineScope scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        return new CustomQueue(scope);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof CustomQueue) && Intrinsics.areEqual(this.scope, ((CustomQueue) other).scope);
    }

    public int hashCode() {
        return this.scope.hashCode();
    }

    public String toString() {
        return "CustomQueue(scope=" + this.scope + ")";
    }

    public CustomQueue(CoroutineScope scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.scope = scope;
    }

    public final CoroutineScope getScope() {
        return this.scope;
    }
}
