package com.huawei.hms.network.embedded;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class ic {
    public static final int c = 65535;
    public static final int d = 1;
    public static final int e = 2;
    public static final int f = 4;
    public static final int g = 5;
    public static final int h = 6;
    public static final int i = 7;
    public static final int j = 10;
    public int a;
    public final int[] b = new int[10];

    public int a(int i2) {
        return this.b[i2];
    }

    public ic a(int i2, int i3) {
        if (i2 >= 0) {
            int[] iArr = this.b;
            if (i2 < iArr.length) {
                this.a = (1 << i2) | this.a;
                iArr[i2] = i3;
            }
        }
        return this;
    }

    public void a() {
        this.a = 0;
        Arrays.fill(this.b, 0);
    }

    public void a(ic icVar) {
        for (int i2 = 0; i2 < 10; i2++) {
            if (icVar.e(i2)) {
                a(i2, icVar.a(i2));
            }
        }
    }

    public boolean a(boolean z) {
        return ((this.a & 4) != 0 ? this.b[2] : z ? 1 : 0) == 1;
    }

    public int b() {
        if ((this.a & 2) != 0) {
            return this.b[1];
        }
        return -1;
    }

    public int b(int i2) {
        return (this.a & 16) != 0 ? this.b[4] : i2;
    }

    public int c() {
        if ((this.a & 128) != 0) {
            return this.b[7];
        }
        return 65535;
    }

    public int c(int i2) {
        return (this.a & 32) != 0 ? this.b[5] : i2;
    }

    public int d() {
        return Integer.bitCount(this.a);
    }

    public int d(int i2) {
        return (this.a & 64) != 0 ? this.b[6] : i2;
    }

    public boolean e(int i2) {
        return ((1 << i2) & this.a) != 0;
    }
}
