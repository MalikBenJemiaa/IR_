package com.huawei.hms.scankit.p;

import java.util.List;

/* JADX INFO: compiled from: Util.java */
/* JADX INFO: loaded from: classes4.dex */
public class b7 {
    public static List<z5> a(List<z5> list) {
        for (int i = 0; i < list.size() - 1; i++) {
            for (int size = list.size() - 1; size > i; size--) {
                if (list.get(i).k().equals(list.get(size).k()) && a(r2.j(), r3.j()) > 0.5d) {
                    list.remove(size);
                }
            }
        }
        return list;
    }

    public static float a(b6[] b6VarArr, b6[] b6VarArr2) {
        float fB = Float.MIN_VALUE;
        float fB2 = Float.MAX_VALUE;
        float fB3 = Float.MIN_VALUE;
        float fC = Float.MIN_VALUE;
        float fB4 = Float.MAX_VALUE;
        float fC2 = Float.MAX_VALUE;
        for (b6 b6Var : b6VarArr) {
            if (b6Var.b() > fB3) {
                fB3 = b6Var.b();
            }
            if (b6Var.b() < fB4) {
                fB4 = b6Var.b();
            }
            if (b6Var.c() > fC) {
                fC = b6Var.c();
            }
            if (b6Var.c() < fC2) {
                fC2 = b6Var.c();
            }
        }
        float fC3 = Float.MIN_VALUE;
        float fC4 = Float.MAX_VALUE;
        for (b6 b6Var2 : b6VarArr2) {
            if (b6Var2.b() > fB) {
                fB = b6Var2.b();
            }
            if (b6Var2.b() < fB2) {
                fB2 = b6Var2.b();
            }
            if (b6Var2.c() > fC3) {
                fC3 = b6Var2.c();
            }
            if (b6Var2.c() < fC4) {
                fC4 = b6Var2.c();
            }
        }
        float f = (fB < fB3 ? fB : fB3) - (fB2 > fB4 ? fB2 : fB4);
        float f2 = (fC3 < fC ? fC3 : fC) - (fC4 > fC2 ? fC4 : fC2);
        if (f < 0.0f) {
            f = 0.0f;
        }
        if (f2 < 0.0f) {
            f2 = 0.0f;
        }
        float f3 = f * f2;
        return f3 / ((((fB3 - fB4) * (fC - fC2)) + ((fB - fB2) * (fC3 - fC4))) - f3);
    }
}
