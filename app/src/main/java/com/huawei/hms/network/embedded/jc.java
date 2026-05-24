package com.huawei.hms.network.embedded;

import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class jc extends IOException {
    public final xb a;

    public jc(xb xbVar) {
        super("stream was reset: " + xbVar);
        this.a = xbVar;
    }
}
