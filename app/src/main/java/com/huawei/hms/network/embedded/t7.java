package com.huawei.hms.network.embedded;

import com.huawei.hms.framework.common.LimitQueue;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.ReflectionUtils;
import com.huawei.hms.network.httpclient.Interceptor;
import com.huawei.hms.network.httpclient.RequestFinishedInfo;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class t7 {
    public static final String b = "RequestMetricsCache";
    public static t7 c = new t7();
    public static volatile boolean d = false;
    public static volatile boolean e = false;
    public static String f = "com.huawei.hms.network.httpclient.Interceptor$Chain";
    public LimitQueue<s7> a = new LimitQueue<>(10, false);

    public class a implements Runnable {
        public final /* synthetic */ Interceptor.Chain a;

        public a(Interceptor.Chain chain) {
            this.a = chain;
        }

        @Override // java.lang.Runnable
        public void run() {
            Interceptor.Chain chain;
            if (!t7.this.b() || (chain = this.a) == null || chain.requestFinishedInfo() == null) {
                return;
            }
            RequestFinishedInfo.MetricsTime metricsTime = this.a.requestFinishedInfo().getMetricsTime();
            if (metricsTime.getConnectEndTime() - metricsTime.getConnectStartTime() == 0) {
                return;
            }
            t7.this.a(new s7(this.a));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(s7 s7Var) {
        this.a.add(s7Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean b() {
        if (e) {
            return d;
        }
        d = ReflectionUtils.checkCompatible(f, u7.b, new Class[0]);
        e = true;
        return d;
    }

    public static t7 c() {
        return c;
    }

    public String a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("version", "6.0.7.300");
            JSONArray jSONArray = new JSONArray();
            Iterator<s7> it2 = this.a.iterator();
            while (it2.hasNext()) {
                jSONArray.put(it2.next().i());
            }
            jSONObject.put(u7.b, jSONArray);
        } catch (JSONException unused) {
            Logger.w(b, "Get RequestMetricsCache Error");
        }
        return jSONObject.toString();
    }

    public void a(Interceptor.Chain chain) {
        v7.a().a(new a(chain));
    }
}
