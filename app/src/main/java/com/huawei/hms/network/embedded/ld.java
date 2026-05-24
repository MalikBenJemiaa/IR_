package com.huawei.hms.network.embedded;

import java.io.IOException;
import java.util.zip.Deflater;

/* JADX INFO: loaded from: classes4.dex */
public final class ld implements ee {
    public final id a;
    public final Deflater b;
    public boolean c;

    public ld(ee eeVar, Deflater deflater) {
        this(ud.a(eeVar), deflater);
    }

    public ld(id idVar, Deflater deflater) {
        if (idVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        if (deflater == null) {
            throw new IllegalArgumentException("inflater == null");
        }
        this.a = idVar;
        this.b = deflater;
    }

    private void a(boolean z) throws IOException {
        be beVarE;
        hd hdVarA = this.a.a();
        while (true) {
            beVarE = hdVarA.e(1);
            Deflater deflater = this.b;
            byte[] bArr = beVarE.a;
            int i = beVarE.c;
            int i2 = 8192 - i;
            int iDeflate = z ? deflater.deflate(bArr, i, i2, 2) : deflater.deflate(bArr, i, i2);
            if (iDeflate > 0) {
                beVarE.c += iDeflate;
                hdVarA.b += (long) iDeflate;
                this.a.n();
            } else if (this.b.needsInput()) {
                break;
            }
        }
        if (beVarE.b == beVarE.c) {
            hdVarA.a = beVarE.b();
            ce.a(beVarE);
        }
    }

    public void b() throws IOException {
        this.b.finish();
        a(false);
    }

    @Override // com.huawei.hms.network.embedded.ee
    public void b(hd hdVar, long j) throws IOException {
        ie.a(hdVar.b, 0L, j);
        while (j > 0) {
            be beVar = hdVar.a;
            int iMin = (int) Math.min(j, beVar.c - beVar.b);
            this.b.setInput(beVar.a, beVar.b, iMin);
            a(false);
            long j2 = iMin;
            hdVar.b -= j2;
            beVar.b += iMin;
            if (beVar.b == beVar.c) {
                hdVar.a = beVar.b();
                ce.a(beVar);
            }
            j -= j2;
        }
    }

    @Override // com.huawei.hms.network.embedded.ee, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        if (this.c) {
            return;
        }
        try {
            b();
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
        this.c = true;
        if (th != null) {
            ie.a(th);
        }
    }

    @Override // com.huawei.hms.network.embedded.ee, java.io.Flushable
    public void flush() throws IOException {
        a(true);
        this.a.flush();
    }

    @Override // com.huawei.hms.network.embedded.ee
    public ge timeout() {
        return this.a.timeout();
    }

    public String toString() {
        return "DeflaterSink(" + this.a + ")";
    }
}
