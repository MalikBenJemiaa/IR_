package com.huawei.hms.network.embedded;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes4.dex */
public final class qd implements fe {
    public static final byte f = 1;
    public static final byte g = 2;
    public static final byte h = 3;
    public static final byte i = 4;
    public static final byte j = 0;
    public static final byte k = 1;
    public static final byte l = 2;
    public static final byte m = 3;
    public final jd b;
    public final Inflater c;
    public final td d;
    public int a = 0;
    public final CRC32 e = new CRC32();

    public qd(fe feVar) {
        if (feVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        Inflater inflater = new Inflater(true);
        this.c = inflater;
        jd jdVarA = ud.a(feVar);
        this.b = jdVarA;
        this.d = new td(jdVarA, inflater);
    }

    private void a(hd hdVar, long j2, long j3) {
        be beVar = hdVar.a;
        while (true) {
            long j4 = beVar.c - beVar.b;
            if (j2 < j4) {
                break;
            }
            j2 -= j4;
            beVar = beVar.f;
        }
        while (j3 > 0) {
            int i2 = (int) (((long) beVar.b) + j2);
            int iMin = (int) Math.min(beVar.c - i2, j3);
            this.e.update(beVar.a, i2, iMin);
            j3 -= (long) iMin;
            beVar = beVar.f;
            j2 = 0;
        }
    }

    private void a(String str, int i2, int i3) throws IOException {
        if (i3 != i2) {
            throw new IOException(String.format("%s: actual 0x%08x != expected 0x%08x", str, Integer.valueOf(i3), Integer.valueOf(i2)));
        }
    }

    private void g() throws IOException {
        this.b.i(10L);
        byte bJ = this.b.a().j(3L);
        boolean z = ((bJ >> 1) & 1) == 1;
        if (z) {
            a(this.b.a(), 0L, 10L);
        }
        a("ID1ID2", 8075, this.b.readShort());
        this.b.skip(8L);
        if (((bJ >> 2) & 1) == 1) {
            this.b.i(2L);
            if (z) {
                a(this.b.a(), 0L, 2L);
            }
            long jI = this.b.a().i();
            this.b.i(jI);
            if (z) {
                a(this.b.a(), 0L, jI);
            }
            this.b.skip(jI);
        }
        if (((bJ >> 3) & 1) == 1) {
            long jA = this.b.a((byte) 0);
            if (jA == -1) {
                throw new EOFException();
            }
            if (z) {
                a(this.b.a(), 0L, jA + 1);
            }
            this.b.skip(jA + 1);
        }
        if (((bJ >> 4) & 1) == 1) {
            long jA2 = this.b.a((byte) 0);
            if (jA2 == -1) {
                throw new EOFException();
            }
            if (z) {
                a(this.b.a(), 0L, jA2 + 1);
            }
            this.b.skip(jA2 + 1);
        }
        if (z) {
            a("FHCRC", this.b.i(), (short) this.e.getValue());
            this.e.reset();
        }
    }

    private void h() throws IOException {
        a("CRC", this.b.b(), (int) this.e.getValue());
        a("ISIZE", this.b.b(), (int) this.c.getBytesWritten());
    }

    @Override // com.huawei.hms.network.embedded.fe
    public long c(hd hdVar, long j2) throws IOException {
        qd qdVar;
        if (j2 < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j2);
        }
        if (j2 == 0) {
            return 0L;
        }
        if (this.a == 0) {
            g();
            this.a = 1;
        }
        if (this.a == 1) {
            long j3 = hdVar.b;
            long jC = this.d.c(hdVar, j2);
            qdVar = this;
            if (jC != -1) {
                qdVar.a(hdVar, j3, jC);
                return jC;
            }
            qdVar.a = 2;
        } else {
            qdVar = this;
        }
        if (qdVar.a == 2) {
            h();
            qdVar.a = 3;
            if (!qdVar.b.f()) {
                throw new IOException("gzip finished without exhausting source");
            }
        }
        return -1L;
    }

    @Override // com.huawei.hms.network.embedded.fe, java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public void close() throws IOException {
        this.d.close();
    }

    @Override // com.huawei.hms.network.embedded.fe
    public ge timeout() {
        return this.b.timeout();
    }
}
