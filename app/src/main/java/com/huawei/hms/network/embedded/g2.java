package com.huawei.hms.network.embedded;

import java.util.Date;

/* JADX INFO: loaded from: classes4.dex */
public class g2 {
    public String a;
    public String b;
    public long c;
    public long d;
    public int e;

    public g2() {
        this.c = b2.a();
    }

    public g2(String str, String str2) {
        this.c = b2.a();
        this.a = str;
        this.b = str2;
    }

    public g2(String str, String str2, long j) {
        b2.a();
        this.a = str;
        this.b = str2;
        this.c = j;
    }

    private long b() {
        return new Date().getTime();
    }

    public boolean a() {
        long jB = b() - this.d;
        return jB > r2.j || jB < -86400000;
    }

    public String toString() {
        return "Address{domain='" + this.a + "', ip=" + this.b + ", ttl=" + this.c + ", createTime=" + this.d + ", source=" + y1.k().a(this.e) + '}';
    }
}
