package com.huawei.hms.network.embedded;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ja implements Runnable {
    public final String a;

    public ja(String str, Object... objArr) {
        this.a = la.a(str, objArr);
    }

    public abstract void b();

    @Override // java.lang.Runnable
    public final void run() {
        String name = Thread.currentThread().getName();
        Thread.currentThread().setName(this.a);
        try {
            b();
        } finally {
            Thread.currentThread().setName(name);
        }
    }
}
