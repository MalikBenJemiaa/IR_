package com.huawei.hms.scankit.p;

import android.graphics.Bitmap;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.Rect;
import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: ParticleSystem.java */
/* JADX INFO: loaded from: classes4.dex */
public class j5 {
    private static final Object r = new Object();
    private int c;
    private long d;
    private boolean e;
    private float f;
    private int[] g;
    private int h;
    private int i;
    private int j;
    private int k;
    private int l;
    private Path n;
    private PathMeasure o;
    private final ArrayList<e5> a = new ArrayList<>();
    private final ArrayList<e5> b = new ArrayList<>();
    private boolean m = false;
    private f5 p = new f5();
    private h5 q = new h5();

    public j5(int i, long j) {
        a(i, j);
        a((Bitmap) null);
    }

    private void a(q3 q3Var) {
        if (this.q == null) {
            this.q = new h5();
        }
        this.q.a(q3Var);
    }

    public j5 b(float f, float f2) {
        a(new i5(f, f2));
        return this;
    }

    public List<e5> c() {
        List<e5> listUnmodifiableList;
        synchronized (r) {
            listUnmodifiableList = Collections.unmodifiableList(this.b);
        }
        return listUnmodifiableList;
    }

    public void b(long j) {
        boolean z = this.e;
        float f = this.f * j;
        ArrayList arrayList = new ArrayList();
        synchronized (r) {
            while (z) {
                if (this.a.isEmpty() || this.h >= f) {
                    break;
                } else {
                    a(j);
                }
            }
            Iterator<e5> it2 = this.b.iterator();
            while (it2.hasNext()) {
                e5 next = it2.next();
                if (!next.a(j)) {
                    it2.remove();
                    arrayList.add(next);
                }
            }
        }
        this.a.addAll(arrayList);
    }

    public j5 a(int i, int i2, long j, long j2, Interpolator interpolator) {
        a(new r4(i, i2, j, j2, interpolator));
        return this;
    }

    private void a(p3 p3Var) {
        if (this.p == null) {
            this.p = new f5();
        }
        this.p.a(p3Var);
    }

    private void a(int i, long j) {
        this.g = new int[2];
        this.c = i;
        this.d = j;
    }

    private void a(Bitmap bitmap) {
        for (int i = 0; i < this.c; i++) {
            this.a.add(new e5(bitmap));
        }
    }

    public void a(Rect rect, int i) {
        a(rect);
        a(i);
    }

    private void a(int i) {
        synchronized (r) {
            this.h = 0;
        }
        this.f = i / 1000.0f;
        this.e = true;
    }

    private void b() {
        ArrayList arrayList;
        synchronized (r) {
            arrayList = new ArrayList(this.b);
        }
        this.a.addAll(arrayList);
    }

    private void a(Rect rect) {
        int i = rect.left - this.g[0];
        this.j = i;
        this.i = i + rect.width();
        int i2 = rect.top - this.g[1];
        this.l = i2;
        this.k = i2 + rect.height();
    }

    private void a(long j) {
        PathMeasure pathMeasure;
        e5 e5VarRemove = this.a.remove(0);
        this.q.a(e5VarRemove);
        if (this.m && (pathMeasure = this.o) != null) {
            float[] fArrA = a(0.0f, pathMeasure.getLength());
            e5VarRemove.a(this.d, (int) fArrA[0], (int) fArrA[1], j, this.p);
        } else {
            e5VarRemove.a(this.d, a(this.j, this.i), a(this.l, this.k), j, this.p);
        }
        synchronized (r) {
            this.b.add(e5VarRemove);
            this.h++;
        }
    }

    private int a(int i, int i2) {
        if (i == i2) {
            return i;
        }
        if (i < i2) {
            return u5.a(i2 - i) + i;
        }
        return u5.a(i - i2) + i2;
    }

    private float[] a(float f, float f2) {
        float fA;
        if (Float.compare(f, f2) <= 0) {
            fA = u5.a(f2 - f) + f;
        } else {
            fA = f2 + u5.a(f - f2);
        }
        if (this.o == null) {
            this.o = new PathMeasure(this.n, true);
        }
        float[] fArr = new float[2];
        this.o.getPosTan(fA, fArr, null);
        float f3 = fArr[0];
        int[] iArr = this.g;
        fArr[0] = f3 - iArr[0];
        fArr[1] = fArr[1] - iArr[1];
        return fArr;
    }

    public void a() {
        b();
    }
}
