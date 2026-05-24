package com.huawei.hms.network.embedded;

import java.io.IOException;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public class o implements m {
    public b a;
    public a[] b;
    public c[] c;

    public static class a extends p implements Serializable {
        public final int a;
        public final int b;
        public final int c;
        public final int d;
        public final float e;
        public final float f;
        public final int g;
        public final int h;
        public final boolean i;

        public a(t tVar) throws IOException {
            this.a = tVar.readInt();
            this.b = tVar.readInt();
            this.c = tVar.readInt();
            this.d = tVar.readInt();
            boolean zE = e();
            float fT = tVar.t();
            if (zE) {
                this.e = fT;
                this.f = Float.NaN;
            } else {
                this.f = fT;
                this.e = Float.NaN;
            }
            this.g = j();
            this.h = c();
            this.i = e();
        }

        @Override // com.huawei.hms.network.embedded.p, com.huawei.hms.network.embedded.a
        public int b() {
            return this.c;
        }

        @Override // com.huawei.hms.network.embedded.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public int a(q qVar) {
            float fA = qVar.a(this.h);
            return fA != fA ? this.g : fA < this.f ? this.b : this.c;
        }

        @Override // com.huawei.hms.network.embedded.p, com.huawei.hms.network.embedded.a
        public int c() {
            return (int) (((long) this.d) & 2147483647L);
        }

        @Override // com.huawei.hms.network.embedded.p, com.huawei.hms.network.embedded.a
        public float d() {
            return this.e;
        }

        @Override // com.huawei.hms.network.embedded.a
        public boolean e() {
            return this.b == -1;
        }

        @Override // com.huawei.hms.network.embedded.p, com.huawei.hms.network.embedded.a
        public int f() {
            return this.b;
        }

        @Override // com.huawei.hms.network.embedded.p
        public boolean g() {
            return (this.d >>> 31) != 0;
        }

        @Override // com.huawei.hms.network.embedded.p
        public int h() {
            return this.a;
        }

        @Override // com.huawei.hms.network.embedded.p
        public float i() {
            return this.f;
        }

        public int j() {
            return g() ? this.b : this.c;
        }
    }

    public static class b implements Serializable {
        public final int a;
        public final int b;
        public final int c;
        public final int d;
        public final int e;
        public final int f;
        public final int[] g;

        public b(t tVar) throws IOException {
            this.a = tVar.readInt();
            this.b = tVar.readInt();
            this.c = tVar.readInt();
            this.d = tVar.readInt();
            this.e = tVar.readInt();
            this.f = tVar.readInt();
            this.g = tVar.g(31);
        }
    }

    public static class c implements com.huawei.hms.network.embedded.b, Serializable {
        public final float a;
        public final float b;
        public final float c;
        public final int d;

        public c(t tVar) throws IOException {
            this.a = tVar.t();
            this.b = tVar.t();
            this.c = tVar.t();
            this.d = tVar.readInt();
        }

        @Override // com.huawei.hms.network.embedded.b
        public float b() {
            return this.b;
        }
    }

    @Override // com.huawei.hms.network.embedded.m
    public float a(q qVar, int i) {
        a aVar = this.b[i];
        while (!aVar.i) {
            aVar = this.b[aVar.a(qVar)];
        }
        return aVar.e;
    }

    @Override // com.huawei.hms.network.embedded.m
    public int a(q qVar) {
        int iA = 0;
        while (true) {
            a aVar = this.b[iA];
            if (aVar.i) {
                return iA;
            }
            iA = aVar.a(qVar);
        }
    }

    @Override // com.huawei.hms.network.embedded.m
    public void a(q qVar, StringBuilder sb) {
        int i = 0;
        while (true) {
            a aVar = this.b[i];
            if (aVar.i) {
                return;
            }
            int iA = aVar.a(qVar);
            sb.append(iA == aVar.b ? "L" : "R");
            i = iA;
        }
    }

    public void a(t tVar) throws IOException {
        int i;
        b bVar = new b(tVar);
        this.a = bVar;
        this.b = new a[bVar.b];
        int i2 = 0;
        while (true) {
            i = this.a.b;
            if (i2 >= i) {
                break;
            }
            this.b[i2] = new a(tVar);
            i2++;
        }
        this.c = new c[i];
        for (int i3 = 0; i3 < this.a.b; i3++) {
            this.c[i3] = new c(tVar);
        }
    }

    @Override // com.huawei.hms.network.embedded.m
    public a[] a() {
        return this.b;
    }

    public c[] b() {
        return this.c;
    }
}
