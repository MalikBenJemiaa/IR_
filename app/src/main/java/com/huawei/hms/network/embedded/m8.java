package com.huawei.hms.network.embedded;

import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.network.restclient.hwhttp.ClientConfiguration;
import com.huawei.hms.network.httpclient.RequestBody;
import com.huawei.hms.network.inner.api.PolicyNetworkService;
import com.huawei.hms.network.restclient.Converter;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.Iterator;
import java.util.Map;
import javax.annotation.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public abstract class m8<T> {
    public static final String a = "ParameterBuilder";

    public class a extends m8<Object> {
        public a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.huawei.hms.network.embedded.m8
        public void a(p8 p8Var, Object obj) throws IOException {
            if (obj == null) {
                Logger.w(m8.a, "ParameterBuilder.array.build failed, values == null");
                return;
            }
            int length = Array.getLength(obj);
            for (int i = 0; i < length; i++) {
                m8.this.a(p8Var, Array.get(obj, i));
            }
        }
    }

    public class b extends m8<Iterable<T>> {
        public b() {
        }

        @Override // com.huawei.hms.network.embedded.m8
        public void a(p8 p8Var, Iterable<T> iterable) throws IOException {
            if (iterable == null) {
                Logger.w(m8.a, "ParameterBuilder.iterable.build failed, values == null");
                return;
            }
            Iterator<T> it2 = iterable.iterator();
            while (it2.hasNext()) {
                m8.this.a(p8Var, it2.next());
            }
        }
    }

    public static final class c<T> extends m8<T> {
        public final Converter<T, RequestBody> b;

        public c(Converter<T, RequestBody> converter) {
            this.b = converter;
        }

        @Override // com.huawei.hms.network.embedded.m8
        public void a(p8 p8Var, T t) throws IOException {
            if (t == null) {
                m8.b("Body parameter value must not be null.");
            }
            p8Var.a(this.b.convert(t));
        }
    }

    public static final class d extends m8<ClientConfiguration> {
        private String a(ClientConfiguration clientConfiguration) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(PolicyNetworkService.RequestConstants.CALL_TIMEOUT, clientConfiguration.getCallTimeout());
                jSONObject.put(PolicyNetworkService.RequestConstants.CONNECT_TIMEOUT, clientConfiguration.getConnectTimeout());
                jSONObject.put(PolicyNetworkService.RequestConstants.CONCURRENT_CONNECT_DELAY, clientConfiguration.getConnectionAttemptDelay());
                jSONObject.put(PolicyNetworkService.RequestConstants.PING_INTERVAL, clientConfiguration.getPingInterval());
                jSONObject.put(PolicyNetworkService.RequestConstants.READ_TIMEOUT, clientConfiguration.getReadTimeout());
                jSONObject.put(PolicyNetworkService.RequestConstants.WRITE_TIMEOUT, clientConfiguration.getWriteTimeout());
                jSONObject.put(PolicyNetworkService.RequestConstants.RETRY_TIME, clientConfiguration.getRetryTimeOnConnectionFailure());
                return jSONObject.toString();
            } catch (JSONException unused) {
                Logger.w(m8.a, "JSONException error");
                return "";
            }
        }

        @Override // com.huawei.hms.network.embedded.m8
        public void a(p8 p8Var, ClientConfiguration clientConfiguration) {
            p8Var.setNetworkParameters(a(clientConfiguration));
        }
    }

    public static final class e<T> extends m8<Map<String, T>> {
        public final Converter<T, String> b;

        public e(Converter<T, String> converter) {
            this.b = converter;
        }

        @Override // com.huawei.hms.network.embedded.m8
        public void a(p8 p8Var, Map<String, T> map) throws IOException {
            if (map == null) {
                m8.b("Field map was null.");
            }
            for (Map.Entry<String, T> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key == null) {
                    m8.b("Field map contained null key.");
                }
                T value = entry.getValue();
                if (value == null) {
                    m8.b("Field map contained null value for key '" + key + "'.");
                }
                String strConvert = this.b.convert(value);
                if (strConvert == null) {
                    m8.b("Field map value '" + value + "' converted to null by " + this.b.getClass().getName() + " for key '" + key + "'.");
                }
                p8Var.a(key, strConvert);
            }
        }
    }

    public static final class f<T> extends m8<T> {
        public final String b;
        public final Converter<T, String> c;

        public f(String str, Converter<T, String> converter) {
            if (str == null) {
                m8.b("Field parameter name must be not null.");
            }
            this.b = str;
            this.c = converter;
        }

        @Override // com.huawei.hms.network.embedded.m8
        public void a(p8 p8Var, @Nullable T t) throws IOException {
            String strConvert;
            if (t == null || (strConvert = this.c.convert(t)) == null) {
                return;
            }
            p8Var.a(this.b, strConvert);
        }
    }

    public static final class g<T> extends m8<T> {
        public final String b;
        public final Converter<T, String> c;

        public g(String str, Converter<T, String> converter) {
            if (str == null) {
                m8.b("Header parameter name must be not null.");
            }
            this.b = str;
            this.c = converter;
        }

        @Override // com.huawei.hms.network.embedded.m8
        public void a(p8 p8Var, T t) throws IOException {
            String strConvert;
            if (t == null || (strConvert = this.c.convert(t)) == null) {
                return;
            }
            p8Var.b(this.b, strConvert);
        }
    }

    public static final class h<T> extends m8<Map<String, T>> {
        public final Converter<T, String> b;

        public h(Converter<T, String> converter) {
            this.b = converter;
        }

        @Override // com.huawei.hms.network.embedded.m8
        public void a(p8 p8Var, Map<String, T> map) throws IOException {
            if (map == null) {
                m8.b("Header map was null.");
            }
            for (Map.Entry<String, T> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key == null) {
                    m8.b("Header map contained null key.");
                }
                T value = entry.getValue();
                if (value == null) {
                    m8.b("Header map contained null value for key '" + key + "'.");
                }
                p8Var.b(key, this.b.convert(value));
            }
        }
    }

    public static final class i extends m8<String> {
        @Override // com.huawei.hms.network.embedded.m8
        public void a(p8 p8Var, String str) {
            p8Var.setNetworkParameters(str);
        }
    }

    public static final class j<T> extends m8<T> {
        public final String b;
        public final Converter<T, String> c;

        public j(String str, Converter<T, String> converter) {
            if (str == null) {
                m8.b("Path parameter name must be not null.");
            }
            this.b = str;
            this.c = converter;
        }

        @Override // com.huawei.hms.network.embedded.m8
        public void a(p8 p8Var, T t) throws IOException {
            if (t == null) {
                m8.b("Path parameter \"" + this.b + "\" value must not be null.");
            }
            p8Var.c(this.b, this.c.convert(t));
        }
    }

    public static final class k<T> extends m8<Map<String, T>> {
        public final Converter<T, String> b;

        public k(Converter<T, String> converter) {
            this.b = converter;
        }

        @Override // com.huawei.hms.network.embedded.m8
        public void a(p8 p8Var, Map<String, T> map) throws IOException {
            if (map == null) {
                m8.b("Query map was null.");
            }
            for (Map.Entry<String, T> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key == null) {
                    m8.b("Query map contained null key.");
                }
                T value = entry.getValue();
                if (value == null) {
                    m8.b("Query map contained null value for key '" + key + "'.");
                }
                String strConvert = this.b.convert(value);
                if (strConvert == null) {
                    m8.b("Query map value '" + value + "' converted to null by " + this.b.getClass().getName() + " for key '" + key + "'.");
                }
                p8Var.d(key, strConvert);
            }
        }
    }

    public static final class l<T> extends m8<T> {
        public final String b;
        public final Converter<T, String> c;

        public l(String str, Converter<T, String> converter) {
            if (str == null) {
                m8.b("Query parameter name must be not null.");
            }
            this.b = str;
            this.c = converter;
        }

        @Override // com.huawei.hms.network.embedded.m8
        public void a(p8 p8Var, T t) throws IOException {
            String strConvert;
            if (t == null || (strConvert = this.c.convert(t)) == null) {
                return;
            }
            p8Var.d(this.b, strConvert);
        }
    }

    public static final class m<T> extends m8<Map<String, T>> {
        public final Converter<T, String> b;

        public m(Converter<T, String> converter) {
            this.b = converter;
        }

        @Override // com.huawei.hms.network.embedded.m8
        public void a(p8 p8Var, Map<String, T> map) throws IOException {
            if (map == null) {
                m8.b("Record map was null.");
            }
            try {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                for (Map.Entry<String, T> entry : map.entrySet()) {
                    String key = entry.getKey();
                    if (key == null) {
                        m8.b("Record map contained null key.");
                    }
                    T value = entry.getValue();
                    if (value == null) {
                        m8.b("Record map contained null value for key '" + key + "'.");
                    }
                    String strConvert = this.b.convert(value);
                    if (strConvert == null) {
                        m8.b("Record map value '" + value + "' converted to null by " + this.b.getClass().getName() + " for key '" + key + "'.");
                    }
                    jSONObject.put(key, strConvert);
                }
                jSONObject2.put(PolicyNetworkService.RequestConstants.METRICS_DATA, jSONObject);
                p8Var.setMetricsData(jSONObject2.toString());
            } catch (JSONException unused) {
                Logger.e(m8.a, "parse MetricsData has occurred a JSONException");
            }
        }
    }

    public static final class n extends m8<Object> {
        @Override // com.huawei.hms.network.embedded.m8
        public void a(p8 p8Var, Object obj) {
            if (obj == null) {
                m8.b("@Url parameter is null.");
            }
            if (obj instanceof String) {
                p8Var.a((String) obj);
            } else {
                m8.b("@Url parameter must be String.");
            }
        }
    }

    public static void b(String str) {
        throw new IllegalArgumentException(str);
    }

    public final m8<Object> a() {
        return new a();
    }

    public abstract void a(p8 p8Var, T t) throws IOException;

    public final m8<Iterable<T>> b() {
        return new b();
    }
}
