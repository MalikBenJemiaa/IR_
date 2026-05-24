package com.huawei.hms.network.embedded;

import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.network.embedded.k2;
import com.huawei.hms.network.embedded.y1;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class j2 extends k2 {
    public static final String h = "DNKeeperResolver";

    public j2(String str, k2.a aVar) {
        super(str, 1, "dns_sync_query", aVar);
    }

    @Override // com.huawei.hms.network.embedded.k2
    public r2 c() {
        String strB;
        int iA;
        Logger.v(h, "Resolve to DNKeeper, host: %s", this.a);
        r2 r2Var = new r2();
        q2 q2VarC = y1.k().c();
        if (q2VarC != null) {
            y1.g gVarB = y1.k().b(this.a);
            if (gVarB != null) {
                strB = gVarB.b();
                iA = gVarB.a();
            } else {
                strB = null;
                iA = 0;
            }
            r2Var = q2VarC.a(this.a, strB, iA);
            r2Var.b(1);
            y1.k().a(this.a);
        }
        if (d2.b(r2Var)) {
            Logger.w(h, "Resolve from DNKeeper is null, host: %s", this.a);
            return r2Var;
        }
        List<String> listD = r2Var.d();
        if (!listD.isEmpty()) {
            r2Var.b(listD);
        }
        Logger.v(h, this.a + " Resolve to DNKeeper, result: " + r2Var);
        return r2Var;
    }
}
