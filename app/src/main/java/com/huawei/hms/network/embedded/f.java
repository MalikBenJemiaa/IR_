package com.huawei.hms.network.embedded;

/* JADX INFO: loaded from: classes4.dex */
public abstract class f implements i {
    public int a;
    public int b;
    public int c;

    @Override // com.huawei.hms.network.embedded.i
    public void b(int i) {
        this.a = i;
        if (i == 0) {
            i = 1;
        }
        this.c = i;
    }

    @Override // com.huawei.hms.network.embedded.i
    public void c(int i) {
        this.b = i;
    }
}
