package com.huawei.hms.scankit.p;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: ParticleProperties.java */
/* JADX INFO: loaded from: classes4.dex */
public class h5 implements q3 {
    private List<q3> a = new ArrayList();

    @Override // com.huawei.hms.scankit.p.q3
    public void a(e5 e5Var) {
        Iterator<q3> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().a(e5Var);
        }
    }

    public void a(q3 q3Var) {
        if (this.a == null) {
            this.a = new ArrayList();
        }
        this.a.add(q3Var);
    }
}
