package com.huawei.hms.network.embedded;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class z6 extends a7 {
    public static final String b = "AllDetectImpl";
    public Map<Integer, List<c7>> a = new HashMap();

    @Override // com.huawei.hms.network.embedded.a7
    public List<c7> a(int i) {
        return this.a.get(Integer.valueOf(i));
    }

    @Override // com.huawei.hms.network.embedded.a7
    public Map<Integer, List<c7>> a() {
        return this.a;
    }

    @Override // com.huawei.hms.network.embedded.a7
    public synchronized void a(c7 c7Var) {
        int iD = c7Var.d();
        if (this.a.get(Integer.valueOf(iD)) == null) {
            this.a.put(Integer.valueOf(iD), new ArrayList());
        }
        this.a.get(Integer.valueOf(iD)).add(c7Var);
    }

    @Override // com.huawei.hms.network.embedded.a7
    public long b() {
        if (this.a.isEmpty()) {
            return 0L;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Iterator<Integer> it2 = this.a.keySet().iterator();
        while (it2.hasNext()) {
            c7 c7VarB = b(it2.next().intValue());
            if (c7VarB != null && c7VarB.b() > 0) {
                jCurrentTimeMillis = Math.min(jCurrentTimeMillis, c7VarB.b());
            }
        }
        return jCurrentTimeMillis;
    }

    @Override // com.huawei.hms.network.embedded.a7
    public c7 b(int i) {
        List<c7> list = this.a.get(Integer.valueOf(i));
        return (list == null || list.isEmpty()) ? new b7() : list.get(list.size() - 1);
    }

    public String toString() {
        return "AllDetectImpl{allDetectMap=" + this.a + '}';
    }
}
