package com.huawei.hms.scankit.p;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import java.util.List;

/* JADX INFO: compiled from: ParticleEffect.java */
/* JADX INFO: loaded from: classes4.dex */
public class g5 {
    private long a = 0;
    private long b = 0;
    private int c;
    private int d;
    private int e;
    private float f;
    private Rect g;
    private j5 h;

    public g5(j5 j5Var, Rect rect, int i, float f, int[] iArr) {
        this.c = 0;
        this.d = 0;
        this.h = j5Var;
        this.g = rect;
        this.e = i;
        if (iArr != null && iArr.length >= 2) {
            this.c = iArr[0];
            this.d = iArr[1];
        }
        this.f = f;
        c();
    }

    private void a() {
        j5 j5Var = this.h;
        if (j5Var != null) {
            j5Var.a();
        }
    }

    private int b() {
        float fA = u5.a(1.0f);
        int iRed = Color.red(this.c);
        int iBlue = Color.blue(this.c);
        return Color.rgb((int) (iRed + ((Color.red(this.d) - iRed) * fA) + 0.5f), (int) (Color.green(this.c) + ((Color.green(this.d) - r3) * fA) + 0.5f), (int) (iBlue + ((Color.blue(this.d) - iBlue) * fA) + 0.5f));
    }

    private void c() {
        Rect rect;
        a();
        this.b = 0L;
        this.a = System.currentTimeMillis();
        j5 j5Var = this.h;
        if (j5Var == null || (rect = this.g) == null) {
            return;
        }
        j5Var.a(rect, this.e);
    }

    public void a(Canvas canvas, Rect rect) {
        if (this.h == null || canvas == null || rect == null) {
            return;
        }
        long jCurrentTimeMillis = this.b + (System.currentTimeMillis() - this.a);
        this.b = jCurrentTimeMillis;
        this.h.b(jCurrentTimeMillis);
        List<e5> listC = this.h.c();
        if (listC == null || listC.isEmpty()) {
            return;
        }
        a(canvas, rect, listC);
        this.a = System.currentTimeMillis();
    }

    private void a(Canvas canvas, Rect rect, List<e5> list) {
        for (e5 e5Var : list) {
            Paint paint = new Paint();
            if (e5Var.b() == 0) {
                e5Var.b(b());
            }
            paint.setColor(e5Var.b());
            boolean z = e5Var.d() > ((float) Math.max(rect.top, rect.bottom)) || e5Var.d() < ((float) Math.min(rect.top, rect.bottom));
            float fD = 0.0f;
            if (rect.height() != 0 && rect.width() != 0 && !z) {
                fD = (rect.bottom - e5Var.d()) / rect.height();
            }
            int iA = (int) (e5Var.a() * Math.abs(fD));
            if (iA > 0) {
                paint.setAlpha(iA);
                canvas.drawCircle(e5Var.c(), e5Var.d(), e5Var.f() * this.f, paint);
            }
        }
    }
}
