package com.huawei.hms.network.embedded;

/* JADX INFO: loaded from: classes4.dex */
public class z0 {
    public String a;
    public int b;
    public String c;
    public int d;
    public int e;
    public long f;

    public z0() {
    }

    public z0(String str, int i, String str2, int i2, int i3, long j) {
        this.a = str;
        this.b = i;
        this.c = str2;
        this.e = i2;
        this.d = i3;
        this.f = j;
    }

    public String a() {
        return this.c;
    }

    public void a(int i) {
        this.b = i;
    }

    public void a(long j) {
        this.f = j;
    }

    public void a(String str) {
        this.c = str;
    }

    public String b() {
        return this.a;
    }

    public void b(int i) {
        this.e = i;
    }

    public void b(String str) {
        this.a = str;
    }

    public int c() {
        return this.b;
    }

    public void c(int i) {
        this.d = i;
    }

    public int d() {
        return this.e;
    }

    public int e() {
        return this.d;
    }

    public long f() {
        return this.f;
    }
}
