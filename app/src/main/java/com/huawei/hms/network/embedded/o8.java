package com.huawei.hms.network.embedded;

import com.huawei.hms.network.embedded.m3;
import com.huawei.hms.network.embedded.z2;
import com.huawei.hms.network.httpclient.Callback;
import com.huawei.hms.network.httpclient.Request;
import com.huawei.hms.network.httpclient.RequestFinishedInfo;
import com.huawei.hms.network.httpclient.Response;
import com.huawei.hms.network.httpclient.ResponseBody;
import com.huawei.hms.network.httpclient.Submit;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public class o8<T> extends Submit<T> {
    public static final String g = "RealSubmit";
    public final q8<T, ?> a;
    public final Object[] b;
    public Submit.Factory c;
    public m3.h<T> d;
    public volatile boolean e;
    public boolean f;

    public class a extends Callback<T> {
        public final /* synthetic */ Callback a;

        public a(Callback callback) {
            this.a = callback;
        }

        @Override // com.huawei.hms.network.httpclient.Callback
        public void onFailure(Submit<T> submit, Throwable th) {
            this.a.onFailure(submit, th);
        }

        @Override // com.huawei.hms.network.httpclient.Callback
        public void onResponse(Submit<T> submit, Response<T> response) {
            try {
                this.a.onResponse(submit, o8.this.a(response));
            } catch (Exception e) {
                this.a.onFailure(submit, e);
            }
        }
    }

    public o8(Submit.Factory factory, q8<T, ?> q8Var, Object[] objArr) {
        this.c = factory;
        this.a = q8Var;
        this.b = objArr;
    }

    private m3.h<T> a() throws IOException {
        Submit.Factory factory = this.c;
        Submit<ResponseBody> submitNewSubmit = factory.newSubmit(this.a.a(factory, this.b));
        if (submitNewSubmit != null) {
            return submitNewSubmit instanceof m3.h ? (m3.h) submitNewSubmit : new m3.h<>(submitNewSubmit);
        }
        throw new IOException("create submit error");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Response<T> a(Response<ResponseBody> response) throws IOException {
        z2.b bVar = new z2.b();
        bVar.headers(response.getHeaders());
        bVar.code(response.getCode());
        bVar.message(response.getMessage());
        bVar.url(response.getUrl());
        bVar.errorBody(response.getErrorBody());
        if (response.getBody() != null) {
            q8<T, ?> q8Var = this.a;
            bVar.body(q8Var != null ? q8Var.a(response.getBody()) : null);
        }
        return bVar.build();
    }

    @Override // com.huawei.hms.network.httpclient.Submit
    public void cancel() {
        this.e = true;
        m3.h<T> hVar = this.d;
        if (hVar != null) {
            hVar.cancel();
        }
    }

    @Override // com.huawei.hms.network.httpclient.Submit
    /* JADX INFO: renamed from: clone */
    public Submit<T> mo855clone() {
        return new o8(this.c, this.a, this.b);
    }

    @Override // com.huawei.hms.network.httpclient.Submit
    public void enqueue(Callback<T> callback) {
        if (callback == null) {
            throw new NullPointerException("callback cannot be null");
        }
        synchronized (this) {
            if (this.f) {
                throw new IllegalStateException("Already Executed");
            }
            this.f = true;
        }
        try {
            if (this.e) {
                throw y2.a("Canceled");
            }
            if (this.d == null) {
                this.d = a();
            }
            this.d.enqueue(new a(callback));
        } catch (Exception e) {
            callback.onFailure(this, e);
        }
    }

    @Override // com.huawei.hms.network.httpclient.Submit
    public Response<T> execute() throws IOException {
        synchronized (this) {
            if (this.f) {
                throw new IllegalStateException("Already Executed");
            }
            this.f = true;
        }
        if (this.e) {
            throw y2.a("Canceled");
        }
        if (this.d == null) {
            this.d = a();
        }
        return a(this.d.execute());
    }

    @Override // com.huawei.hms.network.httpclient.Submit
    public RequestFinishedInfo getRequestFinishedInfo() {
        m3.h<T> hVar = this.d;
        if (hVar == null) {
            return null;
        }
        return hVar.getRequestFinishedInfo();
    }

    @Override // com.huawei.hms.network.httpclient.Submit
    public boolean isCanceled() {
        if (this.e) {
            return true;
        }
        m3.h<T> hVar = this.d;
        return hVar != null && hVar.isCanceled();
    }

    @Override // com.huawei.hms.network.httpclient.Submit
    public synchronized boolean isExecuted() {
        return this.f;
    }

    @Override // com.huawei.hms.network.httpclient.Submit
    public synchronized Request request() throws IOException {
        if (this.d == null) {
            this.d = a();
        }
        return this.d.request();
    }
}
