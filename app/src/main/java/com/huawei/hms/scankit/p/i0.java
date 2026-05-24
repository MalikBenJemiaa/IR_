package com.huawei.hms.scankit.p;

import android.graphics.Rect;

/* JADX INFO: compiled from: CameraMeteringData.java */
/* JADX INFO: loaded from: classes4.dex */
public class i0 {
    private int a;
    private Rect b;

    /* JADX INFO: compiled from: CameraMeteringData.java */
    public static class a {
        public Rect a;
        public int b;

        public a(Rect rect, int i) {
            this.a = rect;
            this.b = i;
        }
    }

    public i0(int i, Rect rect) {
        this.a = i;
        this.b = new Rect(rect);
    }

    public int a() {
        return this.a;
    }

    public Rect b() {
        return this.b;
    }
}
