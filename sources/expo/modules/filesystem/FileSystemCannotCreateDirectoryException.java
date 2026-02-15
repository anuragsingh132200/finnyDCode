package expo.modules.filesystem;

import android.net.Uri;
import expo.modules.av.player.PlayerData;
import expo.modules.kotlin.exception.CodedException;
import kotlin.Metadata;

/* JADX INFO: compiled from: FileSystemExceptions.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lexpo/modules/filesystem/FileSystemCannotCreateDirectoryException;", "Lexpo/modules/kotlin/exception/CodedException;", PlayerData.STATUS_URI_KEY_PATH, "Landroid/net/Uri;", "<init>", "(Landroid/net/Uri;)V", "expo-file-system_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FileSystemCannotCreateDirectoryException extends CodedException {
    public FileSystemCannotCreateDirectoryException(Uri uri) {
        String string;
        super((uri == null || (string = new StringBuilder("Directory '").append(uri).append("' could not be created or already exists").toString()) == null) ? "Unknown error" : string, null, 2, null);
    }
}
