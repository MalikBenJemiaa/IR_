package com.huawei.hms.network.embedded;

import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.ReflectionUtils;
import com.huawei.hms.network.embedded.w9;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class j5 {
    public static final String g = "OkHttpClientGlobal";
    public static j5 h = null;
    public static final int i = 200;
    public static final int j = 32;
    public static final int k = 8;
    public static final int l = 5;
    public static final TimeUnit m = TimeUnit.MINUTES;
    public int a;
    public long b;
    public TimeUnit c;
    public w9 d;
    public Deque<eb> e;
    public fb f;

    public j5() {
        this(8, 5L, m);
    }

    public j5(int i2, long j2, TimeUnit timeUnit) {
        this.a = 8;
        this.a = i2 <= 0 ? 8 : i2;
        if (j2 <= 0) {
            this.b = 5L;
            this.c = m;
        } else {
            this.b = j2;
            this.c = timeUnit;
        }
    }

    private synchronized void a() {
        if (this.f == null) {
            getConnectionPool();
        }
        fb fbVar = this.f;
        if (fbVar != null) {
            Object fieldObj = ReflectionUtils.getFieldObj(fbVar, "connections");
            if (fieldObj instanceof ArrayDeque) {
                this.e = ((ArrayDeque) fieldObj).clone();
            }
        }
    }

    private synchronized void a(int i2, long j2, TimeUnit timeUnit) {
        if (this.f == null) {
            getConnectionPool();
        }
        fb fbVar = this.f;
        if (fbVar != null) {
            try {
                ReflectionUtils.getField(fbVar, "maxIdleConnections").set(this.f, Integer.valueOf(i2));
                this.a = i2;
            } catch (IllegalAccessException unused) {
                Logger.w(g, "maxIdleConnections set value failed !!!");
            }
            try {
                ReflectionUtils.getField(this.f, "keepAliveDurationNs").set(this.f, Long.valueOf(timeUnit.toNanos(j2)));
                this.b = j2;
                this.c = timeUnit;
            } catch (IllegalAccessException unused2) {
                Logger.w(g, "connectionTimeUnit and connectionKeepAliveDuration set value failed !!!");
            }
        }
    }

    public static synchronized j5 getInstance() {
        if (h == null) {
            h = new j5();
        }
        return h;
    }

    public static synchronized void init(int i2, long j2, TimeUnit timeUnit) {
        if (h == null) {
            h = new j5(i2, j2, timeUnit);
        } else if (getInstance().getMaxIdleConnections() < i2 && getInstance().getConnectionTimeUnit().toMillis(getInstance().getConnectionKeepAliveDuration()) < timeUnit.toMillis(j2)) {
            getInstance().a(i2, j2, timeUnit);
        }
    }

    public synchronized void evictAll() {
        w9 w9Var = this.d;
        if (w9Var != null) {
            w9Var.g().b();
        }
        l6.getInstance().clearInfo();
    }

    public synchronized w9 getClient() {
        if (this.d == null) {
            q9 q9Var = new q9();
            q9Var.b(200);
            q9Var.e(32);
            this.d = new w9.c().a(new f9(this.a, this.b, this.c)).a(q9Var).b(la.a(x9.HTTP_2, x9.HTTP_1_1)).c(v5.getInstance().getChainInterval(), TimeUnit.MILLISECONDS).a(h5.getFactory()).a();
        }
        return this.d;
    }

    public synchronized long getConnectionKeepAliveDuration() {
        return this.b;
    }

    public synchronized void getConnectionPool() {
        Object fieldObj = ReflectionUtils.getFieldObj(getInstance().getClient().g(), "delegate");
        if (fieldObj instanceof fb) {
            this.f = (fb) fieldObj;
        }
    }

    public synchronized TimeUnit getConnectionTimeUnit() {
        return this.c;
    }

    public synchronized List<String> getHostsInConnectionPool() {
        ArrayList arrayList;
        arrayList = new ArrayList(8);
        a();
        if (this.e != null) {
            Logger.i(g, "connection pool size is: " + this.e.size());
            for (Object obj : this.e.toArray()) {
                if (obj instanceof eb) {
                    String strH = ((eb) obj).b().a().l().h();
                    if (!arrayList.contains(strH)) {
                        arrayList.add(strH);
                    }
                }
            }
        }
        return arrayList;
    }

    public synchronized int getMaxIdleConnections() {
        return this.a;
    }
}
