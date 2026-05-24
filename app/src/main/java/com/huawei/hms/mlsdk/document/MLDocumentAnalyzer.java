package com.huawei.hms.mlsdk.document;

import android.graphics.Bitmap;
import android.util.Base64;
import com.google.gson.Gson;
import com.huawei.hmf.tasks.Task;
import com.huawei.hmf.tasks.Tasks;
import com.huawei.hms.ml.common.utils.ImageConvertUtils;
import com.huawei.hms.ml.common.utils.SmartLog;
import com.huawei.hms.ml.grs.GrsRegionUtils;
import com.huawei.hms.ml.grs.GrsUtils;
import com.huawei.hms.mlsdk.cloud.RemoteRequestService;
import com.huawei.hms.mlsdk.common.AppSettingHolder;
import com.huawei.hms.mlsdk.common.MLApplication;
import com.huawei.hms.mlsdk.common.MLException;
import com.huawei.hms.mlsdk.common.MLFrame;
import com.huawei.hms.mlsdk.document.internal.client.bo.Document;
import com.huawei.hms.mlsdk.document.internal.client.bo.RemoteOcrDocumentResponse;
import com.huawei.hms.mlsdk.internal.client.rest.d;
import com.huawei.hms.mlsdk.internal.client.rest.e;
import com.huawei.hms.network.httpclient.Response;
import com.huawei.hms.network.httpclient.Submit;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes4.dex */
public class MLDocumentAnalyzer implements Closeable {
    private static final String TAG = "MLCloudDocumentAnalyzer";
    private static Map<AppSettingHolder<MLDocumentSetting>, MLDocumentAnalyzer> appSettingAnalyzerMap = new HashMap();
    private MLApplication app;
    private Submit<String> currentCall;
    private MLDocumentSetting setting;

