package com.example.tt_ocr_scanner;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.example.tt_ocr_scanner.OCRActivity;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
public /* synthetic */ class OCRActivity$GoogleAnalyzer$analyze$1 extends FunctionReferenceImpl implements Function1<List<? extends Barcode>, Unit> {
    public OCRActivity$GoogleAnalyzer$analyze$1(Object obj) {
        super(1, obj, OCRActivity.GoogleAnalyzer.BarcodeProcessor.class, "processResult", "processResult(Ljava/util/List;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(List<? extends Barcode> list) {
        invoke2(list);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(List<? extends Barcode> p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((OCRActivity.GoogleAnalyzer.BarcodeProcessor) this.receiver).processResult(p0);
    }
}
