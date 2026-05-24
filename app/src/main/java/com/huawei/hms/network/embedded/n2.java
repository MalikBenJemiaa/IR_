package com.huawei.hms.network.embedded;

import com.huawei.hms.framework.common.Logger;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class n2 implements Callable<r2> {
    public static final String c = "DnsCallable";
    public final String a;
    public final ExecutorService b;

    public static class a implements Runnable {
        public final String a;
        public final m2 b;
        public final BlockingQueue c;

        public a(String str, m2 m2Var, BlockingQueue blockingQueue) {
            this.a = str;
            this.b = m2Var;
            this.c = blockingQueue;
        }

        @Override // java.lang.Runnable
        public void run() {
            Logger.v(n2.c, (this.b == m2.b ? "LocalDNS" : "HttpDNS").concat(" do look up"));
            r2 r2VarLookup = this.b.lookup(this.a);
            if (!r2VarLookup.i()) {
                this.c.add(r2VarLookup);
            } else if (this.b != m2.b) {
                Logger.w(n2.c, "HttpDNS do look up result is empty");
            } else {
                Logger.w(n2.c, "LocalDNS do look up result is empty");
                this.c.add(r2VarLookup);
            }
        }
    }

    public n2(String str, ExecutorService executorService) {
        this.a = str;
        this.b = executorService;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.concurrent.Callable
    public r2 call() {
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        r2 r2Var = new r2();
        try {
            if (y1.k().i()) {
                this.b.execute(new a(this.a, m2.d, linkedBlockingQueue));
            }
            this.b.execute(new a(this.a, m2.b, linkedBlockingQueue));
            r2 r2Var2 = (r2) linkedBlockingQueue.poll(d2.a(), TimeUnit.MILLISECONDS);
            if (r2Var2 == null) {
                return r2Var;
            }
            y1.k().a(this.a, r2Var2.e());
            try {
                Logger.i(c, (r2Var2.e() == 3 ? "HttpDNS" : "LocalDNS").concat(" finish loop up"));
                return r2Var2;
            } catch (InterruptedException | RuntimeException e) {
                e = e;
                r2Var = r2Var2;
            }
        } catch (InterruptedException e2) {
            e = e2;
        } catch (RuntimeException e3) {
            e = e3;
        }
        Logger.w(c, "Dns loop Exception ", e);
        return r2Var;
    }
}
