package com.huawei.hms.network.embedded;

import android.net.NetworkInfo;
import android.os.SystemClock;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.huawei.hms.framework.common.ContextHolder;
import com.huawei.hms.framework.common.ExecutorsUtils;
import com.huawei.hms.framework.common.LimitQueue;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.NetworkUtil;
import com.huawei.hms.framework.common.SettingUtil;
import com.huawei.hms.network.embedded.h8;
import com.huawei.hms.network.inner.api.PolicyNetworkService;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class c8 {
    public static final String l = "NetDetectAndPolicy";
    public q7 i;
    public int d = 2;
    public int e = 3;
    public int f = -1;
    public long g = 0;
    public boolean h = true;
    public int j = 0;
    public CountDownLatch k = null;
    public ExecutorService a = ExecutorsUtils.newSingleThreadExecutor("netdiag_submit_task");
    public ExecutorService b = ExecutorsUtils.newSingleThreadExecutor("netdiag_execute_task");
    public LimitQueue<Boolean> c = new LimitQueue<>(Math.max(this.d, this.e) + 1, false);

    public class a implements Runnable {
        public final /* synthetic */ Object a;

        public a(Object obj) {
            this.a = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            c8.this.b(this.a);
        }
    }

    public c8(q7 q7Var) {
        this.i = q7Var;
    }

    private void a(int i, ExecutorService executorService) {
        a8 a8VarA;
        Logger.v(l, "the time detect model is : " + i);
        if (i == 0) {
            Logger.v(l, "this time will do nothing!");
            return;
        }
        this.k = new CountDownLatch(1);
        z7 z7Var = new z7(executorService);
        z7Var.a(new o7(this.i));
        if (i == 2) {
            a8VarA = z7Var.a();
        } else if (i != 3) {
            Logger.i(l, "the policy model has error! and the model = " + i);
            this.k.countDown();
        } else {
            e8 e8Var = new e8(executorService);
            e8Var.a(new p7(this.i));
            a8VarA = e8Var.a().a(z7Var);
        }
        this.h = a8VarA.a.a();
        this.k.countDown();
    }

    private boolean a(long j) {
        return j - this.g < (((long) this.f) * 600000) + 300000;
    }

    private void b(long j) {
        Logger.v(l, "the time the date is : nowTime = %s, lastDetectTime = %s", Long.valueOf(j), Long.valueOf(this.g));
        if (b() || j - this.g > h8.g.g || d()) {
            Logger.i(l, "the time count will reset!");
            g();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public <T> void b(T t) {
        int iC;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (t instanceof Boolean) {
            this.c.add((Boolean) t);
            iC = d(jElapsedRealtime);
        } else {
            iC = c(jElapsedRealtime);
        }
        a(iC, this.b);
    }

    private boolean b() {
        return w6.b().a().b() > this.g;
    }

    private int c(long j) {
        Logger.v(l, "this time the initiativing ...");
        if (!this.h) {
            Logger.v(l, "the appid is error! pls check it");
            return 0;
        }
        long j2 = this.g;
        if (j - j2 > 300000) {
            this.j = 0;
        }
        int i = this.j;
        if (i >= 3 || j - j2 <= 60000) {
            return 0;
        }
        this.g = j;
        this.j = i + 1;
        return 2;
    }

    public static int c(long j, long j2) {
        int iA = w6.b().a(j, j2);
        return iA == 0 ? x6.d().a(j, j2) : iA;
    }

    private boolean c() {
        NetworkInfo.DetailedState detailedStateNetworkStatus = NetworkUtil.networkStatus(ContextHolder.getResourceContext());
        int iNetWork = NetworkUtil.netWork(ContextHolder.getResourceContext());
        return detailedStateNetworkStatus != NetworkInfo.DetailedState.CONNECTED || iNetWork == 2 || iNetWork == 3;
    }

    private int d(long j) {
        String str;
        int i;
        b(j);
        if (!this.h) {
            str = "the appId is available";
        } else if (c() || a(j)) {
            str = "inhibition this time and return it";
        } else {
            if (e()) {
                if (NetworkUtil.netWork(ContextHolder.getResourceContext()) == 1) {
                    Logger.v(l, "the http will detected ping and http");
                    i = 3;
                } else {
                    i = 2;
                }
                this.g = j;
                this.f++;
                Logger.v(l, "the time the date is : lastDetectTime = %s, detectCount = %s，selectDetectMode = %d", Long.valueOf(j), Integer.valueOf(this.f), Integer.valueOf(i));
                return i;
            }
            str = "the detect shouldn't be detected";
        }
        Logger.v(l, str);
        return 0;
    }

    private boolean d() {
        int size;
        if (this.c.isEmpty() || (size = this.c.size()) < this.e + 1) {
            return false;
        }
        for (int i = size - 1; i >= size - this.e; i--) {
            if (!this.c.get(i).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    private boolean e() {
        String str;
        int size = this.c.size();
        if (size == 1) {
            return false;
        }
        int i = size - 1;
        if (this.c.get(size - 2) != this.c.get(i)) {
            str = "last two requests is different";
        } else {
            if (size < this.d) {
                Logger.v(l, "request times is not enough");
                return false;
            }
            while (i >= size - this.d) {
                if (this.c.get(i).booleanValue()) {
                    return false;
                }
                i--;
            }
            str = "meet bad threshold";
        }
        Logger.v(l, str);
        return true;
    }

    private boolean f() {
        List<c7> listA = v6.b().a().a(1);
        return (listA == null || listA.isEmpty() || listA.get(listA.size() - 1).c() != 204) ? false : true;
    }

    private void g() {
        this.g = 0L;
        this.f = -1;
    }

    public d7 a(long j, long j2) {
        Logger.v(l, "obtain the info time:" + j + RemoteSettings.FORWARD_SLASH_STRING + j2);
        e7 e7Var = new e7();
        e7Var.a(y6.b().a());
        e7Var.b(x6.d().a());
        e7Var.a(x6.d().b());
        e7Var.a(w6.b().a());
        if (ContextHolder.getResourceContext() != null) {
            e7Var.a(SettingUtil.getSecureInt(ContextHolder.getResourceContext().getContentResolver(), "adb_enabled", 0));
        }
        e7Var.b(c(j, j2));
        try {
            CountDownLatch countDownLatch = this.k;
            if (countDownLatch != null) {
                Logger.i(l, "the netdiag has collected;and the timeout = " + countDownLatch.await(10L, TimeUnit.SECONDS));
            }
            e7Var.a(v6.b().a());
            return e7Var;
        } catch (InterruptedException unused) {
            Logger.w(l, "the wait has timeout! and exit it!");
            return e7Var;
        }
    }

    public <T> Future<?> a(T t) {
        String str;
        try {
            return this.a.submit(new a(t));
        } catch (RejectedExecutionException e) {
            e = e;
            str = "the taskExecutor has error! and reject";
            Logger.w(l, str, e);
            return null;
        } catch (Exception e2) {
            e = e2;
            str = "the taskExecutor has error! and other exception";
            Logger.w(l, str, e);
            return null;
        }
    }

    public boolean a() {
        String str;
        try {
            Future<?> futureA = a(PolicyNetworkService.ProfileConstants.DEFAULT);
            if (futureA != null) {
                futureA.get();
            }
            return f();
        } catch (InterruptedException e) {
            e = e;
            str = "the InterruptedException has occur";
            Logger.w(l, str, e);
            return false;
        } catch (ExecutionException e2) {
            e = e2;
            str = "the executionException has occur";
            Logger.w(l, str, e);
            return false;
        } catch (Exception e3) {
            e = e3;
            str = "the other Exception has occur";
            Logger.w(l, str, e);
            return false;
        }
    }

    public boolean b(long j, long j2) {
        int iNetWork = NetworkUtil.netWork(ContextHolder.getResourceContext());
        int iC = c(j, j2);
        Logger.i(l, "current_network_change : %d ,current_network_type: %d", Integer.valueOf(iC), Integer.valueOf(iNetWork));
        return iC != 0 || iNetWork == -1;
    }
}
