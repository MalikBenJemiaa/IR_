package com.huawei.hms.network.embedded;

import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import com.huawei.hms.framework.common.ContextHolder;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.hianalytics.HianalyticsHelper;
import java.io.IOException;
import java.net.URL;

/* JADX INFO: loaded from: classes4.dex */
public abstract class n7 {
    public static final String d = "DetectEventListener";
    public static final n7 e = new a();
    public q7 a;
    public b7 b;
    public long c;

    public class a extends n7 {
    }

    public class b implements Runnable {
        public final /* synthetic */ c7 a;

        public b(c7 c7Var) {
            this.a = c7Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            m7 m7Var = new m7();
            m7Var.put("domain", this.a.a()).put("req_start_time", this.a.b()).put("req_total_time", this.a.e()).put("error_code", this.a.c());
            Logger.v(n7.d, "the detect date :" + m7Var.get());
            HianalyticsHelper.getInstance().onEvent(m7Var.get(), "netdiag");
        }
    }

    public void a(int i) {
        a(i, "");
    }

    public void a(int i, String str) {
        b7 b7Var = this.b;
        if (b7Var != null) {
            b7Var.b(i);
            if (TextUtils.isEmpty(str)) {
                return;
            }
            try {
                this.b.a(new URL(str).getHost());
            } catch (IOException unused) {
                Logger.w(d, "obtain host has error");
            }
        }
    }

    public void a(b8 b8Var) {
        if (this.b != null) {
            this.b.a(SystemClock.elapsedRealtime() - this.c);
            if (b8Var == null || !(b8Var.b() instanceof a7)) {
                return;
            }
            ((z6) b8Var.b()).a(this.b);
            a(this.a, (z6) b8Var.b(), 1003);
        }
    }

    public <T extends c7> void a(T t) {
        if (!HianalyticsHelper.getInstance().isEnableReportNoSeed(ContextHolder.getResourceContext())) {
            Logger.i(d, "HianalyticsHelper report disable, and return!");
        } else if (t == null) {
            Logger.i(d, "the detect data has error! detect == null");
        } else {
            HianalyticsHelper.getInstance().getReportExecutor().execute(new b(t));
        }
    }

    public <T extends a7> void a(q7 q7Var, a7 a7Var, int i) {
        Message messageObtain = Message.obtain();
        messageObtain.what = i;
        messageObtain.obj = a7Var;
        q7Var.a(messageObtain);
    }

    public void b(int i) {
        b7 b7Var = this.b;
        if (b7Var != null) {
            b7Var.a(i);
        }
    }

    public void b(b8 b8Var) {
        this.b = new b7();
        this.c = SystemClock.elapsedRealtime();
    }
}
