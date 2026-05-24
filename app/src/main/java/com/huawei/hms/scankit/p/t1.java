package com.huawei.hms.scankit.p;

import java.util.Formatter;

/* JADX INFO: compiled from: DetectionResultColumn.java */
/* JADX INFO: loaded from: classes4.dex */
class t1 {
    private final z a;
    private final v0[] b;

    t1(z zVar) {
        this.a = new z(zVar);
        this.b = new v0[(zVar.d() - zVar.f()) + 1];
    }

    final void a(int i, v0 v0Var) {
        this.b[c(i)] = v0Var;
    }

    final v0 b(int i) {
        v0 v0Var;
        v0 v0Var2;
        v0 v0VarA = a(i);
        if (v0VarA != null) {
            return v0VarA;
        }
        for (int i2 = 1; i2 < 5; i2++) {
            int iC = c(i) - i2;
            if (iC >= 0 && (v0Var2 = this.b[iC]) != null) {
                return v0Var2;
            }
            int iC2 = c(i) + i2;
            v0[] v0VarArr = this.b;
            if (iC2 < v0VarArr.length && (v0Var = v0VarArr[iC2]) != null) {
                return v0Var;
            }
        }
        return null;
    }

    final int c(int i) {
        return i - this.a.f();
    }

    public String toString() {
        Formatter formatter = new Formatter();
        try {
            int i = 0;
            for (v0 v0Var : this.b) {
                if (v0Var == null) {
                    formatter.format("%3d:    |   %n", Integer.valueOf(i));
                    i++;
                } else {
                    formatter.format("%3d: %3d|%3d%n", Integer.valueOf(i), Integer.valueOf(v0Var.c()), Integer.valueOf(v0Var.e()));
                    i++;
                }
            }
            String string = formatter.toString();
            formatter.close();
            return string;
        } catch (Throwable th) {
            try {
                formatter.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    final v0 a(int i) {
        return this.b[c(i)];
    }

    final z a() {
        return this.a;
    }

    final v0[] b() {
        return this.b;
    }
}
