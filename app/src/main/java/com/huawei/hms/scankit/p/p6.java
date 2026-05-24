package com.huawei.hms.scankit.p;

import java.util.HashMap;

/* JADX INFO: compiled from: ToneMapping.java */
/* JADX INFO: loaded from: classes4.dex */
public class p6 {
    private static float a = 2.51f;
    private static float b = 0.03f;
    private static float c = 2.43f;
    private static float d = 0.59f;
    private static float e = 0.14f;
    private static HashMap<Integer, Integer> f = new HashMap<>(255);

    private static int a(int i, float f2) {
        if (f.containsKey(Integer.valueOf(i))) {
            return f.get(Integer.valueOf(i)).intValue();
        }
        float f3 = i / f2;
        int i2 = (int) ((f2 * (((a * f3) + b) * f3)) / ((f3 * ((c * f3) + d)) + e));
        f.put(Integer.valueOf(i), Integer.valueOf(i2));
        return i2;
    }

    public static z3 b(z3 z3Var) {
        int iA = a(z3Var);
        int iC = z3Var.c();
        int iA2 = z3Var.a();
        byte[] bArrB = z3Var.b();
        byte[] bArr = new byte[iA2 * iC];
        for (int i = 0; i < iA2; i++) {
            for (int i2 = 0; i2 < iC; i2++) {
                int i3 = (i * iC) + i2;
                bArr[i3] = (byte) (a(bArrB[i3] & 255, iA) & 255);
            }
        }
        f = new HashMap<>(255);
        return new m5(bArr, iC, iA2, 0, 0, iC, iA2, false);
    }

    private static int a(z3 z3Var) {
        byte[] bArrB = z3Var.b();
        if (bArrB == null) {
            return 1;
        }
        int iC = z3Var.c();
        int iA = z3Var.a();
        long j = 0;
        for (int i = iA / 4; i < (iA * 3) / 4; i++) {
            for (int i2 = iC / 4; i2 < (iC * 3) / 4; i2++) {
                j += (long) (bArrB[(i * iC) + i2] & 255);
            }
        }
        return (int) ((j / ((long) bArrB.length)) * 4);
    }
}
