package com.huawei.hms.network.embedded;

import android.os.SystemClock;
import com.huawei.hms.framework.common.ContextHolder;
import com.huawei.hms.framework.common.LimitQueue;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.NetworkUtil;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes4.dex */
public class w6 extends u6<g7, String> {
    public static final String b = "NetworkInfoCache";
    public static volatile w6 c = new w6();
    public LimitQueue<g7> a = new LimitQueue<>(8);

    public static w6 b() {
        return c;
    }

    @Override // com.huawei.hms.network.embedded.u6
    public int a(long j, long j2) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        for (int i = 0; i < this.a.size(); i++) {
            g7 g7Var = this.a.get(i);
            if (g7Var != null && j <= g7Var.b() && g7Var.b() <= j2) {
                linkedHashSet.add(Integer.valueOf(g7Var.c()));
                linkedHashSet2.add(g7Var.a());
            }
        }
        if (linkedHashSet.isEmpty()) {
            return !linkedHashSet2.isEmpty() ? 2 : 0;
        }
        return 1;
    }

    public f7 a(long j) {
        f7 f7Var = new f7();
        f7Var.a(NetworkUtil.netWork(ContextHolder.getResourceContext()));
        f7Var.a(NetworkUtil.getNetworkStatus(ContextHolder.getResourceContext()));
        f7Var.a(j);
        return f7Var;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.huawei.hms.network.embedded.u6
    public g7 a() {
        g7 g7VarPeekLast = this.a.peekLast();
        if (g7VarPeekLast != null) {
            return g7VarPeekLast;
        }
        Logger.v(b, "the networkInfoMetrics is null,and return new object");
        return new f7();
    }

    @Override // com.huawei.hms.network.embedded.u6
    public void a(String str) {
        f7 f7VarA = a(SystemClock.elapsedRealtime());
        g7 g7VarPeekLast = this.a.peekLast();
        if (g7VarPeekLast != null && g7VarPeekLast.c() == f7VarA.c() && g7VarPeekLast.a() == f7VarA.a()) {
            Logger.v(b, "the network change don't meet interval!");
        } else {
            this.a.add(f7VarA);
        }
    }
}
