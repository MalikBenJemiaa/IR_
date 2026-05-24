package com.example.tt_ocr_scanner;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.example.tt_ocr_scanner.OCRActivity;
import com.google.mlkit.vision.text.Text;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
public /* synthetic */ class OCRActivity$GoogleAnalyzer$analyze$4 extends FunctionReferenceImpl implements Function1<Text, Unit> {
    public OCRActivity$GoogleAnalyzer$analyze$4(Object obj) {
        super(1, obj, OCRActivity.GoogleAnalyzer.TextProcessor.class, "processResult", "processResult(Lcom/google/mlkit/vision/text/Text;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Text text) {
        invoke2(text);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Text p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((OCRActivity.GoogleAnalyzer.TextProcessor) this.receiver).processResult(p0);
    }
}
