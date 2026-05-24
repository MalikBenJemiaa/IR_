package com.huawei.hms.scankit.p;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.hardware.Camera;
import android.util.Log;
import android.view.TextureView;
import com.huawei.hms.scankit.p.i0;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlinx.coroutines.DebugKt;

/* JADX INFO: compiled from: CameraManager.java */
/* JADX INFO: loaded from: classes4.dex */
public class h0 {
    private c0 a;
    private d b;
    private b c;
    private Camera.PreviewCallback d;
    private WeakReference<Context> e;
    private g0 f;
    private f0 g;
    private l0 h;
    private j0 i;
    private Camera j;
    private d0 k;
    private String l;
    private c m = c.CAMERA_CLOSED;
    private int n = -1;

    /* JADX INFO: compiled from: CameraManager.java */
    public interface b {
        void a(Point point);
    }

    /* JADX INFO: compiled from: CameraManager.java */
    public enum c {
        CAMERA_CLOSED(1),
        CAMERA_OPENED(2),
        CAMERA_INITIALED(3),
        PREVIEW_STARTED(4),
        PREVIEW_STOPPED(5);

        private final int a;

        c(int i) {
            this.a = i;
        }

        public int a() {
            return this.a;
        }
    }

    /* JADX INFO: compiled from: CameraManager.java */
    public interface d {
        void a();

        void b();

        void c();
    }

    /* JADX INFO: compiled from: CameraManager.java */
    public interface e {
        void a(byte[] bArr);
    }

    /* JADX INFO: compiled from: CameraManager.java */
    private static class f implements Camera.PreviewCallback {
        private f() {
        }

        @Override // android.hardware.Camera.PreviewCallback
        public void onPreviewFrame(byte[] bArr, Camera camera) {
        }
    }

    public h0(Context context, c0 c0Var) {
        if (context == null || c0Var == null) {
            throw new IllegalArgumentException("CameraManager constructor param invalid");
        }
        this.e = new WeakReference<>(context);
        this.a = c0Var;
        this.l = c0Var.f();
        this.k = new d0();
        this.g = new f0();
        this.h = new l0();
        this.i = new j0();
    }

    public synchronized void a(e eVar) {
        if (eVar == null) {
            throw new IllegalArgumentException("CameraManager::setFrameCallback param invalid");
        }
        this.d = new n5(eVar);
    }

    public synchronized e0 b() {
        if (this.j == null || this.m.a() == c.CAMERA_CLOSED.a()) {
            return null;
        }
        try {
            return this.g.a();
        } catch (Exception unused) {
            Log.e("CameraManager", "CameraManager::getCameraExposureData failed");
            return null;
        }
    }

    public synchronized void c(int i) {
        if (this.j != null && this.m.a() != c.CAMERA_CLOSED.a()) {
            this.g.a(i);
        }
    }

    public synchronized void d(int i) {
        if (this.j != null && this.m.a() != c.CAMERA_CLOSED.a()) {
            this.h.a(i);
        }
    }

    public synchronized Point e() {
        return this.k.a();
    }

    public synchronized c f() {
        return this.m;
    }

    public synchronized k0 g() {
        if (this.j != null && this.m.a() != c.CAMERA_CLOSED.a()) {
            return this.h.a();
        }
        return null;
    }

