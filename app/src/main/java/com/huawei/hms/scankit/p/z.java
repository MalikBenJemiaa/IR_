package com.huawei.hms.scankit.p;

/* JADX INFO: compiled from: BoundingBox.java */
/* JADX INFO: loaded from: classes4.dex */
final class z {
    private final s a;
    private final b6 b;
    private final b6 c;
    private final b6 d;
    private final b6 e;
    private final int f;
    private final int g;
    private final int h;
    private final int i;

    z(s sVar, b6 b6Var, b6 b6Var2, b6 b6Var3, b6 b6Var4) throws a {
        boolean z = b6Var == null || b6Var2 == null;
        boolean z2 = b6Var3 == null || b6Var4 == null;
        if (z && z2) {
            throw a.a();
        }
        if (z) {
            b6Var = new b6(0.0f, b6Var3.c());
            b6Var2 = new b6(0.0f, b6Var4.c());
        } else if (z2) {
            b6Var3 = new b6(sVar.e() - 1, b6Var.c());
            b6Var4 = new b6(sVar.e() - 1, b6Var2.c());
        }
        this.a = sVar;
        this.b = b6Var;
        this.c = b6Var2;
        this.d = b6Var3;
        this.e = b6Var4;
        this.f = (int) Math.min(b6Var.b(), b6Var2.b());
        this.g = (int) Math.max(b6Var3.b(), b6Var4.b());
        this.h = (int) Math.min(b6Var.c(), b6Var3.c());
        this.i = (int) Math.max(b6Var2.c(), b6Var4.c());
    }

    static z a(z zVar, z zVar2) throws a {
        return zVar == null ? zVar2 : zVar2 == null ? zVar : new z(zVar.a, zVar.b, zVar.c, zVar2.d, zVar2.e);
    }

    b6 b() {
        return this.e;
    }

    int c() {
        return this.g;
    }

    int d() {
        return this.i;
    }

    int e() {
        return this.f;
    }

    int f() {
        return this.h;
    }

    b6 g() {
        return this.b;
    }

    b6 h() {
        return this.d;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    com.huawei.hms.scankit.p.z a(int r13, int r14, boolean r15) throws com.huawei.hms.scankit.p.a {
        /*
            r12 = this;
            com.huawei.hms.scankit.p.b6 r0 = r12.b
            com.huawei.hms.scankit.p.b6 r1 = r12.c
            com.huawei.hms.scankit.p.b6 r2 = r12.d
            com.huawei.hms.scankit.p.b6 r3 = r12.e
            if (r13 <= 0) goto L29
            if (r15 == 0) goto Le
            r4 = r0
            goto Lf
        Le:
            r4 = r2
        Lf:
            float r5 = r4.c()
            int r5 = (int) r5
            int r5 = r5 - r13
            if (r5 >= 0) goto L18
            r5 = 0
        L18:
            com.huawei.hms.scankit.p.b6 r13 = new com.huawei.hms.scankit.p.b6
            float r4 = r4.b()
            float r5 = (float) r5
            r13.<init>(r4, r5)
            if (r15 == 0) goto L26
            r8 = r13
            goto L2a
        L26:
            r10 = r13
            r8 = r0
            goto L2b
        L29:
            r8 = r0
        L2a:
            r10 = r2
        L2b:
            if (r14 <= 0) goto L5b
            if (r15 == 0) goto L32
            com.huawei.hms.scankit.p.b6 r13 = r12.c
            goto L34
        L32:
            com.huawei.hms.scankit.p.b6 r13 = r12.e
        L34:
            float r0 = r13.c()
            int r0 = (int) r0
            int r0 = r0 + r14
            com.huawei.hms.scankit.p.s r14 = r12.a
            int r14 = r14.c()
            if (r0 < r14) goto L4a
            com.huawei.hms.scankit.p.s r14 = r12.a
            int r14 = r14.c()
            int r0 = r14 + (-1)
        L4a:
            com.huawei.hms.scankit.p.b6 r14 = new com.huawei.hms.scankit.p.b6
            float r13 = r13.b()
            float r0 = (float) r0
            r14.<init>(r13, r0)
            if (r15 == 0) goto L58
            r9 = r14
            goto L5c
        L58:
            r11 = r14
            r9 = r1
            goto L5d
        L5b:
            r9 = r1
        L5c:
            r11 = r3
        L5d:
            com.huawei.hms.scankit.p.z r6 = new com.huawei.hms.scankit.p.z
            com.huawei.hms.scankit.p.s r7 = r12.a
            r6.<init>(r7, r8, r9, r10, r11)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.scankit.p.z.a(int, int, boolean):com.huawei.hms.scankit.p.z");
    }

    z(z zVar) {
        this.a = zVar.a;
        this.b = zVar.g();
        this.c = zVar.a();
        this.d = zVar.h();
        this.e = zVar.b();
        this.f = zVar.e();
        this.g = zVar.c();
        this.h = zVar.f();
        this.i = zVar.d();
    }

    b6 a() {
        return this.c;
    }
}
