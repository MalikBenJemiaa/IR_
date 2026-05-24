package com.huawei.hms.network.embedded;

import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.network.embedded.l6;
import com.huawei.hms.network.inner.api.DnsNetworkService;
import com.huawei.hms.network.inner.api.NetworkKitInnerImpl;
import com.huawei.hms.network.inner.api.RequestContext;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class g1 implements k0 {
    public static final String x = "InitModel";
    public long b;
    public long c;
    public float j;
    public float k;
    public float l;
    public float m;
    public float n;
    public float o;
    public float p;
    public int q;
    public int r;
    public boolean a = false;
    public int d = 50;
    public float e = 0.75f;
    public int f = 0;
    public int g = 1;
    public int h = 0;
    public int i = 1;
    public int s = 0;
    public int t = 0;
    public HashMap<String, long[]> u = new HashMap<>();
    public Map<String, Boolean> v = new LinkedHashMap();
    public Map<String, Boolean> w = new HashMap();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            g1.this.e();
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ RequestContext a;

        public b(RequestContext requestContext) {
            this.a = requestContext;
        }

        @Override // java.lang.Runnable
        public void run() {
            g1.this.b(this.a);
        }
    }

    public class c implements Runnable {
        public final /* synthetic */ n0 a;

        public c(n0 n0Var) {
            this.a = n0Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            g1.this.c(this.a);
        }
    }

    private float a(String str) {
        return (Math.min(this.o, this.u.get(str)[this.h]) / this.o) * this.n * this.j;
    }

    private float a(Map<String, int[]> map, String str) {
        if (map.get(str) != null) {
            return (Math.min(this.p, map.get(str)[this.g]) / this.p) * this.n * this.l;
        }
        return 0.0f;
    }

    private float b(String str) {
        return (1.0f - ((this.u.get(str)[this.i] / 1000) / (this.c / 1000))) * this.n * this.k;
    }

    private float b(Map<String, int[]> map, String str) {
        return a(str) + b(str) + a(map, str) + this.m;
    }

    private void b(n0 n0Var) {
        if (this.v.containsKey(n0Var.a())) {
            this.v.put(n0Var.a(), true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(RequestContext requestContext) {
        if (d()) {
            Logger.d(x, "Initmodel train finished");
            return;
        }
        if (requestContext.requestFinishedInfo().getMetricsRealTime().getConnectEndTime() - requestContext.requestFinishedInfo().getMetricsRealTime().getConnectStartTime() != 0) {
            if (this.w.containsKey(requestContext.request().getUrl())) {
                return;
            }
            this.w.put(requestContext.request().getUrl(), false);
        } else {
            this.t++;
            if (this.w.containsKey(requestContext.request().getUrl())) {
                return;
            }
            this.w.put(requestContext.request().getUrl(), true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(n0 n0Var) {
        if (d()) {
            Logger.d(x, "Initmodel train finished");
            return;
        }
        if (n0Var.b() - this.b >= this.c) {
            Logger.d(x, "update train data");
            this.a = true;
            i();
            g();
            return;
        }
        this.s++;
        b(n0Var);
        Logger.d(x, "add a train url " + n0Var.a());
        long j = this.u.containsKey(n0Var.a()) ? 1 + this.u.get(n0Var.a())[this.h] : 1L;
        if (this.u.containsKey(n0Var.a())) {
            this.u.put(n0Var.a(), new long[]{j, this.u.get(n0Var.a())[this.i]});
        } else {
            this.u.put(n0Var.a(), new long[]{j, n0Var.b() - this.b});
        }
    }

    private float[] h() {
        int iMin = Math.min(this.v.size(), this.r);
        Iterator<Map.Entry<String, Boolean>> it2 = this.v.entrySet().iterator();
        float f = 0.0f;
        float f2 = 0.0f;
        int i = 0;
        while (it2.hasNext()) {
            if (it2.next().getValue().booleanValue()) {
                f += 1.0f;
                if (i < iMin) {
                    f2 += 1.0f;
                }
            }
            i++;
        }
        Iterator<Map.Entry<String, Boolean>> it3 = this.w.entrySet().iterator();
        float f3 = 0.0f;
        while (it3.hasNext()) {
            if (it3.next().getValue().booleanValue()) {
                f3 += 1.0f;
            }
        }
        return new float[]{iMin > 0 ? Math.round((f2 / iMin) * 100.0f) / 100.0f : 0.0f, this.v.size() > 0 ? Math.round((f / this.v.size()) * 100.0f) / 100.0f : 0.0f, this.w.size() > 0 ? Math.round((f3 / this.w.size()) * 100.0f) / 100.0f : 0.0f};
    }

    private void i() {
        if (this.v.size() != 0) {
            float[] fArrH = h();
            HashMap map = new HashMap();
            map.put(l0.h, d0.a);
            map.put(l0.d, String.valueOf(fArrH[0]));
            map.put(l0.e, String.valueOf(fArrH[1]));
            map.put(l0.l, String.valueOf(fArrH[2]));
            map.put(l0.f, String.valueOf(Math.min(this.v.size(), this.r)));
            map.put(l0.g, String.valueOf(this.v.size()));
            map.put(l0.k, this.s == 0 ? "0" : String.valueOf(Math.round((this.t / r0) * 100.0f) / 100.0f));
            l0.a(map);
        }
    }

    @Override // com.huawei.hms.network.embedded.k0
    public void a() {
        this.u.clear();
        this.v.clear();
        this.w.clear();
    }

    @Override // com.huawei.hms.network.embedded.k0
    public void a(n0 n0Var) {
        g0.a().a(new c(n0Var));
    }

    @Override // com.huawei.hms.network.embedded.k0
    public void a(RequestContext requestContext) {
        if (requestContext.throwable() != null) {
            return;
        }
        g0.a().a(new b(requestContext));
    }

    @Override // com.huawei.hms.network.embedded.k0
    public void b() {
    }

    @Override // com.huawei.hms.network.embedded.k0
    public void c() {
        f();
        g0.a().b(new a());
    }

    public boolean d() {
        return this.a;
    }

    public void e() {
        Logger.i(x, "InitModule start execute");
        ArrayList arrayList = (ArrayList) f0.c().b(d0.a).c();
        if (arrayList.isEmpty()) {
            return;
        }
        Logger.i(x, "preFetchList size: " + arrayList.size());
        DnsNetworkService dnsNetworkService = (DnsNetworkService) NetworkKitInnerImpl.getInstance().getService("dns");
        for (int i = 0; i < Math.min(arrayList.size(), this.q); i++) {
            if (!TextUtils.isEmpty((CharSequence) arrayList.get(i))) {
                if (i < Math.min(arrayList.size(), this.r)) {
                    Logger.v(x, "Pre Connect : https://" + ((String) arrayList.get(i)));
                    l6.getInstance().connect((String) arrayList.get(i), new l6.b());
                } else {
                    Logger.v(x, "Pre DNS : https://" + ((String) arrayList.get(i)));
                    if (dnsNetworkService != null) {
                        dnsNetworkService.dnsPrefetch((String) arrayList.get(i));
                    }
                }
                this.v.put((String) arrayList.get(i), false);
            }
        }
    }

    public void f() {
        this.b = System.currentTimeMillis();
        this.c = 300000L;
        this.d = 50;
        this.e = 0.7f;
        this.j = 0.4f;
        this.k = 0.2f;
        this.l = 0.4f;
        this.m = 50.0f;
        this.o = 30.0f;
        this.p = 10.0f;
        this.n = 50.0f;
        this.q = 10;
        this.r = 5;
    }

    public void g() {
        i0 i0VarB = f0.c().b(d0.a);
        Map<String, int[]> map = (Map) i0VarB.b();
        for (Map.Entry<String, int[]> entry : map.entrySet()) {
            String key = entry.getKey();
            boolean zContainsKey = this.u.containsKey(key);
            int[] value = entry.getValue();
            if (zContainsKey) {
                int i = this.g;
                value[i] = value[i] + 1;
            } else {
                value[this.g] = 0;
            }
            float fB = this.u.containsKey(key) ? b(map, key) : 0.0f;
            int i2 = map.get(key)[this.f];
            int[] iArr = map.get(key);
            int i3 = this.f;
            float f = this.e;
            iArr[i3] = (int) ((fB * (1.0f - f)) + (f * i2));
        }
        for (String str : this.u.keySet()) {
            if (!map.containsKey(str)) {
                float fB2 = b(map, str);
                float f2 = this.e;
                map.put(str, new int[]{(int) ((fB2 * (1.0f - f2)) + (f2 * this.d)), 1});
            }
        }
        i0VarB.a(map);
    }
}
