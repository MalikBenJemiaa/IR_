package com.huawei.hms.network.embedded;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class ge {
    public static final ge d = new a();
    public boolean a;
    public long b;
    public long c;

    public class a extends ge {
        @Override // com.huawei.hms.network.embedded.ge
        public ge a(long j) {
            return this;
        }

        @Override // com.huawei.hms.network.embedded.ge
        public ge b(long j, TimeUnit timeUnit) {
            return this;
        }

        @Override // com.huawei.hms.network.embedded.ge
        public void e() throws IOException {
        }
    }

    public static long a(long j, long j2) {
        return (j != 0 && (j2 == 0 || j < j2)) ? j : j2;
    }

    public ge a() {
        this.a = false;
        return this;
    }

    public ge a(long j) {
        this.a = true;
        this.b = j;
        return this;
    }

    public final ge a(long j, TimeUnit timeUnit) {
        if (j <= 0) {
            throw new IllegalArgumentException("duration <= 0: " + j);
        }
        if (timeUnit != null) {
            return a(System.nanoTime() + timeUnit.toNanos(j));
        }
        throw new IllegalArgumentException("unit == null");
    }

    public final void a(Object obj) throws InterruptedIOException {
        try {
            boolean zD = d();
            long jF = f();
            long jNanoTime = 0;
            if (!zD && jF == 0) {
                obj.wait();
                return;
            }
            long jNanoTime2 = System.nanoTime();
            if (zD && jF != 0) {
                jF = Math.min(jF, c() - jNanoTime2);
            } else if (zD) {
                jF = c() - jNanoTime2;
            }
            if (jF > 0) {
                long j = jF / 1000000;
                obj.wait(j, (int) (jF - (1000000 * j)));
                jNanoTime = System.nanoTime() - jNanoTime2;
            }
            if (jNanoTime >= jF) {
                throw new InterruptedIOException("timeout");
            }
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException("interrupted");
        }
    }

    public ge b() {
        this.c = 0L;
        return this;
    }

    public ge b(long j, TimeUnit timeUnit) {
        if (j < 0) {
            throw new IllegalArgumentException("timeout < 0: " + j);
        }
        if (timeUnit == null) {
            throw new IllegalArgumentException("unit == null");
        }
        this.c = timeUnit.toNanos(j);
        return this;
    }

    public long c() {
        if (this.a) {
            return this.b;
        }
        throw new IllegalStateException("No deadline");
    }

    public boolean d() {
        return this.a;
    }

    public void e() throws IOException {
        if (Thread.interrupted()) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException("interrupted");
        }
        if (this.a && this.b - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }

    public long f() {
        return this.c;
    }
}
