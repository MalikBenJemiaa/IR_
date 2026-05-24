package com.huawei.hms.network.embedded;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import javax.annotation.Nullable;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes4.dex */
public final class g9 {
    public static final d9[] e;
    public static final d9[] f;
    public static final g9 g;
    public static final g9 h;
    public static final g9 i;
    public static final g9 j;
    public final boolean a;
    public final boolean b;

    @Nullable
    public final String[] c;

    @Nullable
    public final String[] d;

    public static final class a {
        public boolean a;

        @Nullable
        public String[] b;

        @Nullable
        public String[] c;
        public boolean d;

        public a(g9 g9Var) {
            this.a = g9Var.a;
            this.b = g9Var.c;
            this.c = g9Var.d;
            this.d = g9Var.b;
        }

        public a(boolean z) {
            this.a = z;
        }

        public a a() {
            if (!this.a) {
                throw new IllegalStateException("no cipher suites for cleartext connections");
            }
            this.b = null;
            return this;
        }

        public a a(boolean z) {
            if (!this.a) {
                throw new IllegalStateException("no TLS extensions for cleartext connections");
            }
            this.d = z;
            return this;
        }

        public a a(d9... d9VarArr) {
            if (!this.a) {
                throw new IllegalStateException("no cipher suites for cleartext connections");
            }
            String[] strArr = new String[d9VarArr.length];
            for (int i = 0; i < d9VarArr.length; i++) {
                strArr[i] = d9VarArr[i].a;
            }
            return a(strArr);
        }

        public a a(ea... eaVarArr) {
            if (!this.a) {
                throw new IllegalStateException("no TLS versions for cleartext connections");
            }
            String[] strArr = new String[eaVarArr.length];
            for (int i = 0; i < eaVarArr.length; i++) {
                strArr[i] = eaVarArr[i].a;
            }
            return b(strArr);
        }

        public a a(String... strArr) {
            if (!this.a) {
                throw new IllegalStateException("no cipher suites for cleartext connections");
            }
            if (strArr.length == 0) {
                throw new IllegalArgumentException("At least one cipher suite is required");
            }
            this.b = (String[]) strArr.clone();
            return this;
        }

        public a b() {
            if (!this.a) {
                throw new IllegalStateException("no TLS versions for cleartext connections");
            }
            this.c = null;
            return this;
        }

        public a b(String... strArr) {
            if (!this.a) {
                throw new IllegalStateException("no TLS versions for cleartext connections");
            }
            if (strArr.length == 0) {
                throw new IllegalArgumentException("At least one TLS version is required");
            }
            this.c = (String[]) strArr.clone();
            return this;
        }

        public g9 c() {
            return new g9(this);
        }
    }

    static {
        d9[] d9VarArr = {d9.n1, d9.o1, d9.p1, d9.Z0, d9.d1, d9.a1, d9.e1, d9.k1, d9.j1};
        e = d9VarArr;
        d9[] d9VarArr2 = {d9.n1, d9.o1, d9.p1, d9.Z0, d9.d1, d9.a1, d9.e1, d9.k1, d9.j1, d9.K0, d9.L0, d9.i0, d9.j0, d9.G, d9.K, d9.k};
        f = d9VarArr2;
        g = new a(true).a(d9VarArr).a(ea.TLS_1_3, ea.TLS_1_2).a(true).c();
        h = new a(true).a(d9VarArr2).a(ea.TLS_1_3, ea.TLS_1_2).a(true).c();
        i = new a(true).a(d9VarArr2).a(ea.TLS_1_3, ea.TLS_1_2, ea.TLS_1_1, ea.TLS_1_0).a(true).c();
        j = new a(false).c();
    }

    public g9(a aVar) {
        this.a = aVar.a;
        this.c = aVar.b;
        this.d = aVar.c;
        this.b = aVar.d;
    }

    private g9 b(SSLSocket sSLSocket, boolean z) {
        String[] strArrA = this.c != null ? la.a(d9.b, sSLSocket.getEnabledCipherSuites(), this.c) : sSLSocket.getEnabledCipherSuites();
        String[] strArrA2 = this.d != null ? la.a(la.j, sSLSocket.getEnabledProtocols(), this.d) : sSLSocket.getEnabledProtocols();
        String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
        int iA = la.a(d9.b, supportedCipherSuites, "TLS_FALLBACK_SCSV");
        if (z && iA != -1) {
            strArrA = la.a(strArrA, supportedCipherSuites[iA]);
        }
        return new a(this).a(strArrA).b(strArrA2).c();
    }

    @Nullable
    public List<d9> a() {
        String[] strArr = this.c;
        if (strArr != null) {
            return d9.a(strArr);
        }
        return null;
    }

    public void a(SSLSocket sSLSocket, boolean z) {
        g9 g9VarB = b(sSLSocket, z);
        String[] strArr = g9VarB.d;
        if (strArr != null) {
            sSLSocket.setEnabledProtocols(strArr);
        }
        String[] strArr2 = g9VarB.c;
        if (strArr2 != null) {
            sSLSocket.setEnabledCipherSuites(strArr2);
        }
    }

    public boolean a(SSLSocket sSLSocket) {
        if (!this.a) {
            return false;
        }
        String[] strArr = this.d;
        if (strArr != null && !la.b(la.j, strArr, sSLSocket.getEnabledProtocols())) {
            return false;
        }
        String[] strArr2 = this.c;
        return strArr2 == null || la.b(d9.b, strArr2, sSLSocket.getEnabledCipherSuites());
    }

    public boolean b() {
        return this.a;
    }

    public boolean c() {
        return this.b;
    }

    @Nullable
    public List<ea> d() {
        String[] strArr = this.d;
        if (strArr != null) {
            return ea.a(strArr);
        }
        return null;
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof g9)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        g9 g9Var = (g9) obj;
        boolean z = this.a;
        if (z != g9Var.a) {
            return false;
        }
        return !z || (Arrays.equals(this.c, g9Var.c) && Arrays.equals(this.d, g9Var.d) && this.b == g9Var.b);
    }

    public int hashCode() {
        if (this.a) {
            return ((((Arrays.hashCode(this.c) + 527) * 31) + Arrays.hashCode(this.d)) * 31) + (!this.b ? 1 : 0);
        }
        return 17;
    }

    public String toString() {
        return !this.a ? "ConnectionSpec()" : "ConnectionSpec(cipherSuites=" + Objects.toString(a(), "[all enabled]") + ", tlsVersions=" + Objects.toString(d(), "[all enabled]") + ", supportsTlsExtensions=" + this.b + ")";
    }
}
