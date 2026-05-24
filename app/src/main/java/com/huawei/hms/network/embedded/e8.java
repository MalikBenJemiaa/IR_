package com.huawei.hms.network.embedded;

import androidx.camera.core.RetryPolicy;
import com.huawei.hms.framework.common.CheckParamUtils;
import com.huawei.hms.framework.common.ContextHolder;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.NetworkUtil;
import com.huawei.hms.network.embedded.h8;
import com.huawei.hms.networkkit.embedded.R;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes4.dex */
public class e8 extends a8 {
    public static final String g = "PingDetectQuery";
    public static final int h = 6000;
    public int e = 3;
    public int f = 30;

    public class a implements Callable<g8> {
        public final /* synthetic */ String a;

        public a(String str) {
            this.a = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public g8 call() {
            return new f8().a(this.a, e8.this.e, e8.this.f, new StringBuffer());
        }
    }

    public e8(ExecutorService executorService) {
        this.b = executorService;
    }

    private boolean a(String str) {
        return str.equals(ContextHolder.getResourceContext().getString(R.string.spec_ip_0)) || str.equals(ContextHolder.getResourceContext().getString(R.string.spec_ip_1)) || str.equals(ContextHolder.getResourceContext().getString(R.string.spec_ip_2));
    }

    private long b(String str) {
        return (long) (Float.parseFloat(str.replace("ms", "").trim()) + 0.5f);
    }

    @Override // com.huawei.hms.network.embedded.a8
    public b8 b(n7 n7Var) {
        g8 g8Var;
        int i;
        n7Var.b(0);
        if (NetworkUtil.netWork(ContextHolder.getResourceContext()) != 1) {
            return this.a;
        }
        String wifiGatewayIp = NetworkUtil.getWifiGatewayIp(ContextHolder.getResourceContext());
        if (!CheckParamUtils.isIpV4(wifiGatewayIp) && !CheckParamUtils.isIpV6(wifiGatewayIp)) {
            i = h8.d.d;
        } else {
            if (!a(wifiGatewayIp)) {
                Future futureSubmit = this.b.submit(new a(wifiGatewayIp));
                try {
                    try {
                        g8Var = (g8) futureSubmit.get(RetryPolicy.DEFAULT_RETRY_TIMEOUT_IN_MILLIS, TimeUnit.MILLISECONDS);
                    } catch (InterruptedException | ExecutionException | TimeoutException unused) {
                        n7Var.a(h8.d.a);
                        g8Var = null;
                    }
                    if (g8Var == null || !g8Var.h()) {
                        Logger.v(g, "the ping is failed,and exit detect this time");
                        n7Var.a(h8.d.a);
                    } else {
                        n7Var.a(204);
                        if (g8Var.e() != null) {
                            if (b(g8Var.e()) > this.f) {
                                n7Var.a(h8.d.f);
                            } else {
                                this.a.b(true);
                            }
                        }
                    }
                    return this.a;
                } finally {
                    futureSubmit.cancel(true);
                }
            }
            i = h8.d.e;
        }
        n7Var.a(i);
        return this.a;
    }
}
