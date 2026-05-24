package com.huawei.hms.network.embedded;

import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class rb extends ca {

    @Nullable
    public final String b;
    public final long c;
    public final jd d;

    public rb(@Nullable String str, long j, jd jdVar) {
        this.b = str;
        this.c = j;
        this.d = jdVar;
    }

    @Override // com.huawei.hms.network.embedded.ca
    public long v() {
        return this.c;
    }

    @Override // com.huawei.hms.network.embedded.ca
    public u9 w() {
        String str = this.b;
        if (str != null) {
            return u9.b(str);
        }
        return null;
    }

    @Override // com.huawei.hms.network.embedded.ca
    public jd x() {
        return this.d;
    }
}
