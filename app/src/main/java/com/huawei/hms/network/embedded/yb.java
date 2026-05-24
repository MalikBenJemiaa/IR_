package com.huawei.hms.network.embedded;

/* JADX INFO: loaded from: classes4.dex */
public final class yb {
    public final kd a;
    public final kd b;
    public final int c;
    public static final kd d = kd.d(":");
    public static final String e = ":status";
    public static final kd j = kd.d(e);
    public static final String f = ":method";
    public static final kd k = kd.d(f);
    public static final String g = ":path";
    public static final kd l = kd.d(g);
    public static final String h = ":scheme";
    public static final kd m = kd.d(h);
    public static final String i = ":authority";
    public static final kd n = kd.d(i);

    public yb(kd kdVar, kd kdVar2) {
        this.a = kdVar;
        this.b = kdVar2;
        this.c = kdVar.k() + 32 + kdVar2.k();
    }

    public yb(kd kdVar, String str) {
        this(kdVar, kd.d(str));
    }

    public yb(String str, String str2) {
        this(kd.d(str), kd.d(str2));
    }

    public boolean equals(Object obj) {
        if (obj instanceof yb) {
            yb ybVar = (yb) obj;
            if (this.a.equals(ybVar.a) && this.b.equals(ybVar.b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.a.hashCode() + 527) * 31) + this.b.hashCode();
    }

    public String toString() {
        return la.a("%s: %s", this.a.o(), this.b.o());
    }
}
