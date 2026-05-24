package com.huawei.hms.network.embedded;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.Socket;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public class wa extends ya {
    public static ThreadFactory v;
    public static ExecutorService w;
    public final CopyOnWriteArrayList<InetSocketAddress> n;
    public final CopyOnWriteArrayList<InetSocketAddress> o;
    public final CopyOnWriteArrayList<b> p;
    public int q;
    public BlockingQueue<b> r;
    public b s;
    public volatile boolean t;
    public long u;

    public class a implements ThreadFactory {
        public final AtomicInteger a = new AtomicInteger(0);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, " OkHttp_" + this.a.getAndIncrement() + " concurrentConnect");
        }
    }

    public static final class b implements Callable<b> {
        public static b l = new b();
        public String a;
        public InetSocketAddress b;
        public Proxy c;
        public z8 d;
        public m9 e;
        public long f;
        public int g;
        public Socket h;
        public volatile boolean i;
        public Queue j;
        public int k;

        public b() {
            this.i = false;
        }

        public b(InetSocketAddress inetSocketAddress, long j, int i, Proxy proxy, z8 z8Var, m9 m9Var, Queue queue) {
            this.i = false;
            this.a = Thread.currentThread().getName();
            this.b = inetSocketAddress;
            this.c = proxy;
            this.d = z8Var;
            this.e = m9Var;
            this.g = (int) j;
            this.j = queue;
            this.k = i;
            this.f = TimeUnit.NANOSECONDS.toMillis(System.nanoTime()) + j;
        }

        private void a(Exception exc) {
            wa.b("address " + this.b + " connect failed", exc);
        }

        public void a() {
            this.i = true;
            Socket socket = this.h;
            if (socket == null || socket.isClosed()) {
                return;
            }
            la.a(this.h);
        }

        public long b() {
            long millis = TimeUnit.NANOSECONDS.toMillis(System.nanoTime());
            long j = this.f;
            if (millis >= j) {
                return 0L;
            }
            return j - millis;
        }

        public boolean c() {
            return TimeUnit.NANOSECONDS.toMillis(System.nanoTime()) >= this.f;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public b call() throws Exception {
            Thread.currentThread().setName(this.a + Thread.currentThread().getName());
            this.e.connectStart(this.d, this.b, this.c);
            Socket socket = new Socket();
            this.h = socket;
            socket.setTrafficClass(this.k);
            try {
                this.h.connect(this.b, this.g);
                if (this.i) {
                    la.a(this.h);
                    return null;
                }
                if (this.h.isClosed()) {
                    return null;
                }
                this.j.add(this);
                return this;
            } catch (IOException | RuntimeException e) {
                la.a(this.h);
                a(e);
                throw new IOException("ConnectTask call error ", e);
            }
        }
    }

    static {
        a aVar = new a();
        v = aVar;
        w = Executors.newCachedThreadPool(aVar);
    }

    public wa(CopyOnWriteArrayList<InetSocketAddress> copyOnWriteArrayList, int i, int i2) {
        super(copyOnWriteArrayList, i, i2);
        this.o = new CopyOnWriteArrayList<>();
        this.p = new CopyOnWriteArrayList<>();
        this.r = new LinkedBlockingQueue();
        this.n = copyOnWriteArrayList;
        this.f = i;
        this.g = i / 2;
    }

    private b a(z8 z8Var, long j, Proxy proxy, m9 m9Var, Queue queue) {
        if (this.n.isEmpty()) {
            return null;
        }
        InetSocketAddress inetSocketAddressRemove = this.n.remove(0);
        if (this.n.isEmpty()) {
            a(inetSocketAddressRemove, (InetSocketAddress) null);
        } else {
            a(inetSocketAddressRemove, this.n.get(0));
        }
        return new b(inetSocketAddressRemove, j, this.m, proxy, z8Var, m9Var, queue);
    }

    private synchronized void a(b bVar) {
        if (this.s != null) {
            return;
        }
        this.s = bVar;
    }

    private void a(InetSocketAddress inetSocketAddress) {
        synchronized (this.o) {
            if (!this.o.contains(inetSocketAddress)) {
                this.o.add(inetSocketAddress);
            }
        }
    }

    public static void b(String str, Throwable th) {
        sc.f().a(4, str, th);
    }

    private void c() {
        b bVar;
        if (!this.t && (bVar = this.s) != null) {
            this.p.remove(bVar);
        }
        for (b bVar2 : this.p) {
            try {
                if (bVar2 != this.s && bVar2.c()) {
                    a(bVar2.b);
                }
                bVar2.a();
            } catch (ConcurrentModificationException e) {
                b(e.getMessage(), e);
            }
        }
        this.p.clear();
    }

    private int d() {
        int size;
        synchronized (this.o) {
            size = this.o.size();
        }
        return size;
    }

    private Socket e() {
        b bVar = this.s;
        if (bVar != null) {
            return bVar.h;
        }
        return null;
    }

    private synchronized boolean f() {
        return this.s != null;
    }

    @Override // com.huawei.hms.network.embedded.ya
    public Socket a(long j, Proxy proxy, z8 z8Var, m9 m9Var) {
        b bVar;
        int size = this.n.isEmpty() ? 0 : this.n.size();
        while (!this.n.isEmpty() && !f()) {
            if (this.t) {
                c();
                return null;
            }
            this.u = TimeUnit.NANOSECONDS.toMillis(System.nanoTime());
            b bVarA = a(z8Var, j, proxy, m9Var, this.r);
            if (bVarA != null) {
                try {
                    w.submit(bVarA);
                    this.p.add(bVarA);
                } catch (RejectedExecutionException e) {
                    b(e.getMessage(), e);
                }
                try {
                    if (this.t) {
                        c();
                        return null;
                    }
                    if (f()) {
                        c();
                        return e();
                    }
                    int i = this.h ? this.f : this.g;
                    this.q = i;
                    b bVarPoll = this.r.poll(((long) i) - (TimeUnit.NANOSECONDS.toMillis(System.nanoTime()) - this.u), TimeUnit.MILLISECONDS);
                    if (this.t) {
                        c();
                        return null;
                    }
                    if (bVarPoll != null) {
                        a(bVarPoll);
                    }
                } catch (InterruptedException e2) {
                    b(e2.getMessage(), e2);
                }
            }
        }
        ArrayList<b> arrayList = new ArrayList(this.p);
        if (!this.t && !f() && d() != size && !arrayList.isEmpty()) {
            try {
                bVar = (b) arrayList.get(arrayList.size() - 1);
            } catch (IndexOutOfBoundsException e3) {
                b(e3.getMessage(), e3);
                bVar = null;
            }
            if (bVar != null) {
                try {
                    b bVarPoll2 = this.r.poll(bVar.b(), TimeUnit.MILLISECONDS);
                    if (!this.t) {
                        if (bVarPoll2 == null) {
                            Iterator it2 = arrayList.iterator();
                            while (it2.hasNext()) {
                                a(((b) it2.next()).b);
                            }
                        } else {
                            a(bVarPoll2);
                            for (b bVar2 : arrayList) {
                                if (bVar2 != this.s && bVar2.c()) {
                                    a(bVar2.b);
                                }
                            }
                        }
                    }
                } catch (InterruptedException e4) {
                    b(e4.getMessage(), e4);
                }
            }
        }
        b bVar3 = this.s;
        if (bVar3 != null) {
            this.l = bVar3.b;
        }
        try {
            c();
        } catch (RuntimeException unused) {
            b("ClearResource with RuntimeException error", null);
        }
        return e();
    }

    @Override // com.huawei.hms.network.embedded.ya
    public void a() {
        this.t = true;
        this.r.add(b.l);
    }

    @Override // com.huawei.hms.network.embedded.ya
    public /* bridge */ /* synthetic */ void a(InetSocketAddress inetSocketAddress, InetSocketAddress inetSocketAddress2) {
        super.a(inetSocketAddress, inetSocketAddress2);
    }

    @Override // com.huawei.hms.network.embedded.ya
    public List<InetSocketAddress> b() {
        return this.o;
    }
}
