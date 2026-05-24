package com.huawei.hms.network.embedded;

import android.os.SystemClock;
import com.huawei.hms.framework.common.ContextHolder;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.NetworkUtil;
import com.huawei.hms.network.httpclient.RequestFinishedInfo;
import com.huawei.hms.network.inner.api.RequestContext;

/* JADX INFO: loaded from: classes4.dex */
public class v0 implements k0 {
    public static final String i = "ConnectTimeoutModel";
    public static final long j = 30000;
    public static final long k = 60000;
    public static final int l = 3;
    public long a;
    public long b;
    public int c;
    public w0 f;
    public boolean d = false;
    public boolean e = false;
    public int g = 0;
    public long h = 0;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            v0 v0Var = v0.this;
            v0Var.d = v0Var.f.f();
            if (v0.this.d) {
                v0.this.f.b();
                v0.this.f.c();
                v0.this.f.e();
                v0.this.f.g();
            }
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ RequestContext a;

        public b(RequestContext requestContext) {
            this.a = requestContext;
        }

        @Override // java.lang.Runnable
        public void run() {
            v0.this.b(this.a);
        }
    }

    public v0(w0 w0Var) {
        this.f = w0Var;
    }

    private long a(long j2, long j3) {
        if (j3 == 0 || j2 == 0) {
            return 0L;
        }
        return j2 - j3;
    }

    private boolean a(int i2) {
        return i2 == 2000 || i2 == 4000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(RequestContext requestContext) {
        Logger.i(i, "saveNetworkCache");
        v4 v4Var = (v4) requestContext.requestFinishedInfo().getMetrics();
        RequestFinishedInfo.MetricsTime metricsRealTime = requestContext.requestFinishedInfo().getMetricsRealTime();
        long jA = a(metricsRealTime.getConnectEndTime(), metricsRealTime.getConnectStartTime());
        long callStartTime = this.a - (this.b - metricsRealTime.getCallStartTime());
        long ttfb = metricsRealTime.getTtfb();
        if (metricsRealTime.getCallStartTime() == 0) {
            Logger.w(i, "saveNetworkCache meet startTime error");
            return;
        }
        if (jA == 0) {
            Logger.w(i, "saveNetworkCache meet link reuse");
            return;
        }
        if (jA > 60000) {
            Logger.w(i, "connect_time is larger than 60s");
            return;
        }
        y0 y0Var = new y0();
        y0Var.a(v4Var.getProtocol());
        y0Var.a(this.c);
        y0Var.b(callStartTime);
        y0Var.a(jA);
        y0Var.f(c8.c(metricsRealTime.getCallStartTime(), this.b));
        y0Var.g(NetworkUtil.getNetworkType(ContextHolder.getAppContext()));
        j7 j7VarC = x6.d().c();
        y0Var.b(j7VarC.c());
        y0Var.d(j7VarC.a());
        y0Var.c(j7VarC.e());
        y0Var.h(j7VarC.h());
        y0Var.e(j7VarC.f());
        y0Var.c(ttfb);
        this.f.a(y0Var);
    }

    @Override // com.huawei.hms.network.embedded.k0
    public void a() {
    }

    @Override // com.huawei.hms.network.embedded.k0
    public void a(n0 n0Var) {
        if (this.d) {
            this.e = true;
            this.c = NetworkUtil.netWork(ContextHolder.getAppContext());
        }
    }

    @Override // com.huawei.hms.network.embedded.k0
    public void a(RequestContext requestContext) {
        if (a(requestContext.getConnectTimeout())) {
            if (requestContext.throwable() != null) {
                int i2 = this.g + 1;
                this.g = i2;
                if (i2 >= 3) {
                    Logger.i(i, "failed many tims, model will locked for 30s");
                    this.h = SystemClock.elapsedRealtime() + 30000;
                    this.g = 0;
                }
            } else {
                this.g = 0;
            }
        }
        if (!this.e) {
            Logger.i(i, "predictor has not finish init when requestStart");
        } else if (this.d) {
            this.b = SystemClock.elapsedRealtime();
            this.a = System.currentTimeMillis();
            g0.a().a(new b(requestContext));
        }
    }

    @Override // com.huawei.hms.network.embedded.k0
    public void b() {
    }

    @Override // com.huawei.hms.network.embedded.k0
    public void c() {
        g0.a().b(new a());
    }

    public int d() {
        if (SystemClock.elapsedRealtime() >= this.h) {
            return this.f.d();
        }
        Logger.i(i, "getAiConnectTimeout fail, model is locked");
        return -1;
    }
}
