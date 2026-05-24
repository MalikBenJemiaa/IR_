package com.huawei.hms.network.embedded;

import android.text.TextUtils;
import com.huawei.hms.framework.common.CheckParamUtils;
import com.huawei.hms.framework.common.ContextHolder;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.StringUtils;
import com.huawei.hms.network.base.common.Headers;
import com.huawei.hms.network.base.common.MediaType;
import com.huawei.hms.network.embedded.k3;
import com.huawei.hms.network.embedded.m3;
import com.huawei.hms.network.embedded.z2;
import com.huawei.hms.network.httpclient.RequestFinishedInfo;
import com.huawei.hms.network.httpclient.websocket.WebSocket;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import org.chromium.net.BidirectionalStream;
import org.chromium.net.CronetEngine;
import org.chromium.net.CronetException;
import org.chromium.net.ExperimentalBidirectionalStream;
import org.chromium.net.ExperimentalUrlRequest;
import org.chromium.net.UrlRequest;
import org.chromium.net.UrlResponseInfo;

/* JADX INFO: loaded from: classes4.dex */
public class k4 implements i3 {
    public static final String r = "k4";
    public static final String s = "Content-Length";
    public static final String t = "Content-Encoding";
    public static final String u = "Accept-Encoding";
    public static final int v = 5;
    public static final int w = 16384;
    public static final long x = 10;
    public final CronetEngine a;
    public final l4 c;
    public UrlRequest d;
    public UrlResponseInfo f;
    public IOException g;
    public boolean h;
    public boolean i;
    public m3.d j;
    public boolean k;
    public volatile boolean l;
    public boolean n;
    public a5 o;
    public ExperimentalBidirectionalStream p;
    public CountDownLatch q = new CountDownLatch(1);
    public final m4 b = new m4();
    public g4 e = new g4(this);
    public RequestFinishedInfo m = new j4();

    public class b extends BidirectionalStream.Callback {
        public LinkedBlockingQueue<Object> a;

        public b() {
        }

        public void onCanceled(BidirectionalStream bidirectionalStream, UrlResponseInfo urlResponseInfo) {
            k4.this.f = urlResponseInfo;
            k4.this.a(new IOException("disconnect() called"));
        }

        public void onFailed(BidirectionalStream bidirectionalStream, UrlResponseInfo urlResponseInfo, CronetException cronetException) {
            if (cronetException == null) {
                throw new IllegalStateException("Exception cannot be null in onFailed.");
            }
            k4.this.f = urlResponseInfo;
            ((j4) k4.this.m).setException(cronetException);
            k4.this.a((IOException) cronetException);
        }

        public void onReadCompleted(BidirectionalStream bidirectionalStream, UrlResponseInfo urlResponseInfo, ByteBuffer byteBuffer, boolean z) {
            k4.this.f = urlResponseInfo;
            k4.this.i = true;
            k4.this.b.quit();
        }

        public void onResponseHeadersReceived(BidirectionalStream bidirectionalStream, UrlResponseInfo urlResponseInfo) {
            ((j4) k4.this.m).getMetrics().setProtocol(urlResponseInfo.getNegotiatedProtocol());
            k4.this.f = urlResponseInfo;
            k4.this.i = true;
            try {
                bidirectionalStream.read(ByteBuffer.allocateDirect(16384));
            } catch (RuntimeException unused) {
                Logger.w(k4.r, "Unexpected read attempt");
            }
            k4.this.q.countDown();
        }

        public void onStreamReady(BidirectionalStream bidirectionalStream) {
            this.a = new LinkedBlockingQueue<>(5);
            if (k4.this.j.getBody() != null) {
                try {
                    k4.this.j.getBody().writeTo(new e4(k4.this.p, k4.this.j.getBody(), this.a));
                } catch (IOException unused) {
                    Logger.w(k4.r, "data stream writing exception");
                }
            }
            bidirectionalStream.flush();
        }

        public void onSucceeded(BidirectionalStream bidirectionalStream, UrlResponseInfo urlResponseInfo) {
            k4.this.f = urlResponseInfo;
            k4.this.a((IOException) null);
        }

        public void onWriteCompleted(BidirectionalStream bidirectionalStream, UrlResponseInfo urlResponseInfo, ByteBuffer byteBuffer, boolean z) {
            try {
                k4.this.f = urlResponseInfo;
                this.a.poll();
            } catch (IllegalArgumentException unused) {
                Logger.w(k4.r, "queue extraction exception");
            }
        }
    }

