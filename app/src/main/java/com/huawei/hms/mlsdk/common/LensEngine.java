package com.huawei.hms.mlsdk.common;

import android.content.Context;
import android.graphics.ImageFormat;
import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.SurfaceHolder;
import com.huawei.hms.common.size.Size;
import com.huawei.hms.ml.common.utils.PermissionUtils;
import com.huawei.hms.ml.common.utils.SmartLog;
import com.huawei.hms.mlkit.common.ha.HianalyticsLog;
import com.huawei.hms.mlkit.common.ha.HianalyticsLogProvider;
import com.huawei.hms.mlsdk.common.MLFrame;
import com.huawei.hms.mlsdk.common.lens.LensRequest;
import com.huawei.hms.mlsdk.common.lens.LensResponse;
import com.huawei.hms.mlsdk.common.lens.MLLensSelector;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.IdentityHashMap;
import java.util.Map;
import kotlinx.coroutines.DebugKt;

/* JADX INFO: loaded from: classes4.dex */
public class LensEngine {
    public static final int BACK_LENS = 0;
    public static final int FRONT_LENS = 1;
    public static final String LENS_ENGINE_KEY = "MLKitLensEngine";
    private Context b;
    private LensRequest c;
    private MLLensSelector d;
    private LensResponse e;
    private Thread g;
    private LensAnalyzerRunable h;
    private Map<byte[], FrameMetadataHolder> a = new IdentityHashMap();
    private Map<byte[], ByteBuffer> f = new IdentityHashMap();

    public static class Creator {
        private MLAnalyzer<?> a;
        private LensEngine b;

        public Creator(Context context, MLAnalyzer<?> mLAnalyzer) {
            this(context, mLAnalyzer, null, null);
        }

        public Creator applyDisplayDimension(int i, int i2) {
            if (i <= 0 || i > 1000000 || i2 <= 0 || i2 > 1000000) {
                throw new IllegalArgumentException(new StringBuilder(45).append("Invalid display dimension, width=").append(i).append(", height=").append(i2).toString());
            }
            this.b.c.setDisplaySize(new Size(i, i2));
            return this;
        }

        public Creator applyFps(float f) {
            if (f <= 0.0f) {
                throw new IllegalArgumentException(new StringBuilder(28).append("Invalid fps: ").append(f).toString());
            }
            this.b.c.setFps((int) f);
            return this;
        }

        public LensEngine create() {
            HianalyticsLogProvider.getInstance().initTimer(LensEngine.LENS_ENGINE_KEY);
            LensEngine lensEngine = this.b;
            lensEngine.getClass();
            lensEngine.h = lensEngine.new LensAnalyzerRunable(this.a);
            return this.b;
        }

        public Creator enableAutomaticFocus(boolean z) {
            if (z) {
                this.b.c.setFocusMode("continuous-video");
            }
            return this;
        }

        public Creator setFlashMode(String str) {
            if (!"auto".equals(str) && !DebugKt.DEBUG_PROPERTY_VALUE_ON.equals(str) && !DebugKt.DEBUG_PROPERTY_VALUE_OFF.equals(str)) {
                throw new IllegalArgumentException(new StringBuilder(27).append("Invalid flash mode: ").append(str).toString());
            }
            this.b.c.setFlashMode(str);
            return this;
        }

        public Creator setFocusMode(String str) {
            if (!"continuous-picture".equals(str) && !"continuous-video".equals(str)) {
                throw new IllegalArgumentException(new StringBuilder(27).append("Invalid focus mode: ").append(str).toString());
            }
            this.b.c.setFocusMode(str);
            return this;
        }

        public Creator setLensType(int i) {
            if (i != 0 && i != 1) {
                throw new IllegalArgumentException(new StringBuilder(27).append("Invalid lens type: ").append(i).toString());
            }
            this.b.c.setLensType(i);
            return this;
        }

        public Creator(Context context, MLAnalyzer<?> mLAnalyzer, LensRequest lensRequest) {
            this(context, mLAnalyzer, lensRequest, null);
        }

        public Creator(Context context, MLAnalyzer<?> mLAnalyzer, LensRequest lensRequest, MLLensSelector mLLensSelector) {
            this.b = new LensEngine(null);
            if (context == null) {
                throw new IllegalArgumentException("Not any context specified.");
            }
            if (mLAnalyzer != null) {
                if (lensRequest == null) {
                    lensRequest = new LensRequest();
                    lensRequest.setLensType(0);
                    lensRequest.setFps(20);
                    lensRequest.setDisplaySize(new Size(640, 480));
                    lensRequest.setFocusMode("continuous-video");
                    lensRequest.setFlashMode("auto");
                }
                mLLensSelector = mLLensSelector == null ? new MLLensSelector() : mLLensSelector;
                this.b.b = context;
                this.b.c = lensRequest;
                this.b.d = mLLensSelector;
                this.a = mLAnalyzer;
                return;
            }
            throw new IllegalArgumentException("Not any analyzer specified.");
        }
    }

