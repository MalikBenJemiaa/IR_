package com.huawei.hms.network.embedded;

import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public interface fa {

    public interface a {
        fa a(z9 z9Var, ga gaVar);
    }

    long a();

    boolean a(int i, @Nullable String str);

    boolean b(kd kdVar);

    boolean b(String str);

    void cancel();

    z9 request();
}
