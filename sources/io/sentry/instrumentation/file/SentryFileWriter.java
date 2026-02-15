package io.sentry.instrumentation.file;

import io.sentry.IScopes;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileNotFoundException;
import java.io.OutputStreamWriter;

/* JADX INFO: loaded from: classes.dex */
public final class SentryFileWriter extends OutputStreamWriter {
    public SentryFileWriter(String str) throws FileNotFoundException {
        super(new SentryFileOutputStream(str));
    }

    public SentryFileWriter(String str, boolean z) throws FileNotFoundException {
        super(new SentryFileOutputStream(str, z));
    }

    public SentryFileWriter(File file) throws FileNotFoundException {
        super(new SentryFileOutputStream(file));
    }

    public SentryFileWriter(File file, boolean z) throws FileNotFoundException {
        super(new SentryFileOutputStream(file, z));
    }

    public SentryFileWriter(FileDescriptor fileDescriptor) {
        super(new SentryFileOutputStream(fileDescriptor));
    }

    SentryFileWriter(File file, boolean z, IScopes iScopes) throws FileNotFoundException {
        super(new SentryFileOutputStream(file, z, iScopes));
    }
}
