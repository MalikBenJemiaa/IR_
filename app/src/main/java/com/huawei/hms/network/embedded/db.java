package com.huawei.hms.network.embedded;

import com.huawei.hms.network.embedded.ba;
import com.huawei.hms.network.embedded.t9;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class db implements t9 {
    public final w9 a;

    public db(w9 w9Var) {
        this.a = w9Var;
    }

    @Override // com.huawei.hms.network.embedded.t9
    public ba intercept(t9.a aVar) throws IOException {
        qb qbVar = (qb) aVar;
        z9 z9VarRequest = qbVar.request();
        qbVar.f().prepareToConnect(z9VarRequest);
        qbVar.f().getExchangeFinder().a(this.a, z9VarRequest);
        return new ba.a().a(x9.HTTP_2).a("").a(new rb("", 1L, null)).a(200).a(z9VarRequest).a();
    }
}
