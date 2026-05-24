package com.huawei.hms.network.embedded;

import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.network.base.common.Headers;
import com.huawei.hms.network.embedded.m3;
import com.huawei.hms.network.httpclient.Request;
import com.huawei.hms.network.httpclient.RequestBody;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class h3 extends Request {
    public static final String g = "RequestImpl";
    public String a;
    public e5 b;
    public Headers c;
    public m3.e d;
    public b4 e;
    public Object f;

    public static final class b extends Request.Builder {
        public e5 b;
        public m3.e d;
        public Object f;
        public String a = "GET";
        public Headers.Builder c = new Headers.Builder();
        public b4 e = new b4(null);

        @Override // com.huawei.hms.network.httpclient.Request.Builder
        public b addHeader(String str, String str2) {
            this.c.add(str, str2);
            return this;
        }

        @Override // com.huawei.hms.network.httpclient.Request.Builder
        public Request build() {
            return new m3.d(new h3(this));
        }

        public b headers(Headers.Builder builder) {
            this.c = builder;
            return this;
        }

        @Override // com.huawei.hms.network.httpclient.Request.Builder
        public b method(String str) {
            this.a = str;
            return this;
        }

        @Override // com.huawei.hms.network.httpclient.Request.Builder
        public b options(String str) {
            if (TextUtils.isEmpty(str)) {
                Logger.w(h3.g, "Request Builder options == null");
                return this;
            }
            this.e.setOption(str);
            return this;
        }

        @Override // com.huawei.hms.network.httpclient.Request.Builder
        public b removeHeader(String str) {
            this.c.removeAll(str);
            return this;
        }

        @Override // com.huawei.hms.network.httpclient.Request.Builder
        public b requestBody(RequestBody requestBody) {
            if (requestBody == null || (requestBody instanceof m3.e)) {
                this.d = (m3.e) requestBody;
                return this;
            }
            this.d = new m3.e(requestBody);
            return this;
        }

        @Override // com.huawei.hms.network.httpclient.Request.Builder
        public b tag(Object obj) {
            this.f = obj;
            return this;
        }

        public b url(e5 e5Var) {
            this.b = e5Var;
            return this;
        }

        @Override // com.huawei.hms.network.httpclient.Request.Builder
        public b url(String str) {
            this.b = new e5(str);
            return this;
        }
    }

    public h3(b bVar) {
        this.a = bVar.a;
        this.b = bVar.b;
        this.c = bVar.c.build();
        this.d = bVar.d;
        this.e = bVar.e;
        this.f = bVar.f;
    }

    @Override // com.huawei.hms.network.httpclient.Request
    public RequestBody getBody() {
        return this.d;
    }

    @Override // com.huawei.hms.network.httpclient.Request
    public Map<String, List<String>> getHeaders() {
        return this.c.toMultimap();
    }

    public e5 getHttpUrl() {
        return this.b;
    }

    @Override // com.huawei.hms.network.httpclient.Request
    public String getMethod() {
        return this.a;
    }

    @Override // com.huawei.hms.network.httpclient.Request
    public String getOptions() {
        return this.e.toString();
    }

    @Override // com.huawei.hms.network.httpclient.Request
    public Object getTag() {
        return this.f;
    }

    @Override // com.huawei.hms.network.httpclient.Request
    public String getUrl() {
        return this.b.getUrl();
    }

    @Override // com.huawei.hms.network.httpclient.Request
    public b newBuilder() {
        b bVar = new b();
        bVar.a = this.a;
        bVar.b = this.b;
        bVar.c = this.c.newBuilder();
        bVar.d = this.d;
        bVar.e = new b4(this.e.configObj.toString());
        bVar.f = this.f;
        return bVar;
    }

    public String toString() {
        return super.toString();
    }
}
