package com.huawei.hms.network.embedded;

import android.content.Context;
import com.huawei.hms.network.NetworkKit;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class b0 extends NetworkKit {
    public static final String a = "NetworkKitImpl";
    public static final NetworkKit b = new b0();

    public static NetworkKit getInstance() {
        return b;
    }

    @Override // com.huawei.hms.network.NetworkKit
    public void addQuicHint(boolean z, String... strArr) {
        z.h().a(z, strArr);
    }

    public boolean checkConnectivity() {
        return z.h().a();
    }

    @Override // com.huawei.hms.network.NetworkKit
    public void evictAllConnections() {
        z.h().c();
    }

    @Override // com.huawei.hms.network.NetworkKit
    public String getOption(String str) {
        return z.h().a("", str);
    }

    @Override // com.huawei.hms.network.NetworkKit
    public void initConnectionPool(int i, long j, TimeUnit timeUnit) {
        z.h().a(i, j, timeUnit);
    }

    public void initKit(Context context) {
        z.h().a(context, "");
    }

    @Override // com.huawei.hms.network.NetworkKit
    public void initKit(Context context, String str) {
        z.h().a(context, str);
    }

    @Override // com.huawei.hms.network.NetworkKit
    public void setOptions(String str) {
        z.h().b(str);
    }
}
