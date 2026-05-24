package com.huawei.hms.network.embedded;

import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.network.embedded.k2;

/* JADX INFO: loaded from: classes4.dex */
public class o2 extends k2 {
    public static final String h = "HttpDnsResolver";

    public o2(String str, String str2, k2.a aVar) {
        super(str, 3, str2, aVar);
    }

    @Override // com.huawei.hms.network.embedded.k2
    public r2 c() {
        r2 r2Var = new r2();
        s2 s2VarE = y1.k().e();
        if (s2VarE != null) {
            r2Var = s2VarE.a(this.a);
        }
        if (d2.b(r2Var)) {
            Logger.w(h, "Resolve from HttpDns is null, host: %s", this.a);
        }
        return r2Var;
    }
}
