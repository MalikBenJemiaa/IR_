package com.huawei.hms.scankit.p;

import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: CodaBarReader.java */
/* JADX INFO: loaded from: classes4.dex */
public final class n0 extends p4 {
    public static final char[] e = "0123456789-$:/.+ABCD".toCharArray();
    public static final int[] f = {3, 6, 9, 96, 18, 66, 33, 36, 48, 72, 12, 24, 69, 81, 84, 21, 26, 41, 11, 14};
    private static final char[] g = {'A', 'B', 'C', 'D'};
    private final StringBuilder a = new StringBuilder(20);
    private int[] b = new int[80];
    private int c = 0;
    private int d;

    private int b() throws a {
        for (int i = 1; i < this.c; i += 2) {
            int iB = b(i);
            if (iB != -1 && a(g, e[iB])) {
                int i2 = 0;
                for (int i3 = i; i3 < i + 7; i3++) {
                    i2 += this.b[i3];
                }
                if (i == 1 || this.b[i - 1] >= i2 / 2) {
                    return i;
                }
            }
        }
        throw a.a();
    }

    private void c(int i) throws a {
        int[] iArr = new int[4];
        int i2 = 0;
        iArr[0] = 0;
        iArr[1] = 0;
        iArr[2] = 0;
        iArr[3] = 0;
        int[] iArr2 = new int[4];
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int length = this.a.length() - 1;
        int i3 = i;
        int i4 = 0;
        while (true) {
            int i5 = f[this.a.charAt(i4)];
            for (int i6 = 6; i6 >= 0; i6--) {
                int i7 = (i6 & 1) + ((i5 & 1) * 2);
                iArr[i7] = iArr[i7] + this.b[i3 + i6];
                iArr2[i7] = iArr2[i7] + 1;
                i5 >>= 1;
            }
            if (i4 >= length) {
                break;
            }
            i3 += 8;
            i4++;
        }
        float[] fArr = new float[4];
        float[] fArr2 = new float[4];
        for (int i8 = 0; i8 < 2; i8++) {
            fArr2[i8] = 0.0f;
            int i9 = i8 + 2;
            int i10 = iArr[i9];
            int i11 = iArr2[i9];
            float f2 = ((iArr[i8] / iArr2[i8]) + (i10 / i11)) / 2.0f;
            fArr2[i9] = f2;
            fArr[i8] = f2;
            fArr[i9] = ((i10 * 2.0f) + 1.5f) / i11;
        }
        int i12 = i;
        loop3: while (true) {
            int i13 = f[this.a.charAt(i2)];
            for (int i14 = 6; i14 >= 0; i14--) {
                int i15 = (i14 & 1) + ((i13 & 1) * 2);
                float f3 = this.b[i12 + i14];
                if (f3 < fArr2[i15] || f3 > fArr[i15]) {
                    break loop3;
                }
                i13 >>= 1;
            }
            if (i2 >= length) {
                return;
            }
            i12 += 8;
            i2++;
        }
        throw a.a();
    }

    @Override // com.huawei.hms.scankit.p.p4
    public z5 a(int i, r rVar, Map<g1, ?> map) throws a {
        Arrays.fill(this.b, 0);
        a(rVar);
        int[] iArrA = a();
        int i2 = iArrA[0];
        int i3 = iArrA[1];
        for (int i4 = 0; i4 < this.a.length(); i4++) {
            StringBuilder sb = this.a;
            sb.setCharAt(i4, e[sb.charAt(i4)]);
        }
        char cCharAt = this.a.charAt(0);
        char[] cArr = g;
        if (!a(cArr, cCharAt)) {
            throw a.a();
        }
        StringBuilder sb2 = this.a;
        if (!a(cArr, sb2.charAt(sb2.length() - 1))) {
            throw a.a();
        }
        if (this.a.length() <= 3) {
            throw a.a();
        }
        int i5 = this.d;
        for (int i6 = 0; i6 < i2; i6++) {
            i5 += this.b[i6];
        }
        float f2 = i5;
        while (i2 < i3 - 1) {
            i5 += this.b[i2];
            i2++;
        }
        float f3 = i;
        return new z5(this.a.toString(), null, new b6[]{new b6(f2, f3), new b6(i5, f3)}, BarcodeFormat.CODABAR);
    }

    private int b(int i) {
        int i2 = i + 7;
        if (i2 >= this.c) {
            return -1;
        }
        int[] iArr = this.b;
        HashSet hashSet = new HashSet();
        for (int i3 = i; i3 < i2; i3++) {
            hashSet.add(Integer.valueOf(iArr[i3]));
        }
        Iterator it2 = hashSet.iterator();
        int i4 = 0;
        int iIntValue = 0;
        while (it2.hasNext()) {
            iIntValue += ((Integer) it2.next()).intValue();
        }
        if (hashSet.size() > 0) {
            int size = iIntValue / hashSet.size();
            int i5 = 128;
            int i6 = 0;
            for (int i7 = 0; i7 < 7; i7++) {
                i5 >>= 1;
                if (iArr[i + i7] > size) {
                    i6 |= i5;
                }
            }
            while (true) {
                int[] iArr2 = f;
                if (i4 >= iArr2.length) {
                    break;
                }
                if (iArr2[i4] == i6) {
                    return i4;
                }
                i4++;
            }
        }
        return -1;
    }

    private int[] a() throws a {
        int i;
        int iB = b();
        int i2 = 0;
        this.a.setLength(0);
        int i3 = iB;
        while (true) {
            int iB2 = b(i3);
            if (iB2 != -1) {
                this.a.append((char) iB2);
                i = i3 + 8;
                if ((this.a.length() > 1 && a(g, e[iB2])) || i >= this.c) {
                    break;
                }
                i3 = i;
            } else {
                throw a.a();
            }
        }
        int i4 = this.b[i3 + 7];
        for (int i5 = -8; i5 < -1; i5++) {
            i2 += this.b[i + i5];
        }
        if (i < this.c && i4 < i2 / 2) {
            throw a.a();
        }
        c(iB);
        return new int[]{iB, i};
    }

    private void a(r rVar) throws a {
        int i = 0;
        this.c = 0;
        int iD = rVar.d(0);
        this.d = iD;
        int iE = rVar.e();
        if (iD < iE) {
            boolean z = true;
            while (iD < iE) {
                if (rVar.b(iD) != z) {
                    i++;
                } else {
                    a(i);
                    z = !z;
                    i = 1;
                }
                iD++;
            }
            a(i);
            return;
        }
        throw a.a();
    }

    private void a(int i) throws a {
        try {
            int[] iArr = this.b;
            int i2 = this.c;
            iArr[i2] = i;
            int i3 = i2 + 1;
            this.c = i3;
            if (i3 >= iArr.length) {
                int[] iArr2 = new int[i3 * 2];
                System.arraycopy(iArr, 0, iArr2, 0, i3);
                this.b = iArr2;
            }
        } catch (NumberFormatException unused) {
            throw a.a();
        }
    }

    public static boolean a(char[] cArr, char c) {
        if (cArr != null) {
            for (char c2 : cArr) {
                if (c2 == c) {
                    return true;
                }
            }
        }
        return false;
    }
}
