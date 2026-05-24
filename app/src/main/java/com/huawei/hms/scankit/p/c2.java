package com.huawei.hms.scankit.p;

/* JADX INFO: compiled from: Dimension.java */
/* JADX INFO: loaded from: classes4.dex */
public final class c2 {
    private final int a;
    private final int b;

    public int a() {
        return this.b;
    }

    public int b() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof c2) {
            c2 c2Var = (c2) obj;
            if (this.a == c2Var.a && this.b == c2Var.b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (this.a * 32713) + this.b;
    }

    public String toString() {
        return this.a + "x" + this.b;
    }
}
