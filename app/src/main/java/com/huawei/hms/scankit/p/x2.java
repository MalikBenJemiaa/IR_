package com.huawei.hms.scankit.p;

/* JADX INFO: compiled from: FormatInformation.java */
/* JADX INFO: loaded from: classes4.dex */
final class x2 {
    private static final int[][] c = {new int[]{21522, 0}, new int[]{20773, 1}, new int[]{24188, 2}, new int[]{23371, 3}, new int[]{17913, 4}, new int[]{16590, 5}, new int[]{20375, 6}, new int[]{19104, 7}, new int[]{30660, 8}, new int[]{29427, 9}, new int[]{32170, 10}, new int[]{30877, 11}, new int[]{26159, 12}, new int[]{25368, 13}, new int[]{27713, 14}, new int[]{26998, 15}, new int[]{5769, 16}, new int[]{5054, 17}, new int[]{7399, 18}, new int[]{6608, 19}, new int[]{1890, 20}, new int[]{597, 21}, new int[]{3340, 22}, new int[]{2107, 23}, new int[]{13663, 24}, new int[]{12392, 25}, new int[]{16177, 26}, new int[]{14854, 27}, new int[]{9396, 28}, new int[]{8579, 29}, new int[]{11994, 30}, new int[]{11245, 31}};
    private final s2 a;
    private final byte b;

    private x2(int i) {
        this.a = s2.a((i >> 3) & 3);
        this.b = (byte) (i & 7);
    }

    static x2 a(int i, int i2) {
        x2 x2VarB = b(i, i2);
        return x2VarB != null ? x2VarB : b(i ^ 21522, i2 ^ 21522);
    }

    private static x2 b(int i, int i2) {
        int iC;
        int i3 = Integer.MAX_VALUE;
        int i4 = 0;
        for (int[] iArr : c) {
            int i5 = iArr[0];
            if (i5 == i || i5 == i2) {
                return new x2(iArr[1]);
            }
            int iC2 = c(i, i5);
            if (iC2 < i3) {
                i4 = iArr[1];
                i3 = iC2;
            }
            if (i != i2 && (iC = c(i2, i5)) < i3) {
                i4 = iArr[1];
                i3 = iC;
            }
        }
        if (i3 <= 3) {
            return new x2(i4);
        }
        return null;
    }

    static int c(int i, int i2) {
        return Integer.bitCount(i ^ i2);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof x2)) {
            return false;
        }
        x2 x2Var = (x2) obj;
        return this.a == x2Var.a && this.b == x2Var.b;
    }

    public int hashCode() {
        return (this.a.ordinal() << 3) | this.b;
    }

    byte a() {
        return this.b;
    }

    s2 b() {
        return this.a;
    }
}
