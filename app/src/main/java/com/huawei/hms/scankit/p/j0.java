package com.huawei.hms.scankit.p;

import android.graphics.Rect;
import android.hardware.Camera;
import android.util.Log;
import com.huawei.hms.scankit.p.i0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: CameraMeteringManager.java */
/* JADX INFO: loaded from: classes4.dex */
public class j0 {
    private Camera a;

    public synchronized void a(Camera camera) {
        this.a = camera;
    }

    public synchronized i0 a() {
        int maxNumMeteringAreas;
        RuntimeException e;
        Rect rect;
        try {
            maxNumMeteringAreas = this.a.getParameters().getMaxNumMeteringAreas();
            try {
                rect = this.a.getParameters().getMeteringAreas().get(0).rect;
            } catch (RuntimeException e2) {
                e = e2;
                Log.w("CameraManager", "CameraMeteringManager::getCameraMeteringData failed: " + e.getMessage());
                rect = null;
            }
        } catch (RuntimeException e3) {
            maxNumMeteringAreas = 0;
            e = e3;
        }
        return new i0(maxNumMeteringAreas, rect);
    }

    public synchronized void a(List<i0.a> list) {
        Camera camera = this.a;
        if (camera == null) {
            return;
        }
        Camera.Parameters parameters = camera.getParameters();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            arrayList.add(new Camera.Area(list.get(i).a, list.get(i).b));
        }
        parameters.setMeteringAreas(arrayList);
        try {
            this.a.setParameters(parameters);
        } catch (RuntimeException e) {
            Log.w("CameraManager", "CameraMeteringManager::setCameraMeteringArea failed: " + e.getMessage());
        }
    }
}
