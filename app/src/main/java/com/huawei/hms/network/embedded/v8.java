package com.huawei.hms.network.embedded;

import androidx.webkit.ProxyConfig;
import com.huawei.hms.network.embedded.s9;
import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import java.util.Objects;
import javax.annotation.Nullable;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes4.dex */
public final class v8 {
    public final s9 a;
    public final l9 b;
    public final SocketFactory c;
    public final w8 d;
    public final List<x9> e;
    public final List<g9> f;
    public final ProxySelector g;

    @Nullable
    public final Proxy h;

    @Nullable
    public final SSLSocketFactory i;

    @Nullable
    public final HostnameVerifier j;

    @Nullable
    public final b9 k;
    public String l;

    public v8(String str, int i, l9 l9Var, SocketFactory socketFactory, @Nullable SSLSocketFactory sSLSocketFactory, @Nullable HostnameVerifier hostnameVerifier, @Nullable b9 b9Var, w8 w8Var, @Nullable Proxy proxy, List<x9> list, List<g9> list2, ProxySelector proxySelector) {
        this.a = new s9.a().p(sSLSocketFactory != null ? ProxyConfig.MATCH_HTTPS : ProxyConfig.MATCH_HTTP).k(str).a(i).a();
        if (l9Var == null) {
            throw new NullPointerException("dns == null");
        }
        this.b = l9Var;
        if (socketFactory == null) {
            throw new NullPointerException("socketFactory == null");
        }
        this.c = socketFactory;
        if (w8Var == null) {
            throw new NullPointerException("proxyAuthenticator == null");
        }
        this.d = w8Var;
        if (list == null) {
            throw new NullPointerException("protocols == null");
        }
        this.e = la.a(list);
        if (list2 == null) {
            throw new NullPointerException("connectionSpecs == null");
        }
        this.f = la.a(list2);
        if (proxySelector == null) {
            throw new NullPointerException("proxySelector == null");
        }
        this.g = proxySelector;
        this.h = proxy;
        this.i = sSLSocketFactory;
        this.j = hostnameVerifier;
        this.k = b9Var;
        this.l = null;
    }

    @Nullable
    public b9 a() {
        return this.k;
    }

    public void a(String str) {
        this.l = str;
    }

    public boolean a(v8 v8Var) {
        return this.b.equals(v8Var.b) && this.d.equals(v8Var.d) && this.e.equals(v8Var.e) && this.f.equals(v8Var.f) && this.g.equals(v8Var.g) && Objects.equals(this.h, v8Var.h) && Objects.equals(this.i, v8Var.i) && Objects.equals(this.j, v8Var.j) && Objects.equals(this.k, v8Var.k) && l().n() == v8Var.l().n();
    }

    public List<g9> b() {
        return this.f;
    }

    public l9 c() {
        return this.b;
    }

    public String d() {
        return this.l;
    }

    @Nullable
    public HostnameVerifier e() {
        return this.j;
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof v8)) {
            return false;
        }
        v8 v8Var = (v8) obj;
        return this.a.equals(v8Var.a) && a(v8Var);
    }

    public List<x9> f() {
        return this.e;
    }

    @Nullable
    public Proxy g() {
        return this.h;
    }

    public w8 h() {
        return this.d;
    }

    public int hashCode() {
        return ((((((((((((((((((this.a.hashCode() + 527) * 31) + this.b.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + this.f.hashCode()) * 31) + this.g.hashCode()) * 31) + Objects.hashCode(this.h)) * 31) + Objects.hashCode(this.i)) * 31) + Objects.hashCode(this.j)) * 31) + Objects.hashCode(this.k);
    }

    public ProxySelector i() {
        return this.g;
    }

    public SocketFactory j() {
        return this.c;
    }

    @Nullable
    public SSLSocketFactory k() {
        return this.i;
    }

    public s9 l() {
        return this.a;
    }

    public String toString() {
        StringBuilder sbAppend;
        Object obj;
        StringBuilder sbAppend2 = new StringBuilder("Address{").append(this.a.h()).append(":").append(this.a.n());
        if (this.h != null) {
            sbAppend = sbAppend2.append(", proxy=");
            obj = this.h;
        } else {
            sbAppend = sbAppend2.append(", proxySelector=");
            obj = this.g;
        }
        sbAppend.append(obj);
        sbAppend2.append("}");
        return sbAppend2.toString();
    }
}
