package com.huawei.hms.mlsdk.text.entity.textplate.impl;

import android.graphics.Point;
import android.graphics.Rect;
import androidx.media3.common.C;
import com.huawei.hms.mlsdk.text.TextLanguage;
import com.huawei.hms.mlsdk.text.entity.textplate.IText;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public abstract class MLTextBase implements IText {
    private float confidence;
    private List<TextLanguage> languageList;
    private Point[] points;
    private Rect rect;
    private String value;

    public MLTextBase(String str, Rect rect, List<TextLanguage> list, Point[] pointArr, float f) {
        this.value = str;
        this.rect = rect;
        this.points = pointArr;
        this.confidence = f;
        this.languageList = list;
    }

    @Override // com.huawei.hms.mlsdk.text.IMLPlate
    public Rect getBorder() {
        return this.rect;
    }

    @Override // com.huawei.hms.mlsdk.text.IMLPlate
    public Float getConfidence() {
        return Float.valueOf(this.confidence);
    }

    @Override // com.huawei.hms.mlsdk.text.entity.textplate.IText
    public abstract List<? extends IText> getContents();

    @Override // com.huawei.hms.mlsdk.text.entity.textplate.IText
    public String getLanguage() {
        int iIntValue;
        List<TextLanguage> list = this.languageList;
        if (list != null && !list.isEmpty()) {
            HashMap map = new HashMap();
            Iterator<TextLanguage> it2 = this.languageList.iterator();
            while (true) {
                iIntValue = 0;
                if (!it2.hasNext()) {
                    break;
                }
                String language = it2.next().getLanguage();
                if (map.containsKey(language)) {
                    iIntValue = ((Integer) map.get(language)).intValue();
                }
                map.put(language, Integer.valueOf(iIntValue + 1));
            }
            String str = "";
            for (Map.Entry entry : map.entrySet()) {
                if (iIntValue < ((Integer) entry.getValue()).intValue()) {
                    iIntValue = ((Integer) entry.getValue()).intValue();
                    str = (String) entry.getKey();
                }
            }
            if (str != null && !str.isEmpty()) {
                return str;
            }
        }
        return C.LANGUAGE_UNDETERMINED;
    }

    @Override // com.huawei.hms.mlsdk.text.entity.textplate.IText
    public List<TextLanguage> getLanguageList() {
        List<TextLanguage> list = this.languageList;
        return list == null ? new ArrayList() : list;
    }

    @Override // com.huawei.hms.mlsdk.text.entity.textplate.IText
    public String getStringValue() {
        return this.value;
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
