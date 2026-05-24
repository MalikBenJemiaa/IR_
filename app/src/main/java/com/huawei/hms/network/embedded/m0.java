package com.huawei.hms.network.embedded;

import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.hianalytics.HianalyticsHelper;

/* JADX INFO: loaded from: classes4.dex */
public class m0 implements Runnable {
    public Runnable a;

    public m0(Runnable runnable) {
        this.a = runnable;
    }

    public void a(Throwable th) {
        HianalyticsHelper.getInstance().reportException(th, "crash");
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.a.run();
        } catch (Throwable th) {
            Logger.e("ai", "train task exception!", th);
            a(th);
        }
    }
}
