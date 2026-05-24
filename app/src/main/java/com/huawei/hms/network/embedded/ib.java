package com.huawei.hms.network.embedded;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final class ib {
    public final v8 a;
    public final gb b;
    public final z8 c;
    public final m9 d;
    public int f;
    public boolean i;
    public List<InetAddress> j;
    public List<Proxy> e = Collections.emptyList();
    public List<InetSocketAddress> g = Collections.emptyList();
    public final List<da> h = new ArrayList();

    public static final class a {
        public final CopyOnWriteArrayList<da> a;
        public int b;
        public da c;
        public int d;
        public int e;
        public final gb f;
        public boolean g;
        public InetSocketAddress h;

        public a(CopyOnWriteArrayList<da> copyOnWriteArrayList) {
            this.b = 0;
            this.d = 0;
            this.e = 0;
            this.h = null;
            this.a = copyOnWriteArrayList;
            this.g = false;
            this.f = null;
        }

        public a(CopyOnWriteArrayList<da> copyOnWriteArrayList, gb gbVar, boolean z) {
            this.b = 0;
            this.d = 0;
            this.e = 0;
            this.h = null;
            this.a = copyOnWriteArrayList;
            if (copyOnWriteArrayList != null) {
                this.e = copyOnWriteArrayList.size();
            }
            this.f = gbVar;
            this.g = z;
        }

        private da b(InetSocketAddress inetSocketAddress) {
            for (da daVar : this.a) {
                if (daVar.d().equals(inetSocketAddress)) {
                    this.a.remove(daVar);
                    return daVar;
                }
            }
            return null;
        }

        public void a(da daVar) {
            if (!this.g) {
                this.f.a(daVar);
            } else {
                if (this.h == null) {
                    return;
                }
                this.f.a(daVar);
                this.h = null;
            }
        }

        public void a(InetSocketAddress inetSocketAddress) {
            if (this.g) {
                this.h = inetSocketAddress;
            }
        }

        public void a(List<InetSocketAddress> list) {
            if (this.g) {
                Iterator<InetSocketAddress> it2 = list.iterator();
                while (it2.hasNext()) {
                    b(it2.next());
                }
            }
        }

        public boolean a() {
            return this.g;
        }

        public CopyOnWriteArrayList<InetSocketAddress> b() {
            CopyOnWriteArrayList<InetSocketAddress> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            Iterator<da> it2 = this.a.iterator();
            while (it2.hasNext()) {
                copyOnWriteArrayList.add(it2.next().d());
            }
            return copyOnWriteArrayList;
        }

        public void b(da daVar) {
            this.c = daVar;
        }

        public void c() {
            InetSocketAddress inetSocketAddress;
            if (!this.g || (inetSocketAddress = this.h) == null) {
                return;
            }
            da daVarB = b(inetSocketAddress);
            if (daVarB != null) {
                this.f.b(daVarB);
            }
            this.h = null;
        }

        public List<da> d() {
            return new ArrayList(this.a);
        }

        public da e() {
            return this.c;
        }

        public boolean f() {
            return this.g ? this.a.size() > 0 && this.d < this.e : this.b < this.a.size();
        }

        public da g() {
            if (!f()) {
                throw new NoSuchElementException();
            }
            if (this.g) {
                da daVar = this.a.get(0);
                this.c = daVar;
                this.d++;
                return daVar;
            }
            CopyOnWriteArrayList<da> copyOnWriteArrayList = this.a;
            int i = this.b;
            this.b = i + 1;
            return copyOnWriteArrayList.get(i);
        }

        public void h() {
            if (this.g) {
                for (da daVar : this.a) {
                    if (this.c != null && daVar.d().equals(this.c.d())) {
                        this.a.remove(daVar);
                        return;
                    }
                }
            }
        }
    }

    public ib(v8 v8Var, gb gbVar, z8 z8Var, m9 m9Var) {
        this.a = v8Var;
        this.b = gbVar;
        this.c = z8Var;
        this.d = m9Var;
        a(v8Var.l(), v8Var.g());
    }

    public static String a(InetSocketAddress inetSocketAddress) {
        InetAddress address = inetSocketAddress.getAddress();
        return address == null ? inetSocketAddress.getHostName() : address.getHostAddress();
    }

    private void a(int i) {
        if (this.i) {
            List<InetAddress> list = this.j;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    InetSocketAddress inetSocketAddress = new InetSocketAddress(this.j.get(size), i);
                    if (this.g.contains(inetSocketAddress)) {
                        this.g.remove(inetSocketAddress);
                    }
                    this.g.add(0, inetSocketAddress);
                }
            }
            if (this.g.size() == 1) {
                this.i = false;
            }
        }
    }

    private void a(s9 s9Var, Proxy proxy) {
        List<Proxy> listA;
        if (proxy != null) {
            listA = Collections.singletonList(proxy);
        } else {
            List<Proxy> listSelect = this.a.i().select(s9Var.u());
            listA = (listSelect == null || listSelect.isEmpty()) ? la.a(Proxy.NO_PROXY) : la.a(listSelect);
        }
        this.e = listA;
        this.f = 0;
    }

    private void a(Proxy proxy) throws IOException {
        String strH;
        int iN;
        this.g = new ArrayList();
        if (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
            strH = this.a.l().h();
            iN = this.a.l().n();
        } else {
            SocketAddress socketAddressAddress = proxy.address();
            if (!(socketAddressAddress instanceof InetSocketAddress)) {
                throw new IllegalArgumentException("Proxy.address() is not an InetSocketAddress: " + socketAddressAddress.getClass());
            }
            InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddressAddress;
            strH = a(inetSocketAddress);
            iN = inetSocketAddress.getPort();
        }
        if (iN < 1 || iN > 65535) {
            throw new SocketException("No route to " + strH + ":" + iN + "; port is out of range");
        }
        if (proxy.type() == Proxy.Type.SOCKS) {
            this.g.add(InetSocketAddress.createUnresolved(strH, iN));
        } else if (!this.i || this.j.isEmpty()) {
            this.d.dnsStart(this.c, strH);
            List<InetAddress> listLookup = this.a.c().lookup(strH);
            if (listLookup.isEmpty()) {
                throw new UnknownHostException(this.a.c() + " returned no addresses for " + strH);
            }
            this.d.dnsEnd(this.c, strH, listLookup);
            int size = listLookup.size();
            for (int i = 0; i < size; i++) {
                this.g.add(new InetSocketAddress(listLookup.get(i), iN));
            }
        }
        a(iN);
    }

    private boolean c() {
        return this.f < this.e.size();
    }

    private Proxy d() throws IOException {
        if (!c()) {
            throw new SocketException("No route to " + this.a.l().h() + "; exhausted proxy configurations: " + this.e);
        }
        List<Proxy> list = this.e;
        int i = this.f;
        this.f = i + 1;
        Proxy proxy = list.get(i);
        a(proxy);
        return proxy;
    }

    public ib a(z9 z9Var) {
        this.i = z9Var.d();
        this.j = z9Var.a();
        if (this.i && (this.e.size() > 1 || (this.e.size() == 1 && this.e.get(0).type() != Proxy.Type.DIRECT))) {
            this.i = false;
        }
        return this;
    }

    public boolean a() {
        return c() || !this.h.isEmpty();
    }

    public a b() throws IOException {
        if (!a()) {
            throw new NoSuchElementException();
        }
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        while (c()) {
            Proxy proxyD = d();
            int size = this.g.size();
            for (int i = 0; i < size; i++) {
                da daVar = new da(this.a, proxyD, this.g.get(i));
                if (this.b.c(daVar)) {
                    this.h.add(daVar);
                } else {
                    copyOnWriteArrayList.add(daVar);
                }
            }
            if (!copyOnWriteArrayList.isEmpty()) {
                break;
            }
        }
        if (this.i || copyOnWriteArrayList.isEmpty()) {
            copyOnWriteArrayList.addAll(this.h);
            this.h.clear();
        }
        return new a(copyOnWriteArrayList, this.b, this.i);
    }
}
