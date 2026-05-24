package com.huawei.hms.network.embedded;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.common.ContextHolder;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.NetworkUtil;
import com.huawei.hms.framework.common.hianalytics.HianalyticsHelper;
import com.huawei.hms.framework.common.hianalytics.LinkedHashMapPack;
import com.huawei.hms.framework.qoes.HmsQoEApiManager;
import com.huawei.hms.network.httpclient.Interceptor;
import com.huawei.hms.network.httpclient.Response;
import com.huawei.hms.network.httpclient.ResponseBody;
import com.huawei.hms.network.httpclient.Submit;
import java.io.IOException;
import java.net.InetAddress;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class t6 extends s6 {
    public static final String i = "NetDiagManagerImpl";
    public boolean e;
    public AtomicBoolean h = new AtomicBoolean(false);
    public q7 f = new q7();
    public c8 g = new c8(this.f);

    @Override // com.huawei.hms.network.embedded.s6
    public LinkedHashMapPack a(String str) {
        String str2;
        try {
            HmsQoEApiManager.getInstance().requestNQoEMetrics(str);
            return new LinkedHashMapPack();
        } catch (NoClassDefFoundError unused) {
            str2 = "the qoes or wireless kit need dependency";
            Logger.v(i, str2);
            return new LinkedHashMapPack();
        } catch (Throwable th) {
            HianalyticsHelper.getInstance().reportException(th, "crash");
            str2 = "the qoes or wireless kit has fatal error";
            Logger.v(i, str2);
            return new LinkedHashMapPack();
        }
    }

    @Override // com.huawei.hms.network.embedded.s6
    public d7 a(long j, long j2) {
        return this.h.get() ? this.g.a(j, j2) : new e7();
    }

    @Override // com.huawei.hms.network.embedded.s6
    public s7 a(String str, List<InetAddress> list) {
        String str2;
        if (TextUtils.isEmpty(str) || list == null || list.isEmpty()) {
            str2 = "domain or addressList is empty";
        } else {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject = new JSONObject().put("enable_site_detect", true);
            } catch (JSONException e) {
                Logger.w(i, "recordMap fail to put: ", e);
            }
            try {
                Submit<ResponseBody> submitNewSubmit = s6.e().newSubmit(s6.e().newRequest().url("https://" + str).method("GET").tag(list).options(jSONObject.toString()).build());
                Response<ResponseBody> responseExecute = submitNewSubmit.execute();
                if (responseExecute == null) {
                    Logger.w(i, "Connect detect response is null");
                    return null;
                }
                Logger.i(i, "Site detect domain %s status is %d ", str, Integer.valueOf(responseExecute.getCode()));
                return new s7(submitNewSubmit.getRequestFinishedInfo());
            } catch (IOException unused) {
                str2 = "Connect detect failed";
            }
        }
        Logger.w(i, str2);
        return null;
    }

    @Override // com.huawei.hms.network.embedded.s6
    public y7 a(boolean z) {
        return w7.a().a(z);
    }

    @Override // com.huawei.hms.network.embedded.s6
    public void a(Context context) {
        if (context == null) {
            Logger.w(i, "context == null");
        } else if (this.h.compareAndSet(false, true)) {
            o6.b().a(new r7(this.f));
        }
    }

    @Override // com.huawei.hms.network.embedded.s6
    public void a(Interceptor.Chain chain) {
        t7.c().a(chain);
    }

    @Override // com.huawei.hms.network.embedded.s6
    public boolean a() {
        if (this.h.get()) {
            return this.g.a();
        }
        return false;
    }

    @Override // com.huawei.hms.network.embedded.s6
    public String b() {
        return t7.c().a();
    }

    @Override // com.huawei.hms.network.embedded.s6
    public void b(boolean z) {
        this.e = z;
    }

    @Override // com.huawei.hms.network.embedded.s6
    public boolean b(long j, long j2) {
        return this.g.b(j, j2);
    }

    @Override // com.huawei.hms.network.embedded.s6
    public Map<String, Integer> c() {
        return NetworkUtil.getLteSignalInfo(ContextHolder.getResourceContext());
    }

    @Override // com.huawei.hms.network.embedded.s6
    public void c(boolean z) {
        if (!this.h.get()) {
            Logger.w(i, "stop has error! pls check init is ok?");
            return;
        }
        this.f.a();
        if (this.e) {
            this.g.a(Boolean.valueOf(z));
        }
    }

    @Override // com.huawei.hms.network.embedded.s6
    public void d() {
        if (this.h.get()) {
            this.f.a();
        } else {
            Logger.w(i, "start has error! pls check init is ok?");
        }
    }
}
