package com.huawei.hms.scankit.p;

import androidx.media3.extractor.ts.PsExtractor;
import androidx.media3.extractor.ts.TsExtractor;

/* JADX INFO: compiled from: SymbolInfo.java */
/* JADX INFO: loaded from: classes4.dex */
public class k6 {
    static final k6[] i;
    private static k6[] j;
    private final boolean a;
    private final int b;
    private final int c;
    public final int d;
    public final int e;
    private final int f;
    private final int g;
    private final int h;

    static {
        k6[] k6VarArr = {new k6(false, 3, 5, 8, 8, 1), new k6(false, 5, 7, 10, 10, 1), new k6(true, 5, 7, 16, 6, 1), new k6(false, 8, 10, 12, 12, 1), new k6(true, 10, 11, 14, 6, 2), new k6(false, 12, 12, 14, 14, 1), new k6(true, 16, 14, 24, 10, 1), new k6(false, 18, 14, 16, 16, 1), new k6(false, 22, 18, 18, 18, 1), new k6(true, 22, 18, 16, 10, 2), new k6(false, 30, 20, 20, 20, 1), new k6(true, 32, 24, 16, 14, 2), new k6(false, 36, 24, 22, 22, 1), new k6(false, 44, 28, 24, 24, 1), new k6(true, 49, 28, 22, 14, 2), new k6(false, 62, 36, 14, 14, 4), new k6(false, 86, 42, 16, 16, 4), new k6(false, 114, 48, 18, 18, 4), new k6(false, 144, 56, 20, 20, 4), new k6(false, 174, 68, 22, 22, 4), new k6(false, 204, 84, 24, 24, 4, 102, 42), new k6(false, 280, 112, 14, 14, 16, 140, 56), new k6(false, 368, 144, 16, 16, 16, 92, 36), new k6(false, 456, PsExtractor.AUDIO_STREAM, 18, 18, 16, 114, 48), new k6(false, 576, 224, 20, 20, 16, 144, 56), new k6(false, 696, 272, 22, 22, 16, 174, 68), new k6(false, 816, 336, 24, 24, 16, TsExtractor.TS_STREAM_TYPE_DTS_HD, 56), new k6(false, 1050, 408, 18, 18, 36, 175, 68), new k6(false, 1304, 496, 20, 20, 36, 163, 62), new d1()};
        i = k6VarArr;
        j = k6VarArr;
    }

    public k6(boolean z, int i2, int i3, int i4, int i5, int i6) {
        this(z, i2, i3, i4, i5, i6, i2, i3);
    }

    public static k6 a(int i2, l6 l6Var, c2 c2Var, c2 c2Var2, boolean z) {
        for (k6 k6Var : j) {
            if (!(l6Var == l6.FORCE_SQUARE && k6Var.a) && ((l6Var != l6.FORCE_RECTANGLE || k6Var.a) && ((c2Var == null || (k6Var.h() >= c2Var.b() && k6Var.g() >= c2Var.a())) && ((c2Var2 == null || (k6Var.h() <= c2Var2.b() && k6Var.g() <= c2Var2.a())) && i2 <= k6Var.b)))) {
                return k6Var;
            }
        }
        if (z) {
            throw new IllegalArgumentException("Can't find a symbol arrangement that matches the message. Data codewords: " + i2);
        }
        return null;
    }

    private int c() {
        int i2 = this.f;
        int i3 = 1;
        if (i2 != 1) {
            i3 = 2;
            if (i2 != 2 && i2 != 4) {
                if (i2 == 16) {
                    return 4;
                }
                if (i2 == 36) {
                    return 6;
                }
                throw new IllegalStateException("Cannot handle this number of data regions");
            }
        }
        return i3;
    }

    private int i() {
        int i2 = this.f;
        if (i2 == 1 || i2 == 2) {
            return 1;
        }
        if (i2 == 4) {
            return 2;
        }
        if (i2 == 16) {
            return 4;
        }
        if (i2 == 36) {
            return 6;
        }
        throw new IllegalStateException("Cannot handle this number of data regions");
    }

    public final int b() {
        return this.c;
    }

    public int d() {
        return this.b / this.g;
    }

    public final int e() {
        return i() * this.e;
    }

    public final int f() {
        return c() * this.d;
    }

    public final int g() {
        return e() + (i() * 2);
    }

    public final int h() {
        return f() + (c() * 2);
    }

    public final String toString() {
        return (this.a ? "Rectangular Symbol:" : "Square Symbol:") + " data region " + this.d + 'x' + this.e + ", symbol size " + h() + 'x' + g() + ", symbol data size " + f() + 'x' + e() + ", codewords " + this.b + '+' + this.c;
    }

    k6(boolean z, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        this.a = z;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
        this.g = i7;
        this.h = i8;
    }

    public final int b(int i2) {
        return this.h;
    }

    public final int a() {
        return this.b;
    }

    public int a(int i2) {
        return this.g;
    }
}
