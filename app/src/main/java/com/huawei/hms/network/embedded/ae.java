package com.huawei.hms.network.embedded;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import javax.annotation.Nullable;
import kotlin.text.Typography;

/* JADX INFO: loaded from: classes4.dex */
public final class ae implements jd {
    public final hd a = new hd();
    public final fe b;
    public boolean c;

    public class a extends InputStream {
        public a() {
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            ae aeVar = ae.this;
            if (aeVar.c) {
                throw new IOException("closed");
            }
            return (int) Math.min(aeVar.a.b, 2147483647L);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            ae.this.close();
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            ae aeVar = ae.this;
            if (aeVar.c) {
                throw new IOException("closed");
            }
            hd hdVar = aeVar.a;
            if (hdVar.b == 0 && aeVar.b.c(hdVar, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                return -1;
            }
            return ae.this.a.readByte() & 255;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws IOException {
            if (ae.this.c) {
                throw new IOException("closed");
            }
            ie.a(bArr.length, i, i2);
            ae aeVar = ae.this;
            hd hdVar = aeVar.a;
            if (hdVar.b == 0 && aeVar.b.c(hdVar, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                return -1;
            }
            return ae.this.a.read(bArr, i, i2);
        }

        public String toString() {
            return ae.this + ".inputStream()";
        }
    }

    public ae(fe feVar) {
        if (feVar == null) {
            throw new NullPointerException("source == null");
        }
        this.b = feVar;
    }

    @Override // com.huawei.hms.network.embedded.jd
    public int a(vd vdVar) throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        do {
            int iA = this.a.a(vdVar, true);
            if (iA == -1) {
                return -1;
            }
            if (iA != -2) {
                this.a.skip(vdVar.a[iA].k());
                return iA;
            }
        } while (this.b.c(this.a, PlaybackStateCompat.ACTION_PLAY_FROM_URI) != -1);
        return -1;
    }

    @Override // com.huawei.hms.network.embedded.jd
    public long a(byte b) throws IOException {
        return a(b, 0L, Long.MAX_VALUE);
    }

    @Override // com.huawei.hms.network.embedded.jd
    public long a(byte b, long j) throws IOException {
        return a(b, j, Long.MAX_VALUE);
    }

    @Override // com.huawei.hms.network.embedded.jd
    public long a(byte b, long j, long j2) throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        if (j < 0 || j2 < j) {
            throw new IllegalArgumentException(String.format("fromIndex=%s toIndex=%s", Long.valueOf(j), Long.valueOf(j2)));
        }
        long jMax = j;
        while (jMax < j2) {
            byte b2 = b;
            long j3 = j2;
            long jA = this.a.a(b2, jMax, j3);
            if (jA != -1) {
                return jA;
            }
            hd hdVar = this.a;
            long j4 = hdVar.b;
            if (j4 >= j3 || this.b.c(hdVar, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                break;
            }
            jMax = Math.max(jMax, j4);
            b = b2;
            j2 = j3;
        }
        return -1L;
    }

    @Override // com.huawei.hms.network.embedded.jd
    public long a(ee eeVar) throws IOException {
        if (eeVar == null) {
            throw new IllegalArgumentException("sink == null");
        }
        long j = 0;
        while (this.b.c(this.a, PlaybackStateCompat.ACTION_PLAY_FROM_URI) != -1) {
            long jT = this.a.t();
            if (jT > 0) {
                j += jT;
                eeVar.b(this.a, jT);
            }
        }
        if (this.a.B() <= 0) {
            return j;
        }
        long jB = j + this.a.B();
        hd hdVar = this.a;
        eeVar.b(hdVar, hdVar.B());
        return jB;
    }

    @Override // com.huawei.hms.network.embedded.jd
    public long a(kd kdVar) throws IOException {
        return a(kdVar, 0L);
    }

    @Override // com.huawei.hms.network.embedded.jd
    public long a(kd kdVar, long j) throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        while (true) {
            long jA = this.a.a(kdVar, j);
            if (jA != -1) {
                return jA;
            }
            hd hdVar = this.a;
            long j2 = hdVar.b;
            if (this.b.c(hdVar, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                return -1L;
            }
            j = Math.max(j, (j2 - ((long) kdVar.k())) + 1);
        }
    }

    @Override // com.huawei.hms.network.embedded.jd
    public hd a() {
        return this.a;
    }

    @Override // com.huawei.hms.network.embedded.jd
    public kd a(long j) throws IOException {
        i(j);
        return this.a.a(j);
    }

    @Override // com.huawei.hms.network.embedded.jd
    public String a(long j, Charset charset) throws IOException {
        i(j);
        if (charset != null) {
            return this.a.a(j, charset);
        }
        throw new IllegalArgumentException("charset == null");
    }

    @Override // com.huawei.hms.network.embedded.jd
    public String a(Charset charset) throws IOException {
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        this.a.a(this.b);
        return this.a.a(charset);
    }

    @Override // com.huawei.hms.network.embedded.jd
    public void a(hd hdVar, long j) throws IOException {
        try {
            i(j);
            this.a.a(hdVar, j);
        } catch (EOFException e) {
            hdVar.a((fe) this.a);
            throw e;
        }
    }

    @Override // com.huawei.hms.network.embedded.jd
    public boolean a(long j, kd kdVar) throws IOException {
        return a(j, kdVar, 0, kdVar.k());
    }

    @Override // com.huawei.hms.network.embedded.jd
    public boolean a(long j, kd kdVar, int i, int i2) throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        if (j < 0 || i < 0 || i2 < 0 || kdVar.k() - i < i2) {
            return false;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            long j2 = ((long) i3) + j;
            if (!g(1 + j2) || this.a.j(j2) != kdVar.d(i + i3)) {
                return false;
            }
        }
        return true;
    }

