package com.huawei.hms.network.embedded;

import android.content.Context;
import com.huawei.hms.network.api.advance.AdvanceNetworkKit;
import com.huawei.hms.network.api.advance.ReportCallBack;
import com.huawei.hms.network.api.advance.WrapperLogger;
import com.huawei.hms.network.netdiag.qoe.QoeMetrics;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class a0 extends AdvanceNetworkKit {
    public static final String a = "NetworkKitAdvImpl";
    public static final AdvanceNetworkKit b = new a0();

    public static AdvanceNetworkKit getInstance() {
        return b;
    }

    public void addQuicHint(boolean z, String... strArr) {
        z.h().a(z, strArr);
    }

    public boolean checkConnectivity() {
        return z.h().a();
    }

    public void doAction(String str) {
        z.h().a(str);
    }

    public void evictAllConnections() {
        z.h().c();
    }

    public String getNetworkMetrics() {
        return z.h().d();
    }

    public String getOption(String str) {
        return z.h().a("", str);
    }

    public QoeMetrics getQoeMetrics() {
        return z.h().e();
    }

    public Map<String, Integer> getSignalMetrics() {
        return z.h().f();
    }

    public void initConnectionPool(int i, long j, TimeUnit timeUnit) {
        z.h().a(i, j, timeUnit);
    }

    public void initKit(Context context, String str) {
        z.h().a(context, str);
    }

    public void setOptions(String str) {
        z.h().b(str);
    }

    public void setReportCallback(ReportCallBack reportCallBack) {
        if (reportCallBack == null) {
            return;
        }
        z.h().a(reportCallBack);
    }

    public void setWrapperLogger(WrapperLogger wrapperLogger, boolean z) {
        z.h().a(wrapperLogger, z);
    }
}
