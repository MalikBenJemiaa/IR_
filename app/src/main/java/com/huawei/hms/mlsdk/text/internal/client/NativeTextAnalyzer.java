package com.huawei.hms.mlsdk.text.internal.client;

import android.content.Context;
import android.os.Bundle;
import android.util.SparseArray;
import com.huawei.hms.ml.common.ocr.TextDetectorOptionsParcel;
import com.huawei.hms.mlsdk.common.MLApplication;
import com.huawei.hms.mlsdk.common.MLFrame;
import com.huawei.hms.mlsdk.text.MLLocalTextSetting;
import com.huawei.hms.mlsdk.text.MLText;
import com.huawei.hms.mlsdk.text.entity.textplate.impl.MLTextBlock;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class NativeTextAnalyzer {
    private final String detectKey = "isDetect";
    private final MLApplication hmsMLApp;
    private final Context mContext;
    private final MLLocalTextSetting settings;

    public NativeTextAnalyzer(Context context, MLLocalTextSetting mLLocalTextSetting) {
        this.mContext = context;
        this.hmsMLApp = MLApplication.initialize(context);
        if (mLLocalTextSetting == null) {
            this.settings = new MLLocalTextSetting.Factory().create();
        } else {
            this.settings = mLLocalTextSetting;
        }
        prepare(context);
    }

    private SparseArray<MLText.Block> analyseImage(MLFrame mLFrame, boolean z) {
        if (!isAvailable()) {
            return new SparseArray<>();
        }
        if (mLFrame == null) {
            throw new IllegalArgumentException("No frame supplied.");
        }
        Bundle bundle = this.hmsMLApp.toBundle();
        bundle.putInt("isDetect", z ? 1 : 0);
        try {
            List<MLTextBlock> listTextParcelToBlockList = TextUtils.textParcelToBlockList(TextAnalyzer.getInstance().recognizeWithBitmap(this.mContext, bundle, TextUtils.convert(mLFrame), new TextDetectorOptionsParcel(this.settings.getLanguage(), this.settings.getOCRMode(), this.settings.getPlateEnable(), bundle)));
            SparseArray<MLText.Block> sparseArray = new SparseArray<>(listTextParcelToBlockList.size());
            for (int i = 0; i < listTextParcelToBlockList.size(); i++) {
                MLTextBlock mLTextBlock = listTextParcelToBlockList.get(i);
                sparseArray.append(i, new MLText.Block(mLTextBlock.getStringValue(), mLTextBlock.getBorder(), mLTextBlock.getLanguageList(), mLTextBlock.getContents(), mLTextBlock.getVertexes(), mLTextBlock.getConfidence().floatValue()));
            }
            return sparseArray;
        } catch (Exception unused) {
            return new SparseArray<>();
        }
    }

    public SparseArray<MLText.Block> analyse(MLFrame mLFrame) {
        return analyseImage(mLFrame, false);
    }

    public SparseArray<MLText.Block> detect(MLFrame mLFrame) {
        return analyseImage(mLFrame, true);
    }

    public boolean isAvailable() {
        return TextAnalyzer.getInstance().isAvailable(this.hmsMLApp.getAppContext());
    }

    public void prepare(Context context) {
        TextAnalyzer.getInstance().prepare(context);
    }

    public void release() {
        TextAnalyzer.getInstance().release(this.hmsMLApp.getAppContext());
    }
}