    private static class FrameMetadataHolder {
        public int facing;
        public int height;
        public int quadrant;
        public int width;

        private FrameMetadataHolder() {
        }

        /* synthetic */ FrameMetadataHolder(AnonymousClass1 anonymousClass1) {
        }
    }

    private class LensAnalyzerRunable implements Runnable {
        private MLAnalyzer<?> b;
        private long d;
        private ByteBuffer g;
        private final Object a = new Object();
        private long c = SystemClock.elapsedRealtime();
        private boolean e = true;
        private int f = 0;

        public LensAnalyzerRunable(MLAnalyzer<?> mLAnalyzer) {
            this.b = mLAnalyzer;
        }

        public void processNextFrame(byte[] bArr, Camera camera) {
            synchronized (this.a) {
                ByteBuffer byteBuffer = this.g;
                if (byteBuffer != null) {
                    this.g = null;
                    byteBuffer.clear();
                    camera.addCallbackBuffer(byteBuffer.array());
                }
                if (LensEngine.this.f.containsKey(bArr)) {
                    this.d = SystemClock.elapsedRealtime() - this.c;
                    this.f++;
                    this.g = (ByteBuffer) LensEngine.this.f.get(bArr);
                    this.a.notifyAll();
                }
            }
        }

        public void release() {
            MLAnalyzer<?> mLAnalyzer = this.b;
            if (mLAnalyzer != null) {
                mLAnalyzer.destroy();
                this.b = null;
            }
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            boolean z;
            ByteBuffer byteBuffer;
            MLFrame mLFrameCreate;
            LensAnalyzerRunable lensAnalyzerRunable;
            Camera.Size previewSize;
            Bundle bundle = MLApplication.initialize(LensEngine.this.b).toBundle();
            while (true) {
                MLFrame mLFrame = null;
                HianalyticsLog apkVersion = !HianalyticsLogProvider.getInstance().sdkForbiddenHiLog(LensEngine.this.b) ? HianalyticsLogProvider.getInstance().logBegin(LensEngine.this.b, bundle).setModuleName(LensEngine.LENS_ENGINE_KEY).setApiName(LensEngine.LENS_ENGINE_KEY).setApkVersion("3.11.0.301") : null;
                synchronized (this.a) {
                    while (true) {
                        try {
                            z = this.e;
                            if (!z || this.g != null) {
                                break;
                            }
                            try {
                                this.a.wait();
                            } catch (InterruptedException e) {
                                SmartLog.e("LensAnalyzerRunable", "Frame analyzing interrupted.", e);
                                return;
                            }
                        } catch (Throwable th) {
                            th = th;
                            while (true) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    th = th2;
                                }
                            }
                        }
                    }
                    if (!z) {
                        this.g = null;
                        return;
                    }
                    try {
                        Camera.Parameters parameters = LensEngine.this.e.getLens().getParameters();
                        mLFrameCreate = new MLFrame.Creator().writeByteBufferData(this.g, parameters.getPreviewSize().width, parameters.getPreviewSize().height, 17).setItemIdentity(this.f).setTimestamp(this.d).setQuadrant(LensEngine.this.e.getQuadrant()).setFramePropertyExt(new MLFrame.Property.Ext.Creator().setZoom(parameters.getZoom()).setMaxZoom(parameters.getMaxZoom()).build()).create();
                        try {
                            byteBuffer = this.g;
                        } catch (Throwable th3) {
                            th = th3;
                            byteBuffer = null;
                        }
                        try {
                            this.g = null;
                        } catch (Throwable th4) {
                            th = th4;
                            mLFrame = mLFrameCreate;
                            SmartLog.e("LensAnalyzerRunable", "first Parameters, Exception thrown from receiver.", th);
                            mLFrameCreate = mLFrame;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        byteBuffer = null;
                    }
                    ByteBuffer byteBuffer2 = byteBuffer;
                    if (byteBuffer2 == null) {
                        return;
                    }
                    try {
                        previewSize = LensEngine.this.e.getLens().getParameters().getPreviewSize();
                        try {
                            lensAnalyzerRunable = this;
                        } catch (NullPointerException e2) {
                            e = e2;
                            lensAnalyzerRunable = this;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        lensAnalyzerRunable = this;
                    }
                    try {
                        try {
                            if (lensAnalyzerRunable.a(byteBuffer2, previewSize, LensEngine.this.e.getQuadrant(), (((previewSize.width * previewSize.height) * 3) / 2) + 1, (FrameMetadataHolder) LensEngine.this.a.get(byteBuffer2.array()))) {
                                lensAnalyzerRunable.b.obtainPicture(mLFrameCreate);
                            }
                        } catch (NullPointerException e3) {
                            e = e3;
                            SmartLog.e("LensAnalyzerRunable", "null pointer exception.", e);
                        }
                        byteBuffer2.clear();
                        LensEngine.this.e.getLens().addCallbackBuffer(byteBuffer2.array());
                    } catch (Throwable th7) {
                        th = th7;
                        try {
                            SmartLog.e("LensAnalyzerRunable", "second Parameters, Exception thrown from receiver.", th);
                            byteBuffer2.clear();
                            LensEngine.this.e.getLens().addCallbackBuffer(byteBuffer2.array());
                            if (apkVersion != null) {
                            }
                        } catch (Throwable th8) {
                            byteBuffer2.clear();
                            LensEngine.this.e.getLens().addCallbackBuffer(byteBuffer2.array());
                            if (apkVersion != null) {
                                HianalyticsLogProvider.getInstance().logEnd(apkVersion);
                            }
                            throw th8;
                        }
                    }
                    if (apkVersion != null) {
                        HianalyticsLogProvider.getInstance().logEnd(apkVersion);
                    }
                }
            }
        }

