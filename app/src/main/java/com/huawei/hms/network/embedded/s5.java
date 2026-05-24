package com.huawei.hms.network.embedded;

import android.text.TextUtils;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.huawei.hms.framework.common.CheckParamUtils;
import com.huawei.hms.framework.common.ContextHolder;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.NetworkUtil;
import com.huawei.hms.framework.common.StringUtils;
import com.huawei.hms.framework.common.hianalytics.HianalyticsHelper;
import com.huawei.hms.network.embedded.m3;
import com.huawei.hms.network.httpclient.RequestFinishedInfo;
import com.huawei.hms.network.inner.api.PolicyNetworkService;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public class s5 {
    public static final String g = "WebSocketEventListener";
    public static final String h = "trigger_type";
    public static final String i = "websocket_open_time";
    public n5 a;
    public m3.d b;
    public y4 c = new y4();
    public LinkedList<Long> d = new LinkedList<>();
    public long e;
    public t5 f;

    public class a implements Runnable {
        public final /* synthetic */ Object a;
        public final /* synthetic */ String b;

        public a(Object obj, String str) {
            this.a = obj;
            this.b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a instanceof Integer) {
                s5.this.c.put("error_code", ((Integer) this.a).intValue());
            }
            s5.this.a(this.b);
            Exception exception = s5.this.a.getException();
            if (exception != null) {
                s5.this.c.put("error_code", k6.getErrorCodeFromException(exception)).put("exception_name", exception.getClass().getSimpleName()).put("message", StringUtils.anonymizeMessage(exception.getMessage()));
            }
            HianalyticsHelper.getInstance().onEvent(s5.this.c.get(), y4.WEBSOCKET_ID);
        }
    }

    public s5(n5 n5Var, m3.d dVar) {
        this.a = n5Var;
        this.b = dVar;
        a();
    }

    private long a(long j, long j2) {
        if (j2 <= 0 || j <= 0) {
            return 0L;
        }
        return j - j2;
    }

    private String a(v4 v4Var, RequestFinishedInfo requestFinishedInfo) {
        if (requestFinishedInfo.getNetworkSdkType() != c3.TYPE_OKHTTP) {
            return null;
        }
        List<String> connectIps = v4Var.getConnectIps();
        if (connectIps.isEmpty()) {
            Logger.d(g, "connect ip is empty");
            return null;
        }
        String successIp = v4Var.getSuccessIp();
        if (TextUtils.isEmpty(successIp)) {
            Logger.d(g, "success ip is empty, all connect ip expire");
            return StringUtils.collection2String(connectIps);
        }
        LinkedList linkedList = new LinkedList();
        for (String str : connectIps) {
            if (successIp.equals(str)) {
                break;
            }
            linkedList.add(str);
        }
        return StringUtils.collection2String(linkedList);
    }

    private void a() {
        try {
            URL url = new URL(this.b.getUrl());
            this.c.put("domain", url.getHost());
            this.c.put(y4.API_ID, StringUtils.anonymizeMessage(url.getPath()));
        } catch (MalformedURLException unused) {
            Logger.w(g, "Create Url error");
            this.c.put(y4.API_ID, "unknown");
        }
        this.c.put("sdk_version", "6.0.7.300");
        this.c.put("network_type", NetworkUtil.netWork(ContextHolder.getAppContext()));
        String str = this.b.getNetConfig().getMap(PolicyNetworkService.RequestConstants.METRICS_DATA).get("trace_id");
        if (TextUtils.isEmpty(str)) {
            this.c.put("trace_id", UUID.randomUUID().toString());
        } else {
            this.c.put("trace_id", str);
        }
    }

    private void a(v4 v4Var) {
        y4 y4Var;
        String str;
        List<String> connectIps = v4Var.getConnectIps();
        String string = connectIps.isEmpty() ? null : Arrays.toString(connectIps.toArray());
        String successIp = this.a.getMetrics().getSuccessIp();
        if (!TextUtils.isEmpty(successIp)) {
            string = string + RemoteSettings.FORWARD_SLASH_STRING + successIp;
            if (CheckParamUtils.isIpV6(successIp)) {
                this.c.put(y4.IP_TYPE, "AAAA");
            }
            if (CheckParamUtils.isIpV4(successIp)) {
                y4Var = this.c;
                str = "A";
            }
            this.c.put("server_ip", string);
        }
        y4Var = this.c;
        str = "unknown";
        y4Var.put(y4.IP_TYPE, str);
        this.c.put("server_ip", string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        v4 metrics = this.a.getMetrics();
        w4 metricsRealTime = this.a.getMetricsRealTime();
        a(metrics);
        this.c.put("trigger_type", str).put(i, this.e).put("domain", this.a.getHost()).put("req_start_time", this.a.getMetricsTime().getCallStartTime()).put("protocol_impl", this.a.getNetworkSdkType()).put(y4.CONNECT_OUT_IP, a(metrics, this.a)).put("ttfb", this.a.getMetricsRealTime().getTtfb()).put(y4.WEBSOCKET_CLIENT_PING_INTERVAL, this.a.getPingInterval()).put(y4.WEBSOCKET_PING_DELAY, this.d.toString()).put(y4.CONNECT_RETRY, metrics.getConnectRetryTime() < 0 ? 0L : metrics.getConnectRetryTime()).put(y4.TLS_VERSION, metrics.getTlsVersion()).put(y4.DNS_TYPE, metrics.getDnsType()).put(y4.DNS_CACHE, metrics.getDnsCache()).put(y4.TLS_CIPHERSUITE, metrics.getCipherSuite()).put("dns_server_ips", NetworkUtil.getDnsServerIps(ContextHolder.getAppContext())).put("req_total_time", metricsRealTime.getRequestBodyEndTime() - metricsRealTime.getCallStartTime()).put("total_time", metricsRealTime.getTotalTime()).put("tcpconn_time", a(metricsRealTime.getSecureConnectStartTime(), metricsRealTime.getConnectStartTime())).put("ssl_time", a(metricsRealTime.getSecureConnectEndTime(), metricsRealTime.getSecureConnectStartTime())).put("connect_time", a(metricsRealTime.getConnectEndTime(), metricsRealTime.getConnectStartTime())).put(y4.REQ_START_TRANSFER, a(metricsRealTime.getRequestHeadersStartTime(), metricsRealTime.getCallStartTime())).put(y4.DNS_TIME, a(metricsRealTime.getDnsEndTime(), metricsRealTime.getDnsStartTime())).put(this.f.getReporterData());
    }

    public <T> void reportData(T t, String str) {
        if (HianalyticsHelper.getInstance().isEnableReportNoSeed(ContextHolder.getAppContext())) {
            HianalyticsHelper.getInstance().getReportExecutor().execute(new a(t, str));
        } else {
            Logger.i(g, "HianalyticsHelper report disable");
        }
    }

    public void setOnOpenTime(long j) {
        this.e = j;
    }

    public void setPingIntervalManager(t5 t5Var) {
        this.f = t5Var;
    }

    public void setPingPongDelayList(LinkedList<Long> linkedList) {
        this.d.addAll(linkedList);
    }

    public void setRequestFinishedInfo(n5 n5Var) {
        this.a = n5Var;
    }
}
