package com.huawei.hms.network.embedded;

import com.huawei.hms.network.httpclient.RequestFinishedInfo;
import com.huawei.hms.network.httpclient.Response;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class e6 {
    public f6 a = new f6();

    public void a() {
    }

    public void a(long j) {
        this.a.getMetrics().setRequestByteCount(j);
    }

    public void a(Response response) {
        this.a.getMetricsTime().setCallEndTime();
        this.a.getMetricsRealTime().setCallEndTime();
    }

    public void a(Exception exc) {
        this.a.setException(exc);
        this.a.getMetricsTime().setCallEndTime();
        this.a.getMetricsRealTime().setCallEndTime();
    }

    public void a(String str) {
        this.a.setUrl(str);
        this.a.getMetricsTime().setCallStartTime();
        this.a.getMetricsRealTime().setCallStartTime();
    }

    public void a(String str, String str2, String str3, i3 i3Var) {
    }

    public void a(Map<String, List<String>> map) {
    }

    public void b() {
    }

    public void b(long j) {
        this.a.getMetrics().setResponseByteCount(j);
    }

    public void b(String str) {
    }

    public void c() {
    }

    public void d() {
    }

    public void e() {
    }

    public RequestFinishedInfo getRequestFinishedInfo() {
        return this.a;
    }
}
