package com.huawei.hms.network.embedded;

import com.huawei.hms.framework.common.ExecutorsUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.ThreadPoolExcutorEnhance;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class g0 {
    public static final g0 d = new g0();
    public static final String e = "AIModel_Train";
    public static final String f = "AIModel_Execute";
    public static final int g = 1;
    public static final int h = 1;
    public static final int i = 2;
    public static final int j = 5;
    public static final int k = 5;
    public static final int l = 64;
    public RejectedExecutionHandler a = new ThreadPoolExecutor.DiscardOldestPolicy();
    public ThreadPoolExecutor b = new ThreadPoolExcutorEnhance(1, 1, 5, TimeUnit.SECONDS, new LinkedBlockingQueue(64), ExecutorsUtils.createThreadFactory(e), this.a);
    public ThreadPoolExecutor c = new ThreadPoolExcutorEnhance(2, 5, 5, TimeUnit.SECONDS, new LinkedBlockingQueue(), ExecutorsUtils.createThreadFactory(f));

    public g0() {
        this.b.allowCoreThreadTimeOut(true);
        this.c.allowCoreThreadTimeOut(true);
    }

    public static g0 a() {
        return d;
    }

    public void a(Runnable runnable) {
        try {
            this.b.execute(new m0(runnable));
        } catch (RejectedExecutionException unused) {
            Logger.d("AIexecute", "executeTrain meet RejectedExecutionException");
        }
    }

    public void b(Runnable runnable) {
        try {
            this.c.execute(new m0(runnable));
        } catch (RejectedExecutionException unused) {
            Logger.d("AIexecute", "executeUrgent meet RejectedExecutionException");
        }
    }
}
