package com.example.tt_ocr_scanner;

import android.nfc.FormatException;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tekartik.sqflite.Constant;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u001d\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\t\b\u0012¢\u0006\u0004\b\u0005\u0010\u0007J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u0003J&\u0010\u000b\u001a\"\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00030\fj\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003`\rR\u0010\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/example/tt_ocr_scanner/OcrResultModel;", "Ljava/io/Serializable;", Constant.PARAM_ERROR_CODE, "", "scanType", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "()V", "pinCode", "setPinCode", "", "toHashMap", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "Companion", "tt_ocr_scanner_release"}, k = 1, mv = {2, 1, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
public final class OcrResultModel implements Serializable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private String pinCode;
    private String scanType;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¨\u0006\t"}, d2 = {"Lcom/example/tt_ocr_scanner/OcrResultModel$Companion;", "", "<init>", "()V", "validateQrCode", "Lcom/example/tt_ocr_scanner/OcrResultModel;", "attrs", "", "", "tt_ocr_scanner_release"}, k = 1, mv = {2, 1, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final OcrResultModel validateQrCode(List<String> attrs) {
            Intrinsics.checkNotNullParameter(attrs, "attrs");
            OcrResultModel ocrResultModel = new OcrResultModel(null);
            if (!ocrResultModel.setPinCode(attrs.get(0))) {
                return null;
            }
            ocrResultModel.scanType = Shared.scanTypeQRCode;
            return ocrResultModel;
        }

        private Companion() {
        }
    }

    public /* synthetic */ OcrResultModel(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final boolean setPinCode(String pinCode) {
        Intrinsics.checkNotNullParameter(pinCode, "pinCode");
        if (!Pattern.matches(String.valueOf(Shared.INSTANCE.getPinCodeRegex()), pinCode)) {
            return false;
        }
        this.pinCode = pinCode;
        return true;
    }

    public final HashMap<String, String> toHashMap() {
        HashMap<String, String> map = new HashMap<>();
        try {
            map.put("pinCode", this.pinCode);
            map.put("scanType", this.scanType);
            return map;
        } catch (FormatException e) {
            e.printStackTrace();
            return map;
        }
    }

    public OcrResultModel(String str, String str2) {
        this.pinCode = str;
        this.scanType = str2;
    }

    private OcrResultModel() {
    }
}
