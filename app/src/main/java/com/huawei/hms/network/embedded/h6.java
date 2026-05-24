package com.huawei.hms.network.embedded;

import com.huawei.hms.network.embedded.i3;
import java.net.Proxy;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes4.dex */
public class h6 implements i3.a {
    public f3 a;

    public h6(f3 f3Var) {
        this.a = f3Var;
    }

    @Override // com.huawei.hms.network.embedded.i3.a
    public String getChannel() {
        return c3.TYPE_URLCONNECTION;
    }

    public HostnameVerifier getHostnameVerifier() {
        return this.a.getHostnameVerifier();
    }

    public Proxy getProxy() {
        return this.a.getProxy();
    }

    public SSLSocketFactory getSslSocketFactory() {
        return this.a.getSslSocketFactory();
    }

    @Override // com.huawei.hms.network.embedded.i3.a
    public i3 newTask() {
        return new g6(this);
    }
}
