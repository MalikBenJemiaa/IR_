package com.huawei.hms.network.embedded;

import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.StringUtils;
import com.huawei.hms.framework.network.restclient.hwhttp.ClientConfiguration;
import com.huawei.hms.network.base.common.Headers;
import com.huawei.hms.network.base.util.TypeUtils;
import com.huawei.hms.network.embedded.m8;
import com.huawei.hms.network.httpclient.Request;
import com.huawei.hms.network.httpclient.RequestBody;
import com.huawei.hms.network.httpclient.ResponseBody;
import com.huawei.hms.network.httpclient.Submit;
import com.huawei.hms.network.restclient.Converter;
import com.huawei.hms.network.restclient.SubmitAdapter;
import com.huawei.hms.network.restclient.anno.NetworkParameters;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.net.URI;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class q8<R, T> {
    public static final String o = "SubmitMethod";
    public final SubmitAdapter<R, T> a;
    public final Converter<ResponseBody, R> b;
    public final String c;
    public final String d;
    public final Headers e;
    public final String f;
    public final boolean g;
    public final boolean h;
    public final m8<?>[] i;
    public final e5 j;
    public boolean k;
    public static final Pattern m = Pattern.compile("\\{([a-zA-Z][a-zA-Z0-9_-]*)\\}");
    public static final String l = "[a-zA-Z][a-zA-Z0-9_-]*";
    public static final Pattern n = Pattern.compile(l);

    public static final class b<R, T> {
        public final n8 a;
        public final Method b;
        public final Annotation[] c;
        public final Annotation[][] d;
        public final Type[] e;
        public Type f;
        public boolean g;
        public boolean h;
        public boolean i;
        public boolean j;
        public boolean k;
        public String l;
        public boolean m;
        public boolean n;
        public String o;
        public Headers p;
        public String q;
        public Set<String> r;
        public m8<?>[] s;
        public Converter<ResponseBody, R> t;
        public SubmitAdapter<R, T> u;
        public Annotation[] v;
        public boolean w;

        public b(n8 n8Var, Method method, Class cls) {
            this.a = n8Var;
            this.b = method;
            this.c = method.getAnnotations();
            this.e = method.getGenericParameterTypes();
            this.d = method.getParameterAnnotations();
            this.v = cls.getAnnotations();
        }

        private Headers a(String[] strArr) {
            Headers headers = this.p;
            Headers.Builder builder = headers == null ? new Headers.Builder() : headers.newBuilder();
            for (String str : strArr) {
                int iIndexOf = str.indexOf(58);
                if (iIndexOf == 0 || iIndexOf == -1 || iIndexOf == str.length() - 1) {
                    throw a("@Headers value must be in the form \"Name: Value\". Found: \"%s\"", str);
                }
                String strSubstring = str.substring(0, iIndexOf);
                String strTrim = str.substring(iIndexOf + 1).trim();
                if ("Content-Type".equalsIgnoreCase(strSubstring)) {
                    this.q = strTrim;
                } else {
                    builder.add(strSubstring, strTrim);
                }
            }
            return builder.build();
        }

        private m8<?> a(int i, Type type) {
            if (type == ClientConfiguration.class) {
                return new m8.d();
            }
            throw a(i, "@ClientConfig must be com.huawei.hms.framework.network.rest.hwhttp.ClientConfiguration .");
        }

        private m8<?> a(int i, Type type, Annotation[] annotationArr) {
            if (this.n) {
                throw a(i, "@Body parameters cannot be used with form or multi-part encoding.");
            }
            if (this.h) {
                throw a(i, "Multiple @Body method annotations found.");
            }
            try {
                Converter<T, RequestBody> converterRequestBodyConverter = this.a.requestBodyConverter(type, annotationArr, this.c);
                this.h = true;
                return new m8.c(converterRequestBodyConverter);
            } catch (RuntimeException e) {
                throw a(e, i, "Unable to create @Body converter for " + type);
            }
        }

        private m8<?> a(int i, Type type, Annotation[] annotationArr, Annotation annotation) {
            if (!this.n) {
                throw a(i, "@Field parameters can only be used with form encoding.");
            }
            String str = (String) a(annotation);
            this.g = true;
            Class<?> rawType = TypeUtils.getRawType(type);
            if (Iterable.class.isAssignableFrom(rawType)) {
                if (!(type instanceof ParameterizedType)) {
                    throw a(i, rawType.getSimpleName() + " must include generic type (e.g., " + rawType.getSimpleName() + "<String>)");
                }
                return new m8.f(str, this.a.stringConverter(TypeUtils.getParameterUpperBound(0, (ParameterizedType) type), annotationArr)).b();
            }
            if (!rawType.isArray()) {
                return new m8.f(str, this.a.stringConverter(type, annotationArr));
            }
            return new m8.f(str, this.a.stringConverter(TypeUtils.boxIfPrimitive(rawType.getComponentType()), annotationArr)).a();
        }

        private SubmitAdapter<R, T> a(Method method) {
            Type genericReturnType = method.getGenericReturnType();
            if (TypeUtils.hasUnresolvableType(genericReturnType)) {
                throw a("Method return type must not include a type variable or wildcard: " + genericReturnType, new Object[0]);
            }
            if (genericReturnType == Void.TYPE) {
                throw a("Service methods cannot return void.", new Object[0]);
            }
            try {
                return (SubmitAdapter<R, T>) this.a.submitAdapter(genericReturnType, this.c);
            } catch (RuntimeException e) {
                throw a(e, "Unable to create submit adapter for " + genericReturnType, new Object[0]);
            }
        }

        private Object a(Annotation annotation) {
            String str;
            try {
                return annotation.annotationType().getMethod("value", new Class[0]).invoke(annotation, new Object[0]);
            } catch (IllegalAccessException unused) {
                str = "IllegalAccessException";
                Logger.w(q8.o, str);
                throw new IllegalStateException("get annotation value error:" + annotation.getClass().getSimpleName());
            } catch (NoSuchMethodException unused2) {
                str = "NoSuchMethodException";
                Logger.w(q8.o, str);
                throw new IllegalStateException("get annotation value error:" + annotation.getClass().getSimpleName());
            } catch (InvocationTargetException unused3) {
                str = "InvocationTargetException";
                Logger.w(q8.o, str);
                throw new IllegalStateException("get annotation value error:" + annotation.getClass().getSimpleName());
            }
        }

        private RuntimeException a(int i, String str) {
            return a(str + " (parameter #" + (i + 1) + ")", new Object[0]);
        }

        private RuntimeException a(String str, Object... objArr) {
            return a((Throwable) null, str, objArr);
        }

        private RuntimeException a(Throwable th, int i, String str) {
            return a(th, str + " (parameter #" + (i + 1) + ")", new Object[0]);
        }

        private RuntimeException a(Throwable th, String str, Object... objArr) {
            return new IllegalArgumentException(StringUtils.format(str, objArr) + "    for method: " + this.b.getDeclaringClass().getSimpleName() + "." + this.b.getName(), th);
        }

        private void a() {
            if (this.o == null && !this.k) {
                throw a("Missing either @%s URL or @Url parameter.", this.l);
            }
            boolean z = this.n;
            if (!z && !this.m && this.h) {
                throw a("Non-body HTTP method cannot contain @Body.", new Object[0]);
            }
            if (z && !this.g) {
                throw a("Form-encoded method must contain at least one @Field.", new Object[0]);
            }
        }

        private void a(String str, String str2, boolean z) {
            String str3 = this.l;
            if (str3 != null) {
                throw a("Only one HTTP method is allowed. Found: %s and %s.", str3, str);
            }
            this.l = str;
            this.m = z;
            if (str2.isEmpty()) {
                return;
            }
            int iIndexOf = str2.indexOf(63);
            if (iIndexOf != -1 && iIndexOf < str2.length() - 1) {
                String strSubstring = str2.substring(iIndexOf + 1);
                if (q8.m.matcher(strSubstring).find()) {
                    throw a("URL query string \"%s\" must not have replace block. For dynamic query parameters use @Query.", strSubstring);
                }
            }
            this.o = str2;
            this.r = q8.b(str2);
        }

        private boolean a(Annotation annotation, String str) {
            return annotation.annotationType().getSimpleName().equals(str);
        }

        private m8<?> b(int i, Type type) {
            if (type == String.class) {
                return new m8.i();
            }
            throw a(i, "@NetworkParameters must be of type String.");
        }

        private m8<?> b(int i, Type type, Annotation[] annotationArr) {
            if (!this.n) {
                throw a(i, "@FieldMap parameters can only be used with form encoding.");
            }
            Class<?> rawType = TypeUtils.getRawType(type);
            if (!Map.class.isAssignableFrom(rawType)) {
                throw a(i, "@FieldMap parameter type must be Map.");
            }
            Type supertype = TypeUtils.getSupertype(type, rawType, Map.class);
            if (!(supertype instanceof ParameterizedType)) {
                throw a(i, "Map must include generic types (e.g., Map<String, String>)");
            }
            ParameterizedType parameterizedType = (ParameterizedType) supertype;
            Type parameterUpperBound = TypeUtils.getParameterUpperBound(0, parameterizedType);
            if (String.class != parameterUpperBound) {
                throw a(i, "@FieldMap keys must be of type String: " + parameterUpperBound);
            }
            Converter<T, String> converterStringConverter = this.a.stringConverter(TypeUtils.getParameterUpperBound(1, parameterizedType), annotationArr);
            this.g = true;
            return new m8.e(converterStringConverter);
        }

        private m8<?> b(int i, Type type, Annotation[] annotationArr, Annotation annotation) {
            String str = (String) a(annotation);
            Class<?> rawType = TypeUtils.getRawType(type);
            if (Iterable.class.isAssignableFrom(rawType)) {
                if (!(type instanceof ParameterizedType)) {
                    throw a(i, rawType.getSimpleName() + " must include generic type (e.g., " + rawType.getSimpleName() + "<String>)");
                }
                return new m8.g(str, this.a.stringConverter(TypeUtils.getParameterUpperBound(0, (ParameterizedType) type), annotationArr)).b();
            }
            if (!rawType.isArray()) {
                return new m8.g(str, this.a.stringConverter(type, annotationArr));
            }
            return new m8.g(str, this.a.stringConverter(TypeUtils.boxIfPrimitive(rawType.getComponentType()), annotationArr)).a();
        }

        private Converter<ResponseBody, R> b() {
            try {
                return this.a.responseBodyConverter(this.f, this.c);
            } catch (RuntimeException e) {
                throw a(e, "Unable to create converter for " + this.f, new Object[0]);
            }
        }

        private void b(int i, String str) {
            if (!q8.n.matcher(str).matches()) {
                throw a(i, StringUtils.format("@Path parameter name must match %s. Found: %s", q8.m.pattern(), str));
            }
            if (!this.r.contains(str)) {
                throw a(i, StringUtils.format("URL \"%s\" does not contain \"{%s}\".", this.o, str));
            }
        }

        private void b(Annotation annotation) {
            if (a(annotation, "Headers")) {
                String[] strArr = (String[]) a(annotation);
                if (strArr.length == 0) {
                    throw a("@Headers annotation is empty.", new Object[0]);
                }
                this.p = a(strArr);
            }
        }

        private m8<?> c(int i, Type type) {
            if (this.k) {
                throw a(i, "Multiple @Url method annotations found.");
            }
            if (this.i) {
                throw a(i, "@Path parameters may not be used with @Url.");
            }
            if (this.j) {
                throw a(i, "A @Url parameter must not come after a @Query");
            }
            if (this.o != null) {
                throw a(i, "@Url cannot be used with " + this.l);
            }
            this.k = true;
            if (type == String.class || type == URI.class || ((type instanceof Class) && "android.net.Uri".equals(((Class) type).getName()))) {
                return new m8.n();
            }
            throw a(i, "@Url must be String, java.net.URI, or android.net.Uri type.");
        }

        private m8<?> c(int i, Type type, Annotation[] annotationArr) {
            Class<?> rawType = TypeUtils.getRawType(type);
            if (!Map.class.isAssignableFrom(rawType)) {
                throw a(i, "@HeaderMap parameter type must be Map.");
            }
            Type supertype = TypeUtils.getSupertype(type, rawType, Map.class);
            if (!(supertype instanceof ParameterizedType)) {
                throw a(i, "Map must include generic types (e.g., Map<String, String>)");
            }
            ParameterizedType parameterizedType = (ParameterizedType) supertype;
            Type parameterUpperBound = TypeUtils.getParameterUpperBound(0, parameterizedType);
            if (String.class != parameterUpperBound) {
                throw a(i, "@HeaderMap keys must be of type String: " + parameterUpperBound);
            }
            return new m8.h(this.a.stringConverter(TypeUtils.getParameterUpperBound(1, parameterizedType), annotationArr));
        }

        private m8<?> c(int i, Type type, Annotation[] annotationArr, Annotation annotation) {
            if (a(annotation, "Url")) {
                return c(i, type);
            }
            if (a(annotation, "Path")) {
                return d(i, type, annotationArr, annotation);
            }
            if (a(annotation, "Query")) {
                return e(i, type, annotationArr, annotation);
            }
            if (a(annotation, "QueryMap")) {
                return e(i, type, annotationArr);
            }
            if (a(annotation, "Header")) {
                return b(i, type, annotationArr, annotation);
            }
            if (a(annotation, "HeaderMap")) {
                return c(i, type, annotationArr);
            }
            if (a(annotation, "Field")) {
                return a(i, type, annotationArr, annotation);
            }
            if (a(annotation, "FieldMap")) {
                return b(i, type, annotationArr);
            }
            if (a(annotation, "Body")) {
                return a(i, type, annotationArr);
            }
            if (a(annotation, "ClientConfig")) {
                return a(i, type);
            }
            if (annotation instanceof NetworkParameters) {
                return b(i, type);
            }
            if (a(annotation, "RecordMap")) {
                return f(i, type, annotationArr);
            }
            return null;
        }

        private void c(Annotation annotation) {
            if (a(annotation, "GET")) {
                a("GET", (String) a(annotation), false);
                return;
            }
            if (a(annotation, "DELETE")) {
                a("DELETE", (String) a(annotation), false);
                return;
            }
            if (a(annotation, "PUT")) {
                a("PUT", (String) a(annotation), true);
                return;
            }
            if (a(annotation, "POST")) {
                a("POST", (String) a(annotation), true);
                return;
            }
            if (a(annotation, "HEAD")) {
                a("HEAD", (String) a(annotation), false);
                if (!Void.class.equals(this.f)) {
                    throw a("HEAD method must use Void as response type.", new Object[0]);
                }
            } else {
                if (a(annotation, "Headers")) {
                    String[] strArr = (String[]) a(annotation);
                    if (strArr.length == 0) {
                        throw a("@Headers annotation is empty.", new Object[0]);
                    }
                    this.p = a(strArr);
                    return;
                }
                if (a(annotation, "FormUrlEncoded")) {
                    this.n = true;
                } else if (a(annotation, "OnlyConnect")) {
                    this.w = true;
                }
            }
        }

        private m8<?> d(int i, Type type, Annotation[] annotationArr) {
            m8<?> m8Var = null;
            for (Annotation annotation : annotationArr) {
                m8<?> m8VarC = c(i, type, annotationArr, annotation);
                if (m8VarC != null) {
                    if (m8Var != null) {
                        throw a(i, "Multiple RestClient annotations found, only one allowed.");
                    }
                    m8Var = m8VarC;
                }
            }
            if (m8Var != null) {
                return m8Var;
            }
            throw a(i, "No RestClient annotation found.");
        }

        private m8<?> d(int i, Type type, Annotation[] annotationArr, Annotation annotation) {
            if (this.j) {
                throw a(i, "A @Path parameter must not come after a @Query.");
            }
            if (this.k) {
                throw a(i, "@Path parameters may not be used with @Url.");
            }
            if (this.o == null) {
                throw a(i, "@Path can only be used with relative url on @" + this.l);
            }
            this.i = true;
            String str = (String) a(annotation);
            b(i, str);
            return new m8.j(str, this.a.stringConverter(type, annotationArr));
        }

        private m8<?> e(int i, Type type, Annotation[] annotationArr) {
            Class<?> rawType = TypeUtils.getRawType(type);
            if (!Map.class.isAssignableFrom(rawType)) {
                throw a(i, "@QueryMap parameter type must be Map.");
            }
            Type supertype = TypeUtils.getSupertype(type, rawType, Map.class);
            if (!(supertype instanceof ParameterizedType)) {
                throw a(i, "Map must include generic types (e.g., Map<String, String>)");
            }
            ParameterizedType parameterizedType = (ParameterizedType) supertype;
            Type parameterUpperBound = TypeUtils.getParameterUpperBound(0, parameterizedType);
            if (String.class != parameterUpperBound) {
                throw a(i, "@QueryMap keys must be of type String: " + parameterUpperBound);
            }
            return new m8.k(this.a.stringConverter(TypeUtils.getParameterUpperBound(1, parameterizedType), annotationArr));
        }

        private m8<?> e(int i, Type type, Annotation[] annotationArr, Annotation annotation) {
            String str = (String) a(annotation);
            Class<?> rawType = TypeUtils.getRawType(type);
            this.j = true;
            if (Iterable.class.isAssignableFrom(rawType)) {
                if (!(type instanceof ParameterizedType)) {
                    throw a(i, rawType.getSimpleName() + " must include generic type (e.g., " + rawType.getSimpleName() + "<String>)");
                }
                return new m8.l(str, this.a.stringConverter(TypeUtils.getParameterUpperBound(0, (ParameterizedType) type), annotationArr)).b();
            }
            if (!rawType.isArray()) {
                return new m8.l(str, this.a.stringConverter(type, annotationArr));
            }
            return new m8.l(str, this.a.stringConverter(TypeUtils.boxIfPrimitive(rawType.getComponentType()), annotationArr)).a();
        }

        private m8<?> f(int i, Type type, Annotation[] annotationArr) {
            Class<?> rawType = TypeUtils.getRawType(type);
            if (!Map.class.isAssignableFrom(rawType)) {
                throw a(i, "@RecordMap parameter type must be Map.");
            }
            Type supertype = TypeUtils.getSupertype(type, rawType, Map.class);
            if (!(supertype instanceof ParameterizedType)) {
                throw a(i, "Map must include generic types (e.g., Map<String, String>)");
            }
            ParameterizedType parameterizedType = (ParameterizedType) supertype;
            Type parameterUpperBound = TypeUtils.getParameterUpperBound(0, parameterizedType);
            if (String.class != parameterUpperBound) {
                throw a(i, "@RecordMap keys must be of type String: " + parameterUpperBound);
            }
            return new m8.m(this.a.stringConverter(TypeUtils.getParameterUpperBound(1, parameterizedType), annotationArr));
        }

        public q8 build() {
            SubmitAdapter<R, T> submitAdapterA = a(this.b);
            this.u = submitAdapterA;
            this.f = submitAdapterA.responseType();
            this.t = b();
            for (Annotation annotation : this.v) {
                b(annotation);
            }
            for (Annotation annotation2 : this.c) {
                c(annotation2);
            }
            if (this.l == null) {
                throw a("HTTP method annotation is required (e.g., @GET, @POST, etc.).", new Object[0]);
            }
            if (!this.m && this.n) {
                throw a("FormUrlEncoded can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
            }
            int length = this.d.length;
            this.s = new m8[length];
            for (int i = 0; i < length; i++) {
                Type type = this.e[i];
                if (TypeUtils.hasUnresolvableType(type)) {
                    throw a(i, "Parameter type must not include a type variable or wildcard: " + type);
                }
                Annotation[] annotationArr = this.d[i];
                if (annotationArr == null) {
                    throw a(i, "No RestClient annotation found.");
                }
                this.s[i] = d(i, type, annotationArr);
            }
            a();
            return new q8(this);
        }
    }

    public q8(b<R, T> bVar) {
        this.a = bVar.u;
        this.j = bVar.a.getBaseUrl();
        this.b = bVar.t;
        this.c = bVar.l;
        this.d = bVar.o;
        this.e = bVar.p;
        this.f = bVar.q;
        this.g = bVar.m;
        this.h = bVar.n;
        this.i = bVar.s;
        this.k = bVar.w;
    }

    public static Set<String> b(String str) {
        Matcher matcher = m.matcher(str);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        while (matcher.find()) {
            linkedHashSet.add(matcher.group(1));
        }
        return linkedHashSet;
    }

    public Request a(Submit.Factory factory, @Nullable Object... objArr) throws IOException {
        p8 p8Var = new p8(factory, this.c, this.j, this.d, this.e, this.f, this.g, this.h, this.k);
        m8<?>[] m8VarArr = this.i;
        int length = objArr != null ? objArr.length : 0;
        if (m8VarArr == null) {
            throw new IllegalArgumentException("parameterHandlers is null");
        }
        if (length != m8VarArr.length) {
            throw new IllegalArgumentException("Argument count (" + length + ") doesn't match expected count (" + m8VarArr.length + ")");
        }
        for (int i = 0; i < length; i++) {
            m8VarArr[i].a(p8Var, objArr[i]);
        }
        return p8Var.a();
    }

    public R a(ResponseBody responseBody) throws IOException {
        return this.b.convert(responseBody);
    }

    public T a(Submit<R> submit) {
        return this.a.adapt2(submit);
    }
}
