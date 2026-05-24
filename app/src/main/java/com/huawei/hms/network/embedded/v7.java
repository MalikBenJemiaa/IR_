package com.huawei.hms.network.embedded;

import com.huawei.hms.framework.common.ExecutorsUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.ThreadPoolExcutorEnhance;
import com.huawei.hms.framework.common.hianalytics.HianalyticsHelper;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class v7 {
    public static final String c = "ThreadManager";
    public RejectedExecutionHandler a;
    public ThreadPoolExecutor b;

    public static class b {
        public static final v7 a = new v7();
    }

    public static class c implements Runnable {
        public Runnable a;

        public c(Runnable runnable) {
            this.a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.a.run();
            } catch (Throwable th) {
                Logger.e(v7.c, "task exception!", th);
                HianalyticsHelper.getInstance().reportException(th, "crash");
            }
        }
    }

    public v7() {
        this.a = new ThreadPoolExecutor.DiscardOldestPolicy();
        ThreadPoolExcutorEnhance threadPoolExcutorEnhance = new ThreadPoolExcutorEnhance(1, 1, 300, TimeUnit.SECONDS, new LinkedBlockingQueue(48), ExecutorsUtils.createThreadFactory("NetworkKit_Netdiag"), this.a);
        this.b = threadPoolExcutorEnhance;
        threadPoolExcutorEnhance.allowCoreThreadTimeOut(true);
    }

    public static v7 a() {
        return b.a;
    }

    public void a(Runnable runnable) {
        try {
            this.b.execute(new c(runnable));
        } catch (Throwable th) {
            Logger.e(c, "task exception!", th);
            HianalyticsHelper.getInstance().reportException(th, "crash");
        }
    }
}
