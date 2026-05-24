package com.huawei.hms.network.embedded;

import com.huawei.hms.framework.common.Logger;
import java.io.IOException;
import java.lang.reflect.Method;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class g5 implements z8 {
    public static final String a = "AbstractConnectCall";
    public static Method b;
    public w9 client;
    public bb exchange;
    public List<t9> interceptors = new ArrayList();
    public z9 request;
    public jb transmitter;

    static {
        try {
            b = jb.class.getDeclaredMethod("exchangeMessageDone", bb.class, Boolean.TYPE, Boolean.TYPE, IOException.class);
        } catch (NoSuchMethodException e) {
            Logger.w(a, "Get Transmitter exchangeMessageDone error ", e);
        }
    }

    public g5(w9 w9Var, z9 z9Var) {
        this.client = w9Var;
        this.request = z9Var;
        this.transmitter = new jb(w9Var, this);
    }

    public static /* synthetic */ Object a(Method method) {
        method.setAccessible(true);
        return null;
    }

    public static synchronized Method a() {
        try {
        } catch (NoSuchMethodException e) {
            Logger.w(a, "Get Transmitter exchangeMessageDone error ", e);
        }
        if (b == null) {
            b = jb.class.getDeclaredMethod("exchangeMessageDone", bb.class, Boolean.TYPE, Boolean.TYPE, IOException.class);
        }
        return b;
    }

    public static /* synthetic */ Object b(Method method) {
        method.setAccessible(false);
        return null;
    }

    public abstract void addResponseInterceptor();

    @Override // com.huawei.hms.network.embedded.z8
    public void cancel() {
        this.transmitter.cancel();
    }

    @Override // 
    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public abstract z8 mo857clone();

    @Override // com.huawei.hms.network.embedded.z8
    public void enqueue(a9 a9Var) {
    }

    @Override // com.huawei.hms.network.embedded.z8
    public ba execute() throws IOException {
        try {
            this.transmitter.callStart();
            this.interceptors.add(new tb(this.client));
            this.interceptors.add(new za(this.client));
            addResponseInterceptor();
        } catch (IOException e) {
            throw e;
        } catch (Throwable th) {
            th = th;
        }
        try {
            ba baVarA = new qb(this.interceptors, this.transmitter, null, 0, this.request, this, this.client.e(), this.client.z(), this.client.D()).a(this.request);
            this.transmitter.noMoreExchanges(null);
            final Method methodA = a();
            AccessController.doPrivileged(new PrivilegedAction() { // from class: com.huawei.hms.network.embedded.g5$$ExternalSyntheticLambda0
                @Override // java.security.PrivilegedAction
                public final Object run() {
                    return g5.a(methodA);
                }
            });
            methodA.invoke(this.transmitter, this.exchange, true, true, null);
            AccessController.doPrivileged(new PrivilegedAction() { // from class: com.huawei.hms.network.embedded.g5$$ExternalSyntheticLambda1
                @Override // java.security.PrivilegedAction
                public final Object run() {
                    return g5.b(methodA);
                }
            });
            return baVarA;
        } catch (IOException e2) {
            throw e2;
        } catch (Throwable th2) {
            th = th2;
            throw new IOException("connect host error", th);
        }
    }

    @Override // com.huawei.hms.network.embedded.z8
    public boolean isCanceled() {
        return this.transmitter.isCanceled();
    }

    @Override // com.huawei.hms.network.embedded.z8
    public synchronized boolean isExecuted() {
        return false;
    }

    @Override // com.huawei.hms.network.embedded.z8
    public z9 request() {
        return this.request;
    }

    @Override // com.huawei.hms.network.embedded.z8
    public ge timeout() {
        return this.transmitter.timeout();
    }
}