    @Override // com.huawei.hms.network.embedded.jd
    public int b() throws IOException {
        i(4L);
        return this.a.b();
    }

    @Override // com.huawei.hms.network.embedded.jd
    public long b(kd kdVar, long j) throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        while (true) {
            long jB = this.a.b(kdVar, j);
            if (jB != -1) {
                return jB;
            }
            hd hdVar = this.a;
            long j2 = hdVar.b;
            if (this.b.c(hdVar, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                return -1L;
            }
            j = Math.max(j, j2);
        }
    }

    @Override // com.huawei.hms.network.embedded.jd
    public long c() throws IOException {
        i(8L);
        return this.a.c();
    }

    @Override // com.huawei.hms.network.embedded.fe
    public long c(hd hdVar, long j) throws IOException {
        if (hdVar == null) {
            throw new IllegalArgumentException("sink == null");
        }
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        }
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        hd hdVar2 = this.a;
        if (hdVar2.b == 0 && this.b.c(hdVar2, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
            return -1L;
        }
        return this.a.c(hdVar, Math.min(j, this.a.b));
    }

    @Override // com.huawei.hms.network.embedded.jd
    public long c(kd kdVar) throws IOException {
        return b(kdVar, 0L);
    }

    @Override // com.huawei.hms.network.embedded.jd
    public String c(long j) throws IOException {
        if (j < 0) {
            throw new IllegalArgumentException("limit < 0: " + j);
        }
        long j2 = j == Long.MAX_VALUE ? Long.MAX_VALUE : j + 1;
        long jA = a((byte) 10, 0L, j2);
        if (jA != -1) {
            return this.a.k(jA);
        }
        if (j2 < Long.MAX_VALUE && g(j2) && this.a.j(j2 - 1) == 13 && g(j2 + 1) && this.a.j(j2) == 10) {
            return this.a.k(j2);
        }
        hd hdVar = new hd();
        hd hdVar2 = this.a;
        hdVar2.a(hdVar, 0L, Math.min(32L, hdVar2.B()));
        throw new EOFException("\\n not found: limit=" + Math.min(this.a.B(), j) + " content=" + hdVar.r().e() + Typography.ellipsis);
    }

    @Override // com.huawei.hms.network.embedded.fe, java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public void close() throws IOException {
        if (this.c) {
            return;
        }
        this.c = true;
        this.b.close();
        this.a.s();
    }

    @Override // com.huawei.hms.network.embedded.jd
    public hd d() {
        return this.a;
    }

    @Override // com.huawei.hms.network.embedded.jd
    public int e() throws IOException {
        long j;
        i(1L);
        byte bJ = this.a.j(0L);
        if ((bJ & 224) == 192) {
            j = 2;
        } else {
            if ((bJ & 240) != 224) {
                if ((bJ & 248) == 240) {
                    j = 4;
                }
                return this.a.e();
            }
            j = 3;
        }
        i(j);
        return this.a.e();
    }

    @Override // com.huawei.hms.network.embedded.jd
    public String e(long j) throws IOException {
        i(j);
        return this.a.e(j);
    }

    @Override // com.huawei.hms.network.embedded.jd
    public boolean f() throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        return this.a.f() && this.b.c(this.a, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1;
    }

    @Override // com.huawei.hms.network.embedded.jd
    public byte[] f(long j) throws IOException {
        i(j);
        return this.a.f(j);
    }

