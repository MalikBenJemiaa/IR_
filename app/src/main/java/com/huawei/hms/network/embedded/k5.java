package com.huawei.hms.network.embedded;

import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.network.embedded.m3;
import com.huawei.hms.network.embedded.z9;
import com.huawei.hms.network.httpclient.Request;
import com.huawei.hms.network.httpclient.websocket.WebSocket;
import java.util.Random;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public class k5 extends WebSocket implements n6 {
    public static final String e = "OkHttpWebSocketProxy";
    public ad a;
    public Request b;
    public w9 c;
    public r5 d;

    public k5(z9.a aVar, m3.d dVar, WebSocket webSocket, w9 w9Var) {
        if (!(webSocket instanceof m6)) {
            throw new ClassCastException("websocket can not cast to WebSocketImpl");
        }
        this.d = new r5(webSocket, ((m6) webSocket).getWebSocketListener(), dVar);
        this.a = new ad(aVar.a(), this.d, new Random(), w9Var.u());
        this.b = dVar;
        this.c = w9Var;
    }

    @Override // com.huawei.hms.network.httpclient.websocket.WebSocket
    public void cancel() {
        this.a.cancel();
    }

    @Override // com.huawei.hms.network.httpclient.websocket.WebSocket
    public boolean close(int i, @Nullable String str) {
        return this.a.a(i, str);
    }

    @Override // com.huawei.hms.network.embedded.n6
    public void connect() {
        this.a.a(this.c);
    }

    public r5 getWebSocketListenerAdapter() {
        return this.d;
    }

    @Override // com.huawei.hms.network.httpclient.websocket.WebSocket
    public long queueSize() {
        return this.a.a();
    }

    @Override // com.huawei.hms.network.httpclient.websocket.WebSocket
    public Request request() {
        return this.b;
    }

    @Override // com.huawei.hms.network.httpclient.websocket.WebSocket
    public void resetPingInterval(long j) {
        Request request = this.b;
        if (request != null) {
            int iEnableDynamicPing = ((m3.d) request).getNetConfig().enableDynamicPing();
            if (iEnableDynamicPing != 0) {
                Logger.w(e, "Cannot reset pinginterval,dynamicPing is enable " + iEnableDynamicPing);
            } else {
                this.a.a(j);
                Logger.v(e, "resetPingInterval " + j);
            }
        }
    }

    public void resetPingIntervalOnReadPong(long j) {
        this.a.a(j);
        Logger.v(e, "resetPingIntervalOnReadPong " + j);
    }

    @Override // com.huawei.hms.network.httpclient.websocket.WebSocket
    public boolean send(String str) {
        return this.a.b(str);
    }

    @Override // com.huawei.hms.network.httpclient.websocket.WebSocket
    public boolean send(byte[] bArr) {
        kd kdVarE = kd.e(bArr);
        this.d.onSend();
        return this.a.b(kdVarE);
    }
}
