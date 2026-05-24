package com.huawei.hms.network.embedded;

import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public interface a9 {
    void onFailure(z8 z8Var, IOException iOException);

    void onResponse(z8 z8Var, ba baVar) throws IOException;
}
