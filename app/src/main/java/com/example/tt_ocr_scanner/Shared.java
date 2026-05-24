package com.example.tt_ocr_scanner;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.text.Regex;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/example/tt_ocr_scanner/Shared;", "", "<init>", "()V", "REQUEST_CODE_PERMISSION_CAMERA", "", "pinCodeRegex", "Lkotlin/text/Regex;", "getPinCodeRegex", "()Lkotlin/text/Regex;", "scanTypeQRCode", "", Shared.ocrActivityResult, "scanTypeOcr", "activityRequestCode", "TAG", "tt_ocr_scanner_release"}, k = 1, mv = {2, 1, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
public final class Shared {
    public static final int REQUEST_CODE_PERMISSION_CAMERA = 1986;
    public static final String TAG = "OCRActivity";
    public static final int activityRequestCode = 666;
    public static final String ocrActivityResult = "ocrActivityResult";
    public static final String scanTypeOcr = "OCR";
    public static final String scanTypeQRCode = "QrCode";
    public static final Shared INSTANCE = new Shared();
    private static final Regex pinCodeRegex = new Regex("^[0-9]{14,}$");

    private Shared() {
    }

    public final Regex getPinCodeRegex() {
        return pinCodeRegex;
    }
}
