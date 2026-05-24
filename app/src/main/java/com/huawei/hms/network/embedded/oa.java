package com.huawei.hms.network.embedded;

import com.google.common.net.HttpHeaders;
import com.huawei.hms.network.embedded.ba;
import com.huawei.hms.network.embedded.p9;
import com.huawei.hms.network.embedded.qa;
import com.huawei.hms.network.embedded.t9;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class oa implements t9 {

    @Nullable
    public final ta a;

    public class a implements fe {
        public boolean a;
        public final /* synthetic */ jd b;
        public final /* synthetic */ pa c;
        public final /* synthetic */ id d;

        public a(jd jdVar, pa paVar, id idVar) {
            this.b = jdVar;
            this.c = paVar;
            this.d = idVar;
        }

        @Override // com.huawei.hms.network.embedded.fe
        public long c(hd hdVar, long j) throws IOException {
            try {
                long jC = this.b.c(hdVar, j);
                if (jC != -1) {
                    hdVar.a(this.d.a(), hdVar.B() - jC, jC);
                    this.d.n();
                    return jC;
                }
                if (!this.a) {
                    this.a = true;
                    this.d.close();
                }
                return -1L;
            } catch (IOException e) {
                if (this.a) {
                    throw e;
                }
                this.a = true;
                this.c.abort();
                throw e;
            }
        }

        @Override // com.huawei.hms.network.embedded.fe, java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
        public void close() throws IOException {
            if (!this.a && !la.a(this, 100, TimeUnit.MILLISECONDS)) {
                this.a = true;
                this.c.abort();
            }
            this.b.close();
        }

        @Override // com.huawei.hms.network.embedded.fe
        public ge timeout() {
            return this.b.timeout();
        }
    }

    public oa(@Nullable ta taVar) {
        this.a = taVar;
    }

    public static ba a(ba baVar) {
        return (baVar == null || baVar.s() == null) ? baVar : baVar.D().a((ca) null).a();
    }

    private ba a(pa paVar, ba baVar) throws IOException {
        ee eeVarA;
        if (paVar == null || (eeVarA = paVar.a()) == null) {
            return baVar;
        }
        return baVar.D().a(new rb(baVar.b("Content-Type"), baVar.s().v(), ud.a(new a(baVar.s().x(), paVar, ud.a(eeVarA))))).a();
    }

    public static p9 a(p9 p9Var, p9 p9Var2) {
        p9.a aVar = new p9.a();
        int iD = p9Var.d();
        for (int i = 0; i < iD; i++) {
            String strA = p9Var.a(i);
            String strB = p9Var.b(i);
            if ((!HttpHeaders.WARNING.equalsIgnoreCase(strA) || !strB.startsWith("1")) && (a(strA) || !b(strA) || p9Var2.a(strA) == null)) {
                ia.a.a(aVar, strA, strB);
            }
        }
        int iD2 = p9Var2.d();
        for (int i2 = 0; i2 < iD2; i2++) {
            String strA2 = p9Var2.a(i2);
            if (!a(strA2) && b(strA2)) {
                ia.a.a(aVar, strA2, p9Var2.b(i2));
            }
        }
        return aVar.a();
    }

    public static boolean a(String str) {
        return "Content-Length".equalsIgnoreCase(str) || "Content-Encoding".equalsIgnoreCase(str) || "Content-Type".equalsIgnoreCase(str);
    }

    public static boolean b(String str) {
        return ("Connection".equalsIgnoreCase(str) || HttpHeaders.KEEP_ALIVE.equalsIgnoreCase(str) || "Proxy-Authenticate".equalsIgnoreCase(str) || HttpHeaders.PROXY_AUTHORIZATION.equalsIgnoreCase(str) || HttpHeaders.TE.equalsIgnoreCase(str) || "Trailers".equalsIgnoreCase(str) || HttpHeaders.TRANSFER_ENCODING.equalsIgnoreCase(str) || HttpHeaders.UPGRADE.equalsIgnoreCase(str)) ? false : true;
    }

    @Override // com.huawei.hms.network.embedded.t9
    public ba intercept(t9.a aVar) throws IOException {
        ta taVar = this.a;
        ba baVarA = taVar != null ? taVar.a(aVar.request()) : null;
        qa qaVarA = new qa.a(System.currentTimeMillis(), aVar.request(), baVarA).a();
        z9 z9Var = qaVarA.a;
        ba baVar = qaVarA.b;
        ta taVar2 = this.a;
        if (taVar2 != null) {
            taVar2.a(qaVarA);
        }
        if (baVarA != null && baVar == null) {
            la.a(baVarA.s());
        }
        if (z9Var == null && baVar == null) {
            return new ba.a().a(aVar.request()).a(x9.HTTP_1_1).a(504).a("Unsatisfiable Request (only-if-cached)").a(la.d).b(-1L).a(System.currentTimeMillis()).a();
        }
        if (z9Var == null) {
            return baVar.D().a(a(baVar)).a();
        }
        try {
            ba baVarA2 = aVar.a(z9Var);
            if (baVarA2 == null && baVarA != null) {
            }
            if (baVar != null) {
                if (baVarA2.w() == 304) {
                    ba baVarA3 = baVar.D().a(a(baVar.y(), baVarA2.y())).b(baVarA2.I()).a(baVarA2.G()).a(a(baVar)).b(a(baVarA2)).a();
                    baVarA2.s().close();
                    this.a.a();
                    this.a.a(baVar, baVarA3);
                    return baVarA3;
                }
                la.a(baVar.s());
            }
            ba baVarA4 = baVarA2.D().a(a(baVar)).b(a(baVarA2)).a();
            if (this.a != null) {
                if (ob.b(baVarA4) && qa.a(baVarA4, z9Var)) {
                    return a(this.a.a(baVarA4), baVarA4);
                }
                if (pb.a(z9Var.h())) {
                    try {
                        this.a.b(z9Var);
                    } catch (IOException unused) {
                    }
                }
            }
            return baVarA4;
        } finally {
            if (baVarA != null) {
                la.a(baVarA.s());
            }
        }
    }
}
