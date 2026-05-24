package com.huawei.hms.scankit.p;

import androidx.media3.extractor.ts.PsExtractor;
import com.huawei.hms.hmsscankit.WriterException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: Encoder.java */
/* JADX INFO: loaded from: classes4.dex */
public final class n2 {
    private static final int[] a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 36, -1, -1, -1, 37, 38, -1, -1, -1, -1, 39, 40, -1, 41, 42, 43, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 44, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, -1, -1, -1, -1, -1};

    /* JADX INFO: compiled from: Encoder.java */
    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[e4.values().length];
            a = iArr;
            try {
                iArr[e4.NUMERIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[e4.ALPHANUMERIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[e4.BYTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[e4.KANJI.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private static int a(a0 a0Var) {
        return b4.a(a0Var) + b4.b(a0Var) + b4.c(a0Var) + b4.d(a0Var);
    }

    static void b(CharSequence charSequence, r rVar) {
        int length = charSequence.length();
        int i = 0;
        while (i < length) {
            int iCharAt = charSequence.charAt(i) - '0';
            int i2 = i + 2;
            if (i2 < length) {
                rVar.a((iCharAt * 100) + ((charSequence.charAt(i + 1) - '0') * 10) + (charSequence.charAt(i2) - '0'), 10);
                i += 3;
            } else {
                i++;
                if (i < length) {
                    rVar.a((iCharAt * 10) + (charSequence.charAt(i) - '0'), 7);
                    i = i2;
                } else {
                    rVar.a(iCharAt, 4);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.huawei.hms.scankit.p.p5 a(java.lang.String r6, com.huawei.hms.scankit.p.s2 r7, java.util.Map<com.huawei.hms.scankit.p.l2, ?> r8) throws com.huawei.hms.hmsscankit.WriterException {
        /*
            Method dump skipped, instruction units count: 237
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.scankit.p.n2.a(java.lang.String, com.huawei.hms.scankit.p.s2, java.util.Map):com.huawei.hms.scankit.p.p5");
    }

    private static g7 a(s2 s2Var, e4 e4Var, r rVar, r rVar2) throws WriterException {
        return a(a(e4Var, rVar, rVar2, a(a(e4Var, rVar, rVar2, g7.c(1)), s2Var)), s2Var);
    }

    private static int a(e4 e4Var, r rVar, r rVar2, g7 g7Var) {
        return rVar.e() + e4Var.a(g7Var) + rVar2.e();
    }

    static int a(int i) {
        int[] iArr = a;
        if (i < iArr.length) {
            return iArr[i];
        }
        return -1;
    }

    private static e4 a(String str, String str2) {
        if ("Shift_JIS".equals(str2) && a(str)) {
            return e4.KANJI;
        }
        boolean z = false;
        boolean z2 = false;
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt >= '0' && cCharAt <= '9') {
                z2 = true;
            } else {
                if (a(cCharAt) == -1) {
                    return e4.BYTE;
                }
                z = true;
            }
        }
        if (z) {
            return e4.ALPHANUMERIC;
        }
        if (z2) {
            return e4.NUMERIC;
        }
        return e4.BYTE;
    }

    private static boolean a(String str) {
        try {
            byte[] bytes = str.getBytes("Shift_JIS");
            int length = bytes.length;
            if (length % 2 != 0) {
                return false;
            }
            for (int i = 0; i < length; i += 2) {
                int i2 = bytes[i] & 255;
                if ((i2 < 129 || i2 > 159) && (i2 < 224 || i2 > 235)) {
                    return false;
                }
            }
            return true;
        } catch (UnsupportedEncodingException unused) {
            return false;
        }
    }

    private static int a(r rVar, s2 s2Var, g7 g7Var, a0 a0Var) throws WriterException {
        int i = Integer.MAX_VALUE;
        int i2 = -1;
        for (int i3 = 0; i3 < 8; i3++) {
            d4.a(rVar, s2Var, g7Var, i3, a0Var);
            int iA = a(a0Var);
            if (iA < i) {
                i2 = i3;
                i = iA;
            }
        }
        return i2;
    }

    private static g7 a(int i, s2 s2Var) throws WriterException {
        for (int i2 = 1; i2 <= 40; i2++) {
            g7 g7VarC = g7.c(i2);
            if (a(i, g7VarC, s2Var)) {
                return g7VarC;
            }
        }
        throw new WriterException("Data too big");
    }

    private static boolean a(int i, g7 g7Var, s2 s2Var) {
        return g7Var.e() - g7Var.a(s2Var).d() >= (i + 7) / 8;
    }

    static void a(int i, r rVar) throws WriterException {
        int i2 = i * 8;
        if (rVar.e() <= i2) {
            for (int i3 = 0; i3 < 4 && rVar.e() < i2; i3++) {
                rVar.a(false);
            }
            int iE = rVar.e() & 7;
            if (iE > 0) {
                while (iE < 8) {
                    rVar.a(false);
                    iE++;
                }
            }
            int iF = i - rVar.f();
            for (int i4 = 0; i4 < iF; i4++) {
                rVar.a((i4 & 1) == 0 ? 236 : 17, 8);
            }
            if (rVar.e() != i2) {
                throw new WriterException("Bits size does not equal capacity");
            }
            return;
        }
        throw new WriterException("data bits cannot fit in the QR Code" + rVar.e() + " > " + i2);
    }

    static void a(int i, int i2, int i3, int i4, int[] iArr, int[] iArr2) throws WriterException {
        if (i4 < i3) {
            int i5 = i % i3;
            int i6 = i3 - i5;
            int i7 = i / i3;
            int i8 = i7 + 1;
            int i9 = i2 / i3;
            int i10 = i9 + 1;
            int i11 = i7 - i9;
            int i12 = i8 - i10;
            if (i11 != i12) {
                throw new WriterException("EC bytes mismatch");
            }
            if (i3 != i6 + i5) {
                throw new WriterException("RS blocks mismatch");
            }
            if (i != ((i9 + i11) * i6) + ((i10 + i12) * i5)) {
                throw new WriterException("Total bytes mismatch");
            }
            if (i4 < i6) {
                iArr[0] = i9;
                iArr2[0] = i11;
                return;
            } else {
                iArr[0] = i10;
                iArr2[0] = i12;
                return;
            }
        }
        throw new WriterException("Block ID too large");
    }

    static r a(r rVar, int i, int i2, int i3) throws WriterException {
        if (rVar.f() == i2) {
            ArrayList arrayList = new ArrayList(i3);
            int i4 = 0;
            int i5 = 0;
            int iMax = 0;
            int iMax2 = 0;
            while (i4 < i3) {
                int[] iArr = new int[1];
                int[] iArr2 = new int[1];
                int i6 = i;
                int i7 = i2;
                int i8 = i3;
                a(i6, i7, i8, i4, iArr, iArr2);
                int i9 = iArr[0];
                byte[] bArr = new byte[i9];
                rVar.a(i5 * 8, bArr, 0, i9);
                byte[] bArrA = a(bArr, iArr2[0]);
                arrayList.add(new x(bArr, bArrA));
                iMax2 = Math.max(iMax2, i9);
                iMax = Math.max(iMax, bArrA.length);
                i5 += iArr[0];
                i4++;
                i = i6;
                i2 = i7;
                i3 = i8;
            }
            int i10 = i;
            if (i2 == i5) {
                r rVar2 = new r();
                for (int i11 = 0; i11 < iMax2; i11++) {
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        byte[] bArrA2 = ((x) it2.next()).a();
                        if (i11 < bArrA2.length) {
                            rVar2.a(bArrA2[i11], 8);
                        }
                    }
                }
                for (int i12 = 0; i12 < iMax; i12++) {
                    Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        byte[] bArrB = ((x) it3.next()).b();
                        if (i12 < bArrB.length) {
                            rVar2.a(bArrB[i12], 8);
                        }
                    }
                }
                if (i10 == rVar2.f()) {
                    return rVar2;
                }
                throw new WriterException("Interleaving error: " + i10 + " and " + rVar2.f() + " differ.");
            }
            throw new WriterException("Data bytes does not match offset");
        }
        throw new WriterException("Number of bits and data bytes does not match");
    }

    static byte[] a(byte[] bArr, int i) {
        int length = bArr.length;
        int[] iArr = new int[length + i];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = bArr[i2] & 255;
        }
        new x5(z2.l).a(iArr, i);
        byte[] bArr2 = new byte[i];
        for (int i3 = 0; i3 < i; i3++) {
            bArr2[i3] = (byte) iArr[length + i3];
        }
        return bArr2;
    }

    static void a(e4 e4Var, r rVar) {
        rVar.a(e4Var.a(), 4);
    }

    static void a(int i, g7 g7Var, e4 e4Var, r rVar) throws WriterException {
        int iA = e4Var.a(g7Var);
        int i2 = 1 << iA;
        if (i < i2) {
            rVar.a(i, iA);
            return;
        }
        throw new WriterException(i + " is bigger than " + (i2 - 1));
    }

    static void a(String str, e4 e4Var, r rVar, String str2) throws WriterException {
        int i = a.a[e4Var.ordinal()];
        if (i == 1) {
            b(str, rVar);
            return;
        }
        if (i == 2) {
            a((CharSequence) str, rVar);
        } else if (i == 3) {
            a(str, rVar, str2);
        } else {
            if (i != 4) {
                throw new WriterException("Invalid mode: " + e4Var);
            }
            a(str, rVar);
        }
    }

    static void a(CharSequence charSequence, r rVar) throws WriterException {
        int length = charSequence.length();
        int i = 0;
        while (i < length) {
            int iA = a(charSequence.charAt(i));
            if (iA == -1) {
                throw new WriterException();
            }
            int i2 = i + 1;
            if (i2 < length) {
                int iA2 = a(charSequence.charAt(i2));
                if (iA2 != -1) {
                    rVar.a((iA * 45) + iA2, 11);
                    i += 2;
                } else {
                    throw new WriterException();
                }
            } else {
                rVar.a(iA, 6);
                i = i2;
            }
        }
    }

    static void a(String str, r rVar, String str2) throws WriterException {
        try {
            for (byte b : str.getBytes(str2)) {
                rVar.a(b, 8);
            }
        } catch (UnsupportedEncodingException e) {
            throw new WriterException(e);
        }
    }

    static void a(String str, r rVar) throws WriterException {
        int i;
        try {
            byte[] bytes = str.getBytes("Shift_JIS");
            int length = bytes.length;
            for (int i2 = 0; i2 < length; i2 += 2) {
                int i3 = ((bytes[i2] & 255) << 8) | (bytes[i2 + 1] & 255);
                int i4 = 33088;
                if (i3 >= 33088 && i3 <= 40956) {
                    i = i3 - i4;
                } else if (i3 < 57408 || i3 > 60351) {
                    i = -1;
                } else {
                    i4 = 49472;
                    i = i3 - i4;
                }
                if (i != -1) {
                    rVar.a(((i >> 8) * PsExtractor.AUDIO_STREAM) + (i & 255), 13);
                } else {
                    throw new WriterException("Invalid byte sequence");
                }
            }
        } catch (UnsupportedEncodingException e) {
            throw new WriterException(e);
        }
    }

    private static void a(m0 m0Var, r rVar) {
        rVar.a(e4.ECI.a(), 4);
        rVar.a(m0Var.a(), 8);
    }
}
