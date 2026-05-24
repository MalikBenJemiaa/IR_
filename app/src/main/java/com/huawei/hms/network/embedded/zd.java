package com.huawei.hms.network.embedded;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.EOFException;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes4.dex */
public final class zd implements id {
    public final hd a = new hd();
    public final ee b;
    public boolean c;

    public class a extends OutputStream {
        public a() {
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws Throwable {
            zd.this.close();
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() throws IOException {
            zd zdVar = zd.this;
            if (zdVar.c) {
                return;
            }
            zdVar.flush();
        }

        public String toString() {
            return zd.this + ".outputStream()";
        }

        @Override // java.io.OutputStream
        public void write(int i) throws IOException {
            zd zdVar = zd.this;
            if (zdVar.c) {
                throw new IOException("closed");
            }
            zdVar.a.writeByte((int) ((byte) i));
            zd.this.n();
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) throws IOException {
            zd zdVar = zd.this;
            if (zdVar.c) {
                throw new IOException("closed");
            }
            zdVar.a.write(bArr, i, i2);
            zd.this.n();
        }
    }

    public zd(ee eeVar) {
        if (eeVar == null) {
            throw new NullPointerException("sink == null");
        }
        this.b = eeVar;
    }

    @Override // com.huawei.hms.network.embedded.id
    public long a(fe feVar) throws IOException {
        if (feVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        long j = 0;
        while (true) {
            long jC = feVar.c(this.a, PlaybackStateCompat.ACTION_PLAY_FROM_URI);
            if (jC == -1) {
                return j;
            }
            j += jC;
            n();
        }
    }

    @Override // com.huawei.hms.network.embedded.id
    public hd a() {
        return this.a;
    }

    @Override // com.huawei.hms.network.embedded.id
    public id a(int i) throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.a(i);
        return n();
    }

    @Override // com.huawei.hms.network.embedded.id
    public id a(fe feVar, long j) throws IOException {
        while (j > 0) {
            long jC = feVar.c(this.a, j);
            if (jC == -1) {
                throw new EOFException();
            }
            j -= jC;
            n();
        }
        return this;
    }

    @Override // com.huawei.hms.network.embedded.id
    public id a(String str) throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.a(str);
        return n();
    }

    @Override // com.huawei.hms.network.embedded.id
    public id a(String str, int i, int i2) throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.a(str, i, i2);
        return n();
    }

    @Override // com.huawei.hms.network.embedded.id
    public id a(String str, int i, int i2, Charset charset) throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.a(str, i, i2, charset);
        return n();
    }

    @Override // com.huawei.hms.network.embedded.id
    public id a(String str, Charset charset) throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.a(str, charset);
        return n();
    }

    @Override // com.huawei.hms.network.embedded.id
    public id b(int i) throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.b(i);
        return n();
    }

    @Override // com.huawei.hms.network.embedded.id
    public id b(long j) throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.b(j);
        return n();
    }

    @Override // com.huawei.hms.network.embedded.id
    public id b(kd kdVar) throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.b(kdVar);
        return n();
    }

    @Override // com.huawei.hms.network.embedded.ee
    public void b(hd hdVar, long j) throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.b(hdVar, j);
        n();
    }

    @Override // com.huawei.hms.network.embedded.id
    public id c(int i) throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.c(i);
        return n();
    }

    @Override // com.huawei.hms.network.embedded.ee, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        if (this.c) {
            return;
        }
        try {
            if (this.a.b > 0) {
                ee eeVar = this.b;
                hd hdVar = this.a;
                eeVar.b(hdVar, hdVar.b);
            }
            th = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            this.b.close();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        this.c = true;
        if (th != null) {
            ie.a(th);
        }
    }

    @Override // com.huawei.hms.network.embedded.id
    public id d(long j) throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.d(j);
        return n();
    }

    @Override // com.huawei.hms.network.embedded.id, com.huawei.hms.network.embedded.ee, java.io.Flushable
    public void flush() throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        hd hdVar = this.a;
        long j = hdVar.b;
        if (j > 0) {
            this.b.b(hdVar, j);
        }
        this.b.flush();
    }

    @Override // com.huawei.hms.network.embedded.id
    public OutputStream g() {
        return new a();
    }

    @Override // com.huawei.hms.network.embedded.id
    public id h() throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        long jB = this.a.B();
        if (jB > 0) {
            this.b.b(this.a, jB);
        }
        return this;
    }

    @Override // com.huawei.hms.network.embedded.id
    public id h(long j) throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.h(j);
        return n();
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.c;
    }

    @Override // com.huawei.hms.network.embedded.id
    public id n() throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        long jT = this.a.t();
        if (jT > 0) {
            this.b.b(this.a, jT);
        }
        return this;
    }

    @Override // com.huawei.hms.network.embedded.ee
    public ge timeout() {
        return this.b.timeout();
    }

    public String toString() {
        return "buffer(" + this.b + ")";
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        int iWrite = this.a.write(byteBuffer);
        n();
        return iWrite;
    }

    @Override // com.huawei.hms.network.embedded.id
    public id write(byte[] bArr) throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.write(bArr);
        return n();
    }

    @Override // com.huawei.hms.network.embedded.id
    public id write(byte[] bArr, int i, int i2) throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.write(bArr, i, i2);
        return n();
    }

    @Override // com.huawei.hms.network.embedded.id
    public id writeByte(int i) throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.writeByte(i);
        return n();
    }

    @Override // com.huawei.hms.network.embedded.id
    public id writeInt(int i) throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.writeInt(i);
        return n();
    }

    @Override // com.huawei.hms.network.embedded.id
    public id writeLong(long j) throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.writeLong(j);
        return n();
    }

    @Override // com.huawei.hms.network.embedded.id
    public id writeShort(int i) throws IOException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.writeShort(i);
        return n();
    }
}
