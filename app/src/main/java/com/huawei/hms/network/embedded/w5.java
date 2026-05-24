package com.huawei.hms.network.embedded;

import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.StringUtils;
import com.huawei.hms.network.base.common.Headers;
import com.huawei.hms.network.embedded.l6;
import com.huawei.hms.network.embedded.m3;
import com.huawei.hms.network.httpclient.Interceptor;
import com.huawei.hms.network.httpclient.Request;
import com.huawei.hms.network.httpclient.RequestFinishedInfo;
import com.huawei.hms.network.httpclient.Response;
import com.huawei.hms.network.httpclient.ResponseBody;

/* JADX INFO: loaded from: classes4.dex */
public class w5 extends Interceptor {
    public static final String a = "RouteInterceptor";
    public static final String b = "alt-svc";
    public static final String c = ";";
    public static final String d = "=";
    public static final String e = ",";

    private int a(String str, String str2) {
        Logger.v(a, "the quicFiled is %s-%s", str, str2);
        if (str != null && !str2.isEmpty()) {
            String[] strArrSplit = str.split(";");
            for (int i = 0; i < strArrSplit.length; i++) {
                if (strArrSplit[i].contains(",")) {
                    for (String str3 : strArrSplit[i].split(",")) {
                        String[] strArrSplit2 = str3.split("=");
                        if (strArrSplit2.length == 2 && str2.equals(strArrSplit2[0].trim())) {
                            return a(strArrSplit2);
                        }
                    }
                } else {
                    String[] strArrSplit3 = strArrSplit[i].split("=");
                    if (strArrSplit3.length == 2 && str2.equals(strArrSplit3[0].trim())) {
                        return a(strArrSplit3);
                    }
                }
            }
        }
        return 0;
    }

    private int a(String[] strArr) {
        String strReplace = StringUtils.replace(StringUtils.replace(strArr[1].trim(), "\"", ""), ":", "");
        if (strReplace.length() <= 0) {
            return 0;
        }
        Logger.v(a, "the temport is %s", strReplace);
        return StringUtils.stringToInteger(strReplace, 0);
    }

    @Override // com.huawei.hms.network.httpclient.Interceptor
    public Response<ResponseBody> intercept(Interceptor.Chain chain) throws Throwable {
        RequestFinishedInfo requestFinishedInfo;
        if (!(chain instanceof m3.b)) {
            throw new ClassCastException("the classType has error!,please use SafeApi.SafeChain");
        }
        m3.b bVar = (m3.b) chain;
        i3 requestTask = bVar.getRequestTask();
        Request requestA = u5.getInstance().a((m3.d) chain.request());
        e5 e5Var = new e5(requestA.getUrl());
        String host = e5Var.getHost();
        int port = e5Var.getPort();
        a5 rCEventListener = bVar.getRCEventListener();
        rCEventListener.cpNetworkInterceptorReqStart();
        RequestFinishedInfo requestFinishedInfo2 = null;
        try {
            try {
                Response<ResponseBody> responseProceed = chain.proceed(requestA);
                if (requestTask != null) {
                    requestFinishedInfo = requestTask.getRequestFinishedInfo();
                    if (requestFinishedInfo != null) {
                        try {
                            Logger.v(a, "the net lib is %s", requestFinishedInfo.getNetworkSdkType());
                            Logger.v(a, "the protocol is %s", requestFinishedInfo.getMetrics().getProtocol());
                        } catch (Exception e2) {
                            e = e2;
                            if ((requestTask instanceof k4) && !requestTask.isCanceled() && requestTask.getRequestFinishedInfo().getException() == null) {
                                ((j4) requestTask.getRequestFinishedInfo()).setException(e);
                            }
                            throw e;
                        } catch (Throwable th) {
                            th = th;
                            requestFinishedInfo2 = requestFinishedInfo;
                            if (requestFinishedInfo2 != null) {
                                RequestFinishedInfo.MetricsTime metricsRealTime = requestFinishedInfo2.getMetricsRealTime();
                                long secureConnectStartTime = metricsRealTime.getSecureConnectStartTime() - metricsRealTime.getConnectStartTime();
                                if (secureConnectStartTime <= 0) {
                                    secureConnectStartTime = metricsRealTime.getConnectEndTime() - metricsRealTime.getConnectStartTime();
                                }
                                u5.getInstance().a(secureConnectStartTime, host);
                            }
                            throw th;
                        }
                    }
                } else {
                    requestFinishedInfo = null;
                }
                Headers headersOf = responseProceed != null ? Headers.of(responseProceed.getHeaders()) : null;
                f3 realHttpclient = ((m3.b) chain).getRealHttpclient();
                if (headersOf != null && realHttpclient != null && realHttpclient.quicEnabled()) {
                    String str = headersOf.get(b);
                    String altSvcType = h4.getInstance().getAltSvcType();
                    if (str != null && str.contains(altSvcType) && (requestTask instanceof l5)) {
                        Logger.i(a, "has alt-svc, try to use quic");
                        port = a(str, altSvcType);
                        Logger.v(a, "the port is %s", Integer.valueOf(port));
                        h4.getInstance().updateQuicHints(host, port, true);
                    }
                    if (str == null && (requestTask instanceof k4)) {
                        Logger.i(a, "hasn't alt-svc, disable quic");
                        Logger.v(a, "Disable quic %s %d", host, Integer.valueOf(port));
                        h4.getInstance().updateQuicHints(host, port, false);
                        l6.getInstance().connect(host, new l6.b());
                    }
                }
                if (requestFinishedInfo != null) {
                    RequestFinishedInfo.MetricsTime metricsRealTime2 = requestFinishedInfo.getMetricsRealTime();
                    long secureConnectStartTime2 = metricsRealTime2.getSecureConnectStartTime() - metricsRealTime2.getConnectStartTime();
                    if (secureConnectStartTime2 <= 0) {
                        secureConnectStartTime2 = metricsRealTime2.getConnectEndTime() - metricsRealTime2.getConnectStartTime();
                    }
                    u5.getInstance().a(secureConnectStartTime2, host);
                }
                rCEventListener.cpNetworkInterceptorResEnd();
                return responseProceed;
            } catch (Exception e3) {
                e = e3;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
