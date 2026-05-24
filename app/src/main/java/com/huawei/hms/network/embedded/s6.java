package com.huawei.hms.network.embedded;

import android.content.Context;
import com.huawei.hms.framework.common.hianalytics.LinkedHashMapPack;
import com.huawei.hms.network.httpclient.HttpClient;
import com.huawei.hms.network.httpclient.Interceptor;
import java.net.InetAddress;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public abstract class s6 {
    public static volatile s6 a = null;
    public static final String b = "https://";
    public static final String c = "GET";
    public static volatile HttpClient d;

    public static synchronized HttpClient e() {
        if (d == null) {
            d = new HttpClient.Builder().retryTimeOnConnectionFailure(0).build();
        }
        return d;
    }

    public static s6 f() {
        if (a == null) {
            synchronized (s6.class) {
                if (a == null) {
                    a = new t6();
                }
            }
        }
        return a;
    }

    public abstract LinkedHashMapPack a(String str);

    public abstract d7 a(long j, long j2);

    public abstract s7 a(String str, List<InetAddress> list);

    public abstract y7 a(boolean z);

    public abstract void a(Context context);

    public abstract void a(Interceptor.Chain chain);

    public abstract boolean a();

    public abstract String b();

    public abstract void b(boolean z);

    public abstract boolean b(long j, long j2);

    public abstract Map<String, Integer> c();

    public abstract void c(boolean z);

    public abstract void d();
}
