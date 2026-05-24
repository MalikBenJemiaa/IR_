package com.huawei.hms.mlsdk.landmark;

import android.graphics.Rect;
import com.huawei.hms.mlsdk.common.MLCoordinate;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class MLRemoteLandmark {
    private Rect border;
    private String landmark;
    private String landmarkId;
    private List<MLCoordinate> positionInfos;
    private float possibility;

    public MLRemoteLandmark() {
        this.landmarkId = "";
    }

    public Rect getBorder() {
        return this.border;
    }

    public String getLandmark() {
        return this.landmark;
    }

    public String getLandmarkIdentity() {
        return this.landmarkId;
    }

    public List<MLCoordinate> getPositionInfos() {
        return this.positionInfos;
    }

    public float getPossibility() {
        return this.possibility;
    }

    public void setBorder(Rect rect) {
        this.border = rect;
    }

    public void setLandmark(String str) {
        this.landmark = str;
    }

    public void setLandmarkId(String str) {
        this.landmarkId = str;
    }

    public void setPositionInfos(List<MLCoordinate> list) {
        this.positionInfos = list;
    }

    public void setPossibility(float f) {
        this.possibility = f;
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x0012 A[PHI: r1
  0x0012: PHI (r1v3 float) = (r1v1 float), (r1v2 float) binds: [B:3:0x0010, B:6:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private MLRemoteLandmark(java.lang.String r1, float r2, android.graphics.Rect r3, java.lang.String r4, java.util.List<com.huawei.hms.mlsdk.common.MLCoordinate> r5) {
        /*
            r0 = this;
            r0.<init>()
            r0.border = r3
            r0.landmark = r1
            r0.landmarkId = r4
            r0.positionInfos = r5
            r1 = 0
            int r3 = java.lang.Float.compare(r2, r1)
            if (r3 >= 0) goto L14
        L12:
            r2 = r1
            goto L1d
        L14:
            r1 = 1065353216(0x3f800000, float:1.0)
            int r3 = java.lang.Float.compare(r2, r1)
            if (r3 <= 0) goto L1d
            goto L12
        L1d:
            r0.possibility = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.mlsdk.landmark.MLRemoteLandmark.<init>(java.lang.String, float, android.graphics.Rect, java.lang.String, java.util.List):void");
    }
}
