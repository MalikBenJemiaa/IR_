package com.huawei.hms.network.embedded;

import com.huawei.hms.network.embedded.t9;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class za implements t9 {
    public final w9 a;

    public za(w9 w9Var) {
        this.a = w9Var;
    }

    @Override // com.huawei.hms.network.embedded.t9
    public ba intercept(t9.a aVar) throws IOException {
        qb qbVar = (qb) aVar;
        z9 z9VarRequest = qbVar.request();
        jb jbVarF = qbVar.f();
        return qbVar.a(z9VarRequest, jbVarF, jbVarF.newExchange(aVar, !z9VarRequest.h().equals("GET")));
    }
}
