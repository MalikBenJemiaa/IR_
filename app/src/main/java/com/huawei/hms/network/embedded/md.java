package com.huawei.hms.network.embedded;

import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class md implements ee {
    public final ee a;

    public md(ee eeVar) {
        if (eeVar == null) {
            throw new IllegalArgumentException("delegate == null");
        }
        this.a = eeVar;
    }

    public final ee b() {
        return this.a;
    }

    @Override // com.huawei.hms.network.embedded.ee
    public void b(hd hdVar, long j) throws IOException {
        this.a.b(hdVar, j);
    }

    @Override // com.huawei.hms.network.embedded.ee, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.a.close();
    }

    @Override // com.huawei.hms.network.embedded.ee, java.io.Flushable
    public void flush() throws IOException {
        this.a.flush();
    }

    @Override // com.huawei.hms.network.embedded.ee
    public ge timeout() {
        return this.a.timeout();
    }

    public String toString() {
        return getClass().getSimpleName() + "(" + this.a.toString() + ")";
    }
}
