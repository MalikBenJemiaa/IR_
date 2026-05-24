package com.huawei.hms.scankit.p;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: compiled from: PDF417ScanningDecoder.java */
/* JADX INFO: loaded from: classes4.dex */
public final class b5 {
    private static final r2 a = new r2();

    public static p1 a(s sVar, b6 b6Var, b6 b6Var2, b6 b6Var3, b6 b6Var4, int i, int i2, Map<g1, ?> map) throws a {
        u1 u1VarA;
        z zVar;
        int i3;
        int i4;
        u1 u1Var;
        s sVar2;
        s1 s1VarB;
        z zVar2 = new z(sVar, b6Var, b6Var2, b6Var3, b6Var4);
        b6 b6Var5 = b6Var;
        u1 u1Var2 = null;
        z zVarI = zVar2;
        boolean z = true;
        u1 u1VarA2 = null;
        while (true) {
            if (b6Var5 != null) {
                zVar = zVarI;
                i3 = i;
                i4 = i2;
                u1VarA = a(sVar, zVar, b6Var5, true, i3, i4);
            } else {
                z zVar3 = zVarI;
                u1VarA = u1Var2;
                zVar = zVar3;
                i3 = i;
                i4 = i2;
            }
            b6 b6Var6 = b6Var5;
            u1Var = u1VarA;
            if (b6Var3 != null) {
                u1VarA2 = a(sVar, zVar, b6Var3, false, i3, i4);
            }
            b6Var5 = b6Var6;
            i2 = i4;
            i = i3;
            sVar2 = sVar;
            s1VarB = b(u1Var, u1VarA2);
            if (s1VarB == null) {
                throw a.a();
            }
            zVarI = s1VarB.i();
            if (!z || zVarI == null || (zVarI.f() >= zVar.f() && zVarI.d() <= zVar.d())) {
                break;
            }
            sVar = sVar2;
            u1Var2 = u1Var;
            z = false;
        }
        s1VarB.a(zVar);
        int iF = s1VarB.f() + 1;
        s1VarB.a(0, u1Var);
        s1VarB.a(iF, u1VarA2);
        a(s1VarB, u1Var, zVar, iF, sVar2, i, i2);
        return a(s1VarB, map);
    }

    private static boolean a(int i, int i2, int i3) {
        return i2 + (-2) <= i && i <= i3 + 2;
    }

    private static s1 b(u1 u1Var, u1 u1Var2) throws a {
        k kVarA;
        if ((u1Var == null && u1Var2 == null) || (kVarA = a(u1Var, u1Var2)) == null) {
            return null;
        }
        return new s1(kVarA, z.a(a(u1Var), a(u1Var2)));
    }

    private static int c(int i) {
        return 2 << i;
    }

