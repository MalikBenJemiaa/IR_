package com.huawei.hms.network.embedded;

import com.huawei.hms.framework.common.Utils;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes4.dex */
public class c2 {
    public static final String e = "DnsInfo";
    public int a;
    public long b = 0;
    public long c = 0;
    public final AtomicLong d = new AtomicLong(0);

    public void a() {
        this.d.set(0L);
        this.c = 0L;
    }

    public void a(int i) {
        this.a = i;
    }

    public void a(long j) {
        this.b = j;
    }

    public long b() {
        return this.b;
    }

    public long c() {
        if (this.c == 0) {
            this.c = Utils.getCurrentTime(true);
        }
        return this.c;
    }

    public int d() {
        return this.a;
    }

    public long e() {
        return this.d.incrementAndGet();
    }
}
