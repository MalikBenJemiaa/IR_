package com.huawei.hms.mlsdk.text.entity.textplate.impl;

import android.graphics.Point;
import android.graphics.Rect;
import com.huawei.hms.ml.common.base.SmartLog;
import com.huawei.hms.mlsdk.text.TextLanguage;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class MLTextLine extends MLTextBase {
    private List<MLTextWord> words;

    public MLTextLine(String str, Rect rect, List<TextLanguage> list, List<MLTextWord> list2, Point[] pointArr, float f) {
        super(str, rect, list, pointArr, f);
        this.words = list2;
    }

    @Override // com.huawei.hms.mlsdk.text.entity.textplate.impl.MLTextBase, com.huawei.hms.mlsdk.text.entity.textplate.IText
    public synchronized List<MLTextWord> getContents() {
        return this.words;
    }

    public float getRotatingDegree() {
        Point[] vertexes = getVertexes();
        float fAtan2 = (vertexes == null || vertexes.length < 2) ? 0.0f : (float) ((Math.atan2(vertexes[1].y - vertexes[0].y, vertexes[1].x - vertexes[0].x) * 180.0d) / 3.141592653589793d);
        SmartLog.d("MLText-Angle:", String.valueOf(fAtan2));
        return fAtan2;
    }

    public boolean isVertical() {
        return false;
    }
}
