package com.huawei.hms.mlsdk.common.lens;

import android.hardware.Camera;

/* JADX INFO: loaded from: classes4.dex */
public class LensResponse {
    private Camera lens;
    private int lensId;
    private int quadrant;

    public Camera getLens() {
        return this.lens;
    }

    public int getLensId() {
        return this.lensId;
    }

    public int getQuadrant() {
        return this.quadrant;
    }

    public void setLens(Camera camera) {
        this.lens = camera;
    }

    public void setLensId(int i) {
        this.lensId = i;
    }

    public void setQuadrant(int i) {
        this.quadrant = i;
    }
}
