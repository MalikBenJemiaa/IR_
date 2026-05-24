package com.huawei.hms.network.embedded;

import com.huawei.hms.framework.common.ContextHolder;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.NetworkUtil;
import com.huawei.hms.network.embedded.i3;
import com.huawei.hms.network.embedded.l6;
import com.huawei.hms.network.embedded.m3;
import com.huawei.hms.network.httpclient.Interceptor;
import com.huawei.hms.network.httpclient.Request;
import com.huawei.hms.network.httpclient.Response;
import com.huawei.hms.network.httpclient.ResponseBody;
import com.huawei.hms.network.inner.api.DnsNetworkService;
import com.huawei.hms.network.inner.api.NetworkKitInnerImpl;
import com.huawei.hms.network.inner.api.NetworkService;
import com.huawei.hms.network.inner.api.RequestContext;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public class l3 extends Interceptor {
    public static final String h = "RetryInterceptor";
    public static final int i = 429;
    public int a = 0;
    public long b = 0;
    public volatile boolean c;
    public i3 d;
    public final f3 e;
    public final x5 f;
    public final DnsNetworkService g;

    public l3(RequestContext requestContext, f3 f3Var) {
        this.f = (x5) requestContext;
        this.e = f3Var;
        NetworkService service = NetworkKitInnerImpl.getInstance().getService("dns");
        if (!(service instanceof DnsNetworkService)) {
            throw new IllegalStateException("DNS service is not available");
        }
        this.g = (DnsNetworkService) service;
    }

    private void a(x5 x5Var, Request request, String str) {
        x5Var.setRequest(request);
        x5Var.setChannel(str);
        x5Var.setResponse(null);
        x5Var.setThrowable(null);
        x5Var.setRequestFinishedInfo(null);
    }

    private void a(Request request) {
        i3 i3Var = this.d;
        if (!(i3Var instanceof k4) || i3Var.isCanceled()) {
            return;
        }
        Logger.i(h, "Cronet request fail, fallback okhttp");
        e5 e5Var = new e5(request.getUrl());
        h4.getInstance().updateQuicHints(e5Var.getHost(), e5Var.getPort(), false);
        l6.getInstance().connect(e5Var.getHost(), new l6.b());
    }

    private void a(Response<ResponseBody> response) {
        this.f.setResponse(response);
        this.g.endEachRequest(this.f);
    }

    private void a(IOException iOException) {
        this.f.setThrowable(iOException);
        this.g.endEachRequest(this.f);
    }

    private boolean a(Request request, f3 f3Var) {
        if (!(request instanceof m3.d)) {
            return false;
        }
        m3.d dVar = (m3.d) request;
        return dVar.getNetConfig().getRetryTimeOnConnectionFailure() > 0 && this.a < dVar.getNetConfig().getRetryTimeOnConnectionFailure() && (f3Var.disableWeakNetworkRetry() || NetworkUtil.netWork(ContextHolder.getAppContext()) != -1);
    }

    private void b(Request request) {
        this.f.setThrowable(null);
        this.f.setResponse(null);
    }

    public void cancel() {
        this.c = true;
        i3 i3Var = this.d;
        if (i3Var != null) {
            i3Var.cancel();
        }
    }

    public i3 getRequestTask() {
        return this.d;
    }

    @Override // com.huawei.hms.network.httpclient.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        Response<ResponseBody> responseProceed;
        m3.d dVar;
        if (!(chain instanceof m3.b)) {
            throw new ClassCastException("the classType has error!,please use SafeApi.SafeChain");
        }
        m3.b bVar = (m3.b) chain;
        a5 rCEventListener = bVar.getRCEventListener();
        rCEventListener.cpApplicationInterceptorReqEnd();
        Request request = chain.request();
        this.f.setRequest(request);
        this.g.beginEachRequest(this.f);
        while (!isCanceled()) {
            i3.a factory = this.e.getFactory(request);
            this.d = factory.newTask();
            a(this.f, request, factory.getChannel());
            try {
                if (this.a == 0) {
                    this.b = n3.requestDiscreteControl(request);
                }
                Logger.v(h, "waitingTime: " + this.b);
                rCEventListener.retryInterceptorStart(request, this.d, this.b);
                b(request);
                responseProceed = bVar.proceed(this.f, this.d);
                a(responseProceed);
                rCEventListener.retryInterceptorEnd(responseProceed, this.e);
                dVar = (m3.d) request;
            } catch (IOException e) {
                rCEventListener.retryInterceptorFailed(e);
                a(e);
                if (!a(request, this.e)) {
                    Logger.w(h, "intercept IOException end");
                    a(request);
                    rCEventListener.cpApplicationInterceptorResStart();
                    throw e;
                }
                Logger.w(h, "intercept IOException, retry " + this.a + ", code = " + k6.getErrorCodeFromException(e), e);
                this.b = n3.enableRetryIntervalBackoff(request, this.a);
                this.a++;
            }
            if (!a(request, this.e) || !dVar.getNetConfig().enableTrafficControlWith429() || responseProceed.getCode() != 429) {
                rCEventListener.cpApplicationInterceptorResStart();
                return responseProceed;
            }
            this.b = n3.enableTrafficControlWith429(request, responseProceed);
            this.a++;
        }
        throw y2.a("Canceled");
    }

    public boolean isCanceled() {
        if (this.c) {
            return true;
        }
        i3 i3Var = this.d;
        return i3Var != null && i3Var.isCanceled();
    }
}
