package com.huawei.hms.network.embedded;

import com.google.common.net.HttpHeaders;
import com.huawei.hms.network.embedded.ba;
import com.huawei.hms.network.embedded.p9;
import com.huawei.hms.network.embedded.t9;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class cc implements mb {
    public static final String i = "host";
    public final t9.a b;
    public final eb c;
    public final bc d;
    public volatile ec e;
    public final x9 f;
    public volatile boolean g;
    public static final String h = "connection";
    public static final String j = "keep-alive";
    public static final String k = "proxy-connection";
    public static final String m = "te";
    public static final String l = "transfer-encoding";
    public static final String n = "encoding";
    public static final String o = "upgrade";
    public static final List<String> p = la.a(h, "host", j, k, m, l, n, o, yb.f, yb.g, yb.h, yb.i);
    public static final List<String> q = la.a(h, "host", j, k, m, l, n, o);

    public cc(w9 w9Var, eb ebVar, t9.a aVar, bc bcVar) {
        this.c = ebVar;
        this.b = aVar;
        this.d = bcVar;
        this.f = w9Var.v().contains(x9.H2_PRIOR_KNOWLEDGE) ? x9.H2_PRIOR_KNOWLEDGE : x9.HTTP_2;
    }

    public static ba.a a(p9 p9Var, x9 x9Var) throws IOException {
        p9.a aVar = new p9.a();
        int iD = p9Var.d();
        ub ubVarA = null;
        for (int i2 = 0; i2 < iD; i2++) {
            String strA = p9Var.a(i2);
            String strB = p9Var.b(i2);
            if (strA.equals(yb.e)) {
                ubVarA = ub.a("HTTP/1.1 " + strB);
            } else if (!q.contains(strA)) {
                ia.a.a(aVar, strA, strB);
            }
        }
        if (ubVarA != null) {
            return new ba.a().a(x9Var).a(ubVarA.b).a(ubVarA.c).a(aVar.a());
        }
        throw new ProtocolException("Expected ':status' header not present");
    }

    public static List<yb> b(z9 z9Var) {
        p9 p9VarE = z9Var.e();
        ArrayList arrayList = new ArrayList(p9VarE.d() + 4);
        arrayList.add(new yb(yb.k, z9Var.h()));
        arrayList.add(new yb(yb.l, sb.a(z9Var.k())));
        String strA = z9Var.a(HttpHeaders.HOST);
        if (strA != null) {
            arrayList.add(new yb(yb.n, strA));
        }
        arrayList.add(new yb(yb.m, z9Var.k().s()));
        int iD = p9VarE.d();
        for (int i2 = 0; i2 < iD; i2++) {
            String lowerCase = p9VarE.a(i2).toLowerCase(Locale.US);
            if (!p.contains(lowerCase) || (lowerCase.equals(m) && p9VarE.b(i2).equals("trailers"))) {
                arrayList.add(new yb(lowerCase, p9VarE.b(i2)));
            }
        }
        return arrayList;
    }

    @Override // com.huawei.hms.network.embedded.mb
    public long a(ba baVar) {
        return ob.a(baVar);
    }

    @Override // com.huawei.hms.network.embedded.mb
    public ba.a a(boolean z) throws IOException {
        ba.a aVarA = a(this.e.k(), this.f);
        if (z && ia.a.a(aVarA) == 100) {
            return null;
        }
        return aVarA;
    }

    @Override // com.huawei.hms.network.embedded.mb
    public eb a() {
        return this.c;
    }

    @Override // com.huawei.hms.network.embedded.mb
    public ee a(z9 z9Var, long j2) {
        return this.e.f();
    }

    @Override // com.huawei.hms.network.embedded.mb
    public void a(z9 z9Var) throws IOException {
        if (this.e != null) {
            return;
        }
        this.e = this.d.a(b(z9Var), z9Var.b() != null);
        if (this.g) {
            this.e.a(xb.CANCEL);
            throw new IOException("Canceled");
        }
        this.e.j().b(this.b.c(), TimeUnit.MILLISECONDS);
        this.e.n().b(this.b.b(), TimeUnit.MILLISECONDS);
    }

    @Override // com.huawei.hms.network.embedded.mb
    public fe b(ba baVar) {
        return this.e.g();
    }

    @Override // com.huawei.hms.network.embedded.mb
    public p9 b() throws IOException {
        return this.e.l();
    }

    @Override // com.huawei.hms.network.embedded.mb
    public void c() throws IOException {
        this.e.f().close();
    }

    @Override // com.huawei.hms.network.embedded.mb
    public void cancel() {
        this.g = true;
        if (this.e != null) {
            this.e.a(xb.CANCEL);
        }
    }

    @Override // com.huawei.hms.network.embedded.mb
    public void d() throws IOException {
        this.d.flush();
    }
}