    public class c extends UrlRequest.Callback {
        public c() {
        }

        public void onCanceled(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo) {
            k4.this.f = urlResponseInfo;
            k4.this.a(new IOException("disconnect() called"));
        }

        public void onFailed(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo, CronetException cronetException) {
            if (cronetException == null) {
                throw new IllegalStateException("Exception cannot be null in onFailed.");
            }
            k4.this.f = urlResponseInfo;
            ((j4) k4.this.m).setException(cronetException);
            k4.this.a((IOException) cronetException);
        }

        public void onReadCompleted(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo, ByteBuffer byteBuffer) {
            k4.this.f = urlResponseInfo;
            k4.this.b.quit();
        }

        public void onRedirectReceived(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo, String str) {
            k4.this.h = true;
            try {
                if (new URL(str).getProtocol().equals(k4.this.g())) {
                    k4.this.d.followRedirect();
                    return;
                }
            } catch (MalformedURLException e) {
                Logger.v(k4.r, "onRedirectReceived occur exception:" + e.getClass().getSimpleName());
            }
            k4.this.f = urlResponseInfo;
            k4.this.d.cancel();
            k4.this.a((IOException) null);
        }

        public void onResponseStarted(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo) {
            ((j4) k4.this.m).getMetrics().setProtocol(urlResponseInfo.getNegotiatedProtocol());
            k4.this.f = urlResponseInfo;
            k4.this.i = true;
            k4.this.b.quit();
        }

        public void onSucceeded(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo) {
            k4.this.f = urlResponseInfo;
            k4.this.a((IOException) null);
        }
    }

    public k4(CronetEngine cronetEngine, l4 l4Var) {
        this.a = cronetEngine;
        this.c = l4Var;
    }

