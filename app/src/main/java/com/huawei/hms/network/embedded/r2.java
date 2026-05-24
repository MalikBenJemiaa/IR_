package com.huawei.hms.network.embedded;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class r2 {
    public static final String h = "A";
    public static final String i = "AAAA";
    public static final long j = 86400000;
    public static final int k = 0;
    public static final int l = 1;
    public static final int m = 2;
    public static final String n = "CNAME";
    public int f;
    public String a = "";
    public String b = "A";
    public List<String> c = new ArrayList();
    public long d = System.currentTimeMillis();
    public long e = b2.a();
    public int g = -1;

    public int a() {
        return this.g;
    }

    public void a(int i2) {
        this.g = i2;
    }

    public void a(long j2) {
        this.d = j2;
    }

    public void a(String str) {
        this.c.add(str);
    }

    public void a(List<String> list) {
        list.addAll(list);
    }

    public boolean a(r2 r2Var) {
        return r2Var == null || r2Var.i() || this.f >= r2Var.e();
    }

    public long b() {
        return this.d;
    }

    public void b(int i2) {
        this.f = i2;
    }

    public void b(long j2) {
        this.e = j2;
    }

    public void b(String str) {
        this.a = str;
    }

    public void b(List<String> list) {
        if (list == null) {
            this.c = new ArrayList();
        } else {
            this.c = list;
        }
    }

    public String c() {
        return this.a;
    }

    public void c(String str) {
        this.b = str;
    }

    public List<String> d() {
        return new ArrayList(this.c);
    }

    public int e() {
        return this.f;
    }

    public int f() {
        long jAbs = Math.abs(System.currentTimeMillis() - this.d);
        if (jAbs < this.e) {
            return 0;
        }
        return jAbs < j ? 1 : 2;
    }

    public long g() {
        return this.e;
    }

    public String h() {
        return this.b;
    }

    public boolean i() {
        return this.c.isEmpty();
    }

    public String toString() {
        return "DomainResult{type='" + this.b + '\'' + (i() ? ", addressList isEmpty" : ", addressList is not Empty") + ", createTime=" + this.d + ", source=" + y1.k().a(this.f) + ", cache=" + this.g + '}';
    }
}
