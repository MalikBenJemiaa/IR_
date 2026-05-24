package com.huawei.hms.network.embedded;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ca implements Closeable {

    @Nullable
    public Reader a;

    public class a extends ca {
        public final /* synthetic */ u9 b;
        public final /* synthetic */ long c;
        public final /* synthetic */ jd d;

        public a(u9 u9Var, long j, jd jdVar) {
            this.b = u9Var;
            this.c = j;
            this.d = jdVar;
        }

        @Override // com.huawei.hms.network.embedded.ca
        public long v() {
            return this.c;
        }

        @Override // com.huawei.hms.network.embedded.ca
        @Nullable
        public u9 w() {
            return this.b;
        }

        @Override // com.huawei.hms.network.embedded.ca
        public jd x() {
            return this.d;
        }
    }

    public static final class b extends Reader {
        public final jd a;
        public final Charset b;
        public boolean c;

        @Nullable
        public Reader d;

        public b(jd jdVar, Charset charset) {
            this.a = jdVar;
            this.b = charset;
        }

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.c = true;
            Reader reader = this.d;
            if (reader != null) {
                reader.close();
            } else {
                this.a.close();
            }
        }

        @Override // java.io.Reader
        public int read(char[] cArr, int i, int i2) throws IOException {
            if (this.c) {
                throw new IOException("Stream closed");
            }
            Reader reader = this.d;
            if (reader == null) {
                InputStreamReader inputStreamReader = new InputStreamReader(this.a.l(), la.a(this.a, this.b));
                this.d = inputStreamReader;
                reader = inputStreamReader;
            }
            return reader.read(cArr, i, i2);
        }
    }

    public static ca a(@Nullable u9 u9Var, long j, jd jdVar) {
        if (jdVar != null) {
            return new a(u9Var, j, jdVar);
        }
        throw new NullPointerException("source == null");
    }

    public static ca a(@Nullable u9 u9Var, kd kdVar) {
        return a(u9Var, kdVar.k(), new hd().b(kdVar));
    }

    public static ca a(@Nullable u9 u9Var, String str) {
        Charset charsetA = StandardCharsets.UTF_8;
        if (u9Var != null && (charsetA = u9Var.a()) == null) {
            charsetA = StandardCharsets.UTF_8;
            u9Var = u9.b(u9Var + "; charset=utf-8");
        }
        hd hdVarA = new hd().a(str, charsetA);
        return a(u9Var, hdVarA.B(), hdVarA);
    }

    public static ca a(@Nullable u9 u9Var, byte[] bArr) {
        return a(u9Var, bArr.length, new hd().write(bArr));
    }

    private Charset z() {
        u9 u9VarW = w();
        return u9VarW != null ? u9VarW.a(StandardCharsets.UTF_8) : StandardCharsets.UTF_8;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        la.a(x());
    }

    public final InputStream s() {
        return x().l();
    }

    public final byte[] t() throws IOException {
        long jV = v();
        if (jV > 2147483647L) {
            throw new IOException("Cannot buffer entire body for content length: " + jV);
        }
        jd jdVarX = x();
        try {
            byte[] bArrQ = jdVarX.q();
            if (jdVarX != null) {
                jdVarX.close();
            }
            if (jV == -1 || jV == bArrQ.length) {
                return bArrQ;
            }
            throw new IOException("Content-Length (" + jV + ") and stream length (" + bArrQ.length + ") disagree");
        } catch (Throwable th) {
            if (jdVarX != null) {
                try {
                    jdVarX.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public final Reader u() {
        Reader reader = this.a;
        if (reader != null) {
            return reader;
        }
        b bVar = new b(x(), z());
        this.a = bVar;
        return bVar;
    }

    public abstract long v();

    @Nullable
    public abstract u9 w();

    public abstract jd x();

    public final String y() throws IOException {
        jd jdVarX = x();
        try {
            String strA = jdVarX.a(la.a(jdVarX, z()));
            if (jdVarX != null) {
                jdVarX.close();
            }
            return strA;
        } catch (Throwable th) {
            if (jdVarX != null) {
                try {
                    jdVarX.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }
}
