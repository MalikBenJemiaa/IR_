package com.huawei.hms.network.embedded;

import com.google.common.net.HttpHeaders;
import com.huawei.hms.network.embedded.ba;
import com.huawei.hms.network.embedded.t9;
import com.huawei.hms.network.embedded.z9;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class kb implements t9 {
    public final i9 a;

    public kb(i9 i9Var) {
        this.a = i9Var;
    }

    private String a(List<h9> list) {
        StringBuilder sb = new StringBuilder();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                sb.append("; ");
            }
            h9 h9Var = list.get(i);
            sb.append(h9Var.e()).append('=').append(h9Var.i());
        }
        return sb.toString();
    }

    @Override // com.huawei.hms.network.embedded.t9
    public ba intercept(t9.a aVar) throws IOException {
        z9 z9VarRequest = aVar.request();
        z9.a aVarI = z9VarRequest.i();
        aa aaVarB = z9VarRequest.b();
        if (aaVarB != null) {
            u9 u9VarContentType = aaVarB.contentType();
            if (u9VarContentType != null) {
                aVarI.b("Content-Type", u9VarContentType.toString());
            }
            long jContentLength = aaVarB.contentLength();
            if (jContentLength != -1) {
                aVarI.b("Content-Length", Long.toString(jContentLength));
                aVarI.b(HttpHeaders.TRANSFER_ENCODING);
            } else {
                aVarI.b(HttpHeaders.TRANSFER_ENCODING, "chunked");
                aVarI.b("Content-Length");
            }
        }
        boolean z = false;
        if (z9VarRequest.a(HttpHeaders.HOST) == null) {
            aVarI.b(HttpHeaders.HOST, la.a(z9VarRequest.k(), false));
        }
        if (z9VarRequest.a("Connection") == null) {
            aVarI.b("Connection", HttpHeaders.KEEP_ALIVE);
        }
        if (z9VarRequest.a("Accept-Encoding") == null && z9VarRequest.a("Range") == null) {
            aVarI.b("Accept-Encoding", "gzip");
            z = true;
        }
        List<h9> listA = this.a.a(z9VarRequest.k());
        if (!listA.isEmpty()) {
            aVarI.b(HttpHeaders.COOKIE, a(listA));
        }
        if (z9VarRequest.a("User-Agent") == null) {
            aVarI.b("User-Agent", ma.a());
        }
        ba baVarA = aVar.a(aVarI.a());
        ob.a(this.a, z9VarRequest.k(), baVarA.y());
        ba.a aVarA = baVarA.D().a(z9VarRequest);
        if (z && "gzip".equalsIgnoreCase(baVarA.b("Content-Encoding")) && ob.b(baVarA)) {
            qd qdVar = new qd(baVarA.s().x());
            aVarA.a(baVarA.y().c().d("Content-Encoding").d("Content-Length").a());
            aVarA.a(new rb(baVarA.b("Content-Type"), -1L, ud.a(qdVar)));
        }
        return aVarA.a();
    }
}
