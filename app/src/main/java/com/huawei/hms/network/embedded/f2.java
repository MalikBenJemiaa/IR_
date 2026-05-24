package com.huawei.hms.network.embedded;

import android.net.NetworkInfo;
import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.NetworkUtil;
import com.huawei.hms.network.embedded.y1;
import java.util.ArrayList;
import java.util.ListIterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class f2 {
    public static final String a = "CacheManager";
    public static final int c = 300000;
    public static final i2<r2> b = new i2<>();
    public static long d = 0;

    public static r2 a(String str) {
        r2 r2VarB = b.b(str);
        if (r2VarB == null) {
            return null;
        }
        Logger.v(a, "Memory Cache host:" + str);
        r2VarB.a(1);
        int iF = r2VarB.f();
        if (iF != 0) {
            if (iF != 1) {
                c(str);
                return null;
            }
            l2.a(str, y1.i.c, y1.k().i() ? 3 : 2);
        }
        return r2VarB;
    }

    public static void a() {
        b.a();
    }

    public static void a(NetworkInfo networkInfo) {
        int iC = b2.c();
        if (iC == 0) {
            a();
            return;
        }
        if (iC != 1) {
            if (iC != 2) {
                Logger.w(a, "Unkown netowrk change strategy, used to update all cache, strategy:" + b2.c());
                e();
                return;
            }
        } else if (networkInfo == null || NetworkUtil.getNetworkType(networkInfo) != 1) {
            return;
        }
        e();
    }

    public static void a(String str, r2 r2Var) {
        if (TextUtils.isEmpty(str) || d2.b(r2Var)) {
            Logger.w(a, "saveValidIP: host or dnsResult is null");
            return;
        }
        i2<r2> i2Var = b;
        r2 r2VarB = i2Var.b(str);
        if (r2Var.a(r2VarB) || r2VarB.f() != 0) {
            Logger.v(a, "saveValidIP，host: %s, value: %s", str, r2Var);
            i2Var.a(str, r2Var);
            h2.b(str, r2Var);
        }
    }

    public static r2 b(String str) {
        return h2.a(str);
    }

    public static void b() {
        b.a();
        h2.e();
    }

    public static Map<String, r2> c() {
        return b.b();
    }

    public static void c(String str) {
        if (!TextUtils.isEmpty(str) && b.a(str)) {
            h2.b(str);
        }
    }

    public static void d() {
        Logger.v(a, "enter loadFileCacheToMemeory");
        try {
            for (Map.Entry<String, r2> entry : h2.b().entrySet()) {
                Logger.v(a, "Load a record from File, host:%s, value:%s", entry.getKey(), entry.getValue());
                b.a(entry.getKey(), entry.getValue());
            }
        } catch (Exception e) {
            Logger.w(a, "loadFileCacheToMemeory error:" + e.getMessage());
        }
    }

    public static void e() {
        Map<String, r2> mapC = c();
        if (mapC == null || mapC.isEmpty()) {
            return;
        }
        Logger.v(a, "Totol Cache Num: %s", Integer.valueOf(mapC.size()));
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - d < 300000 || !NetworkUtil.isForeground()) {
            return;
        }
        Logger.v(a, "updateAllCache updateAll all");
        d = jCurrentTimeMillis;
        ListIterator listIterator = new ArrayList(mapC.entrySet()).listIterator(mapC.size());
        int i = 0;
        while (listIterator.hasPrevious()) {
            String str = (String) ((Map.Entry) listIterator.previous()).getKey();
            if (i >= 5) {
                c(str);
            } else if (y1.k().f(str) != 1) {
                l2.a(str, "dns_network_change", 2);
                i++;
            }
        }
    }
}
