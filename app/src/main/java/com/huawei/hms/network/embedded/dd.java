package com.huawei.hms.network.embedded;

import android.support.v4.media.session.PlaybackStateCompat;
import com.huawei.hms.network.embedded.hd;
import java.io.IOException;
import java.util.Random;

/* JADX INFO: loaded from: classes4.dex */
public final class dd {
    public final boolean a;
    public final Random b;
    public final id c;
    public final hd d;
    public boolean e;
    public final hd f = new hd();
    public final a g = new a();
    public boolean h;
    public final byte[] i;
    public final hd.c j;

    public final class a implements ee {
        public int a;
        public long b;
        public boolean c;
        public boolean d;

        public a() {
        }

        @Override // com.huawei.hms.network.embedded.ee
        public void b(hd hdVar, long j) throws IOException {
            if (this.d) {
                throw new IOException("closed");
            }
            dd.this.f.b(hdVar, j);
            boolean z = this.c && this.b != -1 && dd.this.f.B() > this.b - PlaybackStateCompat.ACTION_PLAY_FROM_URI;
            long jT = dd.this.f.t();
            if (jT <= 0 || z) {
                return;
            }
            dd.this.a(this.a, jT, this.c, false);
            this.c = false;
        }

        @Override // com.huawei.hms.network.embedded.ee, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.d) {
                throw new IOException("closed");
            }
            dd ddVar = dd.this;
            ddVar.a(this.a, ddVar.f.B(), this.c, true);
            this.d = true;
            dd.this.h = false;
        }

        @Override // com.huawei.hms.network.embedded.ee, java.io.Flushable
        public void flush() throws IOException {
            if (this.d) {
                throw new IOException("closed");
            }
            dd ddVar = dd.this;
            ddVar.a(this.a, ddVar.f.B(), this.c, false);
            this.c = false;
        }

        @Override // com.huawei.hms.network.embedded.ee
        public ge timeout() {
            return dd.this.c.timeout();
        }
    }

    public dd(boolean z, id idVar, Random random) {
        if (idVar == null) {
            throw new NullPointerException("sink == null");
        }
        if (random == null) {
            throw new NullPointerException("random == null");
        }
        this.a = z;
        this.c = idVar;
        this.d = idVar.a();
        this.b = random;
        this.i = z ? new byte[4] : null;
        this.j = z ? new hd.c() : null;
    }

    private void b(int i, kd kdVar) throws IOException {
        if (this.e) {
            throw new IOException("closed");
        }
        int iK = kdVar.k();
        if (iK > 125) {
            throw new IllegalArgumentException("Payload size must be less than or equal to 125");
        }
        this.d.writeByte(i | 128);
        if (this.a) {
            this.d.writeByte(iK | 128);
            this.b.nextBytes(this.i);
            this.d.write(this.i);
            if (iK > 0) {
                long jB = this.d.B();
                this.d.b(kdVar);
                this.d.a(this.j);
                this.j.k(jB);
                bd.a(this.j, this.i);
                this.j.close();
            }
        } else {
            this.d.writeByte(iK);
            this.d.b(kdVar);
        }
        this.c.flush();
    }

    public ee a(int i, long j) {
        if (this.h) {
            throw new IllegalStateException("Another message writer is active. Did you call close()?");
        }
        this.h = true;
        a aVar = this.g;
        aVar.a = i;
        aVar.b = j;
        aVar.c = true;
        aVar.d = false;
        return aVar;
    }

    public void a(int i, long j, boolean z, boolean z2) throws IOException {
        if (this.e) {
            throw new IOException("closed");
        }
        if (!z) {
            i = 0;
        }
        if (z2) {
            i |= 128;
        }
        this.d.writeByte(i);
        int i2 = this.a ? 128 : 0;
        if (j <= 125) {
            this.d.writeByte(((int) j) | i2);
        } else if (j <= bd.s) {
            this.d.writeByte(i2 | bd.r);
            this.d.writeShort((int) j);
        } else {
            this.d.writeByte(i2 | 127);
            this.d.writeLong(j);
        }
        if (this.a) {
            this.b.nextBytes(this.i);
            this.d.write(this.i);
            if (j > 0) {
                long jB = this.d.B();
                this.d.b(this.f, j);
                this.d.a(this.j);
                this.j.k(jB);
                bd.a(this.j, this.i);
                this.j.close();
            }
        } else {
            this.d.b(this.f, j);
        }
        this.c.h();
    }

    public void a(int i, kd kdVar) throws IOException {
        kd kdVarR = kd.f;
        if (i != 0 || kdVar != null) {
            if (i != 0) {
                bd.b(i);
            }
            hd hdVar = new hd();
            hdVar.writeShort(i);
            if (kdVar != null) {
                hdVar.b(kdVar);
            }
            kdVarR = hdVar.r();
        }
        try {
            b(8, kdVarR);
        } finally {
            this.e = true;
        }
    }

    public void a(kd kdVar) throws IOException {
        b(9, kdVar);
    }

    public void b(kd kdVar) throws IOException {
        b(10, kdVar);
    }
}
