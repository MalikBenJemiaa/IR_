package com.huawei.hms.network.embedded;

import com.huawei.hms.network.httpclient.Request;
import com.huawei.hms.network.httpclient.websocket.WebSocket;
import com.huawei.hms.network.httpclient.websocket.WebSocketListener;

/* JADX INFO: loaded from: classes4.dex */
public class m6 extends WebSocket {
    public WebSocket a;
    public Request b;
    public WebSocketListener c;

    public m6(Request request, WebSocketListener webSocketListener) {
        this.b = request;
        this.c = webSocketListener;
    }

    @Override // com.huawei.hms.network.httpclient.websocket.WebSocket
    public void cancel() {
        WebSocket webSocket = this.a;
        if (webSocket != null) {
            webSocket.cancel();
        }
    }

    @Override // com.huawei.hms.network.httpclient.websocket.WebSocket
    public boolean close(int i, String str) {
        WebSocket webSocket = this.a;
        if (webSocket == null) {
            return false;
        }
        return webSocket.close(i, str);
    }

    public Request getRequest() {
        return this.b;
    }

    public WebSocketListener getWebSocketListener() {
        return this.c;
    }

    @Override // com.huawei.hms.network.httpclient.websocket.WebSocket
    public long queueSize() {
        WebSocket webSocket = this.a;
        if (webSocket == null) {
            return 0L;
        }
        return webSocket.queueSize();
    }

    @Override // com.huawei.hms.network.httpclient.websocket.WebSocket
    public Request request() {
        WebSocket webSocket = this.a;
        if (webSocket == null) {
            return null;
        }
        return webSocket.request();
    }

    @Override // com.huawei.hms.network.httpclient.websocket.WebSocket
    public void resetPingInterval(long j) {
        WebSocket webSocket = this.a;
        if (webSocket != null) {
            webSocket.resetPingInterval(j);
        }
    }

    public void resetPingIntervalOnReadPong(long j) {
        WebSocket webSocket = this.a;
        if (webSocket == null || !(webSocket instanceof k5)) {
            return;
        }
        ((k5) webSocket).resetPingIntervalOnReadPong(j);
    }

    @Override // com.huawei.hms.network.httpclient.websocket.WebSocket
    public boolean send(String str) {
        WebSocket webSocket = this.a;
        if (webSocket == null) {
            return false;
        }
        return webSocket.send(str);
    }

    @Override // com.huawei.hms.network.httpclient.websocket.WebSocket
    public boolean send(byte[] bArr) {
        WebSocket webSocket = this.a;
        if (webSocket == null) {
            return false;
        }
        return webSocket.send(bArr);
    }

    public void setProxy(WebSocket webSocket) {
        this.a = webSocket;
    }
}
