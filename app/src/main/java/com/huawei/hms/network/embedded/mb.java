package com.huawei.hms.network.embedded;

import com.huawei.hms.network.embedded.ba;
import java.io.IOException;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public interface mb {
    public static final int a = 100;

    long a(ba baVar) throws IOException;

    @Nullable
    ba.a a(boolean z) throws IOException;

    eb a();

    ee a(z9 z9Var, long j) throws IOException;

    void a(z9 z9Var) throws IOException;

    fe b(ba baVar) throws IOException;

    p9 b() throws IOException;

    void c() throws IOException;

    void cancel();

    void d() throws IOException;
}