        public void setActive(boolean z) {
            synchronized (this.a) {
                this.e = z;
                this.a.notifyAll();
            }
        }

        private boolean a(ByteBuffer byteBuffer, Camera.Size size, int i, int i2, FrameMetadataHolder frameMetadataHolder) {
            return this.e && frameMetadataHolder != null && frameMetadataHolder.facing == LensEngine.this.c.getLensType() && frameMetadataHolder.width == size.width && frameMetadataHolder.height == size.height && frameMetadataHolder.quadrant == i && byteBuffer.array().length == i2;
        }
    }

    private class LensPhotograph implements Camera.PictureCallback {
        private PhotographListener a;

        /* synthetic */ LensPhotograph(PhotographListener photographListener, AnonymousClass1 anonymousClass1) {
            this.a = photographListener;
        }

        @Override // android.hardware.Camera.PictureCallback
        public void onPictureTaken(byte[] bArr, Camera camera) {
            PhotographListener photographListener = this.a;
            if (photographListener != null) {
                photographListener.takenPhotograph(bArr);
            }
            if (LensEngine.this.e.getLens() != null) {
                LensEngine.this.e.getLens().startPreview();
            }
        }
    }

    private static class LensPhotographListener implements PhotographListener {
        private LensPhotographListener() {
        }

        @Override // com.huawei.hms.mlsdk.common.LensEngine.PhotographListener
        public void takenPhotograph(byte[] bArr) {
        }
    }

    private class LensPreviewer implements Camera.PreviewCallback {
        /* synthetic */ LensPreviewer(AnonymousClass1 anonymousClass1) {
        }

        @Override // android.hardware.Camera.PreviewCallback
        public void onPreviewFrame(byte[] bArr, Camera camera) {
            LensEngine.this.h.processNextFrame(bArr, camera);
        }
    }

    private static class LensShutter implements Camera.ShutterCallback {
        private ShutterListener a;

        /* synthetic */ LensShutter(ShutterListener shutterListener, AnonymousClass1 anonymousClass1) {
            this.a = shutterListener;
        }

        @Override // android.hardware.Camera.ShutterCallback
        public void onShutter() {
            ShutterListener shutterListener = this.a;
            if (shutterListener != null) {
                shutterListener.clickShutter();
            }
        }
    }

    private static class LensShutterListener implements ShutterListener {
        private LensShutterListener() {
        }

        @Override // com.huawei.hms.mlsdk.common.LensEngine.ShutterListener
        public void clickShutter() {
        }
    }

    public interface PhotographListener {
        void takenPhotograph(byte[] bArr);
    }

    public interface ShutterListener {
        void clickShutter();
    }

    private static class SurfaceWrapper {
        private SurfaceHolder a;
        private SurfaceTexture b;

        private SurfaceWrapper() {
        }

        public SurfaceHolder getSurfaceHolder() {
            return this.a;
        }

        public SurfaceTexture getSurfaceTexture() {
            return this.b;
        }

