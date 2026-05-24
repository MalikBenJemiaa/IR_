package com.huawei.hms.network.ai;

import android.content.Context;
import android.os.Bundle;
import android.os.Process;
import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.NetworkUtil;
import com.huawei.hms.framework.common.hianalytics.HianalyticsHelper;
import com.huawei.hms.network.embedded.c3;
import com.huawei.hms.network.embedded.d0;
import com.huawei.hms.network.embedded.e0;
import com.huawei.hms.network.embedded.e1;
import com.huawei.hms.network.embedded.f0;
import com.huawei.hms.network.embedded.f1;
import com.huawei.hms.network.embedded.g0;
import com.huawei.hms.network.embedded.g1;
import com.huawei.hms.network.embedded.h1;
import com.huawei.hms.network.embedded.j0;
import com.huawei.hms.network.embedded.k1;
import com.huawei.hms.network.embedded.q0;
import com.huawei.hms.network.embedded.r0;
import com.huawei.hms.network.embedded.x0;
import com.huawei.hms.network.inner.api.PolicyNetworkService;
import com.huawei.hms.network.inner.api.RequestContext;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class AIPolicyService extends PolicyNetworkService {
    public static final String PRE_DNKEEPER_DOMAIN = "dnkeeper";
    public static final String TAG = "AIInterceptorService";
    public static boolean enableFlag = false;
    public boolean hasCreated = false;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AIPolicyService.this.initModels();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            f0.c().b();
            j0.d().a();
        }
    }

    private void destroyModel() {
        Logger.d(TAG, "model destory");
        j0.d().b();
    }

    public static boolean isAiEnable() {
        return enableFlag;
    }

    public static boolean isExcludedDomain(String str) {
        return TextUtils.isEmpty(str) || str.startsWith(PRE_DNKEEPER_DOMAIN);
    }

    public static boolean isOkHttpTask(RequestContext requestContext) {
        String channel = requestContext.getChannel();
        return channel != null && channel.equals(c3.TYPE_OKHTTP);
    }

    private void registModels() {
        f0.c().a(d0.a, new h1());
        f0.c().a(d0.b, new r0());
        j0.d().a(d0.a, new g1());
        j0.d().a(d0.b, new q0());
        j0.d().a(d0.c, new f1());
        k1.b().a();
        x0.c().b();
        e1.b().a();
        e0.f().a();
    }

    public static void setEnableFlag(boolean z) {
        enableFlag = z;
    }

    @Override // com.huawei.hms.network.inner.api.PolicyNetworkService
    public void beginRequest(RequestContext requestContext) {
        if (isOkHttpTask(requestContext) && !isExcludedDomain(NetworkUtil.getHost(requestContext.request().getUrl()))) {
            j0.d().a(requestContext.request());
        }
    }

    @Override // com.huawei.hms.network.inner.api.NetworkService
    public void clear() {
        g0.a().b(new b());
    }

    @Override // com.huawei.hms.network.inner.api.PolicyNetworkService
    public void endRequest(RequestContext requestContext) {
        if (isOkHttpTask(requestContext) && !isExcludedDomain(NetworkUtil.getHost(requestContext.request().getUrl()))) {
            j0.d().a(requestContext);
        }
    }

    @Override // com.huawei.hms.network.inner.api.NetworkService
    public int getAiConnectTimeout() {
        return x0.c().a();
    }

    @Override // com.huawei.hms.network.inner.api.NetworkService
    public String getServiceName() {
        return "ai";
    }

    @Override // com.huawei.hms.network.inner.api.PolicyNetworkService, com.huawei.hms.network.inner.api.NetworkService
    public String getServiceType() {
        return AIPolicyService.class.getName();
    }

    @Override // com.huawei.hms.network.inner.api.PolicyNetworkService
    public String getValue(String str, String str2) {
        return null;
    }

    @Override // com.huawei.hms.network.inner.api.PolicyNetworkService
    public Map<String, String> getValues(String str, String... strArr) {
        return null;
    }

    @Override // com.huawei.hms.network.inner.api.NetworkService
    public String getVersion() {
        return "6.0.7.300";
    }

    public void initModels() {
        Logger.d(TAG, "check init");
        registModels();
        j0.d().c();
    }

    @Override // com.huawei.hms.network.inner.api.NetworkService
    public void onCreate(Context context, Bundle bundle) {
        Logger.i(TAG, "aiServcie onCreate");
        if (this.hasCreated) {
            return;
        }
        this.hasCreated = true;
        setEnableFlag(true);
        e0.a(bundle);
        g0.a().b(new a());
    }

    @Override // com.huawei.hms.network.inner.api.NetworkService
    public void onDestroy(Context context) {
        destroyModel();
    }

    @Override // com.huawei.hms.network.inner.api.NetworkService
    public Map<String, String> pingResult(int i, Map<String, String> map) {
        Map<String, Integer> mapA;
        Logger.v(TAG, "pingResult, type:" + i + ", networkData:" + map);
        try {
            mapA = e1.b().a(i, map);
        } catch (Throwable th) {
            Logger.v(TAG, "pingResult error, please search thread_id in report data:" + Process.myTid());
            HianalyticsHelper.getInstance().reportException(th, "crash");
            mapA = null;
        }
        if (mapA == null) {
            Logger.v(TAG, "pingResultMap is null");
            return null;
        }
        HashMap map2 = new HashMap();
        for (Map.Entry<String, Integer> entry : mapA.entrySet()) {
            map2.put(entry.getKey(), String.valueOf(entry.getValue()));
        }
        Logger.v(TAG, "pingResult, back:" + map2);
        return map2;
    }
}
