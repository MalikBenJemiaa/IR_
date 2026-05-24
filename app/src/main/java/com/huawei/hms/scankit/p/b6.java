package com.huawei.hms.scankit.p;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: ResultPoint.java */
/* JADX INFO: loaded from: classes4.dex */
public class b6 implements Parcelable {
    public static final Parcelable.Creator<b6> CREATOR = new a();
    private final float a;
    private final float b;
    private int c;
    private boolean d;

    /* JADX INFO: compiled from: ResultPoint.java */
    class a implements Parcelable.Creator<b6> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public b6 createFromParcel(Parcel parcel) {
            return new b6(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public b6[] newArray(int i) {
            return new b6[i];
        }
    }

    public b6(float f, float f2, int i) {
        this.d = false;
        this.a = f;
        this.b = f2;
        this.c = i;
    }

    public int a() {
        return this.c;
    }

    public final float b() {
        return this.a;
    }

    public final float c() {
        return this.b;
    }

    public boolean d() {
        return this.d;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof b6) {
            b6 b6Var = (b6) obj;
            if (Math.abs(this.a - b6Var.a) < 1.0E-4d && Math.abs(this.b - b6Var.b) < 1.0E-4d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (Float.floatToIntBits(this.a) * 31) + Float.floatToIntBits(this.b);
    }

    public final String toString() {
        return "(" + this.a + ',' + this.b + com.huawei.hms.network.embedded.i6.k;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeFloat(this.a);
        parcel.writeFloat(this.b);
    }

    public static void a(b6[] b6VarArr) {
        float fA = a(b6VarArr[0], b6VarArr[1]);
        float fA2 = a(b6VarArr[1], b6VarArr[2]);
        float fA3 = a(b6VarArr[0], b6VarArr[2]);
        int[] iArrA = a(fA2, fA, fA3);
        int i = iArrA[0];
        int i2 = iArrA[1];
        int i3 = iArrA[2];
        b6 b6Var = b6VarArr[i];
        b6 b6Var2 = b6VarArr[i2];
        b6 b6Var3 = b6VarArr[i3];
        float[] fArr = {fA2, fA3, fA};
        if (c3.j % 2 == 0 && fArr[i2] / fArr[i] < 1.1d) {
            b6Var = b6VarArr[i];
            b6Var2 = b6VarArr[i2];
            b6Var3 = b6VarArr[i3];
        }
        if (a(b6Var2, b6Var, b6Var3) < 0.0f) {
            b6 b6Var4 = b6Var3;
            b6Var3 = b6Var2;
            b6Var2 = b6Var4;
        }
        b6VarArr[0] = b6Var2;
        b6VarArr[1] = b6Var;
        b6VarArr[2] = b6Var3;
    }

    public b6(float f, float f2) {
        this.c = 0;
        this.d = false;
        this.a = f;
        this.b = f2;
    }

    public b6(float f, float f2, boolean z) {
        this.c = 0;
        this.a = f;
        this.b = f2;
        this.d = z;
    }

    private static int[] a(float f, float f2, float f3) {
        int i;
        int i2;
        int i3 = 1;
        int i4 = 0;
        int i5 = 2;
        if (f < f2 || f < f3) {
            if (f3 < f || f3 < f2) {
                if (f > f) {
                    i = 2;
                    i5 = 1;
                    i3 = i;
                } else {
                    i4 = 1;
                    i3 = 2;
                    i5 = 0;
                }
            } else if (f <= f2) {
                i2 = 2;
                i5 = 0;
                i4 = i2;
            }
        } else if (f2 > f3) {
            i2 = 2;
            i5 = 1;
            i3 = 0;
            i4 = i2;
        } else {
            i = 0;
            i4 = 1;
            i3 = i;
        }
        return new int[]{i3, i4, i5};
    }

    public static float a(b6 b6Var, b6 b6Var2) {
        return c4.a(b6Var.a, b6Var.b, b6Var2.a, b6Var2.b);
    }

    private static float a(b6 b6Var, b6 b6Var2, b6 b6Var3) {
        float f = b6Var2.a;
        float f2 = b6Var2.b;
        return ((b6Var3.a - f) * (b6Var.b - f2)) - ((b6Var3.b - f2) * (b6Var.a - f));
    }

    protected b6(Parcel parcel) {
        this.c = 0;
        this.d = false;
        this.a = parcel.readFloat();
        this.b = parcel.readFloat();
    }
}
