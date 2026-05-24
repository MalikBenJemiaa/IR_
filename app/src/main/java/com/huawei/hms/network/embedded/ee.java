package com.huawei.hms.network.embedded;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public interface ee extends Closeable, Flushable {
    void b(hd hdVar, long j) throws IOException;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close() throws IOException;

    void flush() throws IOException;

    ge timeout();
}
