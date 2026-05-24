package com.huawei.hms.network.embedded;

import android.text.TextUtils;
import com.huawei.hms.framework.common.ContextHolder;
import com.huawei.hms.framework.common.IoUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.StringUtils;
import com.huawei.hms.network.base.common.Headers;
import com.huawei.hms.network.base.common.MediaType;
import com.huawei.hms.network.embedded.k3;
import com.huawei.hms.network.embedded.m3;
import com.huawei.hms.network.embedded.z2;
import com.huawei.hms.network.httpclient.RequestFinishedInfo;
import com.huawei.hms.network.httpclient.Response;
import com.huawei.hms.network.httpclient.ResponseBody;
import com.huawei.hms.network.httpclient.websocket.WebSocket;
import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: loaded from: classes4.dex */
public class g6 implements i3 {
    public static final String g = "URLConnectionRequestTask";
    public h6 a;
    public m3.d b;
    public HttpURLConnection c;
    public e6 d = new e6();
    public volatile boolean e;
    public boolean f;

    public g6(h6 h6Var) {
        this.a = h6Var;
    }

    private Response<ResponseBody> a(e6 e6Var, HttpURLConnection httpURLConnection) throws IOException {
        int responseCode = httpURLConnection.getResponseCode();
        if (this.e) {
            httpURLConnection.disconnect();
            throw y2.a("Canceled");
        }
        e6Var.e();
        z2.b bVar = new z2.b();
        Map<String, List<String>> mapA = a(httpURLConnection.getHeaderFields());
        e6Var.a(mapA);
        e6Var.d();
        k3.b bVar2 = new k3.b();
        String contentType = httpURLConnection.getContentType();
        MediaType mediaType = contentType != null ? MediaType.parse(contentType) : null;
        bVar2.inputStream(responseCode >= 400 ? httpURLConnection.getErrorStream() : httpURLConnection.getInputStream()).contentLength(httpURLConnection.getContentLength()).contentType(contentType).charSet(mediaType != null ? mediaType.charset() : null);
        k3 k3VarBuild = bVar2.build();
        e6Var.b(k3VarBuild.getContentLength());
        bVar.body(new m3.g(k3VarBuild)).code(responseCode).message(httpURLConnection.getResponseMessage()).url(this.b != null ? httpURLConnection.getURL() == null ? this.b.getUrl() : httpURLConnection.getURL().toString() : null).headers(mapA);
        if (!this.e) {
            return bVar.build();
        }
        httpURLConnection.disconnect();
        throw y2.a("Canceled");
    }

    private HttpURLConnection a(e6 e6Var, m3.d dVar) throws IOException {
        URL url = new URL(dVar.getUrl());
        e6Var.b(url.getHost());
        HttpURLConnection httpURLConnectionA = a(url);
        e6Var.a(url.getHost(), "", "", this);
        e6Var.c();
        a(httpURLConnectionA, Headers.of(dVar.getHeaders()));
        httpURLConnectionA.setConnectTimeout(dVar.getNetConfig().getConnectTimeout());
        httpURLConnectionA.setReadTimeout(dVar.getNetConfig().getReadTimeout());
        httpURLConnectionA.setDoInput(true);
        httpURLConnectionA.setRequestMethod(dVar.getMethod());
        e6Var.b();
        if (dVar.getBody() == null) {
            return httpURLConnectionA;
        }
        e6Var.a();
        httpURLConnectionA.setDoOutput(true);
        httpURLConnectionA.setRequestProperty("Content-Type", dVar.getBody().contentType());
        OutputStream outputStream = null;
        try {
            if (dVar.getBody().contentLength() != -1) {
                httpURLConnectionA.setFixedLengthStreamingMode((int) dVar.getBody().contentLength());
            }
            Logger.i(g, "maybe you should override the RequestBody's contentLength() ");
            outputStream = httpURLConnectionA.getOutputStream();
            dVar.getBody().writeTo(outputStream);
            outputStream.flush();
            return httpURLConnectionA;
        } finally {
            IoUtils.closeSecure(outputStream);
        }
    }

    private HttpURLConnection a(URL url) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) (this.a.getProxy() != null ? url.openConnection(this.a.getProxy()) : url.openConnection());
        if (!(httpURLConnection instanceof HttpsURLConnection)) {
            return httpURLConnection;
        }
        HttpsURLConnection httpsURLConnection = (HttpsURLConnection) httpURLConnection;
        httpsURLConnection.setSSLSocketFactory(this.a.getSslSocketFactory());
        httpsURLConnection.setHostnameVerifier(this.a.getHostnameVerifier());
        return httpsURLConnection;
    }

    private Map<String, List<String>> a(Map<String, List<String>> map) {
        HashMap map2 = new HashMap();
        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            map2.put(TextUtils.isEmpty(entry.getKey()) ? "null" : entry.getKey(), entry.getValue());
        }
        return map2;
    }

    private void a(HttpURLConnection httpURLConnection, Headers headers) {
        if (httpURLConnection == null || headers == null) {
            return;
        }
        boolean z = false;
        for (int i = 0; i < headers.size(); i++) {
            String strName = headers.name(i);
            httpURLConnection.addRequestProperty(strName, headers.value(i));
            if (!z && StringUtils.toLowerCase(strName).equals("user-agent")) {
                z = true;
            }
        }
        if (z) {
            return;
        }
        httpURLConnection.addRequestProperty("User-Agent", o3.getUserAgent(ContextHolder.getAppContext()));
    }

    @Override // com.huawei.hms.network.embedded.i3
    public void cancel() {
        this.e = true;
    }

    @Override // com.huawei.hms.network.embedded.i3
    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public i3 m858clone() {
        return new g6(this.a);
    }

    @Override // com.huawei.hms.network.embedded.i3
    public m3.f<ResponseBody> execute(m3.d dVar, WebSocket webSocket) throws Exception {
        Logger.i(g, "the request has used the URLConnection!");
        if (webSocket != null) {
            Logger.w(g, "URLConnection can't use websocket");
            throw y2.d("URLConnection can't use websocket");
        }
        this.d.a(dVar.getUrl());
        try {
            synchronized (this) {
                if (this.f) {
                    throw new IllegalStateException("Already executed.");
                }
                this.f = true;
            }
            if (this.e) {
                throw y2.a("Canceled");
            }
            this.b = dVar;
            this.c = a(this.d, dVar);
            if (this.e) {
                this.c.disconnect();
                throw y2.a("Canceled");
            }
            m3.f<ResponseBody> fVar = new m3.f<>(a(this.d, this.c));
            this.d.a(fVar);
            return fVar;
        } catch (Exception e) {
            this.d.a(e);
            throw e;
        }
    }

    @Override // com.huawei.hms.network.embedded.i3
    public f5 getConnectionInfo() {
        return null;
    }

    @Override // com.huawei.hms.network.embedded.i3
    public RequestFinishedInfo getRequestFinishedInfo() {
        return this.d.getRequestFinishedInfo();
    }

    @Override // com.huawei.hms.network.embedded.i3
    public boolean isCanceled() {
        return this.e;
    }

    @Override // com.huawei.hms.network.embedded.i3
    public synchronized boolean isExecuted() {
        return this.f;
    }

    @Override // com.huawei.hms.network.embedded.i3
    public m3.d request() {
        return this.b;
    }
}