    private static int b(int[] iArr) {
        int iMax = -1;
        for (int i : iArr) {
            iMax = Math.max(iMax, i);
        }
        return iMax;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static int[] b(com.huawei.hms.scankit.p.s r7, int r8, int r9, boolean r10, int r11, int r12) {
        /*
            r0 = 8
            int[] r1 = new int[r0]
            r2 = 1
            if (r10 == 0) goto L9
            r3 = r2
            goto La
        L9:
            r3 = -1
        La:
            r4 = 0
            r5 = r10
        Lc:
            if (r10 == 0) goto L11
            if (r11 >= r9) goto L27
            goto L13
        L11:
            if (r11 < r8) goto L27
        L13:
            if (r4 >= r0) goto L27
            boolean r6 = r7.b(r11, r12)
            if (r6 != r5) goto L22
            r6 = r1[r4]
            int r6 = r6 + r2
            r1[r4] = r6
            int r11 = r11 + r3
            goto Lc
        L22:
            int r4 = r4 + 1
            r5 = r5 ^ 1
            goto Lc
        L27:
            if (r4 == r0) goto L34
            if (r10 == 0) goto L2c
            r8 = r9
        L2c:
            if (r11 != r8) goto L32
            r7 = 7
            if (r4 != r7) goto L32
            goto L34
        L32:
            r7 = 0
            return r7
        L34:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.scankit.p.b5.b(com.huawei.hms.scankit.p.s, int, int, boolean, int, int):int[]");
    }

    private static int b(int i) {
        return a(a(i));
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008f A[PHI: r16 r17
  0x008f: PHI (r16v1 int) = (r16v0 int), (r16v3 int) binds: [B:32:0x005a, B:35:0x0076] A[DONT_GENERATE, DONT_INLINE]
  0x008f: PHI (r17v1 int) = (r17v0 int), (r17v3 int) binds: [B:32:0x005a, B:35:0x0076] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(com.huawei.hms.scankit.p.s1 r18, com.huawei.hms.scankit.p.u1 r19, com.huawei.hms.scankit.p.z r20, int r21, com.huawei.hms.scankit.p.s r22, int r23, int r24) {
        /*
            r0 = r18
            r1 = r20
            r2 = r21
            r3 = 0
            r4 = 1
            if (r19 == 0) goto Lc
            r8 = r4
            goto Ld
        Lc:
            r8 = r3
        Ld:
            r5 = r23
            r6 = r24
            r13 = r4
        L12:
            if (r13 > r2) goto L9c
            if (r8 == 0) goto L18
            r14 = r13
            goto L1b
        L18:
            int r7 = r2 - r13
            r14 = r7
        L1b:
            com.huawei.hms.scankit.p.t1 r7 = r0.a(r14)
            if (r7 == 0) goto L23
            goto L98
        L23:
            if (r14 == 0) goto L2f
            if (r14 != r2) goto L28
            goto L2f
        L28:
            com.huawei.hms.scankit.p.t1 r7 = new com.huawei.hms.scankit.p.t1
            r7.<init>(r1)
        L2d:
            r15 = r7
            goto L3a
        L2f:
            com.huawei.hms.scankit.p.u1 r7 = new com.huawei.hms.scankit.p.u1
            if (r14 != 0) goto L35
            r9 = r4
            goto L36
        L35:
            r9 = r3
        L36:
            r7.<init>(r1, r9)
            goto L2d
        L3a:
            r0.a(r14, r15)
            int r7 = r1.f()
            r9 = -1
            r11 = r5
            r12 = r6
            r10 = r7
            r5 = r9
        L46:
            int r6 = r1.d()
            if (r10 > r6) goto L96
            int r6 = a(r0, r14, r10, r8)
            if (r6 < 0) goto L58
            int r7 = r1.c()
            if (r6 <= r7) goto L60
        L58:
            if (r5 != r9) goto L5f
            r16 = r5
            r17 = r9
            goto L8f
        L5f:
            r6 = r5
        L60:
            int r7 = r1.e()
            r16 = r9
            r9 = r6
            r6 = r7
            int r7 = r1.c()
            r17 = r16
            r16 = r5
            r5 = r22
            com.huawei.hms.scankit.p.v0 r6 = a(r5, r6, r7, r8, r9, r10, r11, r12)
            if (r6 == 0) goto L8f
            r15.a(r10, r6)
            int r5 = r6.f()
            int r5 = java.lang.Math.min(r11, r5)
            int r6 = r6.f()
            int r6 = java.lang.Math.max(r12, r6)
            r11 = r5
            r12 = r6
            r5 = r9
            goto L91
        L8f:
            r5 = r16
        L91:
            int r10 = r10 + 1
            r9 = r17
            goto L46
        L96:
            r5 = r11
            r6 = r12
        L98:
            int r13 = r13 + 1
            goto L12
        L9c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.scankit.p.b5.a(com.huawei.hms.scankit.p.s1, com.huawei.hms.scankit.p.u1, com.huawei.hms.scankit.p.z, int, com.huawei.hms.scankit.p.s, int, int):void");
    }

    private static z a(u1 u1Var) throws a {
        int[] iArrD;
        if (u1Var == null || (iArrD = u1Var.d()) == null) {
            return null;
        }
        int iB = b(iArrD);
        int i = 0;
        int i2 = 0;
        for (int i3 : iArrD) {
            i2 += iB - i3;
            if (i3 > 0) {
                break;
            }
        }
        v0[] v0VarArrB = u1Var.b();
        for (int i4 = 0; i2 > 0 && v0VarArrB[i4] == null; i4++) {
            i2--;
        }
        for (int length = iArrD.length - 1; length >= 0; length--) {
            int i5 = iArrD[length];
            i += iB - i5;
            if (i5 > 0) {
                break;
            }
        }
        for (int length2 = v0VarArrB.length - 1; i > 0 && v0VarArrB[length2] == null; length2--) {
            i--;
        }
        return u1Var.a().a(i2, i, u1Var.e());
    }

    private static k a(u1 u1Var, u1 u1Var2) throws a {
        k kVarC;
        k kVarC2;
        if (u1Var == null || (kVarC = u1Var.c()) == null) {
            if (u1Var2 == null) {
                return null;
            }
            return u1Var2.c();
        }
        if (u1Var2 == null || (kVarC2 = u1Var2.c()) == null || kVarC.a() == kVarC2.a() || kVarC.b() == kVarC2.b() || kVarC.c() == kVarC2.c()) {
            return kVarC;
        }
        return null;
    }

    private static u1 a(s sVar, z zVar, b6 b6Var, boolean z, int i, int i2) {
        int iB;
        u1 u1Var = new u1(zVar, z);
        int i3 = 0;
        while (i3 < 2) {
            int i4 = i3 == 0 ? 1 : -1;
            int iB2 = (int) b6Var.b();
            for (int iC = (int) b6Var.c(); iC <= zVar.d() && iC >= zVar.f(); iC += i4) {
                v0 v0VarA = a(sVar, 0, sVar.e(), z, iB2, iC, i, i2);
                if (v0VarA != null) {
                    u1Var.a(iC, v0VarA);
                    if (z) {
                        iB = v0VarA.d();
                    } else {
                        iB = v0VarA.b();
                    }
                    iB2 = iB;
                }
            }
            i3++;
        }
        return u1Var;
    }

    private static void a(s1 s1Var, m[][] mVarArr) throws a {
        m mVar = mVarArr[0][1];
        int[] iArrA = mVar.a();
        int iF = (s1Var.f() * s1Var.h()) - c(s1Var.g());
        if (iArrA.length != 0) {
            if (iArrA[0] != iF) {
                mVar.a(iF);
            }
        } else {
            if (iF >= 1 && iF <= 928) {
                mVar.a(iF);
                return;
            }
            throw a.a();
        }
    }

    private static p1 a(s1 s1Var, Map<g1, ?> map) throws a {
        m[][] mVarArrA = a(s1Var);
        a(s1Var, mVarArrA);
        ArrayList arrayList = new ArrayList();
        int[] iArr = new int[s1Var.h() * s1Var.f()];
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (int i = 0; i < s1Var.h(); i++) {
            int i2 = 0;
            while (i2 < s1Var.f()) {
                int i3 = i2 + 1;
                int[] iArrA = mVarArrA[i][i3].a();
                int iF = (s1Var.f() * i) + i2;
                if (iArrA.length == 0) {
                    arrayList.add(Integer.valueOf(iF));
                } else if (iArrA.length == 1) {
                    iArr[iF] = iArrA[0];
                } else {
                    arrayList3.add(Integer.valueOf(iF));
                    arrayList2.add(iArrA);
                }
                i2 = i3;
            }
        }
        int size = arrayList2.size();
        int[][] iArr2 = new int[size][];
        for (int i4 = 0; i4 < size; i4++) {
            iArr2[i4] = (int[]) arrayList2.get(i4);
        }
        return a(s1Var.g(), iArr, v4.a(arrayList), v4.a(arrayList3), iArr2, map);
    }

    private static p1 a(int i, int[] iArr, int[] iArr2, int[] iArr3, int[][] iArr4, Map<g1, ?> map) throws a {
        int length = iArr3.length;
        int[] iArr5 = new int[length];
        int i2 = 100;
        while (true) {
            int i3 = i2 - 1;
            if (i2 > 0) {
                for (int i4 = 0; i4 < length; i4++) {
                    iArr[iArr3[i4]] = iArr4[i4][iArr5[i4]];
                }
                try {
                    return a(iArr, i, iArr2, map);
                } catch (a unused) {
                    if (length == 0) {
                        throw a.a();
                    }
                    int i5 = 0;
                    while (true) {
                        if (i5 >= length) {
                            break;
                        }
                        int i6 = iArr5[i5];
                        if (i6 < iArr4[i5].length - 1) {
                            iArr5[i5] = i6 + 1;
                            break;
                        }
                        iArr5[i5] = 0;
                        if (i5 == length - 1) {
                            throw a.a();
                        }
                        i5++;
                    }
                    i2 = i3;
                }
            } else {
                throw a.a();
            }
        }
    }

    private static m[][] a(s1 s1Var) throws a {
        int iC;
        m[][] mVarArr = (m[][]) Array.newInstance((Class<?>) m.class, s1Var.h(), s1Var.f() + 2);
        for (m[] mVarArr2 : mVarArr) {
            int i = 0;
            while (true) {
                if (i < mVarArr2.length) {
                    mVarArr2[i] = new m();
                    i++;
                }
            }
        }
        int i2 = 0;
        for (t1 t1Var : s1Var.j()) {
            if (t1Var != null) {
                for (v0 v0Var : t1Var.b()) {
                    if (v0Var != null && (iC = v0Var.c()) >= 0 && iC < mVarArr.length) {
                        mVarArr[iC][i2].a(v0Var.e());
                    }
                }
            }
            i2++;
        }
        return mVarArr;
    }

    private static boolean a(s1 s1Var, int i) {
        return i >= 0 && i <= s1Var.f() + 1;
    }

    private static int a(s1 s1Var, int i, int i2, boolean z) {
        int i3 = z ? 1 : -1;
        int i4 = i - i3;
        v0 v0VarA = a(s1Var, i4) ? s1Var.a(i4).a(i2) : null;
        if (v0VarA != null) {
            return z ? v0VarA.b() : v0VarA.d();
        }
        v0 v0VarB = s1Var.a(i).b(i2);
        if (v0VarB != null) {
            return z ? v0VarB.d() : v0VarB.b();
        }
        if (a(s1Var, i4)) {
            v0VarB = s1Var.a(i4).b(i2);
        }
        if (v0VarB != null) {
            return z ? v0VarB.b() : v0VarB.d();
        }
        int i5 = 0;
        while (true) {
            i -= i3;
            if (!a(s1Var, i)) {
                return z ? s1Var.i().e() : s1Var.i().c();
            }
            for (v0 v0Var : s1Var.a(i).b()) {
                if (v0Var != null) {
                    return (z ? v0Var.b() : v0Var.d()) + (i3 * i5 * (v0Var.b() - v0Var.d()));
                }
            }
            i5++;
        }
    }

    private static v0 a(s sVar, int i, int i2, boolean z, int i3, int i4, int i5, int i6) {
        int i7;
        int iD;
        int iA;
        int iA2 = a(sVar, i, i2, z, i3, i4);
        int[] iArrB = b(sVar, i, i2, z, iA2, i4);
        if (iArrB == null) {
            return null;
        }
        int iA3 = c4.a(iArrB);
        if (z) {
            i7 = iA2 + iA3;
        } else {
            for (int i8 = 0; i8 < iArrB.length / 2; i8++) {
                int i9 = iArrB[i8];
                iArrB[i8] = iArrB[(iArrB.length - 1) - i8];
                iArrB[(iArrB.length - 1) - i8] = i9;
            }
            iA2 -= iA3;
            i7 = iA2;
        }
        if (a(iA3, i5, i6) && (iA = v4.a((iD = u4.d(iArrB)))) != -1) {
            return new v0(iA2, i7, b(iD), iA);
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0022, code lost:
    
        r0 = -r0;
        r8 = !r8;
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0022, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0022, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0022, code lost:
    
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static int a(com.huawei.hms.scankit.p.s r5, int r6, int r7, boolean r8, int r9, int r10) {
        /*
            if (r8 == 0) goto L4
            r0 = -1
            goto L5
        L4:
            r0 = 1
        L5:
            r1 = 0
            r2 = r9
        L7:
            r3 = 2
            if (r1 >= r3) goto L28
        La:
            if (r8 == 0) goto Lf
            if (r2 < r6) goto L22
            goto L11
        Lf:
            if (r2 >= r7) goto L22
        L11:
            boolean r4 = r5.b(r2, r10)
            if (r8 != r4) goto L22
            int r4 = r9 - r2
            int r4 = java.lang.Math.abs(r4)
            if (r4 <= r3) goto L20
            return r9
        L20:
            int r2 = r2 + r0
            goto La
        L22:
            int r0 = -r0
            r8 = r8 ^ 1
            int r1 = r1 + 1
            goto L7
        L28:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.scankit.p.b5.a(com.huawei.hms.scankit.p.s, int, int, boolean, int, int):int");
    }

    private static p1 a(int[] iArr, int i, int[] iArr2, Map<g1, ?> map) throws a {
        if (iArr.length != 0) {
            int i2 = 1 << (i + 1);
            int iA = a(iArr, iArr2, i2);
            a(iArr, i2);
            p1 p1VarA = k1.a(iArr, String.valueOf(i), map);
            p1VarA.b(Integer.valueOf(iA));
            p1VarA.a(Integer.valueOf(iArr2.length));
            return p1VarA;
        }
        throw a.a();
    }

    private static int a(int[] iArr, int[] iArr2, int i) throws a {
        if ((iArr2 == null || iArr2.length <= (i / 2) + 3) && i >= 0 && i <= 512) {
            return a.a(iArr, i, iArr2);
        }
        throw a.a();
    }

    private static void a(int[] iArr, int i) throws a {
        if (iArr.length >= 4) {
            int i2 = iArr[0];
            if (i2 > iArr.length) {
                throw a.a();
            }
            if (i2 == 0) {
                if (i < iArr.length) {
                    iArr[0] = iArr.length - i;
                    return;
                }
                throw a.a();
            }
            return;
        }
        throw a.a();
    }

    private static int[] a(int i) {
        int[] iArr = new int[8];
        int i2 = 0;
        int i3 = 7;
        while (true) {
            int i4 = i & 1;
            if (i4 != i2) {
                i3--;
                if (i3 < 0) {
                    return iArr;
                }
                i2 = i4;
            }
            iArr[i3] = iArr[i3] + 1;
            i >>= 1;
        }
    }

    private static int a(int[] iArr) {
        return ((((iArr[0] - iArr[2]) + iArr[4]) - iArr[6]) + 9) % 9;
    }
}
