package com.huawei.hms.network.embedded;

/* JADX INFO: loaded from: classes4.dex */
public class e7 extends d7 {
    public l7 a = new k7();
    public a7 b = new z6();
    public j7 c;
    public j7 d;
    public g7 e;
    public int f;
    public int g;
    public int h;

    public e7() {
        i7 i7Var = new i7();
        this.c = i7Var;
        this.d = i7Var;
        this.e = new f7();
        this.f = 0;
        this.g = 0;
        this.h = 0;
    }

    @Override // com.huawei.hms.network.embedded.d7
    public int a() {
        return this.g;
    }

    public void a(int i) {
        this.g = i;
    }

    public void a(a7 a7Var) {
        if (a7Var != null) {
            this.b = a7Var;
        }
    }

    public void a(g7 g7Var) {
        this.e = g7Var;
    }

    public void a(j7 j7Var) {
        this.d = j7Var;
    }

    public void a(l7 l7Var) {
        if (l7Var != null) {
            this.a = l7Var;
        }
    }

    @Override // com.huawei.hms.network.embedded.d7
    public a7 b() {
        return this.b;
    }

    public void b(int i) {
        this.f = i;
    }

    public void b(j7 j7Var) {
        if (j7Var != null) {
            this.c = j7Var;
        }
    }

    @Override // com.huawei.hms.network.embedded.d7
    public j7 c() {
        return this.d;
    }

    public void c(int i) {
        this.h = i;
    }

    @Override // com.huawei.hms.network.embedded.d7
    public int d() {
        return this.h;
    }

    @Override // com.huawei.hms.network.embedded.d7
    public g7 e() {
        return this.e;
    }

    @Override // com.huawei.hms.network.embedded.d7
    public j7 f() {
        return this.c;
    }

    @Override // com.huawei.hms.network.embedded.d7
    public l7 g() {
        return this.a;
    }

    @Override // com.huawei.hms.network.embedded.d7
    public int h() {
        return this.f;
    }

    public String toString() {
        return "NetDiagInfoImpl{systemControlInfo=" + this.a + ", allDetectInfo=" + this.b + ", signalInfo=" + this.c + ", networkInfo=" + this.e + '}';
    }
}