    public synchronized String h() {
        return this.l;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized boolean i() {
        /*
            r2 = this;
            monitor-enter(r2)
            android.hardware.Camera r0 = r2.j     // Catch: java.lang.Throwable -> L18
            if (r0 == 0) goto L15
            com.huawei.hms.scankit.p.h0$c r0 = r2.m     // Catch: java.lang.Throwable -> L18
            int r0 = r0.a()     // Catch: java.lang.Throwable -> L18
            com.huawei.hms.scankit.p.h0$c r1 = com.huawei.hms.scankit.p.h0.c.CAMERA_OPENED     // Catch: java.lang.Throwable -> L18
            int r1 = r1.a()     // Catch: java.lang.Throwable -> L18
            if (r0 < r1) goto L15
            r0 = 1
            goto L16
        L15:
            r0 = 0
        L16:
            monitor-exit(r2)
            return r0
        L18:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L18
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.scankit.p.h0.i():boolean");
    }

    public synchronized boolean j() {
        return this.h.b();
    }

    public synchronized void k() {
        this.c = null;
    }

    public synchronized void l() {
        try {
            if (this.m.a() == c.PREVIEW_STARTED.a()) {
                a();
                q();
                this.m = c.PREVIEW_STOPPED;
            }
            if (h().equals("torch")) {
                a(DebugKt.DEBUG_PROPERTY_VALUE_OFF);
            }
            if (this.m.a() >= c.CAMERA_OPENED.a()) {
                this.m = c.CAMERA_CLOSED;
                Camera camera = this.j;
                if (camera != null) {
                    camera.setPreviewCallback(null);
                    this.j.stopPreview();
                    this.j.release();
                    this.j = null;
                }
                d dVar = this.b;
                if (dVar != null) {
                    dVar.c();
                }
            }
        } catch (RuntimeException unused) {
            Log.e("CameraManager", "CameraManager::onPause failed");
        }
    }

    public synchronized void m() {
        c cVar = this.m;
        if (cVar == c.CAMERA_CLOSED || cVar == c.PREVIEW_STOPPED) {
            int iA = a(this.a.b());
            Log.i("CameraManager", "onResume: " + iA);
            try {
                this.j = Camera.open(iA);
            } catch (RuntimeException e2) {
                Log.e("CameraManager", "CameraManager::Camera open failed, " + e2.getMessage());
            }
            if (this.j == null) {
                Log.e("CameraManager", "CameraManager::initCamera failed");
                d dVar = this.b;
                if (dVar != null) {
                    dVar.b();
                }
            } else {
                d dVar2 = this.b;
                if (dVar2 != null) {
                    dVar2.a();
                }
                this.m = c.CAMERA_OPENED;
            }
        }
    }

    public synchronized void n() {
        Camera camera;
        if (this.m.a() < c.CAMERA_OPENED.a()) {
            return;
        }
        if (this.a.c() != 0 && (camera = this.j) != null) {
            camera.setPreviewCallback(new f());
        }
    }

    public synchronized void o() {
        if (this.a.c() == 1) {
            Log.d("CameraManager", "CameraManager::requestPreviewFrame PREVIEW_ONE_SHOT");
            if (this.m == c.PREVIEW_STOPPED) {
                return;
            }
            Camera camera = this.j;
            if (camera != null) {
                camera.setOneShotPreviewCallback(this.d);
            }
        } else if (this.a.c() == 0) {
            Log.d("CameraManager", "CameraManager::requestPreviewFrame PICTURE_MODE");
            if (this.m == c.PREVIEW_STOPPED) {
                p();
            }
        } else if (this.a.c() == 2) {
            Log.d("CameraManager", "CameraManager::requestPreviewFrame PREVIEW_MULTI_SHOT");
            if (this.m == c.PREVIEW_STOPPED) {
                return;
            }
            Camera camera2 = this.j;
            if (camera2 != null) {
                camera2.setPreviewCallback(this.d);
            }
        } else {
            Log.w("CameraManager", "CameraManager::requestPreviewFrame unknown mode");
        }
    }

    public synchronized void p() {
        try {
        } catch (RuntimeException unused) {
            Log.w("CameraManager", "stopPreview error");
        }
        if (this.m.a() < c.CAMERA_INITIALED.a()) {
            Log.w("CameraManager", "CameraManager::startPreview camera is not initialed yet");
            return;
        }
        Camera camera = this.j;
        if (camera != null) {
            camera.startPreview();
            this.m = c.PREVIEW_STARTED;
        }
    }

    public synchronized void q() {
        try {
        } catch (RuntimeException unused) {
            Log.w("CameraManager", "stopPreview error");
        }
        if (this.m.a() < c.PREVIEW_STARTED.a()) {
            Log.w("CameraManager", "CameraManager::startPreview camera is not startPreview yet");
            return;
        }
        Camera camera = this.j;
        if (camera != null) {
            camera.setPreviewCallback(null);
            this.j.stopPreview();
            this.m = c.PREVIEW_STOPPED;
        }
    }

    public synchronized void a(d dVar) {
        if (dVar != null) {
            this.b = dVar;
        } else {
            throw new IllegalArgumentException("CameraManager::setCameraStatusListener param invalid");
        }
    }

    public synchronized void a(TextureView textureView) throws IOException {
        if (textureView != null) {
            if (this.m.a() != c.CAMERA_OPENED.a()) {
                Log.w("CameraManager", "CameraManager::initCamera camera is not opened yet");
                m();
            }
            this.g.a(this.j);
            this.h.a(this.j);
            this.i.a(this.j);
            Camera camera = this.j;
            if (camera != null) {
                camera.setPreviewTexture(textureView.getSurfaceTexture());
            }
            this.k.a(this.j, this.a);
            Camera camera2 = this.j;
            if (camera2 != null) {
                camera2.setDisplayOrientation(this.a.d());
            }
            b bVar = this.c;
            if (bVar != null) {
                bVar.a(this.k.a());
            }
            this.m = c.CAMERA_INITIALED;
        } else {
            throw new IllegalArgumentException("CameraManager::initCamera SurfaceHolder is null");
        }
    }

    public synchronized i0 c() {
        if (this.j != null && this.m.a() != c.CAMERA_CLOSED.a()) {
            return this.i.a();
        }
        return null;
    }

    public synchronized int d() {
        return this.a.d();
    }

    public synchronized void b(int i) {
        if (this.a != null && this.j != null && this.m.a() >= c.CAMERA_OPENED.a()) {
            this.a.a(i);
            try {
                try {
                    this.j.setDisplayOrientation(i);
                } catch (Exception unused) {
                    Log.e("CameraManager", "setDisplayOrientation Exception");
                }
            } catch (RuntimeException unused2) {
                Log.e("CameraManager", "setDisplayOrientation RuntimeException");
            }
        }
    }

    public synchronized void a(String str) {
        try {
        } catch (RuntimeException unused) {
            Log.w("CameraManager", "CameraManager::setTorchStatus error");
        }
        if (this.j != null && this.m.a() != c.CAMERA_CLOSED.a()) {
            if (DebugKt.DEBUG_PROPERTY_VALUE_OFF.equals(str) || "torch".equals(str)) {
                Camera.Parameters parameters = this.j.getParameters();
                parameters.setFlashMode(str);
                this.j.setParameters(parameters);
                this.l = str;
            }
        }
    }

    public synchronized void a(Rect rect, boolean z) {
        if (this.j == null) {
            return;
        }
        if (this.f == null) {
            this.f = new g0(this.j);
        }
        g0 g0Var = this.f;
        int i = this.k.a().x;
        int i2 = this.k.a().y;
        boolean z2 = true;
        if (this.a.b() != 1) {
            z2 = false;
        }
        g0Var.a(rect, i, i2, z, z2);
    }

    public synchronized void a() {
        g0 g0Var = this.f;
        if (g0Var != null) {
            g0Var.e();
            this.f = null;
        }
    }

    public synchronized void a(List<i0.a> list) {
        if (this.j != null && this.m.a() != c.CAMERA_CLOSED.a()) {
            this.i.a(list);
        }
    }

    private int a(int i) {
        int numberOfCameras;
        Camera.CameraInfo cameraInfo;
        int i2;
        if (i != 0 && i != 1) {
            return 0;
        }
        try {
            numberOfCameras = Camera.getNumberOfCameras();
            cameraInfo = new Camera.CameraInfo();
        } catch (RuntimeException unused) {
            Log.e("CameraManager", "getCameraInfo RuntimeException");
        } catch (Exception unused2) {
            Log.e("CameraManager", "getCameraInfo Exception");
        }
        for (i2 = 0; i2 < numberOfCameras; i2++) {
            Camera.getCameraInfo(i2, cameraInfo);
            if (cameraInfo.facing == i) {
                Log.i("CameraManager", "findCameraId: " + i2);
                return i2;
            }
            return 0;
        }
        return 0;
    }
}
