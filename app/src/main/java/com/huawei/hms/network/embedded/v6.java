package com.huawei.hms.network.embedded;

import com.huawei.hms.framework.common.LimitQueue;
import com.huawei.hms.framework.common.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class v6 extends u6<a7, a7> {
    public static final String b = "DetectInfoCache";
    public static v6 c = new v6();
    public LimitQueue<a7> a = new LimitQueue<>(5, false);

    public static v6 b() {
        return c;
    }

    @Override // com.huawei.hms.network.embedded.u6
    public int a(long j, long j2) {
        a7 a7VarA = a();
        if (a7VarA.b(1).c() == 204) {
            return 4;
        }
        return a7VarA.b(0).c() == 204 ? 5 : 0;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.huawei.hms.network.embedded.u6
    public a7 a() {
        a7 a7VarPeekLast = this.a.peekLast();
        if (a7VarPeekLast == null) {
            return new z6();
        }
        return Math.abs(System.currentTimeMillis() - a7VarPeekLast.b()) < 300000 ? a7VarPeekLast : new z6();
    }

    @Override // com.huawei.hms.network.embedded.u6
    public void a(a7 a7Var) {
        Logger.v(b, "DetectCache update :" + a7Var.toString());
        this.a.remove(a7Var);
        this.a.add(a7Var);
    }
}