    private void a(m3.d dVar) throws IOException {
        if (dVar.getBody() == null || !dVar.getBody().isDuplex()) {
            m();
        } else {
            l();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(IOException iOException) {
        this.g = iOException;
        g4 g4Var = this.e;
        if (g4Var != null) {
            g4Var.a(iOException);
        }
        this.i = true;
        this.b.quit();
    }

    private void a(ExperimentalBidirectionalStream.Builder builder, Headers headers) {
        if (builder == null || headers == null) {
            return;
        }
        boolean z = false;
        for (int i = 0; i < headers.size(); i++) {
            String strName = headers.name(i);
            builder.addHeader(strName, headers.value(i));
            if (!z && StringUtils.toLowerCase(strName).equals("user-agent")) {
                z = true;
            }
        }
        if (z) {
            return;
        }
        builder.addHeader("User-Agent", o3.getUserAgent(ContextHolder.getAppContext()));
    }

    private void a(UrlRequest.Builder builder, Headers headers) {
        if (builder == null || headers == null) {
            return;
        }
        boolean z = false;
        for (int i = 0; i < headers.size(); i++) {
            String strName = headers.name(i);
            builder.addHeader(strName, headers.value(i));
            if (!z && StringUtils.toLowerCase(strName).equals("user-agent")) {
                z = true;
            }
        }
        if (z) {
            return;
        }
        builder.addHeader("User-Agent", o3.getUserAgent(ContextHolder.getAppContext()));
    }

    private void a(UrlRequest.Builder builder, String str, String str2) {
        if (str2 == null) {
            return;
        }
        builder.addHeader(str, str2);
    }

    private boolean a(Map<String, List<String>> map, String str) {
        boolean z = false;
        if (str == null) {
            return false;
        }
        Iterator<String> it2 = map.keySet().iterator();
        while (it2.hasNext()) {
            if (str.equalsIgnoreCase(it2.next())) {
                it2.remove();
                z = true;
            }
        }
        return z;
    }

    private String b(String str) {
        return Headers.of(this.j.getHeaders()).get(str);
    }

    private void c() throws IOException {
        if (!this.i) {
            throw new IllegalStateException("No response.");
        }
        IOException iOException = this.g;
        if (iOException != null) {
            throw iOException;
        }
        if (this.f == null) {
            throw new NullPointerException("Response info is null when there is no exception.");
        }
    }

    private Map<String, List<String>> d() {
        return this.f.getAllHeaders();
    }

    private long e() {
        if (a("content-length", -1L) > 2147483647L) {
            return -1L;
        }
        return (int) r3;
    }

    private String f() {
        return a("content-type");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String g() {
        try {
            return new URL(this.j.getUrl()).getProtocol();
        } catch (MalformedURLException e) {
            Logger.v(r, "getProtocol failed, Exception:%s", e.getClass().getSimpleName());
            return "";
        }
    }

    private int h() {
        return this.j.getNetConfig().getReadTimeout();
    }

    private void i() throws IOException {
        if (!this.i) {
            a(this.j);
            this.b.loop(h());
        }
        c();
    }

    private m3.f j() throws IOException {
        i();
        int httpStatusCode = this.f.getHttpStatusCode();
        HashMap map = new HashMap();
        map.putAll(this.f.getAllHeaders());
        if (a(map, "Content-Encoding")) {
            a(map, "Content-Length");
        }
        if (this.l) {
            disconnect();
            throw y2.a("Canceled");
        }
        k3.b bVar = new k3.b();
        String strF = f();
        MediaType mediaType = strF != null ? MediaType.parse(strF) : null;
        bVar.inputStream(httpStatusCode >= 400 ? getErrorStream() : getInputStream()).contentLength(e()).contentType(strF).charSet(mediaType != null ? mediaType.charset() : null);
        k3 k3VarBuild = bVar.build();
        String url = this.f.getUrl() != null ? this.f.getUrl() : this.j.getUrl();
        z2.b bVar2 = new z2.b();
        bVar2.body(new m3.g(k3VarBuild)).code(httpStatusCode).message(this.f.getHttpStatusText()).url(url).headers(map);
        if (!this.l) {
            return new m3.f(bVar2.build());
        }
        disconnect();
        throw y2.a("Canceled");
    }

    private void k() {
        if (this.j.getBody() == null || !this.j.getBody().isDuplex()) {
            if (this.d.isDone()) {
                return;
            } else {
                this.d.cancel();
            }
        } else if (this.p.isDone()) {
            return;
        } else {
            this.p.cancel();
        }
        try {
            this.b.loop(0);
        } catch (Exception e) {
            Logger.w(r, "disconnect loop failed " + e.getMessage());
        }
    }

    private void l() throws IOException {
        if (this.n) {
            return;
        }
        ExperimentalBidirectionalStream.Builder builderNewBidirectionalStreamBuilder = this.a.newBidirectionalStreamBuilder(this.j.getUrl() == null ? "" : this.j.getUrl(), new b(), this.b);
        String method = this.j.getMethod();
        builderNewBidirectionalStreamBuilder.addRequestAnnotation(this);
        a(builderNewBidirectionalStreamBuilder, Headers.of(this.j.getHeaders()));
        if (this.j.getBody() != null && method.equals("GET")) {
            method = "POST";
        }
        builderNewBidirectionalStreamBuilder.setHttpMethod(method);
        ExperimentalBidirectionalStream experimentalBidirectionalStreamBuild = builderNewBidirectionalStreamBuilder.build();
        this.p = experimentalBidirectionalStreamBuild;
        experimentalBidirectionalStreamBuild.start();
        this.n = true;
    }

    private void m() throws IOException {
        if (this.n) {
            return;
        }
        Map<String, List<String>> headers = this.j.getHeaders();
        a(headers, "Accept-Encoding");
        ExperimentalUrlRequest.Builder builderNewUrlRequestBuilder = this.a.newUrlRequestBuilder(this.j.getUrl() == null ? "" : this.j.getUrl(), new c(), this.b);
        builderNewUrlRequestBuilder.addRequestAnnotation(this);
        String method = this.j.getMethod();
        a((UrlRequest.Builder) builderNewUrlRequestBuilder, Headers.of(headers));
        if (this.j.getBody() != null) {
            if (method.equals("GET")) {
                method = "POST";
            }
            if (TextUtils.isEmpty(b("Content-Length"))) {
                a(builderNewUrlRequestBuilder, "Content-Length", this.j.getBody().contentLength() + "");
            }
            Logger.i(r, "using cronet to request" + this.j.getBody().contentLength());
            b6 b6Var = new b6(this.j);
            builderNewUrlRequestBuilder.setUploadDataProvider(b6Var, this.b);
            a(builderNewUrlRequestBuilder, "Content-Type", this.j.getBody().contentType());
            if (TextUtils.isEmpty(b("Content-Length"))) {
                a(builderNewUrlRequestBuilder, "Content-Length", "" + b6Var.getLength());
            }
        }
        builderNewUrlRequestBuilder.setHttpMethod(method);
        ExperimentalUrlRequest experimentalUrlRequestBuild = builderNewUrlRequestBuilder.build();
        this.d = experimentalUrlRequestBuild;
        experimentalUrlRequestBuild.start();
        this.n = true;
    }

    public long a(String str, long j) {
        String strA = a(str);
        if (TextUtils.isEmpty(strA)) {
            Logger.w(r, "getHeaderFieldLong value null,name is " + str);
            return j;
        }
        try {
            return Long.parseLong(strA);
        } catch (NumberFormatException e) {
            Logger.w(r, "getHeaderFieldLong failed, Exception:%s", e.getClass().getSimpleName());
            return j;
        }
    }

    public final String a(String str) {
        try {
            i();
            Map<String, List<String>> mapD = d();
            if (!mapD.containsKey(str)) {
                return null;
            }
            return mapD.get(str).get(r4.size() - 1);
        } catch (IOException unused) {
            return null;
        }
    }

    public void a() {
        String str = r;
        Logger.v(str, "onRequestFinish");
        if (this.o != null) {
            Logger.v(str, "callback rcEventListener#callFinishAtNetLib");
            this.o.callFinishAtNetLib();
        }
    }

    public void a(ByteBuffer byteBuffer) throws IOException {
        if (this.j.getBody() == null || !this.j.getBody().isDuplex()) {
            this.d.read(byteBuffer);
        } else {
            try {
                if (!this.q.await(10L, TimeUnit.SECONDS)) {
                    throw new IOException("Duplex read body timeout");
                }
                this.p.read(byteBuffer);
            } catch (InterruptedException e) {
                Logger.e(r, "getMoreData await error", e);
            } catch (RuntimeException unused) {
                Logger.e(r, "Duplex getMoreData error");
            }
        }
        this.b.loop(h());
    }

    @Override // com.huawei.hms.network.embedded.i3
    public void cancel() {
        this.l = true;
        disconnect();
    }

    @Override // com.huawei.hms.network.embedded.i3
    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public i3 m860clone() {
        return new k4(this.a, this.c);
    }

    public void disconnect() {
        if (this.n) {
            k();
        }
    }

    @Override // com.huawei.hms.network.embedded.i3
    public m3.f execute(m3.d dVar, WebSocket webSocket) throws IOException {
        String str = r;
        Logger.i(str, "the request has used the cronet!");
        if (webSocket != null) {
            Logger.w(str, "cronet can't use websocket");
            throw y2.d("cronet can't use websocket");
        }
        CheckParamUtils.checkNotNull(dVar, "request == null");
        synchronized (this) {
            if (this.k) {
                throw new IllegalStateException("Already executed");
            }
            this.k = true;
        }
        if (this.l) {
            throw y2.a("Canceled");
        }
        this.j = dVar;
        a(dVar);
        if (!this.l) {
            return j();
        }
        disconnect();
        throw y2.a("Canceled");
    }

    @Override // com.huawei.hms.network.embedded.i3
    public f5 getConnectionInfo() {
        return null;
    }

    public InputStream getErrorStream() {
        try {
            i();
            if (this.f.getHttpStatusCode() >= 400) {
                return this.e;
            }
            return null;
        } catch (IOException unused) {
            return null;
        }
    }

    public InputStream getInputStream() throws IOException {
        i();
        return this.e;
    }

    @Override // com.huawei.hms.network.embedded.i3
    public RequestFinishedInfo getRequestFinishedInfo() {
        return this.m;
    }

    public UrlResponseInfo getResponseInfo() {
        return this.f;
    }

    @Override // com.huawei.hms.network.embedded.i3
    public boolean isCanceled() {
        return this.l;
    }

    @Override // com.huawei.hms.network.embedded.i3
    public synchronized boolean isExecuted() {
        return this.k;
    }

    @Override // com.huawei.hms.network.embedded.i3
    public m3.d request() {
        return this.j;
    }

    public void setRcEventListener(a5 a5Var) {
        this.o = a5Var;
    }
}
