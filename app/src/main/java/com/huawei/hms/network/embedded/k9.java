package com.huawei.hms.network.embedded;

import com.huawei.hms.network.embedded.y9;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public class k9 extends u8 {
    public static final int h = 1;
    public static final /* synthetic */ boolean i = true;

    @Nullable
    public Runnable c;

    @Nullable
    public ExecutorService d;
    public int a = 64;
    public int b = 5;
    public final Deque<y9.a> e = new ArrayDeque();
    public final Deque<y9.a> f = new ArrayDeque();
    public final Deque<y9> g = new ArrayDeque();

    public k9() {
    }

    public k9(ExecutorService executorService) {
        this.d = executorService;
    }

    private <T> void a(Deque<T> deque, T t) {
        Runnable runnable;
        synchronized (this) {
            if (!deque.remove(t)) {
                throw new AssertionError("Call wasn't in-flight!");
            }
            runnable = this.c;
        }
        if (j() || runnable == null) {
            return;
        }
        runnable.run();
    }

    private boolean j() {
        int i2;
        boolean z;
        if (!i && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            Iterator<y9.a> it2 = this.e.iterator();
            while (it2.hasNext()) {
                y9.a next = it2.next();
                if (this.f.size() >= this.a) {
                    break;
                }
                if (next.c().get() < this.b) {
                    it2.remove();
                    next.c().incrementAndGet();
                    arrayList.add(next);
                    this.f.add(next);
                }
            }
            z = d() > 0;
        }
        int size = arrayList.size();
        for (i2 = 0; i2 < size; i2++) {
            ((y9.a) arrayList.get(i2)).a(i());
        }
        return z;
    }

    @Nullable
    public y9.a a(String str) {
        for (y9.a aVar : this.f) {
            if (aVar.g().equals(str)) {
                return aVar;
            }
        }
        for (y9.a aVar2 : this.e) {
            if (aVar2.g().equals(str)) {
                return aVar2;
            }
        }
        return null;
    }

    @Override // com.huawei.hms.network.embedded.ha
    public synchronized List<z8> a() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator<y9.a> it2 = this.e.iterator();
        while (it2.hasNext()) {
            arrayList.add(it2.next().f());
        }
        return Collections.unmodifiableList(arrayList);
    }

    @Override // com.huawei.hms.network.embedded.ha
    public void a(int i2) {
        if (i2 < 1) {
            throw new IllegalArgumentException("max < 1: " + i2);
        }
        synchronized (this) {
            this.b = i2;
        }
        j();
    }

    @Override // com.huawei.hms.network.embedded.u8
    public void a(y9.a aVar) {
        y9.a aVarA;
        synchronized (this) {
            this.e.add(aVar);
            if (!aVar.f().d && (aVarA = a(aVar.g())) != null) {
                aVar.a(aVarA);
            }
        }
        j();
    }

    @Override // com.huawei.hms.network.embedded.u8
    public synchronized void a(y9 y9Var) {
        this.g.add(y9Var);
    }

    @Override // com.huawei.hms.network.embedded.ha
    public synchronized void a(@Nullable Runnable runnable) {
        this.c = runnable;
    }

    @Override // com.huawei.hms.network.embedded.u8
    public void a(String str, int i2, String str2) {
    }

    @Override // com.huawei.hms.network.embedded.ha
    public synchronized void b() {
        Iterator<y9.a> it2 = this.e.iterator();
        while (it2.hasNext()) {
            it2.next().f().cancel();
        }
        Iterator<y9.a> it3 = this.f.iterator();
        while (it3.hasNext()) {
            it3.next().f().cancel();
        }
        Iterator<y9> it4 = this.g.iterator();
        while (it4.hasNext()) {
            it4.next().cancel();
        }
    }

    @Override // com.huawei.hms.network.embedded.ha
    public void b(int i2) {
        if (i2 < 1) {
            throw new IllegalArgumentException("max < 1: " + i2);
        }
        synchronized (this) {
            this.a = i2;
        }
        j();
    }

    @Override // com.huawei.hms.network.embedded.u8
    public void b(y9.a aVar) {
        aVar.c().decrementAndGet();
        a(this.f, aVar);
    }

    @Override // com.huawei.hms.network.embedded.u8
    public void b(y9 y9Var) {
        a(this.g, y9Var);
    }

    @Override // com.huawei.hms.network.embedded.u8
    public void b(String str, int i2, String str2) {
    }

    @Override // com.huawei.hms.network.embedded.ha
    public synchronized List<z8> c() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        arrayList.addAll(this.g);
        Iterator<y9.a> it2 = this.f.iterator();
        while (it2.hasNext()) {
            arrayList.add(it2.next().f());
        }
        return Collections.unmodifiableList(arrayList);
    }

    @Override // com.huawei.hms.network.embedded.ha
    public synchronized int d() {
        return this.f.size() + this.g.size();
    }

    @Override // com.huawei.hms.network.embedded.ha
    public synchronized int e() {
        return this.a;
    }

    @Override // com.huawei.hms.network.embedded.ha
    public synchronized int f() {
        return this.b;
    }

    @Override // com.huawei.hms.network.embedded.ha
    public synchronized int g() {
        return this.e.size();
    }

    @Override // com.huawei.hms.network.embedded.u8
    public int h() {
        return 1;
    }

    public synchronized ExecutorService i() {
        if (this.d == null) {
            this.d = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), la.a("OkHttp Dispatcher", false));
        }
        return this.d;
    }
}
