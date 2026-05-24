package com.huawei.hms.network.embedded;

import com.huawei.hms.network.embedded.m3;
import com.huawei.hms.network.httpclient.Request;
import com.huawei.hms.network.httpclient.RequestFinishedInfo;
import com.huawei.hms.network.httpclient.Response;
import com.huawei.hms.network.httpclient.ResponseBody;
import com.huawei.hms.network.inner.api.RequestContext;

/* JADX INFO: loaded from: classes4.dex */
public class x5 extends RequestContext {
    public Request a;
    public Response<ResponseBody> b;
    public Throwable c;
    public RequestFinishedInfo d;
    public String e;
    public int f;

    @Override // com.huawei.hms.network.inner.api.RequestContext
    public String getChannel() {
        return this.e;
    }

    @Override // com.huawei.hms.network.inner.api.RequestContext
    public int getConnectTimeout() {
        return this.f;
    }

    @Override // com.huawei.hms.network.inner.api.RequestContext
    public Request request() {
        return this.a;
    }

    @Override // com.huawei.hms.network.inner.api.RequestContext
    public RequestFinishedInfo requestFinishedInfo() {
        return this.d;
    }

    @Override // com.huawei.hms.network.inner.api.RequestContext
    public Response<ResponseBody> response() {
        return this.b;
    }

    public void setChannel(String str) {
        this.e = str;
    }

    public void setConnectTimeout(int i) {
        this.f = i;
    }

    public void setRequest(Request request) {
        if (request == null || (request instanceof m3.d)) {
            this.a = request;
        } else {
            this.a = new m3.d(request);
        }
    }

    public void setRequestFinishedInfo(RequestFinishedInfo requestFinishedInfo) {
        this.d = requestFinishedInfo;
    }

    public void setResponse(Response<ResponseBody> response) {
        if (response == null || (response instanceof m3.f)) {
            this.b = response;
        } else {
            this.b = new m3.f(response);
        }
    }

    public void setThrowable(Throwable th) {
        this.c = th;
    }

    @Override // com.huawei.hms.network.inner.api.RequestContext
    public Throwable throwable() {
        return this.c;
    }
}
