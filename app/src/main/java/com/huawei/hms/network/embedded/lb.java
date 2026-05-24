package com.huawei.hms.network.embedded;

import com.google.common.net.HttpHeaders;
import com.huawei.hms.network.embedded.ba;
import com.huawei.hms.network.embedded.t9;
import java.io.IOException;
import java.net.ProtocolException;

/* JADX INFO: loaded from: classes4.dex */
public final class lb implements t9 {
    public final boolean a;

    public lb(boolean z) {
        this.a = z;
    }

    @Override // com.huawei.hms.network.embedded.t9
    public ba intercept(t9.a aVar) throws IOException {
        boolean z;
        ba.a aVarD;
        ca caVarA;
        qb qbVar = (qb) aVar;
        bb bbVarE = qbVar.e();
        z9 z9VarRequest = qbVar.request();
        long jCurrentTimeMillis = System.currentTimeMillis();
        bbVarE.a(z9VarRequest);
        ba.a aVarA = null;
        if (!pb.b(z9VarRequest.h()) || z9VarRequest.b() == null) {
            bbVarE.i();
            z = false;
        } else {
            if ("100-continue".equalsIgnoreCase(z9VarRequest.a(HttpHeaders.EXPECT))) {
                bbVarE.e();
                bbVarE.j();
                aVarA = bbVarE.a(true);
                z = true;
            } else {
                z = false;
            }
            if (aVarA != null) {
                bbVarE.i();
                if (!bbVarE.b().g()) {
                    bbVarE.h();
                }
            } else if (z9VarRequest.b().isDuplex()) {
                bbVarE.e();
                z9VarRequest.b().writeTo(ud.a(bbVarE.a(z9VarRequest, true)));
            } else {
                id idVarA = ud.a(bbVarE.a(z9VarRequest, false));
                z9VarRequest.b().writeTo(idVarA);
                idVarA.close();
            }
        }
        if (z9VarRequest.b() == null || !z9VarRequest.b().isDuplex()) {
            bbVarE.d();
        }
        if (!z) {
            bbVarE.j();
        }
        if (aVarA == null) {
            aVarA = bbVarE.a(false);
        }
        ba baVarA = aVarA.a(z9VarRequest).a(bbVarE.b().a()).b(jCurrentTimeMillis).a(System.currentTimeMillis()).a();
        int iW = baVarA.w();
        if (iW == 100) {
            baVarA = bbVarE.a(false).a(z9VarRequest).a(bbVarE.b().a()).b(jCurrentTimeMillis).a(System.currentTimeMillis()).a();
            iW = baVarA.w();
        }
        bbVarE.b(baVarA);
        if (this.a && iW == 101) {
            aVarD = baVarA.D();
            caVarA = la.d;
        } else {
            aVarD = baVarA.D();
            caVarA = bbVarE.a(baVarA);
        }
        ba baVarA2 = aVarD.a(caVarA).a();
        if ("close".equalsIgnoreCase(baVarA2.H().a("Connection")) || "close".equalsIgnoreCase(baVarA2.b("Connection"))) {
            bbVarE.h();
        }
        if ((iW == 204 || iW == 205) && baVarA2.s().v() > 0) {
            throw new ProtocolException("HTTP " + iW + " had non-zero Content-Length: " + baVarA2.s().v());
        }
        return baVarA2;
    }
}
