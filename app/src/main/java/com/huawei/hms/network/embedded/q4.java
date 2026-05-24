package com.huawei.hms.network.embedded;

import com.huawei.hms.framework.common.hianalytics.HianalyticsHelper;
import com.huawei.hms.network.embedded.m3;
import com.huawei.hms.network.httpclient.Interceptor;
import com.huawei.hms.network.httpclient.RequestFinishedInfo;
import com.huawei.hms.network.httpclient.Response;
import com.huawei.hms.network.httpclient.ResponseBody;
import com.huawei.hms.network.httpclient.Submit;
import com.huawei.hms.network.httpclient.websocket.WebSocket;
import com.huawei.hms.network.inner.api.InterceptorNetworkService;
import com.huawei.hms.network.inner.api.NetworkKitInnerImpl;
import com.huawei.hms.network.inner.api.NetworkService;
import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public class q4 {
    public final f3 a;
    public final l3 b;
    public final WebSocket c;
    public final a5 d;
    public m3.d e;
    public final y5 f;
    public RequestFinishedInfo g;
    public x5 requestContext = new x5();

    public class a extends y5 {
        public a() {
        }

        @Override // com.huawei.hms.network.embedded.y5
        public void timedOut() {
            q4.this.d.cancel();
            q4.this.b.cancel();
        }
    }

    public q4(Submit<ResponseBody> submit, f3 f3Var, m3.d dVar, WebSocket webSocket) {
        this.a = f3Var;
        this.e = dVar;
        this.c = webSocket;
        this.d = webSocket == null ? f3Var.getEventListenerFactory().create(submit) : a5.NONE;
        this.d.acquireClient(f3Var);
        this.b = new l3(this.requestContext, f3Var);
        a aVar = new a();
        this.f = aVar;
        aVar.timeout(dVar.getNetConfig().getCallTimeout(), TimeUnit.MILLISECONDS);
    }

    private IOException a(Throwable th) {
        if (th instanceof IOException) {
            return a((IOException) th);
        }
        IOException iOExceptionB = y2.b(th.getMessage(), th);
        this.f.exit();
        HianalyticsHelper.getInstance().reportException(th, "crash");
        return iOExceptionB;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <T> void a(T t) {
        if (this.b.getRequestTask() == null) {
            this.g = null;
        } else {
            RequestFinishedInfo requestFinishedInfo = this.b.getRequestTask().getRequestFinishedInfo();
            this.g = requestFinishedInfo;
            if (requestFinishedInfo instanceof s4) {
                if (t instanceof Response) {
                    ((s4) requestFinishedInfo).setResponse((Response) t);
                } else if (t instanceof Exception) {
                    ((s4) requestFinishedInfo).setException((Exception) t);
                }
                ((s4) this.g).setNetMsgId(i6.getInstance().getNetMsgIdFromRequest(this.e));
            }
        }
        this.requestContext.setRequestFinishedInfo(this.g);
    }

    public IOException a(@Nullable IOException iOException) {
        return !this.f.exit() ? iOException : y2.c("Timeout", iOException);
    }

    public void cancel() {
        this.d.cancel();
        this.b.cancel();
    }

    public Response<ResponseBody> execute() throws IOException {
        this.d.callStart();
        this.e = i6.getInstance().traceRequestNetworkKitInEvent(request());
        this.f.enter();
        this.requestContext.setChannel(this.a.getFactory(this.e).getChannel());
        this.requestContext.setRequest(request());
        this.a.getPolicyExecutor().beginRequest(this.requestContext);
        if (this.a.getTrustManager() == null || this.a.getSslSocketFactory() == null) {
            throw y2.d("The trustManager or sslSocketFactory of httpClient is null");
        }
        this.d.acquireRequestStart();
        this.d.acquireRequestEnd(request());
        this.requestContext.setConnectTimeout(this.e.getNetConfig().getConnectTimeout());
        ArrayList arrayList = new ArrayList(this.a.getInterceptors());
        this.d.recordCpApplicationInterceptorNums(arrayList.size());
        ArrayList arrayList2 = new ArrayList(this.a.getNetworkInterceptors());
        this.d.recordCpNetworkInterceptorNums(arrayList2.size());
        for (NetworkService networkService : NetworkKitInnerImpl.getInstance().getAll()) {
            if (networkService instanceof InterceptorNetworkService) {
                InterceptorNetworkService interceptorNetworkService = (InterceptorNetworkService) networkService;
                boolean zIsNetworkInterceptor = interceptorNetworkService.isNetworkInterceptor();
                Interceptor interceptor = interceptorNetworkService.getInterceptor();
                if (zIsNetworkInterceptor) {
                    arrayList2.add(interceptor);
                } else {
                    arrayList.add(interceptor);
                }
            }
        }
        arrayList.add(this.b);
        if (this.c == null) {
            arrayList.add(new t3(this.a.getCache()));
            arrayList.add(new w5());
        }
        arrayList.addAll(arrayList2);
        arrayList.add(new b3(this.c));
        try {
            Response<ResponseBody> responseProceed = new m3.b(new g3(this.a, this.requestContext, arrayList, this.d, 0, null)).proceed(request());
            a(responseProceed);
            this.requestContext.setResponse(responseProceed);
            this.a.getPolicyExecutor().endRequest(this.requestContext);
            this.d.callEnd(responseProceed);
            this.f.exit();
            return responseProceed;
        } catch (Throwable th) {
            IOException iOExceptionA = a(th);
            a(iOExceptionA);
            this.requestContext.setThrowable(iOExceptionA);
            this.a.getPolicyExecutor().endRequest(this.requestContext);
            this.d.callFailed(iOExceptionA);
            throw iOExceptionA;
        }
    }

    public f3 getClient() {
        return this.a;
    }

    public RequestFinishedInfo getFinishedInfo() {
        return this.g;
    }

    public WebSocket getWebSocket() {
        return this.c;
    }

    public boolean isCanceled() {
        return this.b.isCanceled();
    }

    public m3.d request() {
        return this.e;
    }
}
