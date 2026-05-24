package com.huawei.hms.scankit.p;

import androidx.media3.extractor.ts.PsExtractor;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: DecodedBitStreamParser.java */
/* JADX INFO: loaded from: classes4.dex */
final class l1 {
    private static final char[] a = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ $%*+-./:".toCharArray();

    /* JADX INFO: compiled from: DecodedBitStreamParser.java */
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
            try {
                a[e4.TERMINATOR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[e4.FNC1_FIRST_POSITION.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[e4.FNC1_SECOND_POSITION.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[e4.STRUCTURED_APPEND.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[e4.ECI.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[e4.HANZI.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    static p1 a(byte[] bArr, g7 g7Var, s2 s2Var, Map<g1, ?> map) throws com.huawei.hms.scankit.p.a {
        int i;
        int i2;
        v vVar = new v(bArr);
        StringBuilder sb = new StringBuilder(50);
        ArrayList arrayList = new ArrayList(1);
        int i3 = -1;
        int i4 = -1;
        int i5 = 0;
        while (true) {
            try {
                int[] iArr = {i5, i3, i4};
                e4 e4VarA = vVar.a() < 4 ? e4.TERMINATOR : e4.a(vVar.a(4));
                a(e4VarA, vVar, sb, g7Var, iArr, null, arrayList, map);
                int i6 = iArr[0] == 1 ? 1 : 0;
                i = iArr[1];
                i2 = iArr[2];
                if (e4VarA == e4.TERMINATOR) {
                    break;
                }
                i5 = i6;
                i3 = i;
                i4 = i2;
            } catch (IllegalArgumentException unused) {
                throw com.huawei.hms.scankit.p.a.a();
            }
        }
        return new p1(bArr, sb.toString(), arrayList.isEmpty() ? null : arrayList, s2Var != null ? s2Var.toString() : null, i, i2);
    }

    private static void b(v vVar, StringBuilder sb, int i) throws com.huawei.hms.scankit.p.a {
        if (i * 13 > vVar.a()) {
            throw com.huawei.hms.scankit.p.a.a();
        }
        byte[] bArr = new byte[i * 2];
        int i2 = 0;
        while (i > 0) {
            int iA = vVar.a(13);
            int i3 = (iA % PsExtractor.AUDIO_STREAM) | ((iA / PsExtractor.AUDIO_STREAM) << 8);
            int i4 = i3 + (i3 < 7936 ? 33088 : 49472);
            if (c7.a(bArr, i2)) {
                int i5 = i2 + 1;
                if (c7.a(bArr, i5)) {
                    bArr[i2] = (byte) (i4 >> 8);
                    bArr[i5] = (byte) i4;
                    i2 += 2;
                    i--;
                }
            }
            throw new ArrayIndexOutOfBoundsException();
        }
        try {
            sb.append(new String(bArr, "SJIS"));
        } catch (UnsupportedEncodingException unused) {
            throw com.huawei.hms.scankit.p.a.a();
        }
    }

    private static void c(v vVar, StringBuilder sb, int i) throws com.huawei.hms.scankit.p.a {
        while (i >= 3) {
            if (vVar.a() < 10) {
                throw com.huawei.hms.scankit.p.a.a();
            }
            int iA = vVar.a(10);
            if (iA >= 1000) {
                throw com.huawei.hms.scankit.p.a.a();
            }
            sb.append(a(iA / 100));
            sb.append(a((iA / 10) % 10));
            sb.append(a(iA % 10));
            i -= 3;
        }
        if (i == 2) {
            if (vVar.a() < 7) {
                throw com.huawei.hms.scankit.p.a.a();
            }
            int iA2 = vVar.a(7);
            if (iA2 >= 100) {
                throw com.huawei.hms.scankit.p.a.a();
            }
            sb.append(a(iA2 / 10));
            sb.append(a(iA2 % 10));
            return;
        }
        if (i == 1) {
            if (vVar.a() < 4) {
                throw com.huawei.hms.scankit.p.a.a();
            }
            int iA3 = vVar.a(4);
            if (iA3 >= 10) {
                throw com.huawei.hms.scankit.p.a.a();
            }
            sb.append(a(iA3));
        }
    }

    private static void a(e4 e4Var, v vVar, StringBuilder sb, g7 g7Var, int[] iArr, m0 m0Var, List<byte[]> list, Map<g1, ?> map) throws com.huawei.hms.scankit.p.a {
        int[] iArr2 = a.a;
        switch (iArr2[e4Var.ordinal()]) {
            case 5:
                return;
            case 6:
            case 7:
                iArr[0] = 1;
                return;
            case 8:
                if (vVar.a() >= 16) {
                    iArr[1] = vVar.a(8);
                    iArr[2] = vVar.a(8);
                    return;
                }
                throw com.huawei.hms.scankit.p.a.a();
            case 9:
                if (m0.a(a(vVar)) == null) {
                    throw com.huawei.hms.scankit.p.a.a();
                }
                return;
            case 10:
                int iA = vVar.a(4);
                int iA2 = vVar.a(e4Var.a(g7Var));
                if (iA == 1) {
                    a(vVar, sb, iA2);
                    return;
                }
                return;
            default:
                int iA3 = vVar.a(e4Var.a(g7Var));
                int i = iArr2[e4Var.ordinal()];
                if (i == 1) {
                    c(vVar, sb, iA3);
                    return;
                }
                if (i == 2) {
                    a(vVar, sb, iA3, iArr[0] == 1);
                    return;
                } else if (i == 3) {
                    a(vVar, sb, iA3, m0Var, list, map);
                    return;
                } else {
                    if (i != 4) {
                        throw com.huawei.hms.scankit.p.a.a();
                    }
                    b(vVar, sb, iA3);
                    return;
                }
        }
    }

    private static void a(v vVar, StringBuilder sb, int i) throws com.huawei.hms.scankit.p.a {
        if (i * 13 <= vVar.a()) {
            byte[] bArr = new byte[i * 2];
            int i2 = 0;
            while (i > 0) {
                int iA = vVar.a(13);
                int i3 = (iA % 96) | ((iA / 96) << 8);
                int i4 = i3 + (i3 < 959 ? 41377 : 42657);
                if (c7.a(bArr, i2)) {
                    int i5 = i2 + 1;
                    if (c7.a(bArr, i5)) {
                        bArr[i2] = (byte) ((i4 >> 8) & 255);
                        bArr[i5] = (byte) (i4 & 255);
                        i2 += 2;
                        i--;
                    }
                }
                throw new ArrayIndexOutOfBoundsException();
            }
            try {
                sb.append(new String(bArr, "GB2312"));
                return;
            } catch (UnsupportedEncodingException unused) {
                throw com.huawei.hms.scankit.p.a.a();
            }
        }
        throw com.huawei.hms.scankit.p.a.a();
    }

    private static void a(v vVar, StringBuilder sb, int i, m0 m0Var, Collection<byte[]> collection, Map<g1, ?> map) throws com.huawei.hms.scankit.p.a {
        String strName;
        if (i * 8 <= vVar.a()) {
            byte[] bArr = new byte[i];
            for (int i2 = 0; i2 < i; i2++) {
                bArr[i2] = (byte) vVar.a(8);
            }
            if (m0Var == null) {
                strName = j6.a(bArr, map);
            } else {
                strName = m0Var.name();
            }
            try {
                sb.append(new String(bArr, strName));
                collection.add(bArr);
                return;
            } catch (UnsupportedEncodingException unused) {
                throw com.huawei.hms.scankit.p.a.a();
            }
        }
        throw com.huawei.hms.scankit.p.a.a();
    }

    private static char a(int i) throws com.huawei.hms.scankit.p.a {
        char[] cArr = a;
        if (i < cArr.length) {
            return cArr[i];
        }
        throw com.huawei.hms.scankit.p.a.a();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(com.huawei.hms.scankit.p.v r3, java.lang.StringBuilder r4, int r5, boolean r6) throws com.huawei.hms.scankit.p.a {
        /*
            int r0 = r4.length()
        L4:
            r1 = 1
            if (r5 <= r1) goto L2d
            int r1 = r3.a()
            r2 = 11
            if (r1 < r2) goto L28
            int r1 = r3.a(r2)
            int r2 = r1 / 45
            char r2 = a(r2)
            r4.append(r2)
            int r1 = r1 % 45
            char r1 = a(r1)
            r4.append(r1)
            int r5 = r5 + (-2)
            goto L4
        L28:
            com.huawei.hms.scankit.p.a r3 = com.huawei.hms.scankit.p.a.a()
            throw r3
        L2d:
            if (r5 != r1) goto L47
            int r5 = r3.a()
            r2 = 6
            if (r5 < r2) goto L42
            int r3 = r3.a(r2)
            char r3 = a(r3)
            r4.append(r3)
            goto L47
        L42:
            com.huawei.hms.scankit.p.a r3 = com.huawei.hms.scankit.p.a.a()
            throw r3
        L47:
            if (r6 == 0) goto L72
        L49:
            int r3 = r4.length()
            if (r0 >= r3) goto L72
            char r3 = r4.charAt(r0)
            r5 = 37
            if (r3 != r5) goto L6f
            int r3 = r4.length()
            int r3 = r3 - r1
            if (r0 >= r3) goto L6a
            int r3 = r0 + 1
            char r6 = r4.charAt(r3)
            if (r6 != r5) goto L6a
            r4.deleteCharAt(r3)
            goto L6f
        L6a:
            r3 = 29
            r4.setCharAt(r0, r3)
        L6f:
            int r0 = r0 + 1
            goto L49
        L72:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.scankit.p.l1.a(com.huawei.hms.scankit.p.v, java.lang.StringBuilder, int, boolean):void");
    }

    private static int a(v vVar) throws com.huawei.hms.scankit.p.a {
        int iA = vVar.a(8);
        if ((iA & 128) == 0) {
            return iA & 127;
        }
        if ((iA & PsExtractor.AUDIO_STREAM) == 128) {
            return vVar.a(8) | ((iA & 63) << 8);
        }
        if ((iA & 224) == 192) {
            return vVar.a(16) | ((iA & 31) << 16);
        }
        throw com.huawei.hms.scankit.p.a.a();
    }
}
