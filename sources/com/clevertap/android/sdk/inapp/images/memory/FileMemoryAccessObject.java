package com.clevertap.android.sdk.inapp.images.memory;

import androidx.exifinterface.media.ExifInterface;
import com.clevertap.android.sdk.Constants;
import com.clevertap.android.sdk.ILogger;
import com.clevertap.android.sdk.inapp.images.memory.MemoryDataTransformationType;
import com.clevertap.android.sdk.inapp.images.repo.FileResourcesRepoImplKt;
import com.clevertap.android.sdk.utils.CTCaches;
import io.sentry.SentryEvent;
import java.io.File;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FileMemoryAccessObject.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001e\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u0006\u0010\f\u001a\u00020\rH\u0016J+\u0010\u000e\u001a\u0004\u0018\u0001H\u000f\"\u0004\b\u0000\u0010\u000f2\u0006\u0010\f\u001a\u00020\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u0002H\u000f0\u0011H\u0016¢\u0006\u0002\u0010\u0012J+\u0010\u0013\u001a\u0004\u0018\u0001H\u000f\"\u0004\b\u0000\u0010\u000f2\u0006\u0010\f\u001a\u00020\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u0002H\u000f0\u0011H\u0016¢\u0006\u0002\u0010\u0012J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0018\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0002H\u0016J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\f\u001a\u00020\rH\u0016J\u001e\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u0006\u0010\f\u001a\u00020\rH\u0016J$\u0010\u001a\u001a\u00020\u00182\u0006\u0010\f\u001a\u00020\r2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b0\nH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/clevertap/android/sdk/inapp/images/memory/FileMemoryAccessObject;", "Lcom/clevertap/android/sdk/inapp/images/memory/MemoryAccessObject;", "", "ctCaches", "Lcom/clevertap/android/sdk/utils/CTCaches;", SentryEvent.JsonKeys.LOGGER, "Lcom/clevertap/android/sdk/ILogger;", "<init>", "(Lcom/clevertap/android/sdk/utils/CTCaches;Lcom/clevertap/android/sdk/ILogger;)V", "fetchInMemory", "Lkotlin/Pair;", "Ljava/io/File;", Constants.KEY_KEY, "", "fetchInMemoryAndTransform", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "transformTo", "Lcom/clevertap/android/sdk/inapp/images/memory/MemoryDataTransformationType;", "(Ljava/lang/String;Lcom/clevertap/android/sdk/inapp/images/memory/MemoryDataTransformationType;)Ljava/lang/Object;", "fetchDiskMemoryAndTransform", "fetchDiskMemory", "saveDiskMemory", "data", "removeDiskMemory", "", "removeInMemory", "saveInMemory", "clevertap-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FileMemoryAccessObject implements MemoryAccessObject<byte[]> {
    private final CTCaches ctCaches;
    private final ILogger logger;

    public FileMemoryAccessObject(CTCaches ctCaches, ILogger iLogger) {
        Intrinsics.checkNotNullParameter(ctCaches, "ctCaches");
        this.ctCaches = ctCaches;
        this.logger = iLogger;
    }

    public /* synthetic */ FileMemoryAccessObject(CTCaches cTCaches, ILogger iLogger, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(cTCaches, (i & 2) != 0 ? null : iLogger);
    }

    @Override // com.clevertap.android.sdk.inapp.images.memory.MemoryAccessObject
    public Pair<byte[], File> fetchInMemory(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.ctCaches.fileInMemory().get(key);
    }

    @Override // com.clevertap.android.sdk.inapp.images.memory.MemoryAccessObject
    public <A> A fetchInMemoryAndTransform(String key, MemoryDataTransformationType<A> transformTo) {
        Object second;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(transformTo, "transformTo");
        Pair<byte[], File> pairFetchInMemory = fetchInMemory(key);
        if (pairFetchInMemory == null) {
            return null;
        }
        ILogger iLogger = this.logger;
        if (iLogger != null) {
            iLogger.verbose(FileResourcesRepoImplKt.TAG_FILE_DOWNLOAD, key + " data found in FILE in-memory");
        }
        if (Intrinsics.areEqual(transformTo, MemoryDataTransformationType.ToBitmap.INSTANCE)) {
            second = MemoryAccessObjectKt.getBytesToBitmap().invoke(pairFetchInMemory.getFirst());
            if (second == null) {
                return null;
            }
        } else if (Intrinsics.areEqual(transformTo, MemoryDataTransformationType.ToByteArray.INSTANCE)) {
            second = pairFetchInMemory.getFirst();
            if (second == null) {
                return null;
            }
        } else {
            if (!Intrinsics.areEqual(transformTo, MemoryDataTransformationType.ToFile.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            second = pairFetchInMemory.getSecond();
            if (second == null) {
                return null;
            }
        }
        return (A) second;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0054  */
    @Override // com.clevertap.android.sdk.inapp.images.memory.MemoryAccessObject
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public <A> A fetchDiskMemoryAndTransform(java.lang.String r6, com.clevertap.android.sdk.inapp.images.memory.MemoryDataTransformationType<A> r7) {
        /*
            r5 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "transformTo"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.io.File r0 = r5.fetchDiskMemory(r6)
            r1 = 0
            if (r0 == 0) goto L78
            com.clevertap.android.sdk.ILogger r2 = r5.logger
            if (r2 == 0) goto L2e
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.StringBuilder r3 = r3.append(r6)
            java.lang.String r4 = " data found in FILE disk memory"
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r3 = r3.toString()
            java.lang.String r4 = "FileDownload"
            r2.verbose(r4, r3)
        L2e:
            kotlin.jvm.functions.Function1 r2 = com.clevertap.android.sdk.inapp.images.memory.MemoryAccessObjectKt.getFileToBytes()
            java.lang.Object r2 = r2.invoke(r0)
            byte[] r2 = (byte[]) r2
            if (r2 == 0) goto L42
            kotlin.Pair r3 = new kotlin.Pair
            r3.<init>(r2, r0)
            r5.saveInMemory(r6, r3)
        L42:
            com.clevertap.android.sdk.inapp.images.memory.MemoryDataTransformationType$ToBitmap r6 = com.clevertap.android.sdk.inapp.images.memory.MemoryDataTransformationType.ToBitmap.INSTANCE
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r6)
            if (r6 == 0) goto L56
            kotlin.jvm.functions.Function1 r6 = com.clevertap.android.sdk.inapp.images.memory.MemoryAccessObjectKt.getFileToBitmap()
            java.lang.Object r0 = r6.invoke(r0)
            if (r0 != 0) goto L70
        L54:
            r0 = r1
            goto L70
        L56:
            com.clevertap.android.sdk.inapp.images.memory.MemoryDataTransformationType$ToByteArray r6 = com.clevertap.android.sdk.inapp.images.memory.MemoryDataTransformationType.ToByteArray.INSTANCE
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r6)
            if (r6 == 0) goto L64
            boolean r6 = r2 instanceof java.lang.Object
            if (r6 == 0) goto L54
            r0 = r2
            goto L70
        L64:
            com.clevertap.android.sdk.inapp.images.memory.MemoryDataTransformationType$ToFile r6 = com.clevertap.android.sdk.inapp.images.memory.MemoryDataTransformationType.ToFile.INSTANCE
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r6)
            if (r6 == 0) goto L72
            boolean r6 = r0 instanceof java.lang.Object
            if (r6 == 0) goto L54
        L70:
            r1 = r0
            goto L78
        L72:
            kotlin.NoWhenBranchMatchedException r6 = new kotlin.NoWhenBranchMatchedException
            r6.<init>()
            throw r6
        L78:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.clevertap.android.sdk.inapp.images.memory.FileMemoryAccessObject.fetchDiskMemoryAndTransform(java.lang.String, com.clevertap.android.sdk.inapp.images.memory.MemoryDataTransformationType):java.lang.Object");
    }

    @Override // com.clevertap.android.sdk.inapp.images.memory.MemoryAccessObject
    public File fetchDiskMemory(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        ILogger iLogger = this.logger;
        if (iLogger != null) {
            iLogger.verbose(FileResourcesRepoImplKt.TAG_FILE_DOWNLOAD, "FILE In-Memory cache miss for " + key + " data");
        }
        return this.ctCaches.fileDiskMemory().get(key);
    }

    @Override // com.clevertap.android.sdk.inapp.images.memory.MemoryAccessObject
    public File saveDiskMemory(String key, byte[] data) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(data, "data");
        return this.ctCaches.fileDiskMemory().addAndReturnFileInstance(key, data);
    }

    @Override // com.clevertap.android.sdk.inapp.images.memory.MemoryAccessObject
    public boolean removeDiskMemory(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        ILogger iLogger = this.logger;
        if (iLogger != null) {
            iLogger.verbose(FileResourcesRepoImplKt.TAG_FILE_DOWNLOAD, "If present, will remove " + key + " data from FILE disk-memory");
        }
        return this.ctCaches.fileDiskMemory().remove(key);
    }

    @Override // com.clevertap.android.sdk.inapp.images.memory.MemoryAccessObject
    public Pair<byte[], File> removeInMemory(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        ILogger iLogger = this.logger;
        if (iLogger != null) {
            iLogger.verbose(FileResourcesRepoImplKt.TAG_FILE_DOWNLOAD, "If present, will remove " + key + " data from FILE in-memory");
        }
        return this.ctCaches.fileInMemory().remove(key);
    }

    @Override // com.clevertap.android.sdk.inapp.images.memory.MemoryAccessObject
    public boolean saveInMemory(String key, Pair<? extends byte[], ? extends File> data) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(data, "data");
        ILogger iLogger = this.logger;
        if (iLogger != null) {
            iLogger.verbose(FileResourcesRepoImplKt.TAG_FILE_DOWNLOAD, "Saving " + key + " data in FILE in-memory");
        }
        return this.ctCaches.fileInMemory().add(key, data);
    }
}
