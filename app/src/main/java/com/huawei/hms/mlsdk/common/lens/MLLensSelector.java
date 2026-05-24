package com.huawei.hms.mlsdk.common.lens;

import android.content.Context;
import android.hardware.Camera;
import android.view.WindowManager;
import com.huawei.hms.common.size.Size;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class MLLensSelector implements LensSelector {
    private static final String TAG = "MLLensSelector";
    private Context context;
    private LensRequest request;

    private void initLensFlashMode(Camera.Parameters parameters) {
        String flashMode = this.request.getFlashMode();
        List<String> supportedFlashModes = parameters.getSupportedFlashModes();
        if (supportedFlashModes == null) {
            supportedFlashModes = new ArrayList<>();
        }
        if (flashMode == null || !supportedFlashModes.contains(flashMode)) {
            return;
        }
        parameters.setFlashMode(flashMode);
    }

    private void initLensFocusMode(Camera.Parameters parameters) {
        String focusMode = this.request.getFocusMode();
        List<String> supportedFocusModes = parameters.getSupportedFocusModes();
        if (supportedFocusModes == null) {
            supportedFocusModes = new ArrayList<>();
        }
        if (focusMode == null || !supportedFocusModes.contains(focusMode)) {
            return;
        }
        parameters.setFocusMode(focusMode);
    }

    private void initLensFpsRange(Camera.Parameters parameters) {
        int fps = this.request.getFps();
        Iterator<int[]> it2 = (parameters.getSupportedPreviewFpsRange() != null ? parameters.getSupportedPreviewFpsRange() : new ArrayList<>()).iterator();
        int[] iArr = null;
        int i = Integer.MAX_VALUE;
        while (it2.hasNext() && i > 0) {
            int[] next = it2.next();
            int i2 = fps * 1000;
            int iAbs = Math.abs(i2 - next[1]) + Math.abs(i2 - next[0]);
            if (iAbs < i) {
                iArr = next;
                i = iAbs;
            }
        }
        if (iArr != null) {
            parameters.setPreviewFpsRange(iArr[0], iArr[1]);
        }
    }

    private int initLensOrientation(int i, Camera camera, Camera.Parameters parameters) {
        int i2;
        int i3;
        Context context = this.context;
        if (context == null) {
            throw new IllegalArgumentException("context can not be null");
        }
        int rotation = ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRotation() * 90;
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        Camera.getCameraInfo(i, cameraInfo);
        if (1 == cameraInfo.facing) {
            i2 = (cameraInfo.orientation + rotation) % 360;
            i3 = (360 - i2) % 360;
        } else {
            i2 = ((cameraInfo.orientation - rotation) + 360) % 360;
            i3 = i2;
        }
        camera.setDisplayOrientation(i3);
        parameters.setRotation(i2);
        return i2 / 90;
    }

    private void initLensSize(Camera.Parameters parameters) {
        Size displaySize = this.request.getDisplaySize();
        List<Camera.Size> supportedPreviewSizes = parameters.getSupportedPreviewSizes() != null ? parameters.getSupportedPreviewSizes() : new ArrayList<>();
        List<Camera.Size> supportedPictureSizes = parameters.getSupportedPictureSizes() != null ? parameters.getSupportedPictureSizes() : new ArrayList<>();
        Camera.Size size = null;
        Camera.Size size2 = null;
        int i = Integer.MAX_VALUE;
        for (Camera.Size size3 : supportedPreviewSizes) {
            float f = (size3.width * 1.0f) / size3.height;
            for (Camera.Size size4 : supportedPictureSizes) {
                if (Math.abs(f - ((size4.width * 1.0f) / size4.height)) < 0.01f) {
                    int iAbs = Math.abs(size3.height - displaySize.getHeight()) + Math.abs(size3.width - displaySize.getWidth());
                    if (iAbs < i) {
                        i = iAbs;
                        size = size3;
                        size2 = size4;
                    }
                }
            }
        }
        if (size != null) {
            parameters.setPreviewSize(size.width, size.height);
        } else {
            int i2 = Integer.MAX_VALUE;
            for (Camera.Size size5 : supportedPreviewSizes) {
                int iAbs2 = Math.abs(size5.height - displaySize.getHeight()) + Math.abs(size5.width - displaySize.getWidth());
                if (iAbs2 < i2) {
                    size = size5;
                    i2 = iAbs2;
                    size2 = null;
                }
            }
            if (size != null) {
                parameters.setPreviewSize(size.width, size.height);
            }
        }
        if (size2 != null) {
            parameters.setPictureSize(size2.width, size2.height);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0020, code lost:
    
        r7 = android.hardware.Camera.open(r1);
     */
    @Override // com.huawei.hms.mlsdk.common.lens.LensSelector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.huawei.hms.mlsdk.common.lens.LensResponse selectLens(android.content.Context r7, com.huawei.hms.mlsdk.common.lens.LensRequest r8) {
        /*
            r6 = this;
            if (r7 == 0) goto L77
            r6.context = r7
            r6.request = r8
            int r7 = android.hardware.Camera.getNumberOfCameras()
            r0 = 0
            r1 = r0
        Lc:
            r2 = -1
            r3 = 0
            if (r1 >= r7) goto L42
            android.hardware.Camera$CameraInfo r4 = new android.hardware.Camera$CameraInfo
            r4.<init>()
            android.hardware.Camera.getCameraInfo(r1, r4)
            int r4 = r4.facing
            int r5 = r8.getLensType()
            if (r4 != r5) goto L3f
            android.hardware.Camera r7 = android.hardware.Camera.open(r1)     // Catch: java.lang.RuntimeException -> L25
            goto L44
        L25:
            r7 = move-exception
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r4 = "Camera open failed, "
            r8.<init>(r4)
            java.lang.String r7 = r7.getMessage()
            java.lang.StringBuilder r7 = r8.append(r7)
            java.lang.String r7 = r7.toString()
            java.lang.String r8 = "MLLensSelector"
            com.huawei.hms.ml.common.utils.SmartLog.e(r8, r7)
            goto L43
        L3f:
            int r1 = r1 + 1
            goto Lc
        L42:
            r1 = r2
        L43:
            r7 = r3
        L44:
            if (r1 == r2) goto L76
            if (r7 == 0) goto L76
            android.hardware.Camera$Parameters r8 = r7.getParameters()
            r6.initLensSize(r8)
            r6.initLensFpsRange(r8)
            int r2 = r6.initLensOrientation(r1, r7, r8)
            r6.initLensFocusMode(r8)
            r6.initLensFlashMode(r8)
            r8.setZoom(r0)
            r0 = 17
            r8.setPreviewFormat(r0)
            r7.setParameters(r8)
            com.huawei.hms.mlsdk.common.lens.LensResponse r8 = new com.huawei.hms.mlsdk.common.lens.LensResponse
            r8.<init>()
            r8.setLensId(r1)
            r8.setLens(r7)
            r8.setQuadrant(r2)
            return r8
        L76:
            return r3
        L77:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r8 = "context can not be null"
            r7.<init>(r8)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.mlsdk.common.lens.MLLensSelector.selectLens(android.content.Context, com.huawei.hms.mlsdk.common.lens.LensRequest):com.huawei.hms.mlsdk.common.lens.LensResponse");
    }
}
