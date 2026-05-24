package com.huawei.hms.network.embedded;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class m4 implements Executor {
    public static final long g = -1;
    public static final /* synthetic */ boolean h = true;
    public boolean b;
    public boolean c;
    public InterruptedIOException d;
    public RuntimeException e;
    public long f = -1;
    public final BlockingQueue<Runnable> a = new LinkedBlockingQueue();

    private Runnable a(boolean z, long j) throws InterruptedIOException {
        try {
            Runnable runnableTake = !z ? this.a.take() : this.a.poll(j, TimeUnit.NANOSECONDS);
            if (runnableTake != null) {
                return runnableTake;
            }
            throw new SocketTimeoutException("loop timeout");
        } catch (InterruptedException e) {
            InterruptedIOException interruptedIOException = new InterruptedIOException();
            interruptedIOException.initCause(e);
            throw interruptedIOException;
        }
    }

    private boolean a() {
        long j = this.f;
        if (j != -1) {
            return j == Thread.currentThread().getId();
        }
        this.f = Thread.currentThread().getId();
        return true;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) throws RejectedExecutionException {
        if (runnable == null) {
            throw new IllegalArgumentException();
        }
        try {
            this.a.put(runnable);
        } catch (InterruptedException e) {
            throw new RejectedExecutionException(e);
        }
    }

    public void loop(int i) throws IOException {
        Runnable runnableA;
        if (!h && !a()) {
            throw new AssertionError();
        }
        long jNanoTime = System.nanoTime();
        long jConvert = TimeUnit.NANOSECONDS.convert(i, TimeUnit.MILLISECONDS);
        if (this.c) {
            InterruptedIOException interruptedIOException = this.d;
            if (interruptedIOException == null) {
                throw this.e;
            }
            throw interruptedIOException;
        }
        if (this.b) {
            throw new IllegalStateException("Cannot run loop when it is already running.");
        }
        this.b = true;
        while (this.b) {
            if (i == 0) {
                try {
                    runnableA = a(false, 0L);
                } catch (InterruptedIOException e) {
                    this.b = false;
                    this.c = true;
                    this.d = e;
                    throw e;
                } catch (RuntimeException e2) {
                    this.b = false;
                    this.c = true;
                    this.e = e2;
                    throw e2;
                }
            } else {
                runnableA = a(true, (jConvert - System.nanoTime()) + jNanoTime);
            }
            runnableA.run();
        }
    }

    public void quit() {
        if (!h && !a()) {
            throw new AssertionError();
        }
        this.b = false;
    }
}
