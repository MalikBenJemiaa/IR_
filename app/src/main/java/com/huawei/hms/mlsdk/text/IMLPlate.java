package com.huawei.hms.mlsdk.text;

import android.graphics.Point;
import android.graphics.Rect;

/* JADX INFO: loaded from: classes4.dex */
public interface IMLPlate {
    Rect getBorder();

    Float getConfidence();

    Point[] getVertexes();
}
