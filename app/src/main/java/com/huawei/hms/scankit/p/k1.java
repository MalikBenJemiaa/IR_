package com.huawei.hms.scankit.p;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.io.ByteArrayOutputStream;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: compiled from: DecodedBitStreamParser.java */
/* JADX INFO: loaded from: classes4.dex */
final class k1 {
    private static final char[] a = ";<>@[\\]_`~!\r\t,:\n-.$/\"|*()?{}'".toCharArray();
    private static final char[] b = "0123456789&\r\t,:#-.$/+%*=^".toCharArray();
    private static final BigInteger[] c;

    /* JADX INFO: compiled from: DecodedBitStreamParser.java */
    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[b.values().length];
            a = iArr;
            try {
                iArr[b.ALPHA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[b.LOWER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[b.MIXED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[b.PUNCT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[b.ALPHA_SHIFT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[b.PUNCT_SHIFT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: compiled from: DecodedBitStreamParser.java */
    private enum b {
        ALPHA,
        LOWER,
        MIXED,
        PUNCT,
        ALPHA_SHIFT,
        PUNCT_SHIFT
    }

    static {
        BigInteger[] bigIntegerArr = new BigInteger[16];
        c = bigIntegerArr;
        bigIntegerArr[0] = BigInteger.ONE;
        BigInteger bigIntegerValueOf = BigInteger.valueOf(900L);
        bigIntegerArr[1] = bigIntegerValueOf;
        int i = 2;
        while (true) {
            BigInteger[] bigIntegerArr2 = c;
            if (i >= bigIntegerArr2.length) {
                return;
            }
            bigIntegerArr2[i] = bigIntegerArr2[i - 1].multiply(bigIntegerValueOf);
            i++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0051, code lost:
    
        if (r0.length() == 0) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0056, code lost:
    
        if (r4 != java.nio.charset.StandardCharsets.ISO_8859_1) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0058, code lost:
    
        r7 = r0.length();
        r3 = new byte[r7];
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005e, code lost:
    
        if (r2 >= r7) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0060, code lost:
    
        r3[r2] = (byte) r0.charAt(r2);
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0073, code lost:
    
        r7 = new com.huawei.hms.scankit.p.p1(null, new java.lang.String(r3, com.huawei.hms.scankit.p.j6.a(r3, r9)), null, r8);
        r7.a(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x007b, code lost:
    
        return r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0080, code lost:
    
        throw com.huawei.hms.scankit.p.a.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0081, code lost:
    
        r7 = new com.huawei.hms.scankit.p.p1(null, r0.toString(), null, r8);
        r7.a(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x008d, code lost:
    
        return r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0092, code lost:
    
        throw com.huawei.hms.scankit.p.a.a();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static com.huawei.hms.scankit.p.p1 a(int[] r7, java.lang.String r8, java.util.Map<com.huawei.hms.scankit.p.g1, ?> r9) throws com.huawei.hms.scankit.p.a {
        /*
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            int r1 = r7.length
            r2 = 2
            int r1 = r1 * r2
            r0.<init>(r1)
            java.nio.charset.Charset r1 = java.nio.charset.StandardCharsets.ISO_8859_1
            r3 = 1
            r3 = r7[r3]
            com.huawei.hms.scankit.p.a5 r5 = new com.huawei.hms.scankit.p.a5
            r5.<init>()
            r4 = r1
            r1 = r3
            r3 = r2
        L15:
            r2 = 0
            r6 = r7[r2]
            if (r3 > r6) goto L4d
            if (r3 != r6) goto L23
            int r6 = r0.length()
            if (r6 <= 0) goto L23
            goto L4d
        L23:
            r2 = 927(0x39f, float:1.299E-42)
            if (r1 != r2) goto L3a
            int r1 = r3 + 1
            r2 = r7[r3]
            com.huawei.hms.scankit.p.m0 r2 = com.huawei.hms.scankit.p.m0.a(r2)
            java.lang.String r2 = r2.name()
            java.nio.charset.Charset r2 = java.nio.charset.Charset.forName(r2)
            r4 = r2
            r2 = r7
            goto L3f
        L3a:
            r2 = r7
            int r1 = a(r0, r1, r2, r3, r4, r5)
        L3f:
            int r7 = r2.length
            if (r1 >= r7) goto L48
            int r3 = r1 + 1
            r1 = r2[r1]
            r7 = r2
            goto L15
        L48:
            com.huawei.hms.scankit.p.a r7 = com.huawei.hms.scankit.p.a.a()
            throw r7
        L4d:
            int r7 = r0.length()
            if (r7 == 0) goto L8e
            java.nio.charset.Charset r7 = java.nio.charset.StandardCharsets.ISO_8859_1
            r1 = 0
            if (r4 != r7) goto L81
            int r7 = r0.length()
            byte[] r3 = new byte[r7]
        L5e:
            if (r2 >= r7) goto L6a
            char r4 = r0.charAt(r2)
            byte r4 = (byte) r4
            r3[r2] = r4
            int r2 = r2 + 1
            goto L5e
        L6a:
            java.lang.String r7 = com.huawei.hms.scankit.p.j6.a(r3, r9)
            java.lang.String r9 = new java.lang.String     // Catch: java.io.UnsupportedEncodingException -> L7c
            r9.<init>(r3, r7)     // Catch: java.io.UnsupportedEncodingException -> L7c
            com.huawei.hms.scankit.p.p1 r7 = new com.huawei.hms.scankit.p.p1
            r7.<init>(r1, r9, r1, r8)
            r7.a(r5)
            return r7
        L7c:
            com.huawei.hms.scankit.p.a r7 = com.huawei.hms.scankit.p.a.a()
            throw r7
        L81:
            com.huawei.hms.scankit.p.p1 r7 = new com.huawei.hms.scankit.p.p1
            java.lang.String r9 = r0.toString()
            r7.<init>(r1, r9, r1, r8)
            r7.a(r5)
            return r7
        L8e:
            com.huawei.hms.scankit.p.a r7 = com.huawei.hms.scankit.p.a.a()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.scankit.p.k1.a(int[], java.lang.String, java.util.Map):com.huawei.hms.scankit.p.p1");
    }

    private static boolean a(int i) {
        return i == 901 || i == 924 || i == 902 || i == 928 || i == 923 || i == 922;
    }

    private static int b(int[] iArr, int i, StringBuilder sb) throws com.huawei.hms.scankit.p.a {
        int i2 = iArr[0];
        int[] iArr2 = new int[(i2 - i) * 2];
        int[] iArr3 = new int[(i2 - i) * 2];
        boolean z = false;
        int i3 = 0;
        while (i < iArr[0] && !z) {
            int i4 = i + 1;
            int i5 = iArr[i];
            if (i5 < 900) {
                iArr2[i3] = i5 / 30;
                iArr2[i3 + 1] = i5 % 30;
                i3 += 2;
            } else if (i5 == 900) {
                iArr2[i3] = 900;
                i3++;
            } else if (i5 == 913) {
                iArr2[i3] = 913;
                i += 2;
                iArr3[i3] = iArr[i4];
                i3++;
            } else {
                if (!a(i5)) {
                    throw com.huawei.hms.scankit.p.a.a();
                }
                z = true;
            }
            i = i4;
        }
        a(iArr2, iArr3, i3, sb);
        return i;
    }

    private static b[] c(StringBuilder sb, int[] iArr, b bVar, b bVar2, int[] iArr2) throws com.huawei.hms.scankit.p.a {
        b bVar3;
        int i = iArr2[1];
        if (i < 26) {
            iArr2[2] = (char) (i + 97);
        } else if (i == 900) {
            bVar = b.ALPHA;
        } else if (i != 913) {
            switch (i) {
                case 26:
                    iArr2[2] = 32;
                    break;
                case 27:
                    bVar3 = b.ALPHA_SHIFT;
                    bVar2 = bVar;
                    bVar = bVar3;
                    break;
                case 28:
                    bVar = b.MIXED;
                    break;
                case 29:
                    bVar3 = b.PUNCT_SHIFT;
                    bVar2 = bVar;
                    bVar = bVar3;
                    break;
                default:
                    throw com.huawei.hms.scankit.p.a.a();
            }
        } else {
            sb.append((char) iArr[iArr2[0]]);
        }
        return new b[]{bVar, bVar2};
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static com.huawei.hms.scankit.p.k1.b[] d(java.lang.StringBuilder r5, int[] r6, com.huawei.hms.scankit.p.k1.b r7, com.huawei.hms.scankit.p.k1.b r8, int[] r9) throws com.huawei.hms.scankit.p.a {
        /*
            r0 = 1
            r1 = r9[r0]
            r2 = 25
            r3 = 0
            r4 = 2
            if (r1 >= r2) goto L10
            char[] r5 = com.huawei.hms.scankit.p.k1.b
            char r5 = r5[r1]
            r9[r4] = r5
            goto L3b
        L10:
            r2 = 900(0x384, float:1.261E-42)
            if (r1 == r2) goto L39
            r2 = 913(0x391, float:1.28E-42)
            if (r1 == r2) goto L30
            switch(r1) {
                case 25: goto L2d;
                case 26: goto L28;
                case 27: goto L25;
                case 28: goto L39;
                case 29: goto L20;
                default: goto L1b;
            }
        L1b:
            com.huawei.hms.scankit.p.a r5 = com.huawei.hms.scankit.p.a.a()
            throw r5
        L20:
            com.huawei.hms.scankit.p.k1$b r5 = com.huawei.hms.scankit.p.k1.b.PUNCT_SHIFT
            r8 = r7
            r7 = r5
            goto L3b
        L25:
            com.huawei.hms.scankit.p.k1$b r7 = com.huawei.hms.scankit.p.k1.b.LOWER
            goto L3b
        L28:
            r5 = 32
            r9[r4] = r5
            goto L3b
        L2d:
            com.huawei.hms.scankit.p.k1$b r7 = com.huawei.hms.scankit.p.k1.b.PUNCT
            goto L3b
        L30:
            r9 = r9[r3]
            r6 = r6[r9]
            char r6 = (char) r6
            r5.append(r6)
            goto L3b
        L39:
            com.huawei.hms.scankit.p.k1$b r7 = com.huawei.hms.scankit.p.k1.b.ALPHA
        L3b:
            com.huawei.hms.scankit.p.k1$b[] r5 = new com.huawei.hms.scankit.p.k1.b[r4]
            r5[r3] = r7
            r5[r0] = r8
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.scankit.p.k1.d(java.lang.StringBuilder, int[], com.huawei.hms.scankit.p.k1$b, com.huawei.hms.scankit.p.k1$b, int[]):com.huawei.hms.scankit.p.k1$b[]");
    }

    private static b[] e(StringBuilder sb, int[] iArr, b bVar, b bVar2, int[] iArr2) throws com.huawei.hms.scankit.p.a {
        int i = iArr2[1];
        if (i < 29) {
            iArr2[2] = a[i];
        } else if (i == 29 || i == 900) {
            bVar = b.ALPHA;
        } else {
            if (i != 913) {
                throw com.huawei.hms.scankit.p.a.a();
            }
            sb.append((char) iArr[iArr2[0]]);
        }
        return new b[]{bVar, bVar2};
    }

    private static b[] f(StringBuilder sb, int[] iArr, b bVar, b bVar2, int[] iArr2) throws com.huawei.hms.scankit.p.a {
        b bVar3;
        int i = iArr2[1];
        if (i < 29) {
            iArr2[2] = a[i];
        } else {
            if (i == 29 || i == 900) {
                bVar3 = b.ALPHA;
                return new b[]{bVar3, bVar2};
            }
            if (i != 913) {
                throw com.huawei.hms.scankit.p.a.a();
            }
            sb.append((char) iArr[iArr2[0]]);
        }
        bVar3 = bVar2;
        return new b[]{bVar3, bVar2};
    }

    private static b[] b(StringBuilder sb, int[] iArr, b bVar, b bVar2, int[] iArr2) throws com.huawei.hms.scankit.p.a {
        b bVar3;
        int i = iArr2[1];
        if (i < 26) {
            iArr2[2] = (char) (i + 65);
        } else {
            if (i != 26) {
                if (i == 900) {
                    bVar3 = b.ALPHA;
                    return new b[]{bVar3, bVar2};
                }
                throw com.huawei.hms.scankit.p.a.a();
            }
            iArr2[2] = 32;
        }
        bVar3 = bVar2;
        return new b[]{bVar3, bVar2};
    }

    private static int a(StringBuilder sb, int i, int[] iArr, int i2, Charset charset, a5 a5Var) throws com.huawei.hms.scankit.p.a {
        if (i == 913) {
            int i3 = i2 + 1;
            sb.append((char) iArr[i2]);
            return i3;
        }
        if (i != 928) {
            switch (i) {
                case 900:
                    return b(iArr, i2, sb);
                case TypedValues.Custom.TYPE_FLOAT /* 901 */:
                    break;
                case TypedValues.Custom.TYPE_COLOR /* 902 */:
                    return a(iArr, i2, sb);
                default:
                    switch (i) {
                        case 922:
                        case 923:
                            throw com.huawei.hms.scankit.p.a.a();
                        case 924:
                            break;
                        case 925:
                            return i2 + 1;
                        case 926:
                            return i2 + 2;
                        default:
                            return b(iArr, i2 - 1, sb);
                    }
                    break;
            }
            return a(i, iArr, charset, i2, sb);
        }
        return a(iArr, i2, a5Var);
    }

    static int a(int[] iArr, int i, a5 a5Var) throws com.huawei.hms.scankit.p.a {
        int i2 = 0;
        if (i + 2 <= iArr[0]) {
            int[] iArr2 = new int[2];
            while (i2 < 2) {
                iArr2[i2] = iArr[i];
                i2++;
                i++;
            }
            try {
                a5Var.c(Integer.parseInt(a(iArr2, 2)));
                StringBuilder sb = new StringBuilder();
                int iB = b(iArr, i, sb);
                a5Var.b(sb.toString());
                int i3 = iArr[iB] == 923 ? iB + 1 : -1;
                a(iB, iArr, a5Var);
                if (i3 != -1) {
                    int i4 = iB - i3;
                    if (a5Var.a()) {
                        i4--;
                    }
                    a5Var.a(Arrays.copyOfRange(iArr, i3, i4 + i3));
                }
                return iB;
            } catch (Exception unused) {
                throw com.huawei.hms.scankit.p.a.a();
            }
        }
        throw com.huawei.hms.scankit.p.a.a();
    }

    private static void a(int i, int[] iArr, a5 a5Var) throws com.huawei.hms.scankit.p.a {
        while (i < iArr[0]) {
            int i2 = iArr[i];
            if (i2 == 923) {
                int i3 = iArr[i + 1];
                if (i3 == 0) {
                    StringBuilder sb = new StringBuilder();
                    i = b(iArr, i + 2, sb);
                    a5Var.c(sb.toString());
                } else if (i3 == 3) {
                    StringBuilder sb2 = new StringBuilder();
                    i = b(iArr, i + 2, sb2);
                    a5Var.d(sb2.toString());
                } else if (i3 == 4) {
                    StringBuilder sb3 = new StringBuilder();
                    i = b(iArr, i + 2, sb3);
                    a5Var.a(sb3.toString());
                } else if (i3 == 1) {
                    StringBuilder sb4 = new StringBuilder();
                    i = a(iArr, i + 2, sb4);
                    a5Var.b(Integer.parseInt(sb4.toString()));
                } else if (i3 == 2) {
                    StringBuilder sb5 = new StringBuilder();
                    i = a(iArr, i + 2, sb5);
                    a5Var.b(Long.parseLong(sb5.toString()));
                } else if (i3 == 6) {
                    StringBuilder sb6 = new StringBuilder();
                    i = a(iArr, i + 2, sb6);
                    a5Var.a(Integer.parseInt(sb6.toString()));
                } else if (i3 == 5) {
                    StringBuilder sb7 = new StringBuilder();
                    i = a(iArr, i + 2, sb7);
                    a5Var.a(Long.parseLong(sb7.toString()));
                } else {
                    throw com.huawei.hms.scankit.p.a.a();
                }
            } else if (i2 == 922) {
                i++;
                a5Var.a(true);
            } else {
                throw com.huawei.hms.scankit.p.a.a();
            }
        }
    }

    private static void a(int[] iArr, int[] iArr2, int i, StringBuilder sb) throws com.huawei.hms.scankit.p.a {
        b bVar = b.ALPHA;
        b bVar2 = bVar;
        int i2 = 0;
        while (i2 < i) {
            int[] iArr3 = {i2, iArr[i2], 0};
            b[] bVarArrA = {bVar, bVar2};
            switch (a.a[bVar.ordinal()]) {
                case 1:
                    bVarArrA = a(sb, iArr2, bVar, bVar2, iArr3);
                    break;
                case 2:
                    bVarArrA = c(sb, iArr2, bVar, bVar2, iArr3);
                    break;
                case 3:
                    bVarArrA = d(sb, iArr2, bVar, bVar2, iArr3);
                    break;
                case 4:
                    bVarArrA = e(sb, iArr2, bVar, bVar2, iArr3);
                    break;
                case 5:
                    bVarArrA = b(sb, iArr2, bVar, bVar2, iArr3);
                    break;
                case 6:
                    bVarArrA = f(sb, iArr2, bVar, bVar2, iArr3);
                    break;
            }
            bVar = bVarArrA[0];
            bVar2 = bVarArrA[1];
            int i3 = iArr3[0];
            char c2 = (char) iArr3[2];
            if (c2 != 0) {
                sb.append(c2);
            }
            i2 = i3 + 1;
        }
    }

    private static b[] a(StringBuilder sb, int[] iArr, b bVar, b bVar2, int[] iArr2) throws com.huawei.hms.scankit.p.a {
        int i = iArr2[1];
        if (i < 26) {
            iArr2[2] = (char) (i + 65);
        } else if (i == 900) {
            bVar = b.ALPHA;
        } else if (i != 913) {
            switch (i) {
                case 26:
                    iArr2[2] = 32;
                    break;
                case 27:
                    bVar = b.LOWER;
                    break;
                case 28:
                    bVar = b.MIXED;
                    break;
                case 29:
                    bVar2 = bVar;
                    bVar = b.PUNCT_SHIFT;
                    break;
                default:
                    throw com.huawei.hms.scankit.p.a.a();
            }
        } else {
            sb.append((char) iArr[iArr2[0]]);
        }
        return new b[]{bVar, bVar2};
    }

    private static int a(int i, int[] iArr, Charset charset, int i2, StringBuilder sb) throws com.huawei.hms.scankit.p.a {
        int iA;
        int i3;
        int i4;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i5 = 0;
        long j = 0;
        boolean z = false;
        if (i == 901) {
            int[] iArr2 = new int[6];
            int i6 = i2 + 1;
            int i7 = iArr[i2];
            while (true) {
                i4 = iArr[0];
                if (i6 < i4 && !z) {
                    int i8 = i5 + 1;
                    iArr2[i5] = i7;
                    j = (j * 900) + ((long) i7);
                    int i9 = i6 + 1;
                    i7 = iArr[i6];
                    if (i7 != 928) {
                        switch (i7) {
                            case 900:
                            case TypedValues.Custom.TYPE_FLOAT /* 901 */:
                            case TypedValues.Custom.TYPE_COLOR /* 902 */:
                                break;
                            default:
                                switch (i7) {
                                    case 922:
                                    case 923:
                                    case 924:
                                        break;
                                    default:
                                        if (i8 % 5 != 0 || i8 <= 0) {
                                            i6 = i9;
                                            i5 = i8;
                                        } else {
                                            for (int i10 = 0; i10 < 6; i10++) {
                                                byteArrayOutputStream.write((byte) (j >> ((5 - i10) * 8)));
                                            }
                                            j = 0;
                                            i6 = i9;
                                            i5 = 0;
                                        }
                                        break;
                                }
                                break;
                        }
                    }
                    z = true;
                    i5 = i8;
                }
            }
            if (i6 == i4 && i7 < 900) {
                iArr2[i5] = i7;
                i5++;
            }
            for (i3 = 0; i3 < i5; i3++) {
                byteArrayOutputStream.write((byte) iArr2[i3]);
            }
            iA = i6;
        } else {
            iA = i == 924 ? a(i2, iArr, false, 0, 0L, byteArrayOutputStream) : i2;
        }
        sb.append(new String(byteArrayOutputStream.toByteArray(), charset));
        return iA;
    }

    private static int a(int i, int[] iArr, boolean z, int i2, long j, ByteArrayOutputStream byteArrayOutputStream) throws com.huawei.hms.scankit.p.a {
        while (i < iArr[0] && !z) {
            int i3 = i + 1;
            int i4 = iArr[i];
            if (i4 < 900) {
                i2++;
                j = (j * 900) + ((long) i4);
                i = i3;
            } else {
                if (i4 != 928) {
                    switch (i4) {
                        default:
                            switch (i4) {
                                case 922:
                                case 923:
                                case 924:
                                    break;
                                default:
                                    throw com.huawei.hms.scankit.p.a.a();
                            }
                        case 900:
                        case TypedValues.Custom.TYPE_FLOAT /* 901 */:
                        case TypedValues.Custom.TYPE_COLOR /* 902 */:
                            z = true;
                            break;
                    }
                }
                z = true;
            }
            if (i2 % 5 == 0 && i2 > 0) {
                for (int i5 = 0; i5 < 6; i5++) {
                    byteArrayOutputStream.write((byte) (j >> ((5 - i5) * 8)));
                }
                j = 0;
                i2 = 0;
            }
        }
        return i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0047, code lost:
    
        return r9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static int a(int[] r8, int r9, java.lang.StringBuilder r10) throws com.huawei.hms.scankit.p.a {
        /*
            r0 = 15
            int[] r0 = new int[r0]
            r1 = 0
            r2 = r1
            r3 = r2
        L7:
            r4 = r8[r1]
            if (r9 >= r4) goto L47
            if (r2 != 0) goto L47
            int r5 = r9 + 1
            r6 = r8[r9]
            r7 = 1
            if (r5 != r4) goto L15
            r2 = r7
        L15:
            r4 = 900(0x384, float:1.261E-42)
            if (r6 >= r4) goto L1f
            r0[r3] = r6
            int r3 = r3 + 1
            r9 = r5
            goto L32
        L1f:
            if (r6 == r4) goto L31
            r2 = 901(0x385, float:1.263E-42)
            if (r6 == r2) goto L31
            r2 = 928(0x3a0, float:1.3E-42)
            if (r6 == r2) goto L31
            switch(r6) {
                case 922: goto L31;
                case 923: goto L31;
                case 924: goto L31;
                default: goto L2c;
            }
        L2c:
            com.huawei.hms.scankit.p.a r8 = com.huawei.hms.scankit.p.a.a()
            throw r8
        L31:
            r2 = r7
        L32:
            int r4 = r3 % 15
            if (r4 == 0) goto L3c
            r4 = 902(0x386, float:1.264E-42)
            if (r6 == r4) goto L3c
            if (r2 == 0) goto L7
        L3c:
            if (r3 <= 0) goto L7
            java.lang.String r3 = a(r0, r3)
            r10.append(r3)
            r3 = r1
            goto L7
        L47:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.scankit.p.k1.a(int[], int, java.lang.StringBuilder):int");
    }

    private static String a(int[] iArr, int i) throws com.huawei.hms.scankit.p.a {
        BigInteger bigIntegerAdd = BigInteger.ZERO;
        for (int i2 = 0; i2 < i; i2++) {
            bigIntegerAdd = bigIntegerAdd.add(c[(i - i2) - 1].multiply(BigInteger.valueOf(iArr[i2])));
        }
        String string = bigIntegerAdd.toString();
        if (string.charAt(0) == '1') {
            return string.substring(1);
        }
        throw com.huawei.hms.scankit.p.a.a();
    }
}
