package com.huawei.hms.scankit.p;

import java.util.Formatter;

/* JADX INFO: compiled from: DetectionResult.java */
/* JADX INFO: loaded from: classes4.dex */
final class s1 {
    private final k a;
    private final t1[] b;
    private z c;
    private final int d;

    s1(k kVar, z zVar) {
        this.a = kVar;
        int iA = kVar.a();
        this.d = iA;
        this.c = zVar;
        this.b = new t1[iA + 2];
    }

    private void a(t1 t1Var) throws a {
        if (t1Var != null) {
            try {
                ((u1) t1Var).a(this.a);
            } catch (ClassCastException unused) {
                throw a.a();
            }
        }
    }

    private int b() {
        c();
        return d() + e();
    }

    private void c() {
        t1[] t1VarArr = this.b;
        t1 t1Var = t1VarArr[0];
        if (t1Var == null || t1VarArr[this.d + 1] == null) {
            return;
        }
        v0[] v0VarArrB = t1Var.b();
        v0[] v0VarArrB2 = this.b[this.d + 1].b();
        for (int i = 0; i < v0VarArrB.length; i++) {
            v0 v0Var = v0VarArrB[i];
            if (v0Var != null && v0VarArrB2[i] != null && v0Var.c() == v0VarArrB2[i].c()) {
                for (int i2 = 1; i2 <= this.d; i2++) {
                    v0 v0Var2 = this.b[i2].b()[i];
                    if (v0Var2 != null) {
                        v0Var2.b(v0VarArrB[i].c());
                        if (!v0Var2.g()) {
                            this.b[i2].b()[i] = null;
                        }
                    }
                }
            }
        }
    }

    private int d() {
        t1 t1Var = this.b[0];
        if (t1Var == null) {
            return 0;
        }
        v0[] v0VarArrB = t1Var.b();
        int i = 0;
        for (int i2 = 0; i2 < v0VarArrB.length; i2++) {
            v0 v0Var = v0VarArrB[i2];
            if (v0Var != null) {
                int iC = v0Var.c();
                int iA = 0;
                for (int i3 = 1; i3 < this.d + 1 && iA < 2; i3++) {
                    v0 v0Var2 = this.b[i3].b()[i2];
                    if (v0Var2 != null) {
                        iA = a(iC, iA, v0Var2);
                        if (!v0Var2.g()) {
                            i++;
                        }
                    }
                }
            }
        }
        return i;
    }

    private int e() {
        t1 t1Var = this.b[this.d + 1];
        if (t1Var == null) {
            return 0;
        }
        v0[] v0VarArrB = t1Var.b();
        int i = 0;
        for (int i2 = 0; i2 < v0VarArrB.length; i2++) {
            v0 v0Var = v0VarArrB[i2];
            if (v0Var != null) {
                int iC = v0Var.c();
                int iA = 0;
                for (int i3 = this.d + 1; i3 > 0 && iA < 2; i3--) {
                    v0 v0Var2 = this.b[i3].b()[i2];
                    if (v0Var2 != null) {
                        iA = a(iC, iA, v0Var2);
                        if (!v0Var2.g()) {
                            i++;
                        }
                    }
                }
            }
        }
        return i;
    }

    int f() {
        return this.d;
    }

    int g() {
        return this.a.b();
    }

    int h() {
        return this.a.c();
    }

    z i() {
        return this.c;
    }

    t1[] j() throws a {
        a(this.b[0]);
        a(this.b[this.d + 1]);
        int i = 928;
        while (true) {
            int iA = a();
            if (iA <= 0 || iA >= i) {
                break;
            }
            i = iA;
        }
        return this.b;
    }

    public String toString() {
        t1[] t1VarArr = this.b;
        t1 t1Var = t1VarArr[0];
        if (t1Var == null) {
            t1Var = t1VarArr[this.d + 1];
        }
        Formatter formatter = new Formatter();
        for (int i = 0; i < t1Var.b().length; i++) {
            try {
                formatter.format("CW %3d:", Integer.valueOf(i));
                for (int i2 = 0; i2 < this.d + 2; i2++) {
                    t1 t1Var2 = this.b[i2];
                    if (t1Var2 == null) {
                        formatter.format("    |   ", new Object[0]);
                    } else {
                        v0 v0Var = t1Var2.b()[i];
                        if (v0Var == null) {
                            formatter.format("    |   ", new Object[0]);
                        } else {
                            formatter.format(" %3d|%3d", Integer.valueOf(v0Var.c()), Integer.valueOf(v0Var.e()));
                        }
                    }
                }
                formatter.format("%n", new Object[0]);
            } catch (Throwable th) {
                try {
                    formatter.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        String string = formatter.toString();
        formatter.close();
        return string;
    }

    private int a() {
        int iB = b();
        if (iB == 0) {
            return 0;
        }
        for (int i = 1; i < this.d + 1; i++) {
            v0[] v0VarArrB = this.b[i].b();
            for (int i2 = 0; i2 < v0VarArrB.length; i2++) {
                v0 v0Var = v0VarArrB[i2];
                if (v0Var != null && !v0Var.g()) {
                    a(i, i2, v0VarArrB);
                }
            }
        }
        return iB;
    }

    private static int a(int i, int i2, v0 v0Var) {
        if (v0Var == null || v0Var.g()) {
            return i2;
        }
        if (!v0Var.a(i)) {
            return i2 + 1;
        }
        v0Var.b(i);
        return 0;
    }

    private void a(int i, int i2, v0[] v0VarArr) {
        v0 v0Var = v0VarArr[i2];
        v0[] v0VarArrB = this.b[i - 1].b();
        t1 t1Var = this.b[i + 1];
        v0[] v0VarArrB2 = t1Var != null ? t1Var.b() : v0VarArrB;
        v0[] v0VarArr2 = new v0[14];
        v0VarArr2[2] = v0VarArrB[i2];
        v0VarArr2[3] = v0VarArrB2[i2];
        if (i2 > 0) {
            int i3 = i2 - 1;
            v0VarArr2[0] = v0VarArr[i3];
            v0VarArr2[4] = v0VarArrB[i3];
            v0VarArr2[5] = v0VarArrB2[i3];
        }
        if (i2 > 1) {
            int i4 = i2 - 2;
            v0VarArr2[8] = v0VarArr[i4];
            v0VarArr2[10] = v0VarArrB[i4];
            v0VarArr2[11] = v0VarArrB2[i4];
        }
        if (i2 < v0VarArr.length - 1) {
            int i5 = i2 + 1;
            v0VarArr2[1] = v0VarArr[i5];
            v0VarArr2[6] = v0VarArrB[i5];
            v0VarArr2[7] = v0VarArrB2[i5];
        }
        if (i2 < v0VarArr.length - 2) {
            int i6 = i2 + 2;
            v0VarArr2[9] = v0VarArr[i6];
            v0VarArr2[12] = v0VarArrB[i6];
            v0VarArr2[13] = v0VarArrB2[i6];
        }
        for (int i7 = 0; i7 < 14 && !a(v0Var, v0VarArr2[i7]); i7++) {
        }
    }

    private static boolean a(v0 v0Var, v0 v0Var2) {
        if (v0Var2 == null || !v0Var2.g() || v0Var2.a() != v0Var.a()) {
            return false;
        }
        v0Var.b(v0Var2.c());
        return true;
    }

    void a(z zVar) {
        this.c = zVar;
    }

    void a(int i, t1 t1Var) {
        this.b[i] = t1Var;
    }

    t1 a(int i) {
        return this.b[i];
    }
}
