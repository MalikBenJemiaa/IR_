package com.huawei.hms.network.embedded;

import com.huawei.hms.network.embedded.zb;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.UShort;

/* JADX INFO: loaded from: classes4.dex */
public final class dc implements Closeable {
    public static final Logger e = Logger.getLogger(ac.class.getName());
    public final jd a;
    public final a b;
    public final boolean c;
    public final zb.a d;

    public static final class a implements fe {
        public final jd a;
        public int b;
        public byte c;
        public int d;
        public int e;
        public short f;

        public a(jd jdVar) {
            this.a = jdVar;
        }

        private void g() throws IOException {
            int i = this.d;
            int iA = dc.a(this.a);
            this.e = iA;
            this.b = iA;
            byte b = (byte) (this.a.readByte() & 255);
            this.c = (byte) (this.a.readByte() & 255);
            if (dc.e.isLoggable(Level.FINE)) {
                dc.e.fine(ac.a(true, this.d, this.b, b, this.c));
            }
            int i2 = this.a.readInt() & Integer.MAX_VALUE;
            this.d = i2;
            if (b != 9) {
                throw ac.b("%s != TYPE_CONTINUATION", Byte.valueOf(b));
            }
            if (i2 != i) {
                throw ac.b("TYPE_CONTINUATION streamId changed", new Object[0]);
            }
        }

        @Override // com.huawei.hms.network.embedded.fe
        public long c(hd hdVar, long j) throws IOException {
            while (true) {
                int i = this.e;
                if (i != 0) {
                    long jC = this.a.c(hdVar, Math.min(j, i));
                    if (jC == -1) {
                        return -1L;
                    }
                    this.e = (int) (((long) this.e) - jC);
                    return jC;
                }
                this.a.skip(this.f);
                this.f = (short) 0;
                if ((this.c & 4) != 0) {
                    return -1L;
                }
                g();
            }
        }

        @Override // com.huawei.hms.network.embedded.fe, java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
        public void close() throws IOException {
        }

        @Override // com.huawei.hms.network.embedded.fe
        public ge timeout() {
            return this.a.timeout();
        }
    }

    public interface b {
        void a();

        void a(int i, int i2, int i3, boolean z);

        void a(int i, int i2, List<yb> list) throws IOException;

        void a(int i, long j);

        void a(int i, xb xbVar);

        void a(int i, xb xbVar, kd kdVar);

        void a(int i, String str, kd kdVar, String str2, int i2, long j);

        void a(boolean z, int i, int i2);

        void a(boolean z, int i, int i2, List<yb> list);

        void a(boolean z, int i, jd jdVar, int i2) throws IOException;

        void a(boolean z, ic icVar);
    }

    public dc(jd jdVar, boolean z) {
        this.a = jdVar;
        this.c = z;
        a aVar = new a(jdVar);
        this.b = aVar;
        this.d = new zb.a(4096, aVar);
    }

    public static int a(int i, byte b2, short s) throws IOException {
        if ((b2 & 8) != 0) {
            i--;
        }
        if (s <= i) {
            return (short) (i - s);
        }
        throw ac.b("PROTOCOL_ERROR padding %s > remaining length %s", Short.valueOf(s), Integer.valueOf(i));
    }

    public static int a(jd jdVar) throws IOException {
        return (jdVar.readByte() & 255) | ((jdVar.readByte() & 255) << 16) | ((jdVar.readByte() & 255) << 8);
    }

    private List<yb> a(int i, short s, byte b2, int i2) throws IOException {
        a aVar = this.b;
        aVar.e = i;
        aVar.b = i;
        aVar.f = s;
        aVar.c = b2;
        aVar.d = i2;
        this.d.d();
        return this.d.a();
    }

    private void a(b bVar, int i) throws IOException {
        int i2 = this.a.readInt();
        bVar.a(i, i2 & Integer.MAX_VALUE, (this.a.readByte() & 255) + 1, (Integer.MIN_VALUE & i2) != 0);
    }

    private void a(b bVar, int i, byte b2, int i2) throws IOException {
        if (i2 == 0) {
            throw ac.b("PROTOCOL_ERROR: TYPE_DATA streamId == 0", new Object[0]);
        }
        boolean z = (b2 & 1) != 0;
        if ((b2 & 32) != 0) {
            throw ac.b("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA", new Object[0]);
        }
        short s = (b2 & 8) != 0 ? (short) (this.a.readByte() & 255) : (short) 0;
        bVar.a(z, i2, this.a, a(i, b2, s));
        this.a.skip(s);
    }

    private void b(b bVar, int i, byte b2, int i2) throws IOException {
        if (i < 8) {
            throw ac.b("TYPE_GOAWAY length < 8: %s", Integer.valueOf(i));
        }
        if (i2 != 0) {
            throw ac.b("TYPE_GOAWAY streamId != 0", new Object[0]);
        }
        int i3 = this.a.readInt();
        int i4 = this.a.readInt();
        int i5 = i - 8;
        xb xbVarD = xb.d(i4);
        if (xbVarD == null) {
            throw ac.b("TYPE_GOAWAY unexpected error code: %d", Integer.valueOf(i4));
        }
        kd kdVarA = kd.f;
        if (i5 > 0) {
            kdVarA = this.a.a(i5);
        }
        bVar.a(i3, xbVarD, kdVarA);
    }

    private void c(b bVar, int i, byte b2, int i2) throws IOException {
        if (i2 == 0) {
            throw ac.b("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0", new Object[0]);
        }
        boolean z = (b2 & 1) != 0;
        short s = (b2 & 8) != 0 ? (short) (this.a.readByte() & 255) : (short) 0;
        if ((b2 & 32) != 0) {
            a(bVar, i2);
            i -= 5;
        }
        bVar.a(z, i2, -1, a(a(i, b2, s), s, b2, i2));
    }

