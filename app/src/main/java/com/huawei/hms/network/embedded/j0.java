package com.huawei.hms.network.embedded;

import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.network.httpclient.Request;
import com.huawei.hms.network.inner.api.RequestContext;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class j0 {
    public static final String b = "ModelDispatcher";
    public Map<String, k0> a;

    public static class b {
        public static final j0 a = new j0();
    }

    public j0() {
        this.a = new HashMap();
    }

    public static j0 d() {
        return b.a;
    }

    public void a() {
        Iterator<k0> it2 = this.a.values().iterator();
        while (it2.hasNext()) {
            it2.next().a();
        }
    }

    public void a(Request request) {
        String str;
        n0 n0Var = new n0(request);
        if (d0.g.equals(n0Var.a())) {
            str = "request has error url";
        } else {
            if (!n0Var.c()) {
                for (k0 k0Var : this.a.values()) {
                    Logger.d(b, "dispatchRequest");
                    k0Var.a(n0Var);
                }
                return;
            }
            str = "request is only connect";
        }
        Logger.d(b, str);
    }

    public void a(RequestContext requestContext) {
        String str;
        if (requestContext.requestFinishedInfo() == null) {
            return;
        }
        n0 n0Var = new n0(requestContext.request());
        if (d0.g.equals(n0Var.a())) {
            str = "response has error url";
        } else {
            if (!n0Var.c()) {
                for (k0 k0Var : this.a.values()) {
                    Logger.d(b, "dispatchResponse");
                    if (requestContext.requestFinishedInfo() != null) {
                        k0Var.a(requestContext);
                    }
                }
                return;
            }
            str = "response is only connect";
        }
        Logger.d(b, str);
    }

    public void a(String str, k0 k0Var) {
        this.a.put(str, k0Var);
    }

    public void b() {
        Iterator<k0> it2 = this.a.values().iterator();
        while (it2.hasNext()) {
            it2.next().b();
        }
    }

    public void c() {
        Iterator<k0> it2 = this.a.values().iterator();
        while (it2.hasNext()) {
            it2.next().c();
        }
    }
}