        public int getSurfaceType() {
            return this.a != null ? 1 : 2;
        }

        public void setSurfaceHolder(SurfaceHolder surfaceHolder) {
            this.a = surfaceHolder;
        }

        public void setSurfaceTexture(SurfaceTexture surfaceTexture) {
            this.b = surfaceTexture;
        }

        /* synthetic */ SurfaceWrapper(AnonymousClass1 anonymousClass1) {
        }
    }

    private LensEngine() {
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0027 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0029 A[Catch: all -> 0x004f, TRY_ENTER, TryCatch #2 {, blocks: (B:3:0x0001, B:7:0x000b, B:10:0x0016, B:13:0x0021, B:14:0x0023, B:18:0x0029, B:20:0x002f, B:21:0x0035, B:24:0x0040, B:23:0x0039, B:25:0x0048, B:12:0x001a), top: B:35:0x0001, inners: #0, #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void close() {
        /*
            r4 = this;
            monitor-enter(r4)
            com.huawei.hms.mlsdk.common.LensEngine$LensAnalyzerRunable r0 = r4.h     // Catch: java.lang.Throwable -> L4f
            boolean r0 = com.huawei.hms.mlsdk.common.LensEngine.LensAnalyzerRunable.a(r0)     // Catch: java.lang.Throwable -> L4f
            if (r0 != 0) goto Lb
            monitor-exit(r4)
            return
        Lb:
            com.huawei.hms.mlsdk.common.LensEngine$LensAnalyzerRunable r0 = r4.h     // Catch: java.lang.Throwable -> L4f
            r1 = 0
            r0.setActive(r1)     // Catch: java.lang.Throwable -> L4f
            java.lang.Thread r0 = r4.g     // Catch: java.lang.Throwable -> L4f
            r1 = 0
            if (r0 == 0) goto L23
            r0.join()     // Catch: java.lang.InterruptedException -> L1a java.lang.Throwable -> L4f
            goto L21
        L1a:
            java.lang.String r0 = "LensEngine"
            java.lang.String r2 = "Analyse thread interrupted."
            com.huawei.hms.ml.common.utils.SmartLog.e(r0, r2)     // Catch: java.lang.Throwable -> L4f
        L21:
            r4.g = r1     // Catch: java.lang.Throwable -> L4f
        L23:
            com.huawei.hms.mlsdk.common.lens.LensResponse r0 = r4.e     // Catch: java.lang.Throwable -> L4f
            if (r0 != 0) goto L29
            monitor-exit(r4)
            return
        L29:
            android.hardware.Camera r0 = r0.getLens()     // Catch: java.lang.Throwable -> L4f
            if (r0 == 0) goto L48
            r0.stopPreview()     // Catch: java.lang.Throwable -> L4f
            r0.setPreviewCallbackWithBuffer(r1)     // Catch: java.lang.Throwable -> L4f
            r0.setPreviewTexture(r1)     // Catch: java.io.IOException -> L39 java.lang.Throwable -> L4f
            goto L40
        L39:
            java.lang.String r2 = "LensEngine"
            java.lang.String r3 = "Failed to stop lens"
            com.huawei.hms.ml.common.utils.SmartLog.e(r2, r3)     // Catch: java.lang.Throwable -> L4f
        L40:
            r0.release()     // Catch: java.lang.Throwable -> L4f
            com.huawei.hms.mlsdk.common.lens.LensResponse r0 = r4.e     // Catch: java.lang.Throwable -> L4f
            r0.setLens(r1)     // Catch: java.lang.Throwable -> L4f
        L48:
            java.util.Map<byte[], java.nio.ByteBuffer> r0 = r4.f     // Catch: java.lang.Throwable -> L4f
            r0.clear()     // Catch: java.lang.Throwable -> L4f
            monitor-exit(r4)
            return
        L4f:
            r0 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L4f
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.mlsdk.common.LensEngine.close():void");
    }

    public synchronized int doZoom(float f) {
        int i = 0;
        if (this.e.getLens() == null) {
            return 0;
        }
        Camera.Parameters parameters = this.e.getLens().getParameters();
        if (!parameters.isZoomSupported()) {
            return 0;
        }
        int maxZoom = parameters.getMaxZoom();
        float zoom = parameters.getZoom() + 1;
        int iRound = Math.round(f > 1.0f ? ((f * maxZoom) / 10.0f) + zoom : f * zoom) - 1;
        if (iRound >= 0) {
            i = iRound > maxZoom ? maxZoom : iRound;
        }
        parameters.setZoom(i);
        this.e.getLens().setParameters(parameters);
        return i;
    }

    public Size getDisplayDimension() {
        Camera lens = getLens();
        if (lens == null) {
            return new Size(640, 480);
        }
        Camera.Size previewSize = lens.getParameters().getPreviewSize();
        return new Size(previewSize.width, previewSize.height);
    }

    public Camera getLens() {
        LensResponse lensResponse = this.e;
        if (lensResponse != null) {
            return lensResponse.getLens();
        }
        return null;
    }

    public int getLensType() {
        return this.c.getLensType();
    }

    public void photograph(ShutterListener shutterListener, PhotographListener photographListener) {
        LensResponse lensResponse = this.e;
        if (lensResponse == null || lensResponse.getLens() == null) {
            return;
        }
        AnonymousClass1 anonymousClass1 = null;
        this.e.getLens().takePicture(new LensShutter(shutterListener, anonymousClass1), null, null, new LensPhotograph(photographListener, anonymousClass1));
    }

    public synchronized void release() {
        if (this.g != null) {
            close();
            this.h.release();
        }
        HianalyticsLogProvider.getInstance().reportAndCancelTimer(LENS_ENGINE_KEY);
    }

    public synchronized LensEngine run() throws IOException {
        return run(new SurfaceTexture(100));
    }

    public synchronized LensEngine run(SurfaceHolder surfaceHolder) throws IOException {
        SurfaceWrapper surfaceWrapper;
        surfaceWrapper = new SurfaceWrapper(null);
        surfaceWrapper.setSurfaceHolder(surfaceHolder);
        return a(surfaceWrapper);
    }

    public synchronized LensEngine run(SurfaceTexture surfaceTexture) throws IOException {
        SurfaceWrapper surfaceWrapper;
        surfaceWrapper = new SurfaceWrapper(null);
        surfaceWrapper.setSurfaceTexture(surfaceTexture);
        return a(surfaceWrapper);
    }

    private LensEngine a(SurfaceWrapper surfaceWrapper) throws IOException {
        if (PermissionUtils.checkPermission(this.b, "android.permission.CAMERA")) {
            LensResponse lensResponse = this.e;
            if (lensResponse != null && lensResponse.getLens() != null) {
                return this;
            }
            LensResponse lensResponseSelectLens = this.d.selectLens(this.b, this.c);
            this.e = lensResponseSelectLens;
            if (lensResponseSelectLens != null && lensResponseSelectLens.getLens() != null) {
                AnonymousClass1 anonymousClass1 = null;
                this.e.getLens().setPreviewCallbackWithBuffer(new LensPreviewer(anonymousClass1));
                Camera lens = this.e.getLens();
                Camera.Parameters parameters = lens.getParameters();
                for (int i = 0; i < 4; i++) {
                    Size size = new Size(parameters.getPreviewSize().width, parameters.getPreviewSize().height);
                    int bitsPerPixel = ImageFormat.getBitsPerPixel(17);
                    byte[] bArr = new byte[((int) Math.ceil((((long) (size.getWidth() * size.getHeight())) * ((long) bitsPerPixel)) / 8.0d)) + 1];
                    ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
                    if (byteBufferWrap.hasArray() && byteBufferWrap.array() == bArr) {
                        this.f.put(bArr, byteBufferWrap);
                        FrameMetadataHolder frameMetadataHolder = new FrameMetadataHolder(anonymousClass1);
                        frameMetadataHolder.width = parameters.getPreviewSize().width;
                        frameMetadataHolder.height = parameters.getPreviewSize().height;
                        frameMetadataHolder.quadrant = this.e.getQuadrant();
                        frameMetadataHolder.facing = this.c.getLensType();
                        this.a.put(bArr, frameMetadataHolder);
                        lens.addCallbackBuffer(bArr);
                    } else {
                        throw new IllegalStateException("Failed to create frame buffer with specified size.");
                    }
                }
                if (surfaceWrapper.getSurfaceType() == 1) {
                    lens.setPreviewDisplay(surfaceWrapper.getSurfaceHolder());
                } else {
                    lens.setPreviewTexture(surfaceWrapper.getSurfaceTexture());
                }
                lens.startPreview();
                this.g = new Thread(this.h);
                this.h.setActive(true);
                this.g.start();
                return this;
            }
            throw new IOException("Failed to select a suitable lens");
        }
        SmartLog.e("LensEngine", "Not allowed to access camera.");
        throw new IOException("Not allowed to access camera.");
    }

    /* synthetic */ LensEngine(AnonymousClass1 anonymousClass1) {
    }
}
