package com.huawei.hms.network.embedded;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.nio.channels.SocketChannel;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class ya {
    public final CopyOnWriteArrayList<InetSocketAddress> a;
    public final int d;
    public int e;
    public int f;
    public int g;
    public boolean h;
    public Selector i;
    public InetSocketAddress l;
    public int m;
    public final CopyOnWriteArrayList<InetSocketAddress> b = new CopyOnWriteArrayList<>();
    public final CopyOnWriteArrayList<b> c = new CopyOnWriteArrayList<>();
    public Object j = new Object();
    public volatile boolean k = false;

    public final class b {
        public SocketChannel a;
        public InetSocketAddress b;
        public long c;

        public b() {
            this.a = null;
            this.b = null;
            this.c = 0L;
        }

        public void a() {
            SocketChannel socketChannel = this.a;
            if (socketChannel == null) {
                return;
            }
            try {
                try {
                    socketChannel.close();
                } catch (IOException unused) {
                    ya.this.a("Socket channel close error", (Throwable) null);
                }
            } finally {
                this.a = null;
            }
        }

        public void a(InetSocketAddress inetSocketAddress, long j, int i, Proxy proxy, z8 z8Var, m9 m9Var) throws IOException {
            this.b = inetSocketAddress;
            this.c = TimeUnit.NANOSECONDS.toMillis(System.nanoTime()) + j;
            m9Var.connectStart(z8Var, inetSocketAddress, proxy);
            SocketChannel socketChannelOpen = SocketChannel.open();
            this.a = socketChannelOpen;
            socketChannelOpen.configureBlocking(false);
            this.a.socket().setTrafficClass(i);
            this.a.connect(inetSocketAddress);
        }

        public long b() {
            long millis = TimeUnit.NANOSECONDS.toMillis(System.nanoTime());
            long j = this.c;
            if (millis >= j) {
                return 0L;
            }
            return j - millis;
        }

        public boolean c() {
            return TimeUnit.NANOSECONDS.toMillis(System.nanoTime()) >= this.c;
        }
    }

    public ya(CopyOnWriteArrayList<InetSocketAddress> copyOnWriteArrayList, int i, int i2) {
        this.a = new CopyOnWriteArrayList<>(copyOnWriteArrayList);
        this.e = i;
        this.f = i;
        this.g = i / 2;
        this.m = i2;
        this.d = copyOnWriteArrayList.size();
    }

    private void a(long j) {
        while (this.c.size() > 0) {
            b bVar = this.c.get(0);
            if (!bVar.c()) {
                return;
            } else {
                a(bVar);
            }
        }
    }

    private void a(b bVar) {
        this.b.add(bVar.b);
        this.c.remove(bVar);
        bVar.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, Throwable th) {
        sc.f().a(4, str, th);
    }

    private boolean a(InetSocketAddress inetSocketAddress, long j, Proxy proxy, z8 z8Var, m9 m9Var) {
        b bVar = new b();
        try {
            bVar.a(inetSocketAddress, j, this.m, proxy, z8Var, m9Var);
            synchronized (this.j) {
                if (this.i == null) {
                    return false;
                }
                bVar.a.register(this.i, 8).attach(bVar);
                this.c.add(bVar);
                return true;
            }
        } catch (IOException unused) {
            a("Failed to parepare socket channel for " + inetSocketAddress.toString(), (Throwable) null);
            this.b.add(inetSocketAddress);
            bVar.a();
            return false;
        }
    }

    private SocketChannel b(long j, Proxy proxy, z8 z8Var, m9 m9Var) {
        long millis;
        long j2 = this.e;
        long j3 = j - j2;
        SocketChannel socketChannelD = null;
        loop0: while (true) {
            boolean z = true;
            while (!this.k) {
                if (this.a.size() > 0 && z) {
                    InetSocketAddress inetSocketAddressRemove = this.a.remove(0);
                    if (this.a.isEmpty()) {
                        a(inetSocketAddressRemove, (InetSocketAddress) null);
                    } else {
                        a(inetSocketAddressRemove, this.a.get(0));
                    }
                    this.e = this.h ? this.f : this.g;
                    long j4 = this.e;
                    long j5 = j - j4;
                    if (a(inetSocketAddressRemove, j, proxy, z8Var, m9Var)) {
                        j3 = j5 + ((long) this.e);
                        z = false;
                        j2 = j4;
                    } else {
                        j2 = j4;
                        j3 = j5;
                    }
                }
                if (this.c.isEmpty() && this.a.isEmpty()) {
                    return null;
                }
                long jB = this.c.size() > 0 ? this.c.get(0).b() : j3;
                if (this.a.size() > 0 && jB > j2) {
                    jB = j2;
                }
                long jNanoTime = System.nanoTime();
                try {
                    this.i.select(jB);
                    if (this.k) {
                        return null;
                    }
                    millis = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - jNanoTime);
                    socketChannelD = d();
                    if (socketChannelD != null) {
                        break loop0;
                    }
                    a(millis);
                    if (this.b.size() == this.d || millis >= j3) {
                        break loop0;
                    }
                    j3 -= millis;
                    if (this.a.size() <= 0) {
                        continue;
                    } else {
                        if (millis >= j2) {
                            break;
                        }
                        j2 -= millis;
                    }
                } catch (IOException unused) {
                    return null;
                }
            }
            return socketChannelD;
            long j6 = this.e;
            j2 = j6 - ((millis - j2) % j6);
        }
        return socketChannelD;
    }

    private void c() {
        Iterator<b> it2 = this.c.iterator();
        while (it2.hasNext()) {
            it2.next().a();
        }
        this.c.clear();
        Selector selector = this.i;
        if (selector != null) {
            try {
                try {
                    try {
                        selector.close();
                    } catch (IOException unused) {
                        a("Selector close error", (Throwable) null);
                    }
                } catch (Exception e) {
                    a("Selector close error", e);
                }
            } finally {
                this.i = null;
            }
        }
    }

    private SocketChannel d() {
        Iterator<SelectionKey> it2 = this.i.selectedKeys().iterator();
        SocketChannel socketChannel = null;
        while (it2.hasNext()) {
            SelectionKey next = it2.next();
            it2.remove();
            if (next.isConnectable() && next.attachment() != null) {
                b bVar = (b) next.attachment();
                try {
                    SocketChannel socketChannel2 = bVar.a;
                    if (socketChannel2.finishConnect()) {
                        next.cancel();
                        try {
                            this.c.remove(bVar);
                            this.l = bVar.b;
                            return socketChannel2;
                        } catch (IOException unused) {
                            socketChannel = socketChannel2;
                            next.cancel();
                            a(bVar);
                        }
                    } else {
                        next.cancel();
                        a(bVar);
                    }
                } catch (IOException unused2) {
                }
            }
        }
        return socketChannel;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.net.Socket a(long r3, java.net.Proxy r5, com.huawei.hms.network.embedded.z8 r6, com.huawei.hms.network.embedded.m9 r7) {
        /*
            r2 = this;
            r1 = 0
            java.nio.channels.Selector r0 = java.nio.channels.Selector.open()     // Catch: java.io.IOException -> L3a
            r2.i = r0     // Catch: java.io.IOException -> L3a
            java.nio.channels.SocketChannel r3 = r2.b(r3, r5, r6, r7)     // Catch: java.nio.channels.ClosedSelectorException -> L27
            r4 = r2
            if (r3 == 0) goto L30
            r5 = 1
            r3.configureBlocking(r5)     // Catch: java.nio.channels.ClosedSelectorException -> L13 java.io.IOException -> L16
            goto L30
        L13:
            r0 = move-exception
            r5 = r0
            goto L2b
        L16:
            r3.close()     // Catch: java.lang.Throwable -> L1a java.io.IOException -> L1d
            goto L22
        L1a:
            r0 = move-exception
            r3 = r0
            goto L24
        L1d:
            java.lang.String r3 = "Socket channel close error"
            r2.a(r3, r1)     // Catch: java.lang.Throwable -> L1a
        L22:
            r3 = r1
            goto L30
        L24:
            throw r3     // Catch: java.nio.channels.ClosedSelectorException -> L25
        L25:
            r0 = move-exception
            goto L29
        L27:
            r0 = move-exception
            r4 = r2
        L29:
            r5 = r0
            r3 = r1
        L2b:
            java.lang.String r6 = "Selector is already closed"
            r2.a(r6, r5)
        L30:
            r2.c()
            if (r3 == 0) goto L39
            java.net.Socket r1 = r3.socket()
        L39:
            return r1
        L3a:
            r4 = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.network.embedded.ya.a(long, java.net.Proxy, com.huawei.hms.network.embedded.z8, com.huawei.hms.network.embedded.m9):java.net.Socket");
    }

    public void a() {
        String str;
        if (this.i != null) {
            synchronized (this.j) {
                try {
                    try {
                        this.k = true;
                        Selector selector = this.i;
                        if (selector != null) {
                            selector.close();
                        }
                    } catch (IOException unused) {
                        str = "Selector close error";
                        a(str, (Throwable) null);
                    } catch (Exception unused2) {
                        str = "Selector close exception";
                        a(str, (Throwable) null);
                    }
                } finally {
                    this.i = null;
                }
            }
        }
    }

    public void a(InetSocketAddress inetSocketAddress, InetSocketAddress inetSocketAddress2) {
        this.h = inetSocketAddress2 == null || inetSocketAddress.getAddress().getAddress().length == inetSocketAddress2.getAddress().getAddress().length;
    }

    public List<InetSocketAddress> b() {
        return this.b;
    }
}
