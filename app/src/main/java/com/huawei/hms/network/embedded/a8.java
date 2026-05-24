package com.huawei.hms.network.embedded;

import com.huawei.hms.framework.common.Logger;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a8 {
    public static final String d = "IQuery";
    public ExecutorService b;
    public b8 a = new b8();
    public n7 c = n7.e;

    public final a8 a() {
        this.c.b(this.a);
        b8 b8VarB = b(this.c);
        this.a = b8VarB;
        if (b8VarB == null) {
            this.a = new b8();
        }
        this.c.a(this.a);
        return this;
    }

    public final a8 a(a8 a8Var) {
        if (!this.a.c()) {
            Logger.i(d, "the next quary will not execute!");
            return this;
        }
        this.a.b(false);
        a8Var.a = this.a;
        a8Var.a();
        return this;
    }

    public final a8 a(n7 n7Var) {
        this.c = n7Var;
        return this;
    }

    public abstract b8 b(n7 n7Var);
}
