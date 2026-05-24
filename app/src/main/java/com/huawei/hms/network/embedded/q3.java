package com.huawei.hms.network.embedded;

import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public interface q3 {
    void abort();

    void close() throws IOException;

    void write(byte[] bArr) throws IOException;
}
