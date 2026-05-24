package com.huawei.hms.scankit.p;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: ParticleAnimators.java */
/* JADX INFO: loaded from: classes4.dex */
public class f5 implements p3 {
    private List<p3> a = new ArrayList();

    @Override // com.huawei.hms.scankit.p.p3
    public void a(e5 e5Var, long j) {
        Iterator<p3> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().a(e5Var, j);
        }
    }

    public void a(p3 p3Var) {
        if (this.a == null) {
            this.a = new ArrayList();
        }
        this.a.add(p3Var);
    }
}
