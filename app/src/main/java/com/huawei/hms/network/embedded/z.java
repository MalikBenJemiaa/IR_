package com.huawei.hms.network.embedded;

import android.content.Context;
import android.os.Bundle;
import com.huawei.hms.framework.common.ContextHolder;
import com.huawei.hms.framework.common.ExecutorsUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.hianalytics.HianalyticsHelper;
import com.huawei.hms.framework.common.hianalytics.InitReport;
import com.huawei.hms.network.api.advance.ReportCallBack;
import com.huawei.hms.network.api.advance.WrapperLogger;
import com.huawei.hms.network.embedded.m3;
import com.huawei.hms.network.httpclient.excutor.PolicyExecutor;
import com.huawei.hms.network.inner.api.InterceptorNetworkService;
import com.huawei.hms.network.inner.api.NetDiagnosisNetworkService;
import com.huawei.hms.network.inner.api.NetworkKitInnerImpl;
import com.huawei.hms.network.inner.api.NetworkService;
import com.huawei.hms.network.inner.api.PolicyNetworkService;
import com.huawei.hms.network.netdiag.qoe.QoeMetrics;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes4.dex */
public class z {
    public static final String c = "ComposedNetworkKit";
    public static final z d = new z();
    public PolicyExecutor a;
    public CyclicBarrier b = new CyclicBarrier(2);

    public class a implements HianalyticsHelper.ReportCallBack {
        public final /* synthetic */ ReportCallBack a;

        public a(ReportCallBack reportCallBack) {
            this.a = reportCallBack;
        }

        @Override // com.huawei.hms.framework.common.hianalytics.HianalyticsHelper.ReportCallBack
        public void onReport(int i, String str, LinkedHashMap<String, String> linkedHashMap) {
            this.a.onReport(i, str, linkedHashMap);
        }
    }

    public class b implements Runnable {
        public Context a;

        public b(Context context) {
            this.a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            new t4().init();
            b5.init();
            d3.registerNetworkState(this.a);
            try {
                z.this.b.await(1L, TimeUnit.SECONDS);
            } catch (InterruptedException | BrokenBarrierException | TimeoutException unused) {
                Logger.w(z.c, "cyclicBarrier  await error!");
            }
        }
    }

    private Bundle g() {
        Bundle bundle = new Bundle();
        bundle.putBoolean(PolicyNetworkService.NetworkServiceConstants.IS_DYNAMIC, ContextHolder.getKitContext() != null);
        return bundle;
    }

    public static z h() {
        return d;
    }

    public String a(String str, String str2) {
        PolicyExecutor policyExecutor = this.a;
        return policyExecutor != null ? policyExecutor.getValue(str, str2) : "";
    }

    public void a(int i, long j, TimeUnit timeUnit) {
        j5.init(i, j, timeUnit);
    }

    public void a(Context context, String str) {
        ContextHolder.setAppContext(context);
        ExecutorsUtils.newThread(new b(context), "ComposedNetworkKit_initKit").start();
        NetworkKitInnerImpl.getInstance().init(context, str, g()).setProtocolStackManager(new e3());
        this.a = new PolicyExecutor();
        NetworkKitInnerImpl.getInstance().setPolicyExecutor(this.a);
        try {
            this.b.await(1L, TimeUnit.SECONDS);
        } catch (InterruptedException | BrokenBarrierException | TimeoutException unused) {
            Logger.w(c, "cyclicBarrier  await error!");
        }
    }

    public void a(ReportCallBack reportCallBack) {
        HianalyticsHelper.getInstance().setReportCallback(new a(reportCallBack));
    }

    public void a(WrapperLogger wrapperLogger, boolean z) {
        Logger.setExtLogger(new m3.k(wrapperLogger), z);
    }

    public void a(String str) {
        if (str == null) {
            Logger.e(c, "invalid actionkey!");
        } else if (str.equals("network.clean.ConnectData")) {
            b();
            u4.reSetDynamicInitHasReported();
            InitReport.disableConnectNet();
        }
    }

    public void a(boolean z, String... strArr) {
        h4.getInstance().addQuicHint(Arrays.asList(strArr), z);
    }

    public boolean a() {
        InterceptorNetworkService interceptorNetworkService = NetworkKitInnerImpl.getInstance().getInterceptorNetworkService("netdiag");
        if (interceptorNetworkService != null) {
            return ((NetDiagnosisNetworkService) interceptorNetworkService).checkConnectivity();
        }
        Logger.w(c, "the netdiag service is not reachable for connect");
        return false;
    }

    public void b() {
        Iterator<NetworkService> it2 = p6.c().a().iterator();
        while (it2.hasNext()) {
            it2.next().clear();
        }
    }

    public void b(String str) {
        if (str == null) {
            Logger.w(c, "setOptions == null");
            return;
        }
        PolicyExecutor policyExecutor = this.a;
        if (policyExecutor != null) {
            policyExecutor.setOptions(str);
            NetworkKitInnerImpl.getInstance().setPolicyExecutor(this.a);
            HianalyticsHelper.getInstance().setHaTag(this.a.getString("", PolicyNetworkService.GlobalConstants.HA_TAG));
            HianalyticsHelper.getInstance().enablePrivacyPolicy(this.a.getBoolean("", PolicyNetworkService.GlobalConstants.ENABLE_PRIVACY_POLICY));
            i6.getInstance().enableAllLinkDelayAnalysis(this.a.getBoolean("", PolicyNetworkService.GlobalConstants.ENABLE_ALLLINK_DELAY_ANALYSIS));
        }
    }

    public void c() {
        j5.getInstance().evictAll();
    }

    public String d() {
        InterceptorNetworkService interceptorNetworkService = NetworkKitInnerImpl.getInstance().getInterceptorNetworkService("netdiag");
        if (interceptorNetworkService != null) {
            return ((NetDiagnosisNetworkService) interceptorNetworkService).getNetworkMetrics();
        }
        Logger.w(c, "the netdiag service is not reachable for NetworkMetrics");
        return null;
    }

    public QoeMetrics e() {
        InterceptorNetworkService interceptorNetworkService = NetworkKitInnerImpl.getInstance().getInterceptorNetworkService("netdiag");
        if (interceptorNetworkService != null) {
            return ((NetDiagnosisNetworkService) interceptorNetworkService).getQoeMetrics(false);
        }
        Logger.w(c, "the netdiag service is not reachable for qoe");
        return null;
    }

    public Map<String, Integer> f() {
        InterceptorNetworkService interceptorNetworkService = NetworkKitInnerImpl.getInstance().getInterceptorNetworkService("netdiag");
        if (interceptorNetworkService != null) {
            return ((NetDiagnosisNetworkService) interceptorNetworkService).getSignalMetrics();
        }
        Logger.w(c, "the netdiag service is not reachable for signal");
        return new HashMap();
    }
}
