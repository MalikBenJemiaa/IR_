package com.huawei.hms.scankit.p;

import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import java.util.Map;

/* JADX INFO: compiled from: QRCodeReader.java */
/* JADX INFO: loaded from: classes4.dex */
public class r5 implements v5 {
    private final o1 a = new o1();

    public static void a(z3 z3Var) {
        int iA = z3Var.a();
        if (iA == z3Var.c() && iA == 805) {
            c3.v[0] = true;
        }
    }

    public static void a(z3 z3Var, z5 z5Var) {
        boolean z;
        int iA = z3Var.a();
        int iC = z3Var.c();
        while (true) {
            if (c3.w.size() == 0) {
                z = false;
                break;
            }
            int iIntValue = c3.w.pop().intValue();
            if (iIntValue != 0 && iA % iIntValue == 0) {
                z = true;
                break;
            }
        }
        if (iA != iC || !z || z5Var == null || z5Var.j() == null) {
            return;
        }
        float fMin = Math.min(Math.min(z5Var.j()[0].b(), z5Var.j()[1].b()), z5Var.j()[2].b());
        if ((Math.max(Math.max(z5Var.j()[0].b(), z5Var.j()[1].b()), z5Var.j()[2].b()) - fMin) * (Math.max(Math.max(z5Var.j()[0].c(), z5Var.j()[1].c()), z5Var.j()[2].c()) - Math.min(Math.min(z5Var.j()[0].c(), z5Var.j()[1].c()), z5Var.j()[2].c())) > ((double) (iA * iC)) * 0.8d) {
            c3.v[1] = true;
        }
    }

    @Override // com.huawei.hms.scankit.p.v5
    public final z5 a(p pVar, Map<g1, ?> map) throws a {
        p1 p1VarA;
        boolean z = true;
        c3.j++;
        try {
            a2 a2VarA = new y1(pVar.b()).a(map);
            boolean z2 = a(a2VarA) > 0;
            try {
                p1VarA = this.a.a(a2VarA.a(), map);
                z = false;
            } catch (Exception unused) {
                p1VarA = null;
            }
            if (z && z2) {
                return new z5(null, null, a2VarA.b(), BarcodeFormat.QR_CODE);
            }
            if (z) {
                throw a.a();
            }
            if (p1VarA == null) {
                return null;
            }
            b6[] b6VarArrD = a2VarA.d();
            if (p1VarA.b() instanceof q5) {
                ((q5) p1VarA.b()).a(b6VarArrD);
            }
            z5 z5Var = new z5(p1VarA.d(), p1VarA.c(), b6VarArrD, BarcodeFormat.QR_CODE);
            z5Var.b(a2VarA.b());
            return z5Var;
        } catch (a unused2) {
            throw a.a();
        }
    }

    private int a(a2 a2Var) {
        c3.i = a2Var.c();
        s sVarA = a2Var.a();
        int[] iArr = {3, sVarA.e() - 4, 3};
        int[] iArr2 = {3, 3, sVarA.c() - 4};
        int i = 0;
        for (int i2 = 0; i2 < 3; i2++) {
            if (a(sVarA, iArr[i2], iArr2[i2])) {
                i++;
            }
        }
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [boolean, int] */
    private boolean a(s sVar, int i, int i2) {
        if (sVar != null && sVar.c() >= 21 && sVar.e() >= 21) {
            ?? B = sVar.b(i, i2);
            int i3 = B;
            if (sVar.b(i + 1, i2)) {
                i3 = B + 1;
            }
            int i4 = i3;
            if (!sVar.b(i + 2, i2)) {
                i4 = i3 + 1;
            }
            int i5 = i4;
            if (sVar.b(i + 3, i2)) {
                i5 = i4 + 1;
            }
            int i6 = i5;
            if (sVar.b(i - 1, i2)) {
                i6 = i5 + 1;
            }
            int i7 = i6;
            if (!sVar.b(i - 2, i2)) {
                i7 = i6 + 1;
            }
            int i8 = i7;
            if (sVar.b(i - 3, i2)) {
                i8 = i7 + 1;
            }
            int i9 = i8;
            if (sVar.b(i, i2 + 1)) {
                i9 = i8 + 1;
            }
            int i10 = i9;
            if (!sVar.b(i, i2 + 2)) {
                i10 = i9 + 1;
            }
            int i11 = i10;
            if (sVar.b(i, i2 + 3)) {
                i11 = i10 + 1;
            }
            int i12 = i11;
            if (sVar.b(i, i2 - 1)) {
                i12 = i11 + 1;
            }
            int i13 = i12;
            if (!sVar.b(i, i2 - 2)) {
                i13 = i12 + 1;
            }
            int i14 = i13;
            if (sVar.b(i, i2 - 3)) {
                i14 = i13 + 1;
            }
            if (i14 > 10) {
                return true;
            }
        }
        return false;
    }
}
