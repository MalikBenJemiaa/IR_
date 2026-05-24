package com.huawei.hms.network.embedded;

import android.os.SystemClock;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.network.embedded.m9;
import com.huawei.hms.network.httpclient.RequestFinishedInfo;
import com.huawei.hms.network.inner.api.DnsNetworkService;
import com.huawei.hms.network.inner.api.NetworkKitInnerImpl;
import com.huawei.hms.network.inner.api.NetworkService;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicLong;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public class h5 extends m9 {
    public static final String g = "HttpEventListener";
    public static final AtomicLong h = new AtomicLong(1);
    public static final a i = new a();
    public final long a;
    public final n5 b;
    public final DnsNetworkService c;
    public long d;
    public int e = 0;
    public f5 f;

    public static class a implements m9.b {
        public WeakHashMap<z8, WeakReference<h5>> events = new WeakHashMap<>();
        public final Object lock = new Object();

        @Override // com.huawei.hms.network.embedded.m9.b
        public h5 create(z8 z8Var) {
            h5 h5Var = new h5();
            synchronized (this.lock) {
                this.events.put(z8Var, new WeakReference<>(h5Var));
            }
            return h5Var;
        }

        public h5 getListener(z8 z8Var) {
            WeakReference<h5> weakReference;
            synchronized (this.lock) {
                weakReference = this.events.get(z8Var);
            }
            if (weakReference != null) {
                return weakReference.get();
            }
            return null;
        }
    }

    public h5() {
        NetworkService service = NetworkKitInnerImpl.getInstance().getService("dns");
        if (!(service instanceof DnsNetworkService)) {
            throw new IllegalStateException("DNS service not available");
        }
        this.c = (DnsNetworkService) service;
        this.a = h.getAndIncrement();
        this.b = new n5();
    }

    private void a(String str, long j) {
        Logger.v(g, "callId = %d / %s : ElapsedTime = %d", Long.valueOf(this.a), str, Long.valueOf(j - this.d));
    }

    private void a(InetSocketAddress inetSocketAddress, boolean z) {
        InetAddress address;
        if (inetSocketAddress == null || (address = inetSocketAddress.getAddress()) == null) {
            return;
        }
        if (z) {
            this.b.getMetrics().setSuccessIp(address.getHostAddress());
        } else {
            this.b.getMetrics().addConnectIps(address.getHostAddress());
        }
    }

    public static a getFactory() {
        return i;
    }

    @Override // com.huawei.hms.network.embedded.m9
    public void callEnd(z8 z8Var) {
        super.callEnd(z8Var);
        this.b.getMetricsRealTime().setCallEndTime();
        this.b.getMetricsTime().setCallEndTime();
        a("callEnd", this.b.getMetricsRealTime().getCallEndTime());
    }

    @Override // com.huawei.hms.network.embedded.m9
    public void callFailed(z8 z8Var, IOException iOException) {
        super.callFailed(z8Var, iOException);
        this.b.setException(iOException);
        this.b.getMetricsRealTime().setCallEndTime();
        this.b.getMetricsTime().setCallEndTime();
        this.b.getMetrics().setDnsType(this.c.getDnsType());
        this.b.getMetrics().setDnsCache(this.c.getDnsCache());
        a("callFailed", this.b.getMetricsRealTime().getCallEndTime());
    }

    @Override // com.huawei.hms.network.embedded.m9
    public void callStart(z8 z8Var) {
        super.callStart(z8Var);
        this.b.getMetricsRealTime().setCallStartTime();
        this.b.getMetricsTime().setCallStartTime();
        this.b.setUrl(z8Var.request().k().toString());
        this.d = SystemClock.elapsedRealtime();
        a("callStart", this.b.getMetricsRealTime().getCallStartTime());
    }

    @Override // com.huawei.hms.network.embedded.m9
    public void connectEnd(z8 z8Var, InetSocketAddress inetSocketAddress, Proxy proxy, @Nullable x9 x9Var) {
        super.connectEnd(z8Var, inetSocketAddress, proxy, x9Var);
        if (x9Var != null) {
            this.b.getMetrics().setProtocol(x9Var.toString());
        }
        a(inetSocketAddress, true);
        this.b.getMetricsRealTime().setConnectEndTime();
        this.b.getMetricsTime().setConnectEndTime();
        a("connectEnd", this.b.getMetricsRealTime().getConnectEndTime());
    }

    @Override // com.huawei.hms.network.embedded.m9
    public void connectFailed(z8 z8Var, InetSocketAddress inetSocketAddress, Proxy proxy, @Nullable x9 x9Var, IOException iOException) {
        super.connectFailed(z8Var, inetSocketAddress, proxy, x9Var, iOException);
        if (x9Var != null) {
            this.b.getMetrics().setProtocol(x9Var.toString());
        }
        this.b.getMetricsRealTime().setConnectEndTime();
        this.b.getMetricsTime().setConnectEndTime();
        a("connectFailed", this.b.getMetricsRealTime().getConnectEndTime());
    }

    @Override // com.huawei.hms.network.embedded.m9
    public void connectStart(z8 z8Var, InetSocketAddress inetSocketAddress, Proxy proxy) {
        super.connectStart(z8Var, inetSocketAddress, proxy);
        v4 metrics = this.b.getMetrics();
        int i2 = this.e;
        this.e = i2 + 1;
        metrics.setConnectRetryTime(i2);
        a(inetSocketAddress, false);
        if (this.b.getMetricsRealTime().getConnectStartTime() == 0) {
            this.b.getMetricsRealTime().setConnectStartTime();
            this.b.getMetricsTime().setConnectStartTime();
        }
        a("connectStart", this.b.getMetricsRealTime().getConnectStartTime());
    }

    @Override // com.huawei.hms.network.embedded.m9
    public void connectionAcquired(z8 z8Var, e9 e9Var) {
        String strB;
        String strA;
        super.connectionAcquired(z8Var, e9Var);
        eb ebVar = (eb) e9Var;
        this.b.getMetricsRealTime().setConnectionAcquiredTime();
        this.b.getMetricsTime().setConnectionAcquiredTime();
        a("connectionAcquired, connection id = " + e9Var.hashCode(), this.b.getMetricsRealTime().getConnectionAcquiredTime());
        if (ebVar == null) {
            return;
        }
        this.f = new f5(this.b.getHost(), ebVar);
        da daVarB = ebVar.b();
        x9 x9VarD = ebVar.d();
        if (ebVar.a() != null) {
            strB = ebVar.a().f().b();
            strA = ebVar.a().a().a();
        } else {
            strB = null;
            strA = null;
        }
        if (strB != null) {
            this.b.getMetrics().setTlsVersion(strB);
        }
        if (strA != null) {
            this.b.getMetrics().setCipherSuite(strA);
        }
        if (x9VarD != null) {
            this.b.getMetrics().setProtocol(x9VarD.toString());
        }
        a(daVarB.d(), true);
    }

    @Override // com.huawei.hms.network.embedded.m9
    public void connectionReleased(z8 z8Var, e9 e9Var) {
        super.connectionReleased(z8Var, e9Var);
        this.b.getMetricsRealTime().setConnectionReleasedTime();
        this.b.getMetricsTime().setConnectionReleasedTime();
        a("connectionReleased", this.b.getMetricsRealTime().getConnectionReleasedTime());
    }

    @Override // com.huawei.hms.network.embedded.m9
    public void dnsEnd(z8 z8Var, String str, List<InetAddress> list) {
        super.dnsEnd(z8Var, str, list);
        this.b.getMetricsRealTime().setDnsEndTime();
        this.b.getMetricsTime().setDnsEndTime();
        this.b.getMetrics().setDnsCache(this.c.getDnsCache());
        this.b.getMetrics().setDnsType(this.c.getDnsType());
        a("dnsEnd", this.b.getMetricsRealTime().getDnsEndTime());
    }

    @Override // com.huawei.hms.network.embedded.m9
    public void dnsStart(z8 z8Var, String str) {
        super.dnsStart(z8Var, str);
        this.b.getMetricsRealTime().setDnsStartTime();
        this.b.getMetricsTime().setDnsStartTime();
        a("dnsStart", this.b.getMetricsRealTime().getDnsStartTime());
    }

    public f5 getConnectionInfo() {
        return this.f;
    }

    public RequestFinishedInfo getRequestFinishedInfo() {
        return this.b;
    }

    @Override // com.huawei.hms.network.embedded.m9
    public void requestBodyEnd(z8 z8Var, long j) {
        super.requestBodyEnd(z8Var, j);
        this.b.getMetrics().setRequestByteCount(j);
        this.b.getMetricsRealTime().setRequestBodyEndTime();
        this.b.getMetricsTime().setRequestBodyEndTime();
        a("requestBodyEnd", this.b.getMetricsRealTime().getRequestBodyEndTime());
    }

    @Override // com.huawei.hms.network.embedded.m9
    public void requestBodyStart(z8 z8Var) {
        super.requestBodyStart(z8Var);
        this.b.getMetricsRealTime().setRequestBodyStartTime();
        this.b.getMetricsTime().setRequestBodyStartTime();
        a("requestBodyStart", this.b.getMetricsRealTime().getRequestBodyStartTime());
    }

    @Override // com.huawei.hms.network.embedded.m9
    public void requestHeadersEnd(z8 z8Var, z9 z9Var) {
        super.requestHeadersEnd(z8Var, z9Var);
        this.b.getMetricsRealTime().setRequestHeadersEndTime();
        this.b.getMetricsTime().setRequestHeadersEndTime();
        a("requestHeadersEnd", this.b.getMetricsRealTime().getRequestHeadersEndTime());
    }

    @Override // com.huawei.hms.network.embedded.m9
    public void requestHeadersStart(z8 z8Var) {
        super.requestHeadersStart(z8Var);
        this.b.getMetricsRealTime().setRequestHeadersStartTime();
        this.b.getMetricsTime().setRequestHeadersStartTime();
        a("requestHeadersStart", this.b.getMetricsRealTime().getRequestHeadersStartTime());
    }

    @Override // com.huawei.hms.network.embedded.m9
    public void responseBodyEnd(z8 z8Var, long j) {
        super.responseBodyEnd(z8Var, j);
        this.b.getMetricsRealTime().setResponseBodyEndTime();
        this.b.getMetricsTime().setResponseBodyEndTime();
        a("responseBodyEnd", this.b.getMetricsRealTime().getResponseBodyEndTime());
    }

    @Override // com.huawei.hms.network.embedded.m9
    public void responseBodyStart(z8 z8Var) {
        super.responseBodyStart(z8Var);
        this.b.getMetricsRealTime().setResponseBodyStartTime();
        this.b.getMetricsTime().setResponseBodyStartTime();
        a("responseBodyStart", this.b.getMetricsRealTime().getResponseBodyStartTime());
    }

    @Override // com.huawei.hms.network.embedded.m9
    public void responseHeadersEnd(z8 z8Var, ba baVar) {
        super.responseHeadersEnd(z8Var, baVar);
        this.b.getMetricsRealTime().setResponseHeadersEndTime();
        this.b.getMetricsTime().setResponseHeadersEndTime();
        this.b.getMetricsRealTime().setTtfbV1(this.b.getMetricsRealTime().getResponseHeadersEndTime());
        this.b.getMetricsTime().setTtfbV1(this.b.getMetricsTime().getResponseHeadersEndTime());
        a("responseHeadersEnd", this.b.getMetricsRealTime().getResponseHeadersEndTime());
    }

    @Override // com.huawei.hms.network.embedded.m9
    public void responseHeadersStart(z8 z8Var) {
        super.responseHeadersStart(z8Var);
        this.b.getMetricsRealTime().setResponseHeadersStartTime();
        this.b.getMetricsTime().setResponseHeadersStartTime();
        this.b.getMetricsRealTime().setTtfb(this.b.getMetricsRealTime().getResponseHeadersStartTime());
        this.b.getMetricsTime().setTtfb(this.b.getMetricsTime().getResponseHeadersStartTime());
        a("responseHeadersStart", this.b.getMetricsRealTime().getResponseHeadersStartTime());
    }

    @Override // com.huawei.hms.network.embedded.m9
    public void secureConnectEnd(z8 z8Var, @Nullable o9 o9Var) {
        super.secureConnectEnd(z8Var, o9Var);
        this.b.getMetricsRealTime().setSecureConnectEndTime();
        this.b.getMetricsTime().setSecureConnectEndTime();
        a("secureConnectEnd", this.b.getMetricsRealTime().getSecureConnectEndTime());
    }

    @Override // com.huawei.hms.network.embedded.m9
    public void secureConnectStart(z8 z8Var) {
        super.secureConnectStart(z8Var);
        this.b.getMetricsRealTime().setSecureConnectStartTime();
        this.b.getMetricsTime().setSecureConnectStartTime();
        a("secureConnectStart", this.b.getMetricsRealTime().getSecureConnectStartTime());
    }
}
