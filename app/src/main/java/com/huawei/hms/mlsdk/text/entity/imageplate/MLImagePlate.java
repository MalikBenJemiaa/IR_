package com.huawei.hms.mlsdk.text.entity.imageplate;

import android.graphics.Point;
import android.graphics.Rect;
import com.huawei.hms.mlsdk.text.MLPlate;
import com.huawei.hms.mlsdk.text.entity.MLPlateType;

/* JADX INFO: loaded from: classes4.dex */
public class MLImagePlate extends MLPlate {
    private float confidence;
    private Point[] points;
    private Rect rect;

    public MLImagePlate(Rect rect, Point[] pointArr, float f) {
        this.rect = rect;
        this.points = pointArr;
        this.confidence = f;
    }

    @Override // com.huawei.hms.mlsdk.text.IMLPlate
    public Rect getBorder() {
        return this.rect;
    }

    @Override // com.huawei.hms.mlsdk.text.IMLPlate
    public Float getConfidence() {
        return Float.valueOf(this.confidence);
    }

    @Override // com.huawei.hms.mlsdk.text.MLPlate
    public <T extends MLPlate> T getMLPlate() {
        return this;
    }

    @Override // com.huawei.hms.mlsdk.text.MLPlate
    public MLPlateType getMLPlateType() {
        return MLPlateType.IMAGE;
    }

    @Override // com.huawei.hms.mlsdk.text.IMLPlate
    public Point[] getVertexes() {
        Point[] pointArr = this.points;
        if (pointArr == null) {
            return null;
        }
        return (Point[]) pointArr.clone();
    }
}
