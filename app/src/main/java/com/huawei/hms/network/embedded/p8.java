package com.huawei.hms.network.embedded;

import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.network.base.common.FormBody;
import com.huawei.hms.network.base.common.Headers;
import com.huawei.hms.network.base.common.RequestBodyProviders;
import com.huawei.hms.network.base.util.HttpUtils;
import com.huawei.hms.network.embedded.h3;
import com.huawei.hms.network.httpclient.HttpClient;
import com.huawei.hms.network.httpclient.Request;
import com.huawei.hms.network.httpclient.RequestBody;
import com.huawei.hms.network.httpclient.Submit;
import com.huawei.hms.network.inner.api.PolicyNetworkService;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class p8 {
    public static final String l = "RequestBuilder";
    public static final Pattern m = Pattern.compile("(.*/)?(\\.|%2e|%2E){1,2}(/.*)?");
    public final Request.Builder a;
    public String b;
    public String c;
    public e5 d;
    public String e;
    public Map<String, List<String>> f;
    public boolean g;

    @Nullable
    public FormBody.Builder h;

    @Nullable
    public RequestBody i;
    public boolean j;
    public b4 k = new b4(null);

    public static class a extends RequestBody {
        public final RequestBody a;
        public final String b;

        public a(RequestBody requestBody, String str) {
            this.a = requestBody;
            this.b = str;
        }

        @Override // com.huawei.hms.network.httpclient.RequestBody
        public long contentLength() throws IOException {
            return this.a.contentLength();
        }

        @Override // com.huawei.hms.network.httpclient.RequestBody
        public String contentType() {
            return this.b;
        }

        @Override // com.huawei.hms.network.httpclient.RequestBody
        public void writeTo(OutputStream outputStream) throws IOException {
            this.a.writeTo(outputStream);
        }
    }

    public p8(Submit.Factory factory, String str, e5 e5Var, @Nullable String str2, @Nullable Headers headers, @Nullable String str3, boolean z, boolean z2, boolean z3) {
        this.c = str;
        this.d = e5Var;
        this.e = str2;
        this.b = str3;
        this.g = z;
        this.j = z3;
        this.a = factory instanceof HttpClient ? ((HttpClient) factory).newRequest() : new h3.b();
        if (headers != null) {
            for (int i = 0; i < headers.size(); i++) {
                this.a.addHeader(headers.name(i), headers.value(i));
            }
        }
        if (z2) {
            this.h = new FormBody.Builder();
        }
    }

    private String b() {
        StringBuilder sb = new StringBuilder();
        Map<String, List<String>> map = this.f;
        if (map != null && !map.isEmpty()) {
            Iterator<Map.Entry<String, List<String>>> it2 = this.f.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry<String, List<String>> next = it2.next();
                List<String> value = next.getValue();
                for (int i = 0; i < value.size(); i++) {
                    sb.append(next.getKey());
                    sb.append("=");
                    sb.append(value.get(i));
                    if (i != value.size() - 1) {
                        sb.append(ContainerUtils.FIELD_DELIMITER);
                    }
                }
                if (it2.hasNext()) {
                    sb.append(ContainerUtils.FIELD_DELIMITER);
                }
            }
        }
        return sb.toString();
    }

    public Request a() throws IOException {
        RequestBody aVar = this.i;
        if (aVar == null) {
            FormBody.Builder builder = this.h;
            if (builder != null) {
                aVar = builder.build();
            } else if (hasBody()) {
                aVar = RequestBodyProviders.create((String) null, new byte[0]);
            }
        }
        String str = this.b;
        if (str != null) {
            if (aVar != null) {
                aVar = new a(aVar, str);
            } else {
                this.a.addHeader("Content-Type", str);
            }
        }
        this.a.url(getRequestUrl().getUrl()).method(this.c).requestBody(aVar);
        if (this.j) {
            this.k.setValue(PolicyNetworkService.RequestConstants.CONNECT_EMPTY_BODY, true);
        }
        this.a.options(this.k.toString());
        return this.a.build();
    }

    public void a(RequestBody requestBody) {
        this.i = requestBody;
    }

    public void a(String str) {
        this.e = str;
    }

    public void a(String str, String str2) {
        FormBody.Builder builder = this.h;
        if (builder != null) {
            builder.add(str, str2);
        }
    }

    public void b(String str, String str2) {
        if ("Content-Type".equalsIgnoreCase(str)) {
            this.b = str2;
        } else {
            this.a.addHeader(str, str2);
        }
    }

    public void c(String str, String str2) {
        String str3 = this.e;
        if (str3 == null) {
            throw new AssertionError();
        }
        String strReplace = str3.replace("{" + str + "}", str2);
        if (m.matcher(strReplace).matches()) {
            throw new IllegalArgumentException("@Path parameters shouldn't perform path traversal ('.' or '..'): " + str2);
        }
        this.e = strReplace;
    }

    public void d(String str, String str2) {
        if (this.f == null) {
            this.f = new HashMap();
        }
        if (this.f.containsKey(str)) {
            this.f.get(str).add(str2);
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(str2);
        this.f.put(str, arrayList);
    }

    public String getMethod() {
        return this.c;
    }

    public String getRelativeUrl() {
        return this.e;
    }

    public e5 getRequestUrl() throws IOException {
        StringBuilder sb = new StringBuilder();
        if (!HttpUtils.isHttpOrGrsUrl(this.e)) {
            e5 e5Var = this.d;
            if (e5Var == null) {
                throw new IOException("baseUrl == null", new NullPointerException("baseUrl == null"));
            }
            sb.append(e5Var.getUrl());
        }
        sb.append(this.e);
        String strB = b();
        if (!strB.isEmpty()) {
            String str = "?";
            int iLastIndexOf = sb.lastIndexOf("?");
            int length = sb.length();
            if (iLastIndexOf < 0) {
                sb.append(str).append(strB);
            } else if (iLastIndexOf == length - 1) {
                sb.append(strB);
            } else {
                str = ContainerUtils.FIELD_DELIMITER;
                sb.append(str).append(strB);
            }
        }
        return new e5(sb.toString());
    }

    public boolean hasBody() {
        return this.g;
    }

    public void setMetricsData(String str) {
        this.k.setOption(str);
    }

    public void setNetworkParameters(String str) {
        this.k.setOption(str);
    }
}
