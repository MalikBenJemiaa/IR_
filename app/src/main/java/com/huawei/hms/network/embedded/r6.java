package com.huawei.hms.network.embedded;

import com.huawei.hms.network.embedded.m3;
import com.huawei.hms.network.httpclient.Interceptor;
import com.huawei.hms.network.httpclient.Response;
import com.huawei.hms.network.httpclient.ResponseBody;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public class r6 extends Interceptor {
    @Override // com.huawei.hms.network.httpclient.Interceptor
    public Response<ResponseBody> intercept(Interceptor.Chain chain) throws IOException {
        Response<ResponseBody> responseProceed;
        m3.d dVar = (m3.d) chain.request();
        a5 rCEventListener = ((m3.b) chain).getRCEventListener();
        rCEventListener.cpNetworkInterceptorReqEnd();
        if (dVar.getNetConfig().enableInnerConnectEmptyBody()) {
            responseProceed = chain.proceed(chain.request());
        } else {
            s6.f().d();
            try {
                responseProceed = chain.proceed(chain.request());
                s6.f().c(true);
            } catch (Throwable th) {
                s6.f().c(false);
                s6.f().a(chain);
                throw th;
            }
        }
        s6.f().a(chain);
        rCEventListener.cpNetworkInterceptorResStart();
        return responseProceed;
    }
}
