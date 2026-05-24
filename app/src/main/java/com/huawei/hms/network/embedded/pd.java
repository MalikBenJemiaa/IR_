package com.huawei.hms.network.embedded;

import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Deflater;

/* JADX INFO: loaded from: classes4.dex */
public final class pd implements ee {
    public final id a;
    public final Deflater b;
    public final ld c;
    public boolean d;
    public final CRC32 e = new CRC32();

    public pd(ee eeVar) {
        if (eeVar == null) {
            throw new IllegalArgumentException("sink == null");
        }
        Deflater deflater = new Deflater(-1, true);
        this.b = deflater;
        id idVarA = ud.a(eeVar);
        this.a = idVarA;
        this.c = new ld(idVarA, deflater);
        d();
    }

    private void a(hd hdVar, long j) {
        be beVar = hdVar.a;
        while (j > 0) {
            int iMin = (int) Math.min(j, beVar.c - beVar.b);
            this.e.update(beVar.a, beVar.b, iMin);
            j -= (long) iMin;
            beVar = beVar.f;
        }
    }

    private void c() throws IOException {
        this.a.a((int) this.e.getValue());
        this.a.a((int) this.b.getBytesRead());
    }

    private void d() {
        hd hdVarA = this.a.a();
        hdVarA.writeShort(8075);
        hdVarA.writeByte(8);
        hdVarA.writeByte(0);
        hdVarA.writeInt(0);
        hdVarA.writeByte(0);
        hdVarA.writeByte(0);
    }

    public final Deflater b() {
        return this.b;
    }

    @Override // com.huawei.hms.network.embedded.ee
    public void b(hd hdVar, long j) throws IOException {
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        }
        if (j == 0) {
            return;
        }
        a(hdVar, j);
        this.c.b(hdVar, j);
    }

    @Override // com.huawei.hms.network.embedded.ee, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        if (this.d) {
            return;
        }
        try {
            this.c.b();
            c();
            th = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            this.b.end();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        try {
            this.a.close();
        } catch (Throwable th3) {
            if (th == null) {
                th = th3;
            }
        }
        this.d = true;
        if (th != null) {
            ie.a(th);
        }
    }

    @Override // com.huawei.hms.network.embedded.ee, java.io.Flushable
    public void flush() throws IOException {
        this.c.flush();
    }

    @Override // com.huawei.hms.network.embedded.ee
    public ge timeout() {
        return this.a.timeout();
    }
}
