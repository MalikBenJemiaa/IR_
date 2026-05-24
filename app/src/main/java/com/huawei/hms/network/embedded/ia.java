package com.huawei.hms.network.embedded;

import com.huawei.hms.network.embedded.ba;
import com.huawei.hms.network.embedded.p9;
import javax.annotation.Nullable;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ia {
    public static ia a;

    public static void a() {
        new w9();
    }

    public abstract int a(ba.a aVar);

    @Nullable
    public abstract bb a(ba baVar);

    public abstract fb a(f9 f9Var);

    public abstract z8 a(w9 w9Var, z9 z9Var);

    public abstract void a(ba.a aVar, bb bbVar);

    public abstract void a(g9 g9Var, SSLSocket sSLSocket, boolean z);

    public abstract void a(p9.a aVar, String str);

    public abstract void a(p9.a aVar, String str, String str2);

    public abstract boolean a(v8 v8Var, v8 v8Var2);
}
