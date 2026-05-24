package com.huawei.hms.scankit.p;

import androidx.media3.exoplayer.analytics.AnalyticsListener;

/* JADX INFO: compiled from: GenericGF.java */
/* JADX INFO: loaded from: classes4.dex */
public final class z2 {
    public static final z2 h = new z2(4201, 4096, 1);
    public static final z2 i = new z2(AnalyticsListener.EVENT_RENDERER_READY_CHANGED, 1024, 1);
    public static final z2 j;
    public static final z2 k;
    public static final z2 l;
    public static final z2 m;
    public static final z2 n;
    public static final z2 o;
    private final int[] a;
    private final int[] b;
    private final a3 c;
    private final a3 d;
    private final int e;
    private final int f;
    private final int g;

    static {
        z2 z2Var = new z2(67, 64, 1);
        j = z2Var;
        k = new z2(19, 16, 1);
        l = new z2(285, 256, 0);
        z2 z2Var2 = new z2(301, 256, 1);
        m = z2Var2;
        n = z2Var2;
        o = z2Var;
    }

    public z2(int i2, int i3, int i4) {
        this.f = i2;
        this.e = i3;
        this.g = i4;
        this.a = new int[i3];
        this.b = new int[i3];
        int i5 = 1;
        for (int i6 = 0; i6 < i3; i6++) {
            this.a[i6] = i5;
            i5 *= 2;
            if (i5 >= i3) {
                i5 = (i5 ^ i2) & (i3 - 1);
            }
        }
        for (int i7 = 0; i7 < i3 - 1; i7++) {
            this.b[this.a[i7]] = i7;
        }
        this.c = new a3(this, new int[]{0});
        this.d = new a3(this, new int[]{1});
    }

    static int a(int i2, int i3) {
        return i2 ^ i3;
    }

    int a(int i2) {
        if (c7.a(this.a, i2)) {
            return this.a[i2];
        }
        return -1;
    }

    a3 b() {
        return this.d;
    }

    int c(int i2) {
        if (i2 != 0) {
            return this.b[i2];
        }
        throw new IllegalArgumentException();
    }

    a3 d() {
        return this.c;
    }

    public String toString() {
        return "GF(0x" + Integer.toHexString(this.f) + ',' + this.e + com.huawei.hms.network.embedded.i6.k;
    }

    a3 b(int i2, int i3) {
        if (i2 < 0) {
            throw new IllegalArgumentException();
        }
        if (i3 == 0) {
            return this.c;
        }
        int[] iArr = new int[i2 + 1];
        iArr[0] = i3;
        return new a3(this, iArr);
    }

    public int a() {
        return this.g;
    }

    int c(int i2, int i3) {
        if (i2 == 0 || i3 == 0) {
            return 0;
        }
        int[] iArr = this.a;
        int[] iArr2 = this.b;
        return iArr[(iArr2[i2] + iArr2[i3]) % (this.e - 1)];
    }

    public int c() {
        return this.e;
    }

    int b(int i2) {
        if (i2 != 0) {
            return this.a[(this.e - this.b[i2]) - 1];
        }
        throw new ArithmeticException();
    }
}
