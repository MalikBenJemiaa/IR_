package com.huawei.hms.scankit.p;

/* JADX INFO: compiled from: MaskUtil.java */
/* JADX INFO: loaded from: classes4.dex */
final class b4 {
    static int a(a0 a0Var) {
        return a(a0Var, true) + a(a0Var, false);
    }

    static int b(a0 a0Var) {
        byte[][] bArrA = a0Var.a();
        int iC = a0Var.c();
        int iB = a0Var.b();
        int i = 0;
        for (int i2 = 0; i2 < iB - 1; i2++) {
            byte[] bArr = bArrA[i2];
            int i3 = 0;
            while (i3 < iC - 1) {
                byte b = bArr[i3];
                int i4 = i3 + 1;
                if (b == bArr[i4]) {
                    byte[] bArr2 = bArrA[i2 + 1];
                    if (b == bArr2[i3] && b == bArr2[i4]) {
                        i++;
                    }
                }
                i3 = i4;
            }
        }
        return i * 3;
    }

    static int c(a0 a0Var) {
        byte[][] bArrA = a0Var.a();
        int iC = a0Var.c();
        int iB = a0Var.b();
        int i = 0;
        for (int i2 = 0; i2 < iB; i2++) {
            for (int i3 = 0; i3 < iC; i3++) {
                byte[] bArr = bArrA[i2];
                int i4 = i3 + 6;
                if (i4 < iC && bArr[i3] == 1 && bArr[i3 + 1] == 0 && bArr[i3 + 2] == 1 && bArr[i3 + 3] == 1 && bArr[i3 + 4] == 1 && bArr[i3 + 5] == 0 && bArr[i4] == 1 && (a(bArr, i3 - 4, i3) || a(bArr, i3 + 7, i3 + 11))) {
                    i++;
                }
                int i5 = i2 + 6;
                if (i5 < iB && bArrA[i2][i3] == 1 && bArrA[i2 + 1][i3] == 0 && bArrA[i2 + 2][i3] == 1 && bArrA[i2 + 3][i3] == 1 && bArrA[i2 + 4][i3] == 1 && bArrA[i2 + 5][i3] == 0 && bArrA[i5][i3] == 1 && (a(bArrA, i3, i2 - 4, i2) || a(bArrA, i3, i2 + 7, i2 + 11))) {
                    i++;
                }
            }
        }
        return i * 40;
    }

    static int d(a0 a0Var) {
        byte[][] bArrA = a0Var.a();
        int iC = a0Var.c();
        int iB = a0Var.b();
        int i = 0;
        for (int i2 = 0; i2 < iB; i2++) {
            byte[] bArr = bArrA[i2];
            for (int i3 = 0; i3 < iC; i3++) {
                if (bArr[i3] == 1) {
                    i++;
                }
            }
        }
        int iB2 = a0Var.b() * a0Var.c();
        return ((Math.abs((i * 2) - iB2) * 10) / iB2) * 10;
    }

    private static boolean a(byte[] bArr, int i, int i2) {
        int iMin = Math.min(i2, bArr.length);
        for (int iMax = Math.max(i, 0); iMax < iMin; iMax++) {
            if (bArr[iMax] == 1) {
                return false;
            }
        }
        return true;
    }

    private static boolean a(byte[][] bArr, int i, int i2, int i3) {
        int iMin = Math.min(i3, bArr.length);
        for (int iMax = Math.max(i2, 0); iMax < iMin; iMax++) {
            if (iMax < bArr.length && i < bArr[0].length && bArr[iMax][i] == 1) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0032 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0033 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static boolean a(int r2, int r3, int r4) {
        /*
            java.lang.String r0 = "Invalid mask pattern: "
            r1 = 1
            switch(r2) {
                case 0: goto L2d;
                case 1: goto L2e;
                case 2: goto L2a;
                case 3: goto L26;
                case 4: goto L21;
                case 5: goto L1a;
                case 6: goto L12;
                case 7: goto L9;
                default: goto L6;
            }
        L6:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            goto L35
        L9:
            int r2 = r4 * r3
            int r2 = r2 % 3
            int r4 = r4 + r3
            r3 = r4 & 1
            int r2 = r2 + r3
            goto L18
        L12:
            int r4 = r4 * r3
            r2 = r4 & 1
            int r4 = r4 % 3
            int r2 = r2 + r4
        L18:
            r2 = r2 & r1
            goto L30
        L1a:
            int r4 = r4 * r3
            r2 = r4 & 1
            int r4 = r4 % 3
            int r2 = r2 + r4
            goto L30
        L21:
            int r4 = r4 / 2
            int r3 = r3 / 3
            goto L2d
        L26:
            int r4 = r4 + r3
            int r2 = r4 % 3
            goto L30
        L2a:
            int r2 = r3 % 3
            goto L30
        L2d:
            int r4 = r4 + r3
        L2e:
            r2 = r4 & 1
        L30:
            if (r2 != 0) goto L33
            return r1
        L33:
            r2 = 0
            return r2
        L35:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r0)
            java.lang.StringBuilder r2 = r4.append(r2)
            java.lang.String r2 = r2.toString()
            r3.<init>(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.scankit.p.b4.a(int, int, int):boolean");
    }

    private static int a(a0 a0Var, boolean z) {
        int iB = z ? a0Var.b() : a0Var.c();
        int iC = z ? a0Var.c() : a0Var.b();
        byte[][] bArrA = a0Var.a();
        int i = 0;
        for (int i2 = 0; i2 < iB; i2++) {
            byte b = -1;
            int i3 = 0;
            for (int i4 = 0; i4 < iC; i4++) {
                byte b2 = z ? bArrA[i2][i4] : bArrA[i4][i2];
                if (b2 == b) {
                    i3++;
                } else {
                    if (i3 >= 5) {
                        i += i3 - 2;
                    }
                    i3 = 1;
                    b = b2;
                }
            }
            if (i3 >= 5) {
                i += i3 - 2;
            }
        }
        return i;
    }
}
