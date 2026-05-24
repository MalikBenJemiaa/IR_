package com.huawei.hms.network.netdiag;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.hianalytics.LinkedHashMapPack;
import com.huawei.hms.network.embedded.a7;
import com.huawei.hms.network.embedded.c7;
import com.huawei.hms.network.embedded.d7;
import com.huawei.hms.network.embedded.d8;
import com.huawei.hms.network.embedded.r6;
import com.huawei.hms.network.embedded.s6;
import com.huawei.hms.network.embedded.y7;
import com.huawei.hms.network.httpclient.Interceptor;
import com.huawei.hms.network.inner.api.NetDiagnosisNetworkService;
import com.huawei.hms.network.inner.api.PolicyNetworkService;
import com.huawei.hms.network.netdiag.qoe.QoeMetrics;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class NetDiagnosisService extends NetDiagnosisNetworkService {
    public static final String TAG = "NetDiagnosisService";

    @Override // com.huawei.hms.network.inner.api.NetDiagnosisNetworkService
    public boolean checkConnectivity() {
        return s6.f().a();
    }

    @Override // com.huawei.hms.network.inner.api.InterceptorNetworkService
    public Interceptor getInterceptor() {
        return new r6();
    }

    @Override // com.huawei.hms.network.inner.api.NetDiagnosisNetworkService
    public String getNetworkMetrics() {
        return s6.f().b();
    }

    @Override // com.huawei.hms.network.inner.api.NetDiagnosisNetworkService
    public QoeMetrics getQoeMetrics(boolean z) {
        return s6.f().a(z);
    }

    @Override // com.huawei.hms.network.inner.api.NetworkService
    public String getServiceName() {
        return "netdiag";
    }

    @Override // com.huawei.hms.network.inner.api.NetworkService
    public String getServiceType() {
        return NetDiagnosisService.class.getName();
    }

    @Override // com.huawei.hms.network.inner.api.NetDiagnosisNetworkService
    public Map<String, Integer> getSignalMetrics() {
        return s6.f().c();
    }

    @Override // com.huawei.hms.network.inner.api.NetDiagnosisNetworkService
    public Map<String, String> getSyncNetDiagnosisInfo(long j, long j2, boolean z, boolean z2) {
        d7 d7VarA = s6.f().a(j, j2);
        LinkedHashMapPack linkedHashMapPack = new LinkedHashMapPack();
        if (d7VarA == null) {
            return linkedHashMapPack.getAll();
        }
        linkedHashMapPack.putIfNotDefault("network_changed", d7VarA.h(), 0L).putIfNotDefault(d8.e, d7VarA.a(), 0L).put("mobile_signal_strength", d7VarA.c().f()).put("wifi_signal_strength", d7VarA.c().h()).put(d8.q, d7VarA.c().b()).put(d8.n, d7VarA.c().d()).put(d8.m, d7VarA.c().c()).put(d8.p, d7VarA.c().e()).put(d8.o, d7VarA.c().a());
        if (z) {
            linkedHashMapPack.put(d8.b, d7VarA.g().c()).put(d8.c, d7VarA.g().b());
            a7 a7VarB = d7VarA.b();
            c7 c7VarB = a7VarB.b(0);
            c7 c7VarB2 = a7VarB.b(1);
            if (c7VarB != null && c7VarB.c() != 0) {
                linkedHashMapPack.put(d8.f, c7VarB.b());
                linkedHashMapPack.put(d8.g, c7VarB.c());
                linkedHashMapPack.put(d8.h, c7VarB.e());
            }
            if (c7VarB2 != null && c7VarB2.c() != 0) {
                linkedHashMapPack.put(d8.i, c7VarB2.b());
                linkedHashMapPack.put(d8.j, c7VarB2.c());
                linkedHashMapPack.put(d8.k, c7VarB2.e());
            }
        }
        if (z2) {
            Logger.d(TAG, "enable report qoe");
            y7 y7VarA = s6.f().a(true);
            if (y7VarA == null || !y7VarA.isSuccess()) {
                return linkedHashMapPack.getAll();
            }
            linkedHashMapPack.put(d8.z, y7VarA.getChannelNum()).put(d8.y, y7VarA.getChannelIndex()).put(d8.x, y7VarA.getDlRate()).put(d8.w, y7VarA.getUlRate()).put(d8.v, y7VarA.getDlBandwidth()).put(d8.u, y7VarA.getUlBandwidth()).put(d8.t, y7VarA.getDlRtt()).put(d8.s, y7VarA.getUlRtt()).put(d8.r, y7VarA.getUlPkgLossRate());
        }
        return linkedHashMapPack.getAll();
    }

    @Override // com.huawei.hms.network.inner.api.NetworkService
    public String getVersion() {
        return "6.0.7.300";
    }

    @Override // com.huawei.hms.network.inner.api.NetDiagnosisNetworkService
    public Map<String, String> getWebsocketNetworkData(long j, long j2) {
        d7 d7VarA = s6.f().a(j, j2);
        LinkedHashMapPack linkedHashMapPack = new LinkedHashMapPack();
        if (d7VarA == null) {
            return linkedHashMapPack.getAll();
        }
        linkedHashMapPack.put("network_changed", d7VarA.h()).put("mobile_signal_strength", d7VarA.c().f()).put("wifi_signal_strength", d7VarA.c().h());
        return linkedHashMapPack.getAll();
    }

    @Override // com.huawei.hms.network.inner.api.InterceptorNetworkService
    public boolean isNetworkInterceptor() {
        return true;
    }

    @Override // com.huawei.hms.network.inner.api.NetDiagnosisNetworkService
    public boolean networkUnavailable(long j, long j2) {
        return s6.f().b(j, j2);
    }

    @Override // com.huawei.hms.network.inner.api.NetworkService
    public void onCreate(Context context, Bundle bundle) {
        s6.f().a(context);
    }

    @Override // com.huawei.hms.network.inner.api.NetworkService
    public void onDestroy(Context context) {
    }

    @Override // com.huawei.hms.network.inner.api.NetDiagnosisNetworkService
    public void requestThirdMetrics(String str) {
        s6.f().a(str);
    }

    @Override // com.huawei.hms.network.inner.api.NetworkService
    public void serviceOptions(Map<String, String> map) {
        String str = map.get(PolicyNetworkService.GlobalConstants.ENABLE_DETECT_WITH_HTTP);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        s6.f().b(Boolean.parseBoolean(str));
    }
}