    private void d(b bVar, int i, byte b2, int i2) throws IOException {
        if (i != 8) {
            throw ac.b("TYPE_PING length != 8: %s", Integer.valueOf(i));
        }
        if (i2 != 0) {
            throw ac.b("TYPE_PING streamId != 0", new Object[0]);
        }
        bVar.a((b2 & 1) != 0, this.a.readInt(), this.a.readInt());
    }

    private void e(b bVar, int i, byte b2, int i2) throws IOException {
        if (i != 5) {
            throw ac.b("TYPE_PRIORITY length: %d != 5", Integer.valueOf(i));
        }
        if (i2 == 0) {
            throw ac.b("TYPE_PRIORITY streamId == 0", new Object[0]);
        }
        a(bVar, i2);
    }

    private void f(b bVar, int i, byte b2, int i2) throws IOException {
        if (i2 == 0) {
            throw ac.b("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0", new Object[0]);
        }
        short s = (b2 & 8) != 0 ? (short) (this.a.readByte() & 255) : (short) 0;
        bVar.a(i2, this.a.readInt() & Integer.MAX_VALUE, a(a(i - 4, b2, s), s, b2, i2));
    }

    private void g(b bVar, int i, byte b2, int i2) throws IOException {
        if (i != 4) {
            throw ac.b("TYPE_RST_STREAM length: %d != 4", Integer.valueOf(i));
        }
        if (i2 == 0) {
            throw ac.b("TYPE_RST_STREAM streamId == 0", new Object[0]);
        }
        int i3 = this.a.readInt();
        xb xbVarD = xb.d(i3);
        if (xbVarD == null) {
            throw ac.b("TYPE_RST_STREAM unexpected error code: %d", Integer.valueOf(i3));
        }
        bVar.a(i2, xbVarD);
    }

    private void h(b bVar, int i, byte b2, int i2) throws IOException {
        if (i2 != 0) {
            throw ac.b("TYPE_SETTINGS streamId != 0", new Object[0]);
        }
        if ((b2 & 1) != 0) {
            if (i != 0) {
                throw ac.b("FRAME_SIZE_ERROR ack frame should be empty!", new Object[0]);
            }
            bVar.a();
            return;
        }
        if (i % 6 != 0) {
            throw ac.b("TYPE_SETTINGS length %% 6 != 0: %s", Integer.valueOf(i));
        }
        ic icVar = new ic();
        for (int i3 = 0; i3 < i; i3 += 6) {
            int i4 = this.a.readShort() & UShort.MAX_VALUE;
            int i5 = this.a.readInt();
            if (i4 == 2) {
                if (i5 != 0 && i5 != 1) {
                    throw ac.b("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1", new Object[0]);
                }
            } else if (i4 == 3) {
                i4 = 4;
            } else if (i4 != 4) {
                if (i4 == 5 && (i5 < 16384 || i5 > 16777215)) {
                    throw ac.b("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: %s", Integer.valueOf(i5));
                }
            } else {
                if (i5 < 0) {
                    throw ac.b("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1", new Object[0]);
                }
                i4 = 7;
            }
            icVar.a(i4, i5);
        }
        bVar.a(false, icVar);
    }

    private void i(b bVar, int i, byte b2, int i2) throws IOException {
        if (i != 4) {
            throw ac.b("TYPE_WINDOW_UPDATE length !=4: %s", Integer.valueOf(i));
        }
        long j = ((long) this.a.readInt()) & 2147483647L;
        if (j == 0) {
            throw ac.b("windowSizeIncrement was 0", Long.valueOf(j));
        }
        bVar.a(i2, j);
    }

    public void a(b bVar) throws IOException {
        if (this.c) {
            if (!a(true, bVar)) {
                throw ac.b("Required SETTINGS preface not received", new Object[0]);
            }
            return;
        }
        kd kdVarA = this.a.a(ac.a.k());
        Logger logger = e;
        if (logger.isLoggable(Level.FINE)) {
            logger.fine(la.a("<< CONNECTION %s", kdVarA.e()));
        }
        if (!ac.a.equals(kdVarA)) {
            throw ac.b("Expected a connection header but was %s", kdVarA.o());
        }
    }

    public boolean a(boolean z, b bVar) throws IOException {
        try {
            this.a.i(9L);
            int iA = a(this.a);
            if (iA < 0 || iA > 16384) {
                throw ac.b("FRAME_SIZE_ERROR: %s", Integer.valueOf(iA));
            }
            byte b2 = (byte) (this.a.readByte() & 255);
            if (z && b2 != 4) {
                throw ac.b("Expected a SETTINGS frame but was %s", Byte.valueOf(b2));
            }
            byte b3 = (byte) (this.a.readByte() & 255);
            int i = this.a.readInt() & Integer.MAX_VALUE;
            Logger logger = e;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(ac.a(true, i, iA, b2, b3));
            }
            switch (b2) {
                case 0:
                    a(bVar, iA, b3, i);
                    return true;
                case 1:
                    c(bVar, iA, b3, i);
                    return true;
                case 2:
                    e(bVar, iA, b3, i);
                    return true;
                case 3:
                    g(bVar, iA, b3, i);
                    return true;
                case 4:
                    h(bVar, iA, b3, i);
                    return true;
                case 5:
                    f(bVar, iA, b3, i);
                    return true;
                case 6:
                    d(bVar, iA, b3, i);
                    return true;
                case 7:
                    b(bVar, iA, b3, i);
                    return true;
                case 8:
                    i(bVar, iA, b3, i);
                    return true;
                default:
                    this.a.skip(iA);
                    return true;
            }
        } catch (EOFException unused) {
            return false;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.a.close();
    }
}
