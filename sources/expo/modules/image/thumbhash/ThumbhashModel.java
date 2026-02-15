package expo.modules.image.thumbhash;

import android.net.Uri;
import com.clevertap.android.sdk.Constants;
import expo.modules.av.player.PlayerData;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ThumbhashModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lexpo/modules/image/thumbhash/ThumbhashModel;", "", PlayerData.STATUS_URI_KEY_PATH, "Landroid/net/Uri;", "<init>", "(Landroid/net/Uri;)V", "getUri", "()Landroid/net/Uri;", "component1", Constants.COPY_TYPE, "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "expo-image_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ThumbhashModel {
    private final Uri uri;

    public static /* synthetic */ ThumbhashModel copy$default(ThumbhashModel thumbhashModel, Uri uri, int i, Object obj) {
        if ((i & 1) != 0) {
            uri = thumbhashModel.uri;
        }
        return thumbhashModel.copy(uri);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Uri getUri() {
        return this.uri;
    }

    public final ThumbhashModel copy(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return new ThumbhashModel(uri);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ThumbhashModel) && Intrinsics.areEqual(this.uri, ((ThumbhashModel) other).uri);
    }

    public int hashCode() {
        return this.uri.hashCode();
    }

    public String toString() {
        return "ThumbhashModel(uri=" + this.uri + ")";
    }

    public ThumbhashModel(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.uri = uri;
    }

    public final Uri getUri() {
        return this.uri;
    }
}
