package com.example.tt_ocr_scanner;

import android.animation.ValueAnimator;
import android.content.Intent;
import android.media.Image;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.camera.core.Camera;
import androidx.camera.core.CameraControl;
import androidx.camera.core.CameraSelector;
import androidx.camera.core.ImageAnalysis;
import androidx.camera.core.ImageProxy;
import androidx.camera.core.Preview;
import androidx.camera.core.ZoomState;
import androidx.camera.lifecycle.ProcessCameraProvider;
import androidx.camera.view.PreviewView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.media3.exoplayer.ExoPlayer;
import com.example.tt_ocr_scanner.OCRActivity;
import com.facebook.internal.NativeProtocol;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.mlkit.vision.barcode.BarcodeScanner;
import com.google.mlkit.vision.barcode.BarcodeScannerOptions;
import com.google.mlkit.vision.barcode.BarcodeScanning;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.google.mlkit.vision.common.InputImage;
import com.google.mlkit.vision.text.Text;
import com.google.mlkit.vision.text.TextRecognition;
import com.google.mlkit.vision.text.TextRecognizer;
import com.google.mlkit.vision.text.latin.TextRecognizerOptions;
import com.huawei.hms.ml.scan.HmsScan;
import com.huawei.hms.ml.scan.HmsScanAnalyzer;
import com.huawei.hms.ml.scan.HmsScanAnalyzerOptions;
import com.huawei.hms.mlsdk.common.MLFrame;
import com.huawei.hms.mlsdk.text.MLText;
import com.huawei.hms.mlsdk.text.MLTextAnalyzer;
import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import pub.devrel.easypermissions.AppSettingsDialog;
import pub.devrel.easypermissions.EasyPermissions;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0002%&B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0014J\b\u0010\u0013\u001a\u00020\u0010H\u0002J+\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\u001a\u001a\u00020\u001bH\u0016¢\u0006\u0002\u0010\u001cJ\b\u0010\u001d\u001a\u00020\u0010H\u0002J\u001e\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00162\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00190 H\u0016J\u001e\u0010!\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00162\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00190 H\u0016J\b\u0010\"\u001a\u00020\u0010H\u0002J\b\u0010#\u001a\u00020\u0010H\u0002J\b\u0010$\u001a\u00020\u0010H\u0014R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/example/tt_ocr_scanner/OCRActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "Lpub/devrel/easypermissions/EasyPermissions$PermissionCallbacks;", "<init>", "()V", "previewView", "Landroidx/camera/view/PreviewView;", "cameraExecutor", "Ljava/util/concurrent/ExecutorService;", "isGoogleAvailable", "", "mLaserView", "Landroid/view/View;", "isResultHandled", "Ljava/util/concurrent/atomic/AtomicBoolean;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "initListeners", "onRequestPermissionsResult", "requestCode", "", NativeProtocol.RESULT_ARGS_PERMISSIONS, "", "", "grantResults", "", "(I[Ljava/lang/String;[I)V", "checkCameraPermission", "onPermissionsGranted", "perms", "", "onPermissionsDenied", "startCamera", "startAnimation", "onDestroy", "GoogleAnalyzer", "HuaweiAnalyzer", "tt_ocr_scanner_release"}, k = 1, mv = {2, 1, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
public final class OCRActivity extends AppCompatActivity implements EasyPermissions.PermissionCallbacks {
    private ExecutorService cameraExecutor;
    private boolean isGoogleAvailable;
    private final AtomicBoolean isResultHandled = new AtomicBoolean(false);
    private View mLaserView;
    private PreviewView previewView;

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001:\u0002\u0011\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0017R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n0\tR\u00060\u0000R\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n0\fR\u00060\u0000R\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/example/tt_ocr_scanner/OCRActivity$GoogleAnalyzer;", "Landroidx/camera/core/ImageAnalysis$Analyzer;", "<init>", "(Lcom/example/tt_ocr_scanner/OCRActivity;)V", "textRecognizer", "Lcom/google/mlkit/vision/text/TextRecognizer;", "barcodeScanner", "Lcom/google/mlkit/vision/barcode/BarcodeScanner;", "textProcessor", "Lcom/example/tt_ocr_scanner/OCRActivity$GoogleAnalyzer$TextProcessor;", "Lcom/example/tt_ocr_scanner/OCRActivity;", "barcodeProcessor", "Lcom/example/tt_ocr_scanner/OCRActivity$GoogleAnalyzer$BarcodeProcessor;", "analyze", "", "imageProxy", "Landroidx/camera/core/ImageProxy;", "BarcodeProcessor", "TextProcessor", "tt_ocr_scanner_release"}, k = 1, mv = {2, 1, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    public final class GoogleAnalyzer implements ImageAnalysis.Analyzer {
        private final BarcodeProcessor barcodeProcessor;
        private final BarcodeScanner barcodeScanner;
        private final TextProcessor textProcessor;
        private final TextRecognizer textRecognizer;

        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¨\u0006\t"}, d2 = {"Lcom/example/tt_ocr_scanner/OCRActivity$GoogleAnalyzer$BarcodeProcessor;", "", "<init>", "(Lcom/example/tt_ocr_scanner/OCRActivity$GoogleAnalyzer;)V", "processResult", "", "barcodes", "", "Lcom/google/mlkit/vision/barcode/common/Barcode;", "tt_ocr_scanner_release"}, k = 1, mv = {2, 1, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        public final class BarcodeProcessor {
            public BarcodeProcessor() {
            }

            public final void processResult(List<? extends Barcode> barcodes) {
                Intrinsics.checkNotNullParameter(barcodes, "barcodes");
                if (OCRActivity.this.isResultHandled.get()) {
                    return;
                }
                OcrResultModel ocrResultModelValidateQrCode = null;
                if (!barcodes.isEmpty()) {
                    Iterator<? extends Barcode> it2 = barcodes.iterator();
                    while (it2.hasNext()) {
                        String displayValue = it2.next().getDisplayValue();
                        if (displayValue == null) {
                            displayValue = "";
                        }
                        String[] strArr = (String[]) new Regex(",").split(displayValue, 0).toArray(new String[0]);
                        ocrResultModelValidateQrCode = OcrResultModel.INSTANCE.validateQrCode(CollectionsKt.listOf(Arrays.copyOf(strArr, strArr.length)));
                    }
                }
                if (ocrResultModelValidateQrCode != null) {
                    Intent intent = new Intent();
                    intent.putExtra(Shared.ocrActivityResult, ocrResultModelValidateQrCode);
                    OCRActivity.this.setResult(-1, intent);
                    OCRActivity.this.finish();
                }
            }
        }

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/example/tt_ocr_scanner/OCRActivity$GoogleAnalyzer$TextProcessor;", "", "<init>", "(Lcom/example/tt_ocr_scanner/OCRActivity$GoogleAnalyzer;)V", "processResult", "", "visionText", "Lcom/google/mlkit/vision/text/Text;", "tt_ocr_scanner_release"}, k = 1, mv = {2, 1, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        public final class TextProcessor {
            public TextProcessor() {
            }

            public final void processResult(Text visionText) {
                Intrinsics.checkNotNullParameter(visionText, "visionText");
                if (OCRActivity.this.isResultHandled.get()) {
                    return;
                }
                Iterator<Text.TextBlock> it2 = visionText.getTextBlocks().iterator();
                String str = "";
                while (it2.hasNext()) {
                    Iterator<Text.Line> it3 = it2.next().getLines().iterator();
                    while (it3.hasNext()) {
                        String text = it3.next().getText();
                        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                        String strReplace = new Regex("\\s").replace(text, "");
                        if (Shared.INSTANCE.getPinCodeRegex().matches(strReplace)) {
                            str = strReplace;
                        }
                    }
                }
                if (str.length() > 0) {
                    Intent intent = new Intent();
                    intent.putExtra(Shared.ocrActivityResult, new OcrResultModel(str, Shared.scanTypeOcr));
                    OCRActivity.this.setResult(-1, intent);
                    OCRActivity.this.finish();
                }
            }
        }

        public GoogleAnalyzer() {
            TextRecognizer client = TextRecognition.getClient(TextRecognizerOptions.DEFAULT_OPTIONS);
            Intrinsics.checkNotNullExpressionValue(client, "getClient(...)");
            this.textRecognizer = client;
            BarcodeScanner client2 = BarcodeScanning.getClient(new BarcodeScannerOptions.Builder().setBarcodeFormats(256, 4096, 16).enableAllPotentialBarcodes().build());
            Intrinsics.checkNotNullExpressionValue(client2, "getClient(...)");
            this.barcodeScanner = client2;
            this.textProcessor = new TextProcessor();
            this.barcodeProcessor = new BarcodeProcessor();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void analyze$lambda$1(Exception e) {
            Intrinsics.checkNotNullParameter(e, "e");
            Log.e(Shared.TAG, "Google Barcode Scanning Failed", e);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void analyze$lambda$2(AtomicBoolean atomicBoolean, ImageProxy imageProxy, Task it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
            if (atomicBoolean.compareAndSet(false, true)) {
                return;
            }
            imageProxy.close();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void analyze$lambda$4(Exception e) {
            Intrinsics.checkNotNullParameter(e, "e");
            Log.e(Shared.TAG, "Google Text Recognition Failed", e);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void analyze$lambda$5(AtomicBoolean atomicBoolean, ImageProxy imageProxy, Task it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
            if (atomicBoolean.compareAndSet(false, true)) {
                return;
            }
            imageProxy.close();
        }

        @Override // androidx.camera.core.ImageAnalysis.Analyzer
        public void analyze(final ImageProxy imageProxy) {
            Intrinsics.checkNotNullParameter(imageProxy, "imageProxy");
            Image image = imageProxy.getImage();
            if (image == null || OCRActivity.this.isResultHandled.get()) {
                imageProxy.close();
                return;
            }
            InputImage inputImageFromMediaImage = InputImage.fromMediaImage(image, imageProxy.getImageInfo().getRotationDegrees());
            Intrinsics.checkNotNullExpressionValue(inputImageFromMediaImage, "fromMediaImage(...)");
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            Task<List<Barcode>> taskProcess = this.barcodeScanner.process(inputImageFromMediaImage);
            final OCRActivity$GoogleAnalyzer$analyze$1 oCRActivity$GoogleAnalyzer$analyze$1 = new OCRActivity$GoogleAnalyzer$analyze$1(this.barcodeProcessor);
            taskProcess.addOnSuccessListener(new OnSuccessListener() { // from class: com.example.tt_ocr_scanner.OCRActivity$GoogleAnalyzer$$ExternalSyntheticLambda0
                @Override // com.google.android.gms.tasks.OnSuccessListener
                public final void onSuccess(Object obj) {
                    oCRActivity$GoogleAnalyzer$analyze$1.invoke(obj);
                }
            }).addOnFailureListener(new OnFailureListener() { // from class: com.example.tt_ocr_scanner.OCRActivity$GoogleAnalyzer$$ExternalSyntheticLambda1
                @Override // com.google.android.gms.tasks.OnFailureListener
                public final void onFailure(Exception exc) {
                    OCRActivity.GoogleAnalyzer.analyze$lambda$1(exc);
                }
            }).addOnCompleteListener(new OnCompleteListener() { // from class: com.example.tt_ocr_scanner.OCRActivity$GoogleAnalyzer$$ExternalSyntheticLambda2
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task) {
                    OCRActivity.GoogleAnalyzer.analyze$lambda$2(atomicBoolean, imageProxy, task);
                }
            });
            if (OCRActivity.this.isResultHandled.get()) {
                if (atomicBoolean.compareAndSet(false, true)) {
                    return;
                }
                imageProxy.close();
            } else {
                Task<Text> taskProcess2 = this.textRecognizer.process(inputImageFromMediaImage);
                final OCRActivity$GoogleAnalyzer$analyze$4 oCRActivity$GoogleAnalyzer$analyze$4 = new OCRActivity$GoogleAnalyzer$analyze$4(this.textProcessor);
                Intrinsics.checkNotNull(taskProcess2.addOnSuccessListener(new OnSuccessListener() { // from class: com.example.tt_ocr_scanner.OCRActivity$GoogleAnalyzer$$ExternalSyntheticLambda3
                    @Override // com.google.android.gms.tasks.OnSuccessListener
                    public final void onSuccess(Object obj) {
                        oCRActivity$GoogleAnalyzer$analyze$4.invoke(obj);
                    }
                }).addOnFailureListener(new OnFailureListener() { // from class: com.example.tt_ocr_scanner.OCRActivity$GoogleAnalyzer$$ExternalSyntheticLambda4
                    @Override // com.google.android.gms.tasks.OnFailureListener
                    public final void onFailure(Exception exc) {
                        OCRActivity.GoogleAnalyzer.analyze$lambda$4(exc);
                    }
                }).addOnCompleteListener(new OnCompleteListener() { // from class: com.example.tt_ocr_scanner.OCRActivity$GoogleAnalyzer$$ExternalSyntheticLambda5
                    @Override // com.google.android.gms.tasks.OnCompleteListener
                    public final void onComplete(Task task) {
                        OCRActivity.GoogleAnalyzer.analyze$lambda$5(atomicBoolean, imageProxy, task);
                    }
                }));
            }
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0017R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/example/tt_ocr_scanner/OCRActivity$HuaweiAnalyzer;", "Landroidx/camera/core/ImageAnalysis$Analyzer;", "<init>", "(Lcom/example/tt_ocr_scanner/OCRActivity;)V", "hmsTextAnalyzer", "Lcom/huawei/hms/mlsdk/text/MLTextAnalyzer;", "hmsScanOptions", "Lcom/huawei/hms/ml/scan/HmsScanAnalyzerOptions;", "kotlin.jvm.PlatformType", "Lcom/huawei/hms/ml/scan/HmsScanAnalyzerOptions;", "hmsScanAnalyzer", "Lcom/huawei/hms/ml/scan/HmsScanAnalyzer;", "analyze", "", "imageProxy", "Landroidx/camera/core/ImageProxy;", "tt_ocr_scanner_release"}, k = 1, mv = {2, 1, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    public final class HuaweiAnalyzer implements ImageAnalysis.Analyzer {
        private final HmsScanAnalyzer hmsScanAnalyzer;
        private final HmsScanAnalyzerOptions hmsScanOptions;
        private final MLTextAnalyzer hmsTextAnalyzer;

        public HuaweiAnalyzer() {
            MLTextAnalyzer mLTextAnalyzerCreate = new MLTextAnalyzer.Factory(OCRActivity.this).create();
            Intrinsics.checkNotNullExpressionValue(mLTextAnalyzerCreate, "create(...)");
            this.hmsTextAnalyzer = mLTextAnalyzerCreate;
            HmsScanAnalyzerOptions hmsScanAnalyzerOptionsCreate = new HmsScanAnalyzerOptions.Creator().setHmsScanTypes(HmsScan.QRCODE_SCAN_TYPE, new int[0]).setPhotoMode(false).create();
            this.hmsScanOptions = hmsScanAnalyzerOptionsCreate;
            this.hmsScanAnalyzer = new HmsScanAnalyzer(hmsScanAnalyzerOptionsCreate);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void analyze$lambda$0(OCRActivity oCRActivity, List list) {
            if (oCRActivity.isResultHandled.get()) {
                return;
            }
            Intrinsics.checkNotNull(list);
            OcrResultModel ocrResultModelValidateQrCode = null;
            if (!list.isEmpty()) {
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    String str = ((HmsScan) it2.next()).originalValue;
                    if (str == null) {
                        str = "";
                    }
                    String[] strArr = (String[]) new Regex(",").split(str, 0).toArray(new String[0]);
                    ocrResultModelValidateQrCode = OcrResultModel.INSTANCE.validateQrCode(CollectionsKt.listOf(Arrays.copyOf(strArr, strArr.length)));
                }
            }
            if (ocrResultModelValidateQrCode != null) {
                Intent intent = new Intent();
                intent.putExtra(Shared.ocrActivityResult, ocrResultModelValidateQrCode);
                oCRActivity.setResult(-1, intent);
                oCRActivity.finish();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void analyze$lambda$2(AtomicBoolean atomicBoolean, ImageProxy imageProxy, com.huawei.hmf.tasks.Task task) {
            if (atomicBoolean.compareAndSet(false, true)) {
                return;
            }
            imageProxy.close();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void analyze$lambda$3(OCRActivity oCRActivity, MLText mLText) {
            if (oCRActivity.isResultHandled.get() || mLText == null) {
                return;
            }
            Iterator<MLText.Block> it2 = mLText.getBlocks().iterator();
            String str = "";
            while (it2.hasNext()) {
                Iterator<MLText.TextLine> it3 = it2.next().getContents().iterator();
                while (it3.hasNext()) {
                    String stringValue = it3.next().getStringValue();
                    Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
                    String strReplace = new Regex("\\s").replace(stringValue, "");
                    if (Shared.INSTANCE.getPinCodeRegex().matches(strReplace)) {
                        str = strReplace;
                    }
                }
            }
            if (str.length() > 0) {
                Intent intent = new Intent();
                intent.putExtra(Shared.ocrActivityResult, new OcrResultModel(str, Shared.scanTypeOcr));
                oCRActivity.setResult(-1, intent);
                oCRActivity.finish();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void analyze$lambda$5(AtomicBoolean atomicBoolean, ImageProxy imageProxy, com.huawei.hmf.tasks.Task task) {
            if (atomicBoolean.compareAndSet(false, true)) {
                return;
            }
            imageProxy.close();
        }

        @Override // androidx.camera.core.ImageAnalysis.Analyzer
        public void analyze(final ImageProxy imageProxy) {
            Intrinsics.checkNotNullParameter(imageProxy, "imageProxy");
            Image image = imageProxy.getImage();
            if (image == null || OCRActivity.this.isResultHandled.get()) {
                imageProxy.close();
                return;
            }
            MLFrame mLFrameFromMediaImage = MLFrame.fromMediaImage(image, imageProxy.getImageInfo().getRotationDegrees());
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            com.huawei.hmf.tasks.Task<List<HmsScan>> taskAnalyzInAsyn = this.hmsScanAnalyzer.analyzInAsyn(mLFrameFromMediaImage);
            final OCRActivity oCRActivity = OCRActivity.this;
            taskAnalyzInAsyn.addOnSuccessListener(new com.huawei.hmf.tasks.OnSuccessListener() { // from class: com.example.tt_ocr_scanner.OCRActivity$HuaweiAnalyzer$$ExternalSyntheticLambda0
                @Override // com.huawei.hmf.tasks.OnSuccessListener
                public final void onSuccess(Object obj) {
                    OCRActivity.HuaweiAnalyzer.analyze$lambda$0(oCRActivity, (List) obj);
                }
            }).addOnFailureListener(new com.huawei.hmf.tasks.OnFailureListener() { // from class: com.example.tt_ocr_scanner.OCRActivity$HuaweiAnalyzer$$ExternalSyntheticLambda1
                @Override // com.huawei.hmf.tasks.OnFailureListener
                public final void onFailure(Exception exc) {
                    Log.e(Shared.TAG, "Huawei Scan Failed", exc);
                }
            }).addOnCompleteListener(new com.huawei.hmf.tasks.OnCompleteListener() { // from class: com.example.tt_ocr_scanner.OCRActivity$HuaweiAnalyzer$$ExternalSyntheticLambda2
                @Override // com.huawei.hmf.tasks.OnCompleteListener
                public final void onComplete(com.huawei.hmf.tasks.Task task) {
                    OCRActivity.HuaweiAnalyzer.analyze$lambda$2(atomicBoolean, imageProxy, task);
                }
            });
            if (OCRActivity.this.isResultHandled.get()) {
                if (atomicBoolean.compareAndSet(false, true)) {
                    return;
                }
                imageProxy.close();
            } else {
                com.huawei.hmf.tasks.Task<MLText> taskAsyncAnalyseFrame = this.hmsTextAnalyzer.asyncAnalyseFrame(mLFrameFromMediaImage);
                final OCRActivity oCRActivity2 = OCRActivity.this;
                taskAsyncAnalyseFrame.addOnSuccessListener(new com.huawei.hmf.tasks.OnSuccessListener() { // from class: com.example.tt_ocr_scanner.OCRActivity$HuaweiAnalyzer$$ExternalSyntheticLambda3
                    @Override // com.huawei.hmf.tasks.OnSuccessListener
                    public final void onSuccess(Object obj) {
                        OCRActivity.HuaweiAnalyzer.analyze$lambda$3(oCRActivity2, (MLText) obj);
                    }
                }).addOnFailureListener(new com.huawei.hmf.tasks.OnFailureListener() { // from class: com.example.tt_ocr_scanner.OCRActivity$HuaweiAnalyzer$$ExternalSyntheticLambda4
                    @Override // com.huawei.hmf.tasks.OnFailureListener
                    public final void onFailure(Exception exc) {
                        Log.e(Shared.TAG, "Huawei Text Recognition Failed", exc);
                    }
                }).addOnCompleteListener(new com.huawei.hmf.tasks.OnCompleteListener() { // from class: com.example.tt_ocr_scanner.OCRActivity$HuaweiAnalyzer$$ExternalSyntheticLambda5
                    @Override // com.huawei.hmf.tasks.OnCompleteListener
                    public final void onComplete(com.huawei.hmf.tasks.Task task) {
                        OCRActivity.HuaweiAnalyzer.analyze$lambda$5(atomicBoolean, imageProxy, task);
                    }
                });
            }
        }
    }

    private final void checkCameraPermission() {
        String[] strArr = {"android.permission.CAMERA"};
        if (EasyPermissions.hasPermissions(this, (String[]) Arrays.copyOf(strArr, 1))) {
            onPermissionsGranted(Shared.REQUEST_CODE_PERMISSION_CAMERA, CollectionsKt.listOf(Arrays.copyOf(strArr, 1)));
        } else {
            EasyPermissions.requestPermissions(this, getString(R.string.rationale_camera), Shared.REQUEST_CODE_PERMISSION_CAMERA, (String[]) Arrays.copyOf(strArr, 1));
        }
    }

    private final void initListeners() {
        Button button = (Button) findViewById(R.id.close_btn);
        ImageView imageView = (ImageView) findViewById(R.id.close_img_btn);
        button.setOnClickListener(new View.OnClickListener() { // from class: com.example.tt_ocr_scanner.OCRActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OCRActivity.initListeners$lambda$0(this.f$0, view);
            }
        });
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.example.tt_ocr_scanner.OCRActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OCRActivity.initListeners$lambda$1(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initListeners$lambda$0(OCRActivity oCRActivity, View view) {
        oCRActivity.setResult(0);
        oCRActivity.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initListeners$lambda$1(OCRActivity oCRActivity, View view) {
        oCRActivity.setResult(0);
        oCRActivity.finish();
    }

    private final void startAnimation() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setRepeatMode(2);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.example.tt_ocr_scanner.OCRActivity$$ExternalSyntheticLambda3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                OCRActivity.startAnimation$lambda$5(this.f$0, valueAnimator);
            }
        });
        valueAnimatorOfFloat.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startAnimation$lambda$5(OCRActivity oCRActivity, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        View view = oCRActivity.mLaserView;
        Intrinsics.checkNotNull(view);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        layoutParams2.verticalBias = ((Float) animatedValue).floatValue();
        View view2 = oCRActivity.mLaserView;
        Intrinsics.checkNotNull(view2);
        view2.setLayoutParams(layoutParams2);
    }

    private final void startCamera() {
        final ListenableFuture<ProcessCameraProvider> companion = ProcessCameraProvider.INSTANCE.getInstance(this);
        companion.addListener(new Runnable() { // from class: com.example.tt_ocr_scanner.OCRActivity$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                OCRActivity.startCamera$lambda$4(companion, this);
            }
        }, ContextCompat.getMainExecutor(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void startCamera$lambda$4(ListenableFuture listenableFuture, OCRActivity oCRActivity) {
        float f;
        try {
            ProcessCameraProvider processCameraProvider = (ProcessCameraProvider) listenableFuture.get();
            ImageAnalysis.Builder targetAspectRatio = new ImageAnalysis.Builder().setBackpressureStrategy(0).setTargetAspectRatio(1);
            PreviewView previewView = oCRActivity.previewView;
            PreviewView previewView2 = null;
            if (previewView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("previewView");
                previewView = null;
            }
            ImageAnalysis imageAnalysisBuild = targetAspectRatio.setTargetRotation(previewView.getDisplay().getRotation()).build();
            ExecutorService executorService = oCRActivity.cameraExecutor;
            if (executorService == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cameraExecutor");
                executorService = null;
            }
            imageAnalysisBuild.setAnalyzer(executorService, oCRActivity.isGoogleAvailable ? oCRActivity.new GoogleAnalyzer() : oCRActivity.new HuaweiAnalyzer());
            Intrinsics.checkNotNullExpressionValue(imageAnalysisBuild, "also(...)");
            Preview.Builder targetAspectRatio2 = new Preview.Builder().setTargetAspectRatio(1);
            PreviewView previewView3 = oCRActivity.previewView;
            if (previewView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("previewView");
                previewView3 = null;
            }
            Preview previewBuild = targetAspectRatio2.setTargetRotation(previewView3.getDisplay().getRotation()).build();
            PreviewView previewView4 = oCRActivity.previewView;
            if (previewView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("previewView");
            } else {
                previewView2 = previewView4;
            }
            previewBuild.setSurfaceProvider(previewView2.getSurfaceProvider());
            Intrinsics.checkNotNullExpressionValue(previewBuild, "also(...)");
            CameraSelector DEFAULT_BACK_CAMERA = CameraSelector.DEFAULT_BACK_CAMERA;
            Intrinsics.checkNotNullExpressionValue(DEFAULT_BACK_CAMERA, "DEFAULT_BACK_CAMERA");
            processCameraProvider.unbindAll();
            Camera cameraBindToLifecycle = processCameraProvider.bindToLifecycle(oCRActivity, DEFAULT_BACK_CAMERA, previewBuild, imageAnalysisBuild);
            CameraControl cameraControl = cameraBindToLifecycle.getCameraControl();
            Intrinsics.checkNotNullExpressionValue(cameraControl, "getCameraControl(...)");
            ZoomState value = cameraBindToLifecycle.getCameraInfo().getZoomState().getValue();
            float maxZoomRatio = value != null ? value.getMaxZoomRatio() : 1.0f;
            float f2 = 3.0f;
            if (maxZoomRatio < 3.0f) {
                f2 = 2.0f;
                f = maxZoomRatio >= 2.0f ? f2 : 1.0f;
            }
            Intrinsics.checkNotNull(cameraControl.setZoomRatio(f));
        } catch (Exception e) {
            Log.e(Shared.TAG, "Use case binding failed", e);
            Toast.makeText(oCRActivity, "Failed to start camera.", 0).show();
            oCRActivity.finish();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ocr);
        this.previewView = (PreviewView) findViewById(R.id.surfaceView);
        this.mLaserView = findViewById(R.id.laser_view);
        this.cameraExecutor = Executors.newSingleThreadExecutor();
        boolean z = false;
        try {
            if (GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(this) == 0) {
                z = true;
            }
        } catch (Exception e) {
            Log.e(Shared.TAG, "Error checking Google Play Services availability", e);
        }
        this.isGoogleAvailable = z;
        initListeners();
        checkCameraPermission();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ExecutorService executorService = this.cameraExecutor;
        if (executorService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cameraExecutor");
            executorService = null;
        }
        executorService.shutdown();
    }

    @Override // pub.devrel.easypermissions.EasyPermissions.PermissionCallbacks
    public void onPermissionsDenied(int requestCode, List<String> perms) {
        Intrinsics.checkNotNullParameter(perms, "perms");
        if (requestCode == 1986) {
            if (EasyPermissions.somePermissionPermanentlyDenied(this, perms)) {
                new AppSettingsDialog.Builder(this).build().show();
            } else {
                setResult(0);
                finish();
            }
        }
    }

    @Override // pub.devrel.easypermissions.EasyPermissions.PermissionCallbacks
    public void onPermissionsGranted(int requestCode, List<String> perms) {
        Intrinsics.checkNotNullParameter(perms, "perms");
        if (ContextCompat.checkSelfPermission(this, "android.permission.CAMERA") != 0) {
            return;
        }
        try {
            startAnimation();
            startCamera();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        EasyPermissions.onRequestPermissionsResult(requestCode, permissions, grantResults, this);
    }
}
