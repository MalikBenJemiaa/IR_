package com.huawei.hms.network.embedded;

import java.io.IOException;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class xd {
    public final long a;
    public boolean c;
    public boolean d;

    @Nullable
    public ee g;
    public final hd b = new hd();
    public final ee e = new a();
    public final fe f = new b();

    public final class a implements ee {
        public final yd a = new yd();

        public a() {
        }

        @Override // com.huawei.hms.network.embedded.ee
        public void b(hd hdVar, long j) throws IOException {
            ee eeVar;
            synchronized (xd.this.b) {
                if (!xd.this.c) {
                    while (true) {
                        if (j <= 0) {
                            eeVar = null;
                            break;
                        }
                        if (xd.this.g != null) {
                            eeVar = xd.this.g;
                            break;
                        }
                        if (xd.this.d) {
                            throw new IOException("source is closed");
                        }
                        long jB = xd.this.a - xd.this.b.B();
                        if (jB == 0) {
                            this.a.a(xd.this.b);
                        } else {
                            long jMin = Math.min(jB, j);
                            xd.this.b.b(hdVar, jMin);
                            j -= jMin;
                            xd.this.b.notifyAll();
                        }
                    }
                } else {
                    throw new IllegalStateException("closed");
                }
            }
            if (eeVar != null) {
                this.a.a(eeVar.timeout());
                try {
                    eeVar.b(hdVar, j);
                } finally {
                    this.a.g();
                }
            }
        }

        @Override // com.huawei.hms.network.embedded.ee, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            ee eeVar;
            synchronized (xd.this.b) {
                if (xd.this.c) {
                    return;
                }
                if (xd.this.g != null) {
                    eeVar = xd.this.g;
                } else {
                    if (xd.this.d && xd.this.b.B() > 0) {
                        throw new IOException("source is closed");
                    }
                    xd.this.c = true;
                    xd.this.b.notifyAll();
                    eeVar = null;
                }
                if (eeVar != null) {
                    this.a.a(eeVar.timeout());
                    try {
                        eeVar.close();
                    } finally {
                        this.a.g();
                    }
                }
            }
        }

        @Override // com.huawei.hms.network.embedded.ee, java.io.Flushable
        public void flush() throws IOException {
            ee eeVar;
            synchronized (xd.this.b) {
                if (xd.this.c) {
                    throw new IllegalStateException("closed");
                }
                if (xd.this.g != null) {
                    eeVar = xd.this.g;
                } else {
                    if (xd.this.d && xd.this.b.B() > 0) {
                        throw new IOException("source is closed");
                    }
                    eeVar = null;
                }
            }
            if (eeVar != null) {
                this.a.a(eeVar.timeout());
                try {
                    eeVar.flush();
                } finally {
                    this.a.g();
                }
            }
        }

        @Override // com.huawei.hms.network.embedded.ee
        public ge timeout() {
            return this.a;
        }
    }

    public final class b implements fe {
        public final ge a = new ge();

        public b() {
        }

        @Override // com.huawei.hms.network.embedded.fe
        public long c(hd hdVar, long j) throws IOException {
            synchronized (xd.this.b) {
                if (xd.this.d) {
                    throw new IllegalStateException("closed");
                }
                while (xd.this.b.B() == 0) {
                    if (xd.this.c) {
                        return -1L;
                    }
                    this.a.a(xd.this.b);
                }
                long jC = xd.this.b.c(hdVar, j);
                xd.this.b.notifyAll();
                return jC;
            }
        }

        @Override // com.huawei.hms.network.embedded.fe, java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
        public void close() throws IOException {
            synchronized (xd.this.b) {
                xd.this.d = true;
                xd.this.b.notifyAll();
            }
        }

        @Override // com.huawei.hms.network.embedded.fe
        public ge timeout() {
            return this.a;
        }
    }

    public xd(long j) {
        if (j < 1) {
            throw new IllegalArgumentException("maxBufferSize < 1: " + j);
        }
        this.a = j;
    }

    public final ee a() {
        return this.e;
    }

    public void a(ee eeVar) throws IOException {
        boolean z;
        hd hdVar;
        while (true) {
            synchronized (this.b) {
                if (this.g != null) {
                    throw new IllegalStateException("sink already folded");
                }
                if (this.b.f()) {
                    this.d = true;
                    this.g = eeVar;
                    return;
                } else {
                    z = this.c;
                    hdVar = new hd();
                    hd hdVar2 = this.b;
                    hdVar.b(hdVar2, hdVar2.b);
                    this.b.notifyAll();
                }
            }
            try {
                eeVar.b(hdVar, hdVar.b);
                if (z) {
                    eeVar.close();
                } else {
                    eeVar.flush();
                }
            } catch (Throwable th) {
                synchronized (this.b) {
                    this.d = true;
                    this.b.notifyAll();
                    throw th;
                }
            }
        }
    }

    public final fe b() {
        return this.f;
    }
}
