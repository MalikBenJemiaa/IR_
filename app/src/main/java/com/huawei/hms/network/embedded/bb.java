package com.huawei.hms.network.embedded;

import com.huawei.hms.network.embedded.ad;
import com.huawei.hms.network.embedded.ba;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.SocketException;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class bb {
    public final jb a;
    public final z8 b;
    public final m9 c;
    public final cb d;
    public final mb e;
    public boolean f;

    public final class a extends md {
        public boolean b;
        public long c;
        public long d;
        public boolean e;

        public a(ee eeVar, long j) {
            super(eeVar);
            this.c = j;
        }

        @Nullable
        private IOException a(@Nullable IOException iOException) {
            if (this.b) {
                return iOException;
            }
            this.b = true;
            return bb.this.a(this.d, false, true, iOException);
        }

        @Override // com.huawei.hms.network.embedded.md, com.huawei.hms.network.embedded.ee
        public void b(hd hdVar, long j) throws IOException {
            if (this.e) {
                throw new IllegalStateException("closed");
            }
            long j2 = this.c;
            if (j2 != -1 && this.d + j > j2) {
                throw new ProtocolException("expected " + this.c + " bytes but received " + (this.d + j));
            }
            try {
                super.b(hdVar, j);
                this.d += j;
            } catch (IOException e) {
                throw a(e);
            }
        }

        @Override // com.huawei.hms.network.embedded.md, com.huawei.hms.network.embedded.ee, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.e) {
                return;
            }
            this.e = true;
            long j = this.c;
            if (j != -1 && this.d != j) {
                throw new ProtocolException("unexpected end of stream");
            }
            try {
                super.close();
                a(null);
            } catch (IOException e) {
                throw a(e);
            }
        }

        @Override // com.huawei.hms.network.embedded.md, com.huawei.hms.network.embedded.ee, java.io.Flushable
        public void flush() throws IOException {
            try {
                super.flush();
            } catch (IOException e) {
                throw a(e);
            }
        }
    }

    public final class b extends nd {
        public final long b;
        public long c;
        public boolean d;
        public boolean e;

        public b(fe feVar, long j) {
            super(feVar);
            this.b = j;
            if (j == 0) {
                a(null);
            }
        }

        @Nullable
        public IOException a(@Nullable IOException iOException) {
            if (this.d) {
                return iOException;
            }
            this.d = true;
            return bb.this.a(this.c, true, false, iOException);
        }

        @Override // com.huawei.hms.network.embedded.nd, com.huawei.hms.network.embedded.fe
        public long c(hd hdVar, long j) throws IOException {
            if (this.e) {
                throw new IllegalStateException("closed");
            }
            try {
                long jC = g().c(hdVar, j);
                if (jC == -1) {
                    a(null);
                    return -1L;
                }
                long j2 = this.c + jC;
                long j3 = this.b;
                if (j3 != -1 && j2 > j3) {
                    throw new ProtocolException("expected " + this.b + " bytes but received " + j2);
                }
                this.c = j2;
                if (j2 == j3) {
                    a(null);
                }
                return jC;
            } catch (IOException e) {
                throw a(e);
            }
        }

        @Override // com.huawei.hms.network.embedded.nd, com.huawei.hms.network.embedded.fe, java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
        public void close() throws IOException {
            if (this.e) {
                return;
            }
            this.e = true;
            try {
                super.close();
                a(null);
            } catch (IOException e) {
                throw a(e);
            }
        }
    }

    public bb(jb jbVar, z8 z8Var, m9 m9Var, cb cbVar, mb mbVar) {
        this.a = jbVar;
        this.b = z8Var;
        this.c = m9Var;
        this.d = cbVar;
        this.e = mbVar;
    }

    @Nullable
    public ba.a a(boolean z) throws IOException {
        try {
            ba.a aVarA = this.e.a(z);
            if (aVarA != null) {
                ia.a.a(aVarA, this);
            }
            return aVarA;
        } catch (IOException e) {
            this.c.responseFailed(this.b, e);
            a(e);
            throw e;
        }
    }

    public ca a(ba baVar) throws IOException {
        try {
            this.c.responseBodyStart(this.b);
            String strB = baVar.b("Content-Type");
            long jA = this.e.a(baVar);
            return new rb(strB, jA, ud.a(new b(this.e.b(baVar), jA)));
        } catch (IOException e) {
            this.c.responseFailed(this.b, e);
            a(e);
            throw e;
        }
    }

    public ee a(z9 z9Var, boolean z) throws IOException {
        this.f = z;
        long jContentLength = z9Var.b().contentLength();
        this.c.requestBodyStart(this.b);
        return new a(this.e.a(z9Var, jContentLength), jContentLength);
    }

    @Nullable
    public IOException a(long j, boolean z, boolean z2, @Nullable IOException iOException) {
        if (iOException != null) {
            a(iOException);
        }
        if (z2) {
            m9 m9Var = this.c;
            z8 z8Var = this.b;
            if (iOException != null) {
                m9Var.requestFailed(z8Var, iOException);
            } else {
                m9Var.requestBodyEnd(z8Var, j);
            }
        }
        if (z) {
            if (iOException != null) {
                this.c.responseFailed(this.b, iOException);
            } else {
                this.c.responseBodyEnd(this.b, j);
            }
        }
        return this.a.exchangeMessageDone(this, z2, z, iOException);
    }

    public void a() {
        this.e.cancel();
    }

    public void a(z9 z9Var) throws IOException {
        try {
            this.c.requestHeadersStart(this.b);
            this.e.a(z9Var);
            this.c.requestHeadersEnd(this.b, z9Var);
        } catch (IOException e) {
            this.c.requestFailed(this.b, e);
            a(e);
            throw e;
        }
    }

    public void a(IOException iOException) {
        this.d.e();
        this.e.a().a(iOException);
    }

    public eb b() {
        return this.e.a();
    }

    public void b(ba baVar) {
        this.c.responseHeadersEnd(this.b, baVar);
    }

    public void c() {
        this.e.cancel();
        this.a.exchangeMessageDone(this, true, true, null);
    }

    public void d() throws IOException {
        try {
            this.e.c();
        } catch (IOException e) {
            this.c.requestFailed(this.b, e);
            a(e);
            throw e;
        }
    }

    public void e() throws IOException {
        try {
            this.e.d();
        } catch (IOException e) {
            this.c.requestFailed(this.b, e);
            a(e);
            throw e;
        }
    }

    public boolean f() {
        return this.f;
    }

    public ad.f g() throws SocketException {
        this.a.timeoutEarlyExit();
        return this.e.a().a(this);
    }

    public void h() {
        this.e.a().h();
    }

    public void i() {
        this.a.exchangeMessageDone(this, true, false, null);
    }

    public void j() {
        this.c.responseHeadersStart(this.b);
    }

    public void k() {
        this.a.timeoutEarlyExit();
    }

    public p9 l() throws IOException {
        return this.e.b();
    }

    public void m() {
        a(-1L, true, true, null);
    }
}
