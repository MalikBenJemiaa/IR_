package com.huawei.hms.network.embedded;

import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.network.httpclient.RequestFinishedInfo;
import com.huawei.hms.network.httpclient.Response;
import java.net.MalformedURLException;
import java.net.URL;

/* JADX INFO: loaded from: classes4.dex */
public abstract class s4 extends RequestFinishedInfo {
    public static final String f = "BaseRequestFinishedInfo";
    public String a;
    public String b;
    public Exception c;
    public Response d;
    public String e;

    @Override // com.huawei.hms.network.httpclient.RequestFinishedInfo
    public Exception getException() {
        return this.c;
    }

    @Override // com.huawei.hms.network.httpclient.RequestFinishedInfo
    public String getHost() {
        return this.a;
    }

    @Override // com.huawei.hms.network.httpclient.RequestFinishedInfo
    public String getNetMsgId() {
        return this.e;
    }

    @Override // com.huawei.hms.network.httpclient.RequestFinishedInfo
    public long getPingInterval() {
        return 0L;
    }

    @Override // com.huawei.hms.network.httpclient.RequestFinishedInfo
    public Response getResponse() {
        return this.d;
    }

    @Override // com.huawei.hms.network.httpclient.RequestFinishedInfo
    public String getUrl() {
        return this.b;
    }

    public void setException(Exception exc) {
        this.c = exc;
    }

    public void setNetMsgId(String str) {
        this.e = str;
    }

    public void setResponse(Response response) {
        this.d = response;
    }

    public void setUrl(String str) {
        this.b = str;
        try {
            this.a = new URL(str).getHost();
        } catch (MalformedURLException unused) {
            Logger.i(f, "fail to get hostname from url");
        }
    }
}