    @Override // com.huawei.hms.network.embedded.jd
    public boolean g(long j) throws IOException {
        hd hdVar;
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        }
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        do {
            hdVar = this.a;
            if (hdVar.b >= j) {
                return true;
            }
        } while (this.b.c(hdVar, PlaybackStateCompat.ACTION_PLAY_FROM_URI) != -1);
        return false;
    }

    @Override // com.huawei.hms.network.embedded.jd
    public short i() throws IOException {
        i(2L);
        return this.a.i();
    }

    @Override // com.huawei.hms.network.embedded.jd
    public void i(long j) throws IOException {
        if (!g(j)) {
            throw new EOFException();
        }
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.c;
    }

    @Override // com.huawei.hms.network.embedded.jd
    public long j() throws IOException {
        byte bJ;
        i(1L);
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (!g(i2)) {
                break;
            }
            bJ = this.a.j(i);
            if ((bJ < 48 || bJ > 57) && ((bJ < 97 || bJ > 102) && (bJ < 65 || bJ > 70))) {
                break;
            }
            i = i2;
        }
        if (i == 0) {
            throw new NumberFormatException(String.format("Expected leading [0-9a-fA-F] character but was %#x", Byte.valueOf(bJ)));
        }
        return this.a.j();
    }

    @Override // com.huawei.hms.network.embedded.jd
    @Nullable
    public String k() throws IOException {
        long jA = a((byte) 10);
        if (jA != -1) {
            return this.a.k(jA);
        }
        long j = this.a.b;
        if (j != 0) {
            return e(j);
        }
        return null;
    }

    @Override // com.huawei.hms.network.embedded.jd
    public InputStream l() {
        return new a();
    }

    @Override // com.huawei.hms.network.embedded.jd
    public String m() throws IOException {
        return c(Long.MAX_VALUE);
    }

    @Override // com.huawei.hms.network.embedded.jd
    public String o() throws IOException {
        this.a.a(this.b);
        return this.a.o();
    }

    @Override // com.huawei.hms.network.embedded.jd
    public long p() throws IOException {
        byte bJ;
        i(1L);
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (!g(i2)) {
                break;
            }
            bJ = this.a.j(i);
            if ((bJ < 48 || bJ > 57) && !(i == 0 && bJ == 45)) {
                break;
            }
            i = i2;
        }
        if (i == 0) {
            throw new NumberFormatException(String.format("Expected leading [0-9] or '-' character but was %#x", Byte.valueOf(bJ)));
        }
        return this.a.p();
    }

    @Override // com.huawei.hms.network.embedded.jd
    public jd peek() {
        return ud.a(new wd(this));
    }

    @Override // com.huawei.hms.network.embedded.jd
    public byte[] q() throws IOException {
        this.a.a(this.b);
        return this.a.q();
    }

    @Override // com.huawei.hms.network.embedded.jd
    public kd r() throws IOException {
        this.a.a(this.b);
        return this.a.r();
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) throws IOException {
        hd hdVar = this.a;
        if (hdVar.b == 0 && this.b.c(hdVar, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
            return -1;
        }
        return this.a.read(byteBuffer);
    }

    @Override // com.huawei.hms.network.embedded.jd
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // com.huawei.hms.network.embedded.jd
    public int read(byte[] bArr, int i, int i2) throws IOException {
        long j = i2;
        ie.a(bArr.length, i, j);
        hd hdVar = this.a;
        if (hdVar.b == 0 && this.b.c(hdVar, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
            return -1;
        }
        return this.a.read(bArr, i, (int) Math.min(j, this.a.b));
    }

    @Override // com.huawei.hms.network.embedded.jd
    public byte readByte() throws IOException {
        i(1L);
        return this.a.readByte();
    }

    @Override // com.huawei.hms.network.embedded.jd
    public void readFully(byte[] bArr) throws IOException {
        try {
            i(bArr.length);
            this.a.readFully(bArr);
        } catch (EOFException e) {
            int i = 0;
            while (true) {
                hd hdVar = this.a;
                long j = hdVar.b;
                if (j <= 0) {
                    throw e;
                }
                int i2 = hdVar.read(bArr, i, (int) j);
                if (i2 == -1) {
                    throw new AssertionError();
                }
                i += i2;
            }
        }
    }

    @Override // com.huawei.hms.network.embedded.jd
    public int readInt() throws IOException {
        i(4L);
        return this.a.readInt();
    }

    @Override // com.huawei.hms.network.embedded.jd
    public long readLong() throws IOException {
        i(8L);
        return this.a.readLong();
    }

    @Override // com.huawei.hms.network.embedded.jd
    public short readShort() throws IOException {
        i(2L);
        return this.a.readShort();
    }

    @Override // com.huawei.hms.network.embedded.jd
    public void skip(long j) throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        while (j > 0) {
            hd hdVar = this.a;
            if (hdVar.b == 0 && this.b.c(hdVar, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(j, this.a.B());
            this.a.skip(jMin);
            j -= jMin;
        }
    }

    @Override // com.huawei.hms.network.embedded.fe
    public ge timeout() {
        return this.b.timeout();
    }

    public String toString() {
        return "buffer(" + this.b + ")";
    }
}
