package com.huawei.hms.network.embedded;

import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.huawei.hms.network.embedded.hd;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class cd {
    public final boolean a;
    public final jd b;
    public final a c;
    public boolean d;
    public int e;
    public long f;
    public boolean g;
    public boolean h;
    public final hd i = new hd();
    public final hd j = new hd();
    public final byte[] k;
    public final hd.c l;

    public interface a {
        void a(kd kdVar);

        void a(String str) throws IOException;

        void b(int i, String str);

        void c(kd kdVar);

        void d(kd kdVar) throws IOException;
    }

    public cd(boolean z, jd jdVar, a aVar) {
        if (jdVar == null) {
            throw new NullPointerException("source == null");
        }
        if (aVar == null) {
            throw new NullPointerException("frameCallback == null");
        }
        this.a = z;
        this.b = jdVar;
        this.c = aVar;
        this.k = z ? null : new byte[4];
        this.l = z ? null : new hd.c();
    }

    private void b() throws IOException {
        short s;
        String strO;
        long j = this.f;
        if (j > 0) {
            this.b.a(this.i, j);
            if (!this.a) {
                this.i.a(this.l);
                this.l.k(0L);
                bd.a(this.l, this.k);
                this.l.close();
            }
        }
        switch (this.e) {
            case 8:
                long jB = this.i.B();
                if (jB == 1) {
                    throw new ProtocolException("Malformed close payload length of 1.");
                }
                if (jB != 0) {
                    s = this.i.readShort();
                    strO = this.i.o();
                    String strA = bd.a(s);
                    if (strA != null) {
                        throw new ProtocolException(strA);
                    }
                } else {
                    s = 1005;
                    strO = "";
                }
                this.c.b(s, strO);
                this.d = true;
                return;
            case 9:
                this.c.c(this.i.r());
                return;
            case 10:
                this.c.a(this.i.r());
                return;
            default:
                throw new ProtocolException("Unknown control opcode: " + Integer.toHexString(this.e));
        }
    }

    private void c() throws IOException {
        if (this.d) {
            throw new IOException("closed");
        }
        long jF = this.b.timeout().f();
        this.b.timeout().b();
        try {
            byte b = this.b.readByte();
            this.b.timeout().b(jF, TimeUnit.NANOSECONDS);
            this.e = b & Ascii.SI;
            boolean z = (b & 128) != 0;
            this.g = z;
            boolean z2 = (b & 8) != 0;
            this.h = z2;
            if (z2 && !z) {
                throw new ProtocolException("Control frames must be final.");
            }
            boolean z3 = (b & SignedBytes.MAX_POWER_OF_TWO) != 0;
            boolean z4 = (b & 32) != 0;
            boolean z5 = (b & Ascii.DLE) != 0;
            if (z3 || z4 || z5) {
                throw new ProtocolException("Reserved flags are unsupported.");
            }
            byte b2 = this.b.readByte();
            boolean z6 = (b2 & 128) != 0;
            boolean z7 = this.a;
            if (z6 == z7) {
                throw new ProtocolException(z7 ? "Server-sent frames must not be masked." : "Client-sent frames must be masked.");
            }
            long j = b2 & 127;
            this.f = j;
            if (j == 126) {
                this.f = ((long) this.b.readShort()) & bd.s;
            } else if (j == 127) {
                long j2 = this.b.readLong();
                this.f = j2;
                if (j2 < 0) {
                    throw new ProtocolException("Frame length 0x" + Long.toHexString(this.f) + " > 0x7FFFFFFFFFFFFFFF");
                }
            }
            if (this.h && this.f > 125) {
                throw new ProtocolException("Control frame must be less than 125B.");
            }
            if (z6) {
                this.b.readFully(this.k);
            }
        } catch (Throwable th) {
            this.b.timeout().b(jF, TimeUnit.NANOSECONDS);
            throw th;
        }
    }

    private void d() throws IOException {
        while (!this.d) {
            long j = this.f;
            if (j > 0) {
                this.b.a(this.j, j);
                if (!this.a) {
                    this.j.a(this.l);
                    this.l.k(this.j.B() - this.f);
                    bd.a(this.l, this.k);
                    this.l.close();
                }
            }
            if (this.g) {
                return;
            }
            f();
            if (this.e != 0) {
                throw new ProtocolException("Expected continuation opcode. Got: " + Integer.toHexString(this.e));
            }
        }
        throw new IOException("closed");
    }

    private void e() throws IOException {
        int i = this.e;
        if (i != 1 && i != 2) {
            throw new ProtocolException("Unknown opcode: " + Integer.toHexString(i));
        }
        d();
        if (i == 1) {
            this.c.a(this.j.o());
        } else {
            this.c.d(this.j.r());
        }
    }

    private void f() throws IOException {
        while (!this.d) {
            c();
            if (!this.h) {
                return;
            } else {
                b();
            }
        }
    }

    public void a() throws IOException {
        c();
        if (this.h) {
            b();
        } else {
            e();
        }
    }
}
