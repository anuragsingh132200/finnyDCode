package expo.modules.image;

import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;
import io.sentry.protocol.Request;
import kotlin.Metadata;

/* JADX INFO: compiled from: CustomDownsampleStrategy.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0096\u0002J\b\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lexpo/modules/image/CustomDownsampleStrategy;", "Lcom/bumptech/glide/load/resource/bitmap/DownsampleStrategy;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "expo-image_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class CustomDownsampleStrategy extends DownsampleStrategy {
    public int hashCode() {
        return 302008237;
    }

    public boolean equals(Object other) {
        return other instanceof CustomDownsampleStrategy;
    }
}
