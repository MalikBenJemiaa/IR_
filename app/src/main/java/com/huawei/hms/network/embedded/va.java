package com.huawei.hms.network.embedded;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: classes4.dex */
public final class va {
    public static final int k = 1;
    public static final int l = 2;
    public static final kd m = kd.d("OkHttp cache v1\n");
    public static final kd n = kd.d("OkHttp DIRTY :(\n");
    public static final long o = 32;
    public RandomAccessFile a;
    public Thread b;
    public fe c;
    public long e;
    public boolean f;
    public final kd g;
    public final long i;
    public int j;
    public final hd d = new hd();
    public final hd h = new hd();

    public class a implements fe {
        public final ge a = new ge();
        public ua b;
        public long c;

        public a() {
            this.b = new ua(va.this.a.getChannel());
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x001f, code lost:
        
            return r9;
         */
        @Override // com.huawei.hms.network.embedded.fe
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public long c(com.huawei.hms.network.embedded.hd r26, long r27) throws java.io.IOException {
            /*
                Method dump skipped, instruction units count: 320
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.network.embedded.va.a.c(com.huawei.hms.network.embedded.hd, long):long");
        }

        @Override // com.huawei.hms.network.embedded.fe, java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
        public void close() throws IOException {
            if (this.b == null) {
                return;
            }
            RandomAccessFile randomAccessFile = null;
            this.b = null;
            synchronized (va.this) {
                va vaVar = va.this;
                vaVar.j--;
                if (va.this.j == 0) {
                    RandomAccessFile randomAccessFile2 = va.this.a;
                    va.this.a = null;
                    randomAccessFile = randomAccessFile2;
                }
            }
            if (randomAccessFile != null) {
                la.a(randomAccessFile);
            }
        }

        @Override // com.huawei.hms.network.embedded.fe
        public ge timeout() {
            return this.a;
        }
    }

    public va(RandomAccessFile randomAccessFile, fe feVar, long j, kd kdVar, long j2) {
        this.a = randomAccessFile;
        this.c = feVar;
        this.f = feVar == null;
        this.e = j;
        this.g = kdVar;
        this.i = j2;
    }

    public static va a(File file) throws IOException {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
        ua uaVar = new ua(randomAccessFile.getChannel());
        hd hdVar = new hd();
        uaVar.a(0L, hdVar, 32L);
        if (!hdVar.a(r10.k()).equals(m)) {
            throw new IOException("unreadable cache file");
        }
        long j = hdVar.readLong();
        long j2 = hdVar.readLong();
        hd hdVar2 = new hd();
        uaVar.a(32 + j, hdVar2, j2);
        return new va(randomAccessFile, null, j, hdVar2.r(), 0L);
    }

    public static va a(File file, fe feVar, kd kdVar, long j) throws IOException {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
        va vaVar = new va(randomAccessFile, feVar, 0L, kdVar, j);
        randomAccessFile.setLength(0L);
        vaVar.a(n, -1L, -1L);
        return vaVar;
    }

    private void a(kd kdVar, long j, long j2) throws IOException {
        hd hdVar = new hd();
        hdVar.b(kdVar);
        hdVar.writeLong(j);
        hdVar.writeLong(j2);
        if (hdVar.B() != 32) {
            throw new IllegalArgumentException();
        }
        new ua(this.a.getChannel()).b(0L, hdVar, 32L);
    }

    private void b(long j) throws IOException {
        hd hdVar = new hd();
        hdVar.b(this.g);
        new ua(this.a.getChannel()).b(32 + j, hdVar, this.g.k());
    }

    public void a(long j) throws IOException {
        b(j);
        this.a.getChannel().force(false);
        a(m, j, this.g.k());
        this.a.getChannel().force(false);
        synchronized (this) {
            this.f = true;
        }
        la.a(this.c);
        this.c = null;
    }

    public boolean a() {
        return this.a == null;
    }

    public kd b() {
        return this.g;
    }

    public fe c() {
        synchronized (this) {
            if (this.a == null) {
                return null;
            }
            this.j++;
            return new a();
        }
    }
}
