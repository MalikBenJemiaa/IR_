package com.huawei.hms.mlsdk.objects;

import android.graphics.Rect;
import android.util.SparseArray;
import com.huawei.hmf.tasks.Task;
import com.huawei.hmf.tasks.Tasks;
import com.huawei.hms.ml.common.object.ObjectDetectorOptionsParcel;
import com.huawei.hms.ml.common.object.ObjectDetectorParcel;
import com.huawei.hms.mlsdk.common.AppSettingHolder;
import com.huawei.hms.mlsdk.common.MLAnalyzer;
import com.huawei.hms.mlsdk.common.MLApplication;
import com.huawei.hms.mlsdk.common.MLFrame;
import com.huawei.hms.mlsdk.objects.internal.client.RemoteObjectDecoder;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes4.dex */
public class MLObjectAnalyzer extends MLAnalyzer<MLObject> {
    private static final String TAG = "MLObjectAnalyzer";
    private static Map<AppSettingHolder<MLObjectAnalyzerSetting>, MLObjectAnalyzer> appOptionDetectMap = new HashMap();
    private MLApplication app;
    private MLObjectAnalyzerSetting options;

    private MLObjectAnalyzer(MLApplication mLApplication, MLObjectAnalyzerSetting mLObjectAnalyzerSetting) {
        this.app = mLApplication;
        this.options = mLObjectAnalyzerSetting;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<MLObject> convert(List<ObjectDetectorParcel> list, ObjectDetectorOptionsParcel objectDetectorOptionsParcel) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (ObjectDetectorParcel objectDetectorParcel : list) {
                Rect rect = objectDetectorParcel.rect;
                Float f = null;
                Integer num = objectDetectorOptionsParcel.detectorMode == 1 ? objectDetectorParcel.trackingId : null;
                if (objectDetectorParcel.category != 0) {
                    f = objectDetectorParcel.confidence;
                }
                arrayList.add(new MLObject(rect, num, f, convertCategoryTo(objectDetectorParcel.category)));
            }
        }
        return arrayList;
    }

    private static final int convertCategoryTo(int i) {
        switch (i) {
        }
        return 0;
    }

    public static synchronized MLObjectAnalyzer create(MLApplication mLApplication, MLObjectAnalyzerSetting mLObjectAnalyzerSetting) {
        MLObjectAnalyzer mLObjectAnalyzer;
        AppSettingHolder<MLObjectAnalyzerSetting> appSettingHolderCreate = AppSettingHolder.create(mLApplication.getUniqueKey(), mLObjectAnalyzerSetting);
        mLObjectAnalyzer = appOptionDetectMap.get(appSettingHolderCreate);
        if (mLObjectAnalyzer == null) {
            mLObjectAnalyzer = new MLObjectAnalyzer(mLApplication, mLObjectAnalyzerSetting);
            appOptionDetectMap.put(appSettingHolderCreate, mLObjectAnalyzer);
        }
        RemoteObjectDecoder.getInstance().prepare(mLApplication.getAppContext());
        RemoteObjectDecoder.getInstance().initial(mLApplication.getAppContext(), new ObjectDetectorOptionsParcel(mLObjectAnalyzerSetting.getAnalyzerType() == 0 ? 2 : 1, mLObjectAnalyzerSetting.isMultipleResultsAllowed(), mLObjectAnalyzerSetting.isClassificationAllowed(), mLApplication.toBundle()));
        return mLObjectAnalyzer;
    }

    @Override // com.huawei.hms.mlsdk.common.MLAnalyzer
    public SparseArray<MLObject> analyseFrame(MLFrame mLFrame) {
        if (mLFrame == null) {
            throw new IllegalArgumentException("No frame found.");
        }
        mLFrame.initialize();
        int i = 0;
        MLFrame frame = mLFrame.getFrame(false, true);
        ObjectDetectorOptionsParcel objectDetectorOptionsParcel = new ObjectDetectorOptionsParcel(this.options.getAnalyzerType() == 0 ? 2 : 1, this.options.isMultipleResultsAllowed(), this.options.isClassificationAllowed(), this.app.toBundle());
        List<MLObject> listConvert = convert(RemoteObjectDecoder.getInstance().detect(this.app.getAppContext(), this.app.toBundle(), frame, objectDetectorOptionsParcel), objectDetectorOptionsParcel);
        SparseArray<MLObject> sparseArray = new SparseArray<>();
        Iterator<MLObject> it2 = listConvert.iterator();
        while (it2.hasNext()) {
            sparseArray.put(i, it2.next());
            i++;
        }
        return sparseArray;
    }

    public Task<List<MLObject>> asyncAnalyseFrame(MLFrame mLFrame) {
        mLFrame.initialize();
        final MLFrame frame = mLFrame.getFrame(false, true);
        final ObjectDetectorOptionsParcel objectDetectorOptionsParcel = new ObjectDetectorOptionsParcel(this.options.getAnalyzerType() == 0 ? 2 : 1, this.options.isMultipleResultsAllowed(), this.options.isClassificationAllowed(), this.app.toBundle());
        return Tasks.call(new Callable<List<MLObject>>() { // from class: com.huawei.hms.mlsdk.objects.MLObjectAnalyzer.1
            @Override // java.util.concurrent.Callable
            public List<MLObject> call() throws Exception {
                List<ObjectDetectorParcel> listDetect = RemoteObjectDecoder.getInstance().detect(MLObjectAnalyzer.this.app.getAppContext(), MLObjectAnalyzer.this.app.toBundle(), frame, objectDetectorOptionsParcel);
                return listDetect != null ? MLObjectAnalyzer.convert(listDetect, objectDetectorOptionsParcel) : new ArrayList();
            }
        });
    }

    public void stop() throws IOException {
        RemoteObjectDecoder.getInstance().release(this.app.getAppContext());
    }
}
