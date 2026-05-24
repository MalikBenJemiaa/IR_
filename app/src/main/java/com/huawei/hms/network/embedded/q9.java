package com.huawei.hms.network.embedded;

import com.huawei.hms.network.embedded.y9;
import com.huawei.hms.network.embedded.y9.a;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public final class q9 extends k9 {
    public static final int o = 5;
    public static final int p = 2;
    public static final int q = 32;
    public static final /* synthetic */ boolean r = true;
    public int j = 5;
    public int k = 2;
    public int l = 32;
    public final List<b> m = new ArrayList();
    public int n = 2;

    public class a implements a9 {
        public a() {
        }

        @Override // com.huawei.hms.network.embedded.a9
        public void onFailure(z8 z8Var, IOException iOException) {
        }

        @Override // com.huawei.hms.network.embedded.a9
        public void onResponse(z8 z8Var, ba baVar) throws IOException {
            if (baVar != null) {
                baVar.close();
            }
        }
    }

    public final class b {
        public static final /* synthetic */ boolean h = true;
        public String a;
        public int b;
        public String c;
        public int d;
        public int e;
        public int f = 1;

        public b(String str, int i, String str2) {
            this.a = str;
            this.b = i;
            this.c = str2;
            a(str, i, str2);
        }

        private void a(String str, int i, String str2) {
            if (!h && !Thread.holdsLock(q9.this)) {
                throw new AssertionError();
            }
            Iterator<y9.a> it2 = q9.this.f.iterator();
            int i2 = 0;
            while (it2.hasNext()) {
                s9 s9VarK = it2.next().h().k();
                if (s9VarK.h().equals(str) && s9VarK.n() == i && s9VarK.s().equals(str2)) {
                    i2++;
                }
            }
            this.e = i2;
            Iterator<y9.a> it3 = q9.this.e.iterator();
            while (it3.hasNext()) {
                s9 s9VarK2 = it3.next().h().k();
                if (s9VarK2.h().equals(str) && s9VarK2.n() == i && s9VarK2.s().equals(str2)) {
                    i2++;
                }
            }
            this.d = i2;
        }
    }

    public q9() {
    }

    public q9(ExecutorService executorService) {
        this.d = executorService;
    }

    private b a(z9 z9Var) {
        return c(z9Var.k().h(), z9Var.k().n(), z9Var.k().s());
    }

    private <T> void a(Deque<T> deque, T t) {
        Runnable runnable;
        synchronized (this) {
            if (!deque.remove(t)) {
                throw new AssertionError("Call wasn't in-flight!");
            }
            runnable = this.c;
        }
        if (l() || runnable == null) {
            return;
        }
        runnable.run();
    }

    private boolean a(y9.a aVar, b bVar) {
        if (bVar.d == 0) {
            s9 s9VarK = aVar.h().k();
            if (!aVar.d().c(s9VarK.h(), s9VarK.n(), s9VarK.s())) {
                b(s9VarK.h(), s9VarK.n(), s9VarK.s());
                c(aVar);
                return false;
            }
        }
        bVar.d++;
        this.e.add(aVar);
        return true;
    }

    private void b(y9.a aVar, b bVar) {
        int i;
        boolean z;
        synchronized (this) {
            if (bVar.d == this.l + 1) {
                s9 s9VarK = aVar.h().k();
                bVar.f = aVar.d().b(s9VarK.h(), s9VarK.n(), s9VarK.s());
            }
            i = bVar.f;
            if (this.l * i * this.n >= bVar.d || i >= this.k) {
                z = false;
            } else {
                bVar.f++;
                bVar.e++;
                z = true;
            }
        }
        if (z) {
            z8 z8VarA = aVar.d().a(aVar.h().i().b("Http2ConnectionIndex", Integer.toString(i + 1)).a());
            if (z8VarA instanceof y9) {
                y9 y9Var = (y9) z8VarA;
                a aVar2 = new a();
                Objects.requireNonNull(y9Var);
                y9.a aVar3 = y9Var.new a(aVar2);
                aVar3.i();
                synchronized (this) {
                    this.f.add(aVar3);
                }
                aVar3.a(i());
            }
        }
    }

    private b c(String str, int i, String str2) {
        for (b bVar : this.m) {
            if (bVar.a.equals(str) && bVar.b == i && bVar.c.equals(str2)) {
                return bVar;
            }
        }
        return null;
    }

    private void c(y9.a aVar) {
        this.e.add(aVar);
    }

    private int d(y9.a aVar) {
        return aVar.c().get() - e(aVar);
    }

    private int e(y9.a aVar) {
        int i = 0;
        for (b bVar : this.m) {
            if (bVar.a.equals(aVar.g())) {
                i += bVar.e;
            }
        }
        return i;
    }

    private boolean l() {
        boolean z;
        int i;
        int iD;
        if (!r && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            Iterator<y9.a> it2 = this.e.iterator();
            while (true) {
                z = true;
                if (!it2.hasNext()) {
                    break;
                }
                y9.a next = it2.next();
                if (this.f.size() >= this.a) {
                    break;
                }
                b bVarA = a(next.h());
                if (bVarA != null) {
                    i = this.l;
                    iD = e(next);
                } else {
                    i = this.j;
                    iD = d(next);
                }
                if (iD < i) {
                    it2.remove();
                    next.c().incrementAndGet();
                    arrayList.add(next);
                    this.f.add(next);
                    if (bVarA != null) {
                        bVarA.e++;
                    }
                }
            }
            if (d() <= 0) {
                z = false;
            }
        }
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            ((y9.a) it3.next()).a(i());
        }
        return z;
    }

    @Override // com.huawei.hms.network.embedded.k9, com.huawei.hms.network.embedded.u8
    public void a(y9.a aVar) {
        boolean zA;
        y9.a aVarA;
        synchronized (this) {
            if (aVar == null) {
                return;
            }
            b bVarA = a(aVar.h());
            if (bVarA != null) {
                zA = a(aVar, bVarA);
            } else {
                c(aVar);
                zA = false;
            }
            if (!aVar.f().d && (aVarA = a(aVar.g())) != null) {
                aVar.a(aVarA);
            }
            l();
            if (zA) {
                b(aVar, bVarA);
            }
        }
    }

    @Override // com.huawei.hms.network.embedded.k9, com.huawei.hms.network.embedded.u8
    public void a(String str, int i, String str2) {
        synchronized (this) {
            if (c(str, i, str2) != null) {
                return;
            }
            this.m.add(new b(str, i, str2));
            l();
        }
    }

    @Override // com.huawei.hms.network.embedded.k9, com.huawei.hms.network.embedded.u8
    public void b(y9.a aVar) {
        synchronized (this) {
            b bVarA = a(aVar.h());
            if (bVarA != null) {
                bVarA.d--;
                bVarA.e--;
                if (aVar.e()) {
                    s9 s9VarK = aVar.h().k();
                    bVarA.f = aVar.d().b(s9VarK.h(), s9VarK.n(), s9VarK.s());
                }
            }
        }
        aVar.c().decrementAndGet();
        a(this.f, aVar);
    }

    @Override // com.huawei.hms.network.embedded.k9, com.huawei.hms.network.embedded.u8
    public void b(y9 y9Var) {
        a(this.g, y9Var);
    }

    @Override // com.huawei.hms.network.embedded.k9, com.huawei.hms.network.embedded.u8
    public void b(String str, int i, String str2) {
        synchronized (this) {
            Iterator<b> it2 = this.m.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                b next = it2.next();
                if (next.a.equals(str) && next.b == i && next.c.equals(str2)) {
                    it2.remove();
                    break;
                }
            }
        }
    }

    public void c(int i) {
        if (i < 1) {
            throw new IllegalArgumentException("max < 1: " + i);
        }
        synchronized (this) {
            this.j = i;
        }
        l();
    }

    public void d(int i) {
        if (i < 1) {
            throw new IllegalArgumentException("max < 1: " + i);
        }
        this.k = i;
    }

    public void e(int i) {
        if (i < 1) {
            throw new IllegalArgumentException("max < 1: " + i);
        }
        synchronized (this) {
            this.l = i;
        }
        l();
    }

    @Override // com.huawei.hms.network.embedded.k9, com.huawei.hms.network.embedded.u8
    public int h() {
        return this.k;
    }

    public int j() {
        int i;
        synchronized (this) {
            i = this.j;
        }
        return i;
    }

    public int k() {
        int i;
        synchronized (this) {
            i = this.l;
        }
        return i;
    }
}
