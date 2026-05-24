package com.huawei.hms.mlsdk.internal.client.rest;

import com.huawei.hms.mlsdk.common.MLApplication;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: RestClientRequestHeaders.java */
/* JADX INFO: loaded from: classes4.dex */
public class e {
    private Map<String, String> a;

    /* JADX INFO: compiled from: RestClientRequestHeaders.java */
    public static class b {
        private Map<String, String> a;
        private c b;

        public b() {
            this.a = new HashMap();
            this.b = null;
            c cVar = new c(MLApplication.getInstance());
            this.b = cVar;
            this.a = cVar.a(this);
        }

        public b a(String str, String str2) {
            this.a.put(str, str2);
            return this;
        }

        public e a() {
            return new e(this, null);
        }
    }

    /* synthetic */ e(b bVar, a aVar) {
        this.a = null;
        this.a = bVar.a;
    }

    public Map<String, String> a() {
        return this.a;
    }
}
