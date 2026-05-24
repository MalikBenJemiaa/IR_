package com.huawei.hms.network.embedded;

import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.network.httpclient.Request;
import java.net.MalformedURLException;
import java.net.URL;

/* JADX INFO: loaded from: classes4.dex */
public class n0 {
    public static final String d = "WrappedRequest";
    public Request a;
    public long b = System.currentTimeMillis();
    public String c;

    public n0(Request request) {
        this.a = request;
        this.c = a(request);
    }

    private String a(Request request) {
        try {
            return new URL(request.getUrl()).getHost();
        } catch (MalformedURLException e) {
            Logger.v(d, "get host fail :" + e);
            return d0.g;
        }
    }

    public String a() {
        return this.c;
    }

    public long b() {
        return this.b;
    }

    public boolean c() {
        return new b4(this.a.getOptions()).enableInnerConnectEmptyBody();
    }
}
