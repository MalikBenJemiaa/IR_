package com.huawei.hms.network.embedded;

import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.network.base.common.Headers;
import com.huawei.hms.network.embedded.k3;
import com.huawei.hms.network.embedded.m3;
import com.huawei.hms.network.embedded.p9;
import com.huawei.hms.network.embedded.w9;
import com.huawei.hms.network.embedded.z2;
import com.huawei.hms.network.embedded.z9;
import com.huawei.hms.network.httpclient.RequestFinishedInfo;
import com.huawei.hms.network.httpclient.ResponseBody;
import com.huawei.hms.network.httpclient.websocket.WebSocket;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class l5 implements i3 {
    public static final String f = "OkRequestTask";
    public w9 a;
    public z8 b;
    public m3.d c;
    public boolean d;
    public volatile boolean e;

    public l5(w9 w9Var) {
        this.a = w9Var;
    }

    private m3.f<ResponseBody> a(ba baVar) {
        ca caVarS = baVar.s();
        String strA = baVar.y().a("Content-Type");
        k3 k3VarBuild = null;
        u9 u9VarB = strA != null ? u9.b(strA) : null;
        if (caVarS != null) {
            k3.b bVarCharSet = new k3.b().inputStream(caVarS.s()).contentLength(caVarS.v()).charSet(u9VarB != null ? u9VarB.a() : null);
            if (strA == null) {
                strA = "";
            }
            k3VarBuild = bVarCharSet.contentType(strA).build();
        }
        z2.b bVar = new z2.b();
        if (k3VarBuild != null) {
            bVar.body(new m3.g(k3VarBuild));
        }
        bVar.headers(a(baVar.y())).code(baVar.w()).message(baVar.B()).url(baVar.H().k().toString());
        return new m3.f<>(bVar.build());
    }

    private w9 a(m3.d dVar) {
        return b(dVar).a();
    }

    private Map<String, List<String>> a(p9 p9Var) {
        Headers.Builder builder = new Headers.Builder();
        int iD = p9Var.d();
        for (int i = 0; i < iD; i++) {
            builder.addLenient(p9Var.a(i), p9Var.b(i));
        }
        return builder.build().toMultimap();
    }

    private w9.c b(m3.d dVar) {
        return this.a.t().b(dVar.getNetConfig().getConnectTimeout(), TimeUnit.MILLISECONDS).e(dVar.getNetConfig().getReadTimeout(), TimeUnit.MILLISECONDS).d(dVar.getNetConfig().getPingInterval(), TimeUnit.MILLISECONDS).f(dVar.getNetConfig().getWriteTimeout(), TimeUnit.MILLISECONDS).c(dVar.getNetConfig().getConcurrentConnectDelay(), TimeUnit.MILLISECONDS);
    }

    private w9 c(m3.d dVar) {
        int pingInterval = dVar.getNetConfig().getPingInterval();
        Logger.d(f, "enableDynamicPing:" + dVar.getNetConfig().enableDynamicPing());
        if (dVar.getNetConfig().enableDynamicPing() == 2) {
            pingInterval = t5.PING_TYPE_LOWER_CONSUMPTION_TIME;
        }
        return b(dVar).d(pingInterval, TimeUnit.MILLISECONDS).a(q5.getWebSocketEventFactory()).a();
    }

    @Override // com.huawei.hms.network.embedded.i3
    public void cancel() {
        this.e = true;
        z8 z8Var = this.b;
        if (z8Var != null) {
            z8Var.cancel();
        }
    }

    @Override // com.huawei.hms.network.embedded.i3
    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public i3 m861clone() {
        return new l5(this.a);
    }

    @Override // com.huawei.hms.network.embedded.i3
    public m3.f<ResponseBody> execute(m3.d dVar, WebSocket webSocket) throws IOException {
        c6 c6Var;
        z8 o5Var;
        synchronized (this) {
            if (this.d) {
                throw new IllegalStateException("Already executed.");
            }
            this.d = true;
        }
        if (this.e && webSocket == null) {
            throw y2.a("Canceled");
        }
        this.c = dVar;
        z9.a aVar = new z9.a();
        String method = dVar.getMethod();
        if (dVar.getBody() != null) {
            if ("GET".equals(method)) {
                method = "POST";
            } else if (!pb.b(method)) {
                throw new ProtocolException(method + " does not support writing");
            }
            c6Var = new c6(dVar.getBody());
        } else {
            c6Var = null;
        }
        Headers headersOf = Headers.of(dVar.getHeaders());
        int size = headersOf.size();
        p9.a aVar2 = new p9.a();
        for (int i = 0; i < size; i++) {
            aVar2.a(headersOf.name(i), headersOf.value(i));
        }
        aVar.c(dVar.getUrl()).a(method, c6Var).a(aVar2.a()).a(dVar.getNetConfig().enableConcurrentConnect());
        w9 w9VarA = a(dVar);
        if (dVar.getNetConfig().enableSiteDetect()) {
            Logger.i(f, "the request has used the okhttp! SiteDetect");
            this.b = new p5(w9VarA, aVar.a(dVar.getTag()).a());
        } else {
            if (dVar.getNetConfig().enableConnectEmptyBody() || dVar.getNetConfig().enableInnerConnectEmptyBody()) {
                Logger.i(f, "the request has used the okhttp! OnlyConnectCall");
                o5Var = new o5(w9VarA, aVar.a());
            } else {
                if (webSocket != null) {
                    Logger.i(f, "the request has used the okhttp! WebSocket");
                    if (!(webSocket instanceof m3.i)) {
                        throw new ClassCastException("websocket can not cast to SafeApi.SafeWebSocket");
                    }
                    WebSocket webSocket2 = ((m3.i) webSocket).getWebSocket();
                    if (!(webSocket2 instanceof m6)) {
                        throw new ClassCastException("websocket can not cast to WebSocketImpl");
                    }
                    m6 m6Var = (m6) webSocket2;
                    k5 k5Var = new k5(aVar, dVar, m6Var, c(dVar));
                    k5Var.connect();
                    m6Var.setProxy(k5Var);
                    return k5Var.getWebSocketListenerAdapter().getResponse();
                }
                Logger.i(f, "the request has used the okhttp! ");
                o5Var = w9VarA.a(aVar.a());
            }
            this.b = o5Var;
        }
        if (this.e) {
            throw y2.a("Canceled");
        }
        return a(this.b.execute());
    }

    @Override // com.huawei.hms.network.embedded.i3
    public f5 getConnectionInfo() {
        h5 listener = h5.getFactory().getListener(this.b);
        if (listener != null) {
            return listener.getConnectionInfo();
        }
        return null;
    }

    @Override // com.huawei.hms.network.embedded.i3
    public synchronized RequestFinishedInfo getRequestFinishedInfo() {
        h5 listener = h5.getFactory().getListener(this.b);
        if (listener == null) {
            return null;
        }
        return listener.getRequestFinishedInfo();
    }

    @Override // com.huawei.hms.network.embedded.i3
    public boolean isCanceled() {
        if (this.e) {
            return true;
        }
        z8 z8Var = this.b;
        return z8Var != null && z8Var.isCanceled();
    }

    @Override // com.huawei.hms.network.embedded.i3
    public synchronized boolean isExecuted() {
        return this.d;
    }

    @Override // com.huawei.hms.network.embedded.i3
    public m3.d request() {
        return this.c;
    }
}