    private MLDocumentAnalyzer(MLApplication mLApplication, MLDocumentSetting mLDocumentSetting) {
        this.app = mLApplication;
        this.setting = mLDocumentSetting;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float calculateScale(Bitmap bitmap) {
        float fMin = (Math.min(bitmap.getWidth(), bitmap.getHeight()) * 1.0f) / 1080.0f;
        if (fMin < 1.0f) {
            return 1.0f;
        }
        return fMin;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0020 A[Catch: all -> 0x002c, TRY_LEAVE, TryCatch #0 {, blocks: (B:5:0x0005, B:6:0x000e, B:8:0x0020), top: B:14:0x0005 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static synchronized com.huawei.hms.mlsdk.document.MLDocumentAnalyzer create(com.huawei.hms.mlsdk.common.MLApplication r3, com.huawei.hms.mlsdk.document.MLDocumentSetting r4) {
        /*
            java.lang.Class<com.huawei.hms.mlsdk.document.MLDocumentAnalyzer> r0 = com.huawei.hms.mlsdk.document.MLDocumentAnalyzer.class
            monitor-enter(r0)
            if (r4 != 0) goto Le
            com.huawei.hms.mlsdk.document.MLDocumentSetting$Factory r4 = new com.huawei.hms.mlsdk.document.MLDocumentSetting$Factory     // Catch: java.lang.Throwable -> L2c
            r4.<init>()     // Catch: java.lang.Throwable -> L2c
            com.huawei.hms.mlsdk.document.MLDocumentSetting r4 = r4.create()     // Catch: java.lang.Throwable -> L2c
        Le:
            java.lang.String r1 = r3.getUniqueKey()     // Catch: java.lang.Throwable -> L2c
            com.huawei.hms.mlsdk.common.AppSettingHolder r1 = com.huawei.hms.mlsdk.common.AppSettingHolder.create(r1, r4)     // Catch: java.lang.Throwable -> L2c
            java.util.Map<com.huawei.hms.mlsdk.common.AppSettingHolder<com.huawei.hms.mlsdk.document.MLDocumentSetting>, com.huawei.hms.mlsdk.document.MLDocumentAnalyzer> r2 = com.huawei.hms.mlsdk.document.MLDocumentAnalyzer.appSettingAnalyzerMap     // Catch: java.lang.Throwable -> L2c
            java.lang.Object r2 = r2.get(r1)     // Catch: java.lang.Throwable -> L2c
            com.huawei.hms.mlsdk.document.MLDocumentAnalyzer r2 = (com.huawei.hms.mlsdk.document.MLDocumentAnalyzer) r2     // Catch: java.lang.Throwable -> L2c
            if (r2 != 0) goto L2a
            com.huawei.hms.mlsdk.document.MLDocumentAnalyzer r2 = new com.huawei.hms.mlsdk.document.MLDocumentAnalyzer     // Catch: java.lang.Throwable -> L2c
            r2.<init>(r3, r4)     // Catch: java.lang.Throwable -> L2c
            java.util.Map<com.huawei.hms.mlsdk.common.AppSettingHolder<com.huawei.hms.mlsdk.document.MLDocumentSetting>, com.huawei.hms.mlsdk.document.MLDocumentAnalyzer> r3 = com.huawei.hms.mlsdk.document.MLDocumentAnalyzer.appSettingAnalyzerMap     // Catch: java.lang.Throwable -> L2c
            r3.put(r1, r2)     // Catch: java.lang.Throwable -> L2c
        L2a:
            monitor-exit(r0)
            return r2
        L2c:
            r3 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2c
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.mlsdk.document.MLDocumentAnalyzer.create(com.huawei.hms.mlsdk.common.MLApplication, com.huawei.hms.mlsdk.document.MLDocumentSetting):com.huawei.hms.mlsdk.document.MLDocumentAnalyzer");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public MLDocument handleResult(Response<String> response, float f) throws Exception {
        new MLDocument("", new ArrayList());
        if (!response.isSuccessful()) {
            throw new MLException("Get cloud response failed.", 2);
        }
        RemoteOcrDocumentResponse remoteOcrDocumentResponse = (RemoteOcrDocumentResponse) new Gson().fromJson(response.getBody(), RemoteOcrDocumentResponse.class);
        if (remoteOcrDocumentResponse == null) {
            throw new MLException("Cloud service return the empty result.", 2);
        }
        if ("0".equals(remoteOcrDocumentResponse.getRetCode())) {
            List<Document> docs = remoteOcrDocumentResponse.getDocs();
            if (docs == null || docs.size() == 0) {
                throw new MLException("Cloud service return the empty result.", 2);
            }
            return MLDocument.createDocument(docs, f);
        }
        if ("2001".equals(remoteOcrDocumentResponse.getRetCode())) {
            throw new MLException("Identity authentication required.", 15);
        }
        if ("2002".equals(remoteOcrDocumentResponse.getRetCode())) {
            throw new MLException("Incorrect parameter. This exception is irrelevant to services.", 5);
        }
        if ("2005".equals(remoteOcrDocumentResponse.getRetCode())) {
            throw new MLException("Picture is not recognized.", 2);
        }
        if ("4005".equals(remoteOcrDocumentResponse.getRetCode())) {
            throw new MLException("The project has been out of credit and grace period is over.", 9);
        }
        if ("4006".equals(remoteOcrDocumentResponse.getRetCode())) {
            throw new MLException("Please subscribe package first on https://developer.huawei.com.", 9);
        }
        if ("4007".equals(remoteOcrDocumentResponse.getRetCode())) {
            throw new MLException("The free quota has been used up,please upgrade package on https://developer.huawei.com.", 9);
        }
        throw new MLException("Internal error.", 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isHeaderInvalidate(Map<String, String> map) {
        String str = map.get("appId");
        if (str == null || str.isEmpty()) {
            SmartLog.e(TAG, "header app_id is empty");
            return true;
        }
        if (map.get("Authorization").replace("Bearer ", "").isEmpty()) {
            SmartLog.e(TAG, "header file api_key is empty");
            return true;
        }
        String str2 = map.get("X-Package-Name");
        if (str2 != null && !str2.isEmpty()) {
            return false;
        }
        SmartLog.e(TAG, "header file package_name is empty");
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String packageParams(String str, MLDocumentSetting mLDocumentSetting) {
        return String.format(Locale.ENGLISH, "{\"imgBase64\":\"%s\",\"coordsType\":\"%s\",\"languages\":%s}", str, mLDocumentSetting.getBorderType(), new Gson().toJson(mLDocumentSetting.getLanguageList()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Bitmap resizeImage(Bitmap bitmap, float f) {
        return Bitmap.createScaledBitmap(bitmap, (int) (bitmap.getWidth() / f), (int) (bitmap.getHeight() / f), true);
    }

    public Task<MLDocument> asyncAnalyseFrame(final MLFrame mLFrame) {
        return Tasks.callInBackground(new Callable<MLDocument>() { // from class: com.huawei.hms.mlsdk.document.MLDocumentAnalyzer.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public MLDocument call() throws Exception {
                String certFingerprint;
                if (MLDocumentAnalyzer.this.setting.isEnableFingerprintVerification() && ((certFingerprint = MLDocumentAnalyzer.this.app.getAppSetting().getCertFingerprint()) == null || certFingerprint.isEmpty())) {
                    throw new MLException("Failed to detect document.", 2);
                }
                String grsCountryCode = GrsRegionUtils.getGrsCountryCode();
                SmartLog.i(MLDocumentAnalyzer.TAG, "GRS countryCode is " + grsCountryCode);
                List<String> listAddHttpsHeaders = GrsUtils.addHttpsHeaders(grsCountryCode != null ? GrsUtils.getVisionSearchUrls(GrsUtils.initGrsVisionSearchClientWithCountry(MLApplication.getInstance().getAppContext(), grsCountryCode)) : GrsUtils.getUrls(MLApplication.getInstance().getAppContext(), false));
                if (listAddHttpsHeaders == null || listAddHttpsHeaders.isEmpty()) {
                    throw new MLException("UrlList is empty, failed to detect document.", 2);
                }
                Map<String, String> mapA = new e.b().a().a();
                if (MLDocumentAnalyzer.this.isHeaderInvalidate(mapA)) {
                    throw new MLException("Header param error, fail to detect document.", 2);
                }
                float fCalculateScale = MLDocumentAnalyzer.this.calculateScale(mLFrame.readBitmap());
                String strEncodeToString = Base64.encodeToString(ImageConvertUtils.bitmap2Jpeg(MLDocumentAnalyzer.this.resizeImage(mLFrame.readBitmap(), fCalculateScale), 90), 2);
                MLDocumentAnalyzer mLDocumentAnalyzer = MLDocumentAnalyzer.this;
                return MLDocumentAnalyzer.this.handleResult(d.a().a(listAddHttpsHeaders, RemoteRequestService.class, RemoteRequestService.RECOGNITION_DOCUMENT, mapA, mLDocumentAnalyzer.packageParams(strEncodeToString, mLDocumentAnalyzer.setting), MLDocumentAnalyzer.TAG), fCalculateScale);
            }
        });
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        stop();
    }

    public void stop() throws IOException {
        Submit<String> submit = this.currentCall;
        if (submit == null || submit.isCanceled() || !this.currentCall.isExecuted()) {
            return;
        }
        this.currentCall.cancel();
        this.currentCall = null;
    }
}
