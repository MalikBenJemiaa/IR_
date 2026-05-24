package com.huawei.hms.scankit.p;

/* JADX INFO: compiled from: GenericGFPoly.java */
/* JADX INFO: loaded from: classes4.dex */
final class a3 {
    private final z2 a;
    private final int[] b;

    a3(z2 z2Var, int[] iArr) {
        if (iArr.length == 0) {
            throw new IllegalArgumentException();
        }
        this.a = z2Var;
        int length = iArr.length;
        int i = 1;
        if (length <= 1 || iArr[0] != 0) {
            this.b = iArr;
            return;
        }
        while (i < length && iArr[i] == 0) {
            i++;
        }
        if (i == length) {
            this.b = new int[]{0};
            return;
        }
        int i2 = length - i;
        int[] iArr2 = new int[i2];
        this.b = iArr2;
        System.arraycopy(iArr, i, iArr2, 0, i2);
    }

    int[] a() {
        return this.b;
    }

    int b() {
        return this.b.length - 1;
    }

    boolean c() {
        return this.b[0] == 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(b() * 8);
        for (int iB = b(); iB >= 0; iB--) {
            int iB2 = b(iB);
            if (iB2 != 0) {
                if (iB2 < 0) {
                    sb.append(" - ");
                    iB2 = -iB2;
                } else if (sb.length() > 0) {
                    sb.append(" + ");
                }
                if (iB == 0 || iB2 != 1) {
                    int iC = this.a.c(iB2);
                    if (iC == 0) {
                        sb.append('1');
                    } else if (iC == 1) {
                        sb.append('a');
                    } else {
                        sb.append("a^");
                        sb.append(iC);
                    }
                }
                if (iB != 0) {
                    if (iB == 1) {
                        sb.append('x');
                    } else {
                        sb.append("x^");
                        sb.append(iB);
                    }
                }
            }
        }
        return sb.toString();
    }

    int a(int i) {
        if (i == 0) {
            return b(0);
        }
        if (i == 1) {
            int iA = 0;
            for (int i2 : this.b) {
                iA = z2.a(iA, i2);
            }
            return iA;
        }
        int[] iArr = this.b;
        int iA2 = iArr[0];
        int length = iArr.length;
        for (int i3 = 1; i3 < length; i3++) {
            iA2 = z2.a(this.a.c(i, iA2), this.b[i3]);
        }
        return iA2;
    }

    int b(int i) {
        return this.b[(r0.length - 1) - i];
    }

    a3 c(a3 a3Var) {
        if (!this.a.equals(a3Var.a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        }
        if (c() || a3Var.c()) {
            return this.a.d();
        }
        int[] iArr = this.b;
        int length = iArr.length;
        int[] iArr2 = a3Var.b;
        int length2 = iArr2.length;
        int[] iArr3 = new int[(length + length2) - 1];
        for (int i = 0; i < length; i++) {
            int i2 = iArr[i];
            for (int i3 = 0; i3 < length2; i3++) {
                int i4 = i + i3;
                iArr3[i4] = z2.a(iArr3[i4], this.a.c(i2, iArr2[i3]));
            }
        }
        return new a3(this.a, iArr3);
    }

    a3[] b(a3 a3Var) {
        if (this.a.equals(a3Var.a)) {
            if (!a3Var.c()) {
                a3 a3VarD = this.a.d();
                int iB = this.a.b(a3Var.b(a3Var.b()));
                a3 a3VarA = this;
                while (a3VarA.b() >= a3Var.b() && !a3VarA.c()) {
                    int iB2 = a3VarA.b() - a3Var.b();
                    int iC = this.a.c(a3VarA.b(a3VarA.b()), iB);
                    a3 a3VarA2 = a3Var.a(iB2, iC);
                    a3VarD = a3VarD.a(this.a.b(iB2, iC));
                    a3VarA = a3VarA.a(a3VarA2);
                }
                return new a3[]{a3VarD, a3VarA};
            }
            throw new IllegalArgumentException("Divide by 0");
        }
        throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
    }

    a3 a(a3 a3Var) {
        if (this.a.equals(a3Var.a)) {
            if (c()) {
                return a3Var;
            }
            if (a3Var.c()) {
                return this;
            }
            int[] iArr = this.b;
            int[] iArr2 = a3Var.b;
            if (iArr.length <= iArr2.length) {
                iArr = iArr2;
                iArr2 = iArr;
            }
            int[] iArr3 = new int[iArr.length];
            int length = iArr.length - iArr2.length;
            System.arraycopy(iArr, 0, iArr3, 0, length);
            for (int i = length; i < iArr.length; i++) {
                iArr3[i] = z2.a(iArr2[i - length], iArr[i]);
            }
            return new a3(this.a, iArr3);
        }
        throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
    }

    a3 c(int i) {
        if (i == 0) {
            return this.a.d();
        }
        if (i == 1) {
            return this;
        }
        int length = this.b.length;
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = this.a.c(this.b[i2], i);
        }
        return new a3(this.a, iArr);
    }

    a3 a(int i, int i2) {
        if (i < 0) {
            throw new IllegalArgumentException();
        }
        if (i2 == 0) {
            return this.a.d();
        }
        int length = this.b.length;
        int[] iArr = new int[i + length];
        for (int i3 = 0; i3 < length; i3++) {
            iArr[i3] = this.a.c(this.b[i3], i2);
        }
        return new a3(this.a, iArr);
    }
}
