package com.huawei.hms.mlsdk.common;

import android.util.SparseArray;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ZoomableAnalyzer<T> extends MLAnalyzer<T> {
    private long a = 0;
    private ZoomableAnalyzer<T>.ZoomContext b = new ZoomContext(this);

    private final class ZoomContext {
        private int a = 0;
        private int b = 0;
        private int c = 0;
        private boolean d = false;

        public ZoomContext(ZoomableAnalyzer zoomableAnalyzer) {
        }

        public int getLastZoom() {
            return this.b;
        }

        public int getMaxZoom() {
            return this.c;
        }

        public int getOriginZoom() {
            return this.a;
        }

        public boolean isZooming() {
            return this.d;
        }

        public void setLastZoom(int i) {
            this.b = i;
        }

        public void setMaxZoom(int i) {
            this.c = i;
        }

        public void setOriginZoom(int i) {
            this.a = i;
        }

        public void setZooming(boolean z) {
            this.d = z;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x003c A[Catch: all -> 0x0080, TryCatch #0 {, blocks: (B:11:0x0013, B:13:0x001b, B:15:0x002b, B:16:0x002e, B:22:0x003c, B:24:0x0044, B:25:0x0054, B:27:0x005c, B:29:0x0066, B:31:0x006e, B:33:0x0076, B:34:0x007b, B:35:0x007e), top: B:40:0x0013 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean accept(com.huawei.hms.mlsdk.common.MLFrame r8) {
        /*
            r7 = this;
            r0 = 0
            if (r8 != 0) goto L4
            return r0
        L4:
            com.huawei.hms.mlsdk.common.MLFrame$Property$Ext r1 = r7.getFramePropertyExt(r8)
            if (r1 != 0) goto Lc
            r1 = r0
            goto L10
        Lc:
            int r1 = r1.getZoom()
        L10:
            com.huawei.hms.mlsdk.common.ZoomableAnalyzer<T>$ZoomContext r2 = r7.b
            monitor-enter(r2)
            com.huawei.hms.mlsdk.common.ZoomableAnalyzer<T>$ZoomContext r3 = r7.b     // Catch: java.lang.Throwable -> L80
            boolean r3 = r3.isZooming()     // Catch: java.lang.Throwable -> L80
            if (r3 == 0) goto L39
            long r3 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Throwable -> L80
            long r5 = r7.a     // Catch: java.lang.Throwable -> L80
            long r3 = r3 - r5
            int r5 = r7.getZoomAcceptTimeout()     // Catch: java.lang.Throwable -> L80
            long r5 = (long) r5     // Catch: java.lang.Throwable -> L80
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 <= 0) goto L2e
            r7.endZoom()     // Catch: java.lang.Throwable -> L80
        L2e:
            com.huawei.hms.mlsdk.common.ZoomableAnalyzer<T>$ZoomContext r3 = r7.b     // Catch: java.lang.Throwable -> L80
            int r3 = r3.getLastZoom()     // Catch: java.lang.Throwable -> L80
            if (r1 == r3) goto L37
            goto L39
        L37:
            r3 = r0
            goto L3a
        L39:
            r3 = 1
        L3a:
            if (r3 == 0) goto L7e
            com.huawei.hms.mlsdk.common.ZoomableAnalyzer<T>$ZoomContext r4 = r7.b     // Catch: java.lang.Throwable -> L80
            boolean r4 = r4.isZooming()     // Catch: java.lang.Throwable -> L80
            if (r4 != 0) goto L54
            com.huawei.hms.mlsdk.common.ZoomableAnalyzer<T>$ZoomContext r4 = r7.b     // Catch: java.lang.Throwable -> L80
            r4.setOriginZoom(r1)     // Catch: java.lang.Throwable -> L80
            com.huawei.hms.mlsdk.common.ZoomableAnalyzer<T>$ZoomContext r4 = r7.b     // Catch: java.lang.Throwable -> L80
            r4.setLastZoom(r1)     // Catch: java.lang.Throwable -> L80
            long r4 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Throwable -> L80
            r7.a = r4     // Catch: java.lang.Throwable -> L80
        L54:
            com.huawei.hms.mlsdk.common.ZoomableAnalyzer<T>$ZoomContext r1 = r7.b     // Catch: java.lang.Throwable -> L80
            com.huawei.hms.mlsdk.common.MLFrame$Property$Ext r4 = r7.getFramePropertyExt(r8)     // Catch: java.lang.Throwable -> L80
            if (r4 == 0) goto L64
            com.huawei.hms.mlsdk.common.MLFrame$Property$Ext r8 = r7.getFramePropertyExt(r8)     // Catch: java.lang.Throwable -> L80
            int r0 = r8.getMaxZoom()     // Catch: java.lang.Throwable -> L80
        L64:
            if (r0 != 0) goto L74
            com.huawei.hms.mlsdk.common.ZoomableAnalyzer<T>$ZoomContext r8 = r7.b     // Catch: java.lang.Throwable -> L80
            int r8 = r8.getMaxZoom()     // Catch: java.lang.Throwable -> L80
            if (r8 <= 0) goto L74
            com.huawei.hms.mlsdk.common.ZoomableAnalyzer<T>$ZoomContext r8 = r7.b     // Catch: java.lang.Throwable -> L80
            int r0 = r8.getMaxZoom()     // Catch: java.lang.Throwable -> L80
        L74:
            if (r0 <= 0) goto L7b
            com.huawei.hms.mlsdk.common.ZoomableAnalyzer<T>$ZoomContext r8 = r7.b     // Catch: java.lang.Throwable -> L80
            r8.setMaxZoom(r0)     // Catch: java.lang.Throwable -> L80
        L7b:
            r1.setMaxZoom(r0)     // Catch: java.lang.Throwable -> L80
        L7e:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L80
            return r3
        L80:
            r8 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L80
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.mlsdk.common.ZoomableAnalyzer.accept(com.huawei.hms.mlsdk.common.MLFrame):boolean");
    }

    @Override // com.huawei.hms.mlsdk.common.MLAnalyzer
    public void destroy() {
        super.destroy();
    }

    public abstract SparseArray<T> detect(MLFrame mLFrame);

    public void endZoom() {
        synchronized (this.b) {
            if (this.b.isZooming()) {
                postMonitorEvent(new a(this.b.getOriginZoom()));
                this.b.setZooming(false);
            }
        }
    }

    public int getZoomAcceptTimeout() {
        return 5000;
    }

    public boolean isZooming() {
        boolean zIsZooming;
        synchronized (this.b) {
            zIsZooming = this.b.isZooming();
        }
        return zIsZooming;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004b A[Catch: all -> 0x005b, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x000b, B:8:0x0017, B:12:0x0026, B:16:0x003a, B:21:0x0043, B:23:0x004b, B:24:0x0051, B:25:0x0059, B:15:0x0034, B:7:0x0012), top: B:30:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void startZoom(double r5, int r7) {
        /*
            r4 = this;
            com.huawei.hms.mlsdk.common.ZoomableAnalyzer<T>$ZoomContext r0 = r4.b
            monitor-enter(r0)
            com.huawei.hms.mlsdk.common.ZoomableAnalyzer<T>$ZoomContext r1 = r4.b     // Catch: java.lang.Throwable -> L5b
            boolean r1 = r1.isZooming()     // Catch: java.lang.Throwable -> L5b
            if (r1 != 0) goto L12
            com.huawei.hms.mlsdk.common.ZoomableAnalyzer<T>$ZoomContext r7 = r4.b     // Catch: java.lang.Throwable -> L5b
            r1 = 1
            r7.setZooming(r1)     // Catch: java.lang.Throwable -> L5b
            goto L17
        L12:
            com.huawei.hms.mlsdk.common.ZoomableAnalyzer<T>$ZoomContext r1 = r4.b     // Catch: java.lang.Throwable -> L5b
            r1.setLastZoom(r7)     // Catch: java.lang.Throwable -> L5b
        L17:
            com.huawei.hms.mlsdk.common.ZoomableAnalyzer<T>$ZoomContext r7 = r4.b     // Catch: java.lang.Throwable -> L5b
            int r7 = r7.getLastZoom()     // Catch: java.lang.Throwable -> L5b
            r1 = 0
            if (r7 != 0) goto L2e
            r2 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            int r7 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r7 <= 0) goto L2e
            double r5 = r5 - r2
            com.huawei.hms.mlsdk.common.ZoomableAnalyzer<T>$ZoomContext r7 = r4.b     // Catch: java.lang.Throwable -> L5b
            int r7 = r7.getMaxZoom()     // Catch: java.lang.Throwable -> L5b
            goto L3a
        L2e:
            r2 = 0
            int r7 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r7 <= 0) goto L3e
            com.huawei.hms.mlsdk.common.ZoomableAnalyzer<T>$ZoomContext r7 = r4.b     // Catch: java.lang.Throwable -> L5b
            int r7 = r7.getLastZoom()     // Catch: java.lang.Throwable -> L5b
        L3a:
            double r2 = (double) r7     // Catch: java.lang.Throwable -> L5b
            double r5 = r5 * r2
            int r5 = (int) r5     // Catch: java.lang.Throwable -> L5b
            goto L3f
        L3e:
            r5 = r1
        L3f:
            if (r5 >= 0) goto L42
            goto L43
        L42:
            r1 = r5
        L43:
            com.huawei.hms.mlsdk.common.ZoomableAnalyzer<T>$ZoomContext r5 = r4.b     // Catch: java.lang.Throwable -> L5b
            int r5 = r5.getMaxZoom()     // Catch: java.lang.Throwable -> L5b
            if (r1 <= r5) goto L51
            com.huawei.hms.mlsdk.common.ZoomableAnalyzer<T>$ZoomContext r5 = r4.b     // Catch: java.lang.Throwable -> L5b
            int r1 = r5.getMaxZoom()     // Catch: java.lang.Throwable -> L5b
        L51:
            com.huawei.hms.mlsdk.common.a r5 = new com.huawei.hms.mlsdk.common.a     // Catch: java.lang.Throwable -> L5b
            r5.<init>(r1)     // Catch: java.lang.Throwable -> L5b
            r4.postMonitorEvent(r5)     // Catch: java.lang.Throwable -> L5b
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5b
            return
        L5b:
            r5 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5b
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.mlsdk.common.ZoomableAnalyzer.startZoom(double, int):void");
    }
}
