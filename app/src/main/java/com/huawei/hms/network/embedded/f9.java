package com.huawei.hms.network.embedded;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class f9 {
    public final fb delegate;

    public interface a {
        void a(String str, int i, String str2);
    }

    public f9() {
        this(5, 5L, TimeUnit.MINUTES);
    }

    public f9(int i, long j, TimeUnit timeUnit) {
        this.delegate = new fb(i, j, timeUnit);
    }

    public int a() {
        return this.delegate.a();
    }

    public int a(String str, int i, String str2) {
        return this.delegate.a(str, i, str2);
    }

    public void a(a aVar) {
        this.delegate.a(aVar);
    }

    public void b() {
        this.delegate.b();
    }

    public void b(a aVar) {
        this.delegate.b(aVar);
    }

    public boolean b(String str, int i, String str2) {
        return this.delegate.b(str, i, str2);
    }

    public int c() {
        return this.delegate.c();
    }
}
