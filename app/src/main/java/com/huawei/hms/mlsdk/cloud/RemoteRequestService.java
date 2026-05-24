package com.huawei.hms.mlsdk.cloud;

import com.huawei.hms.network.httpclient.Submit;
import com.huawei.hms.network.restclient.anno.Body;
import com.huawei.hms.network.restclient.anno.HeaderMap;
import com.huawei.hms.network.restclient.anno.POST;
import com.huawei.hms.network.restclient.anno.Url;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public interface RemoteRequestService {
    public static final String RECOGNITION_DOCUMENT = "v1/image/recognition/ocr/document";
    public static final String RECOGNITION_HAND_WRITING = "v1/image/recognition/ocr/handwriting";
    public static final String RECOGNITION_LABEL = "/v1/image/recognition/label";
    public static final String RECOGNITION_LANDMARK = "v1/image/recognition/landmark";
    public static final String RECOGNITION_SNAP_SHOP = "v1/image/recognition/snapshop";
    public static final String RECOGNITION_TEXT = "v1/image/recognition/ocr/text";

    @POST
    Submit<String> detect(@Url String str, @HeaderMap Map<String, String> map, @Body String str2);
}
