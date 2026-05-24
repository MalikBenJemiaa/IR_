package com.huawei.hms.network.embedded;

import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class gb {
    public final Set<da> a = new LinkedHashSet();

    public synchronized void a(da daVar) {
        this.a.remove(daVar);
    }

    public synchronized void b(da daVar) {
        this.a.add(daVar);
    }

    public synchronized boolean c(da daVar) {
        return this.a.contains(daVar);
    }
}
