package com.fluttercandies.flutter_image_compress.handle.common;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.fluttercandies.flutter_image_compress.exif.ExifKeeper;
import com.fluttercandies.flutter_image_compress.ext.BitmapCompressExtKt;
import com.fluttercandies.flutter_image_compress.handle.FormatHandler;
import com.fluttercandies.flutter_image_compress.logger.LogExtKt;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CommonHandler.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005JP\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0003H\u0016J:\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u00032\b\b\u0002\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u0003H\u0002JX\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00032\u0006\u0010!\u001a\u00020\u0003H\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/fluttercandies/flutter_image_compress/handle/common/CommonHandler;", "Lcom/fluttercandies/flutter_image_compress/handle/FormatHandler;", "type", "", "<init>", "(I)V", "getType", "()I", "typeName", "", "getTypeName", "()Ljava/lang/String;", "bitmapFormat", "Landroid/graphics/Bitmap$CompressFormat;", "handleByteArray", "", "context", "Landroid/content/Context;", "byteArray", "", "outputStream", "Ljava/io/OutputStream;", "minWidth", "minHeight", "quality", "rotate", "keepExif", "", "inSampleSize", "compress", "arr", "handleFile", "path", "numberOfRetries", "flutter_image_compress_common_release"}, k = 1, mv = {2, 1, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
public final class CommonHandler implements FormatHandler {
    private final Bitmap.CompressFormat bitmapFormat;
    private final int type;
    private final String typeName;

    public CommonHandler(int i) {
        String str;
        Bitmap.CompressFormat compressFormat;
        this.type = i;
        int type = getType();
        if (type == 1) {
            str = "png";
        } else if (type == 3) {
            str = "webp";
        } else {
            str = "jpeg";
        }
        this.typeName = str;
        int type2 = getType();
        if (type2 == 1) {
            compressFormat = Bitmap.CompressFormat.PNG;
        } else if (type2 == 3) {
            compressFormat = Bitmap.CompressFormat.WEBP;
        } else {
            compressFormat = Bitmap.CompressFormat.JPEG;
        }
        this.bitmapFormat = compressFormat;
    }

    @Override // com.fluttercandies.flutter_image_compress.handle.FormatHandler
    public int getType() {
        return this.type;
    }

    @Override // com.fluttercandies.flutter_image_compress.handle.FormatHandler
    public String getTypeName() {
        return this.typeName;
    }

    @Override // com.fluttercandies.flutter_image_compress.handle.FormatHandler
    public void handleByteArray(Context context, byte[] byteArray, OutputStream outputStream, int minWidth, int minHeight, int quality, int rotate, boolean keepExif, int inSampleSize) throws IOException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(byteArray, "byteArray");
        Intrinsics.checkNotNullParameter(outputStream, "outputStream");
        byte[] bArrCompress = compress(byteArray, minWidth, minHeight, quality, rotate, inSampleSize);
        if (keepExif && this.bitmapFormat == Bitmap.CompressFormat.JPEG) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byteArrayOutputStream.write(bArrCompress);
            outputStream.write(new ExifKeeper(byteArray).writeToOutputStream(context, byteArrayOutputStream).toByteArray());
            return;
        }
        outputStream.write(bArrCompress);
    }

    static /* synthetic */ byte[] compress$default(CommonHandler commonHandler, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, Object obj) {
        if ((i6 & 16) != 0) {
            i4 = 0;
        }
        return commonHandler.compress(bArr, i, i2, i3, i4, i5);
    }

    private final byte[] compress(byte[] arr, int minWidth, int minHeight, int quality, int rotate, int inSampleSize) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = false;
        options.inPreferredConfig = Bitmap.Config.RGB_565;
        options.inSampleSize = inSampleSize;
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(arr, 0, arr.length, options);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        float width = bitmapDecodeByteArray.getWidth();
        float height = bitmapDecodeByteArray.getHeight();
        LogExtKt.log("src width = " + width);
        LogExtKt.log("src height = " + height);
        Intrinsics.checkNotNull(bitmapDecodeByteArray);
        float fCalcScale = BitmapCompressExtKt.calcScale(bitmapDecodeByteArray, minWidth, minHeight);
        LogExtKt.log("scale = " + fCalcScale);
        float f = width / fCalcScale;
        float f2 = height / fCalcScale;
        LogExtKt.log("dst width = " + f);
        LogExtKt.log("dst height = " + f2);
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDecodeByteArray, (int) f, (int) f2, true);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateScaledBitmap, "createScaledBitmap(...)");
        BitmapCompressExtKt.rotate(bitmapCreateScaledBitmap, rotate).compress(this.bitmapFormat, quality, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        return byteArray;
    }

    @Override // com.fluttercandies.flutter_image_compress.handle.FormatHandler
    public void handleFile(Context context, String path, OutputStream outputStream, int minWidth, int minHeight, int quality, int rotate, boolean keepExif, int inSampleSize, int numberOfRetries) throws IOException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(outputStream, "outputStream");
        if (numberOfRetries <= 0) {
            return;
        }
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = false;
            options.inPreferredConfig = Bitmap.Config.RGB_565;
            options.inSampleSize = inSampleSize;
            Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(path, options);
            Intrinsics.checkNotNull(bitmapDecodeFile);
            byte[] bArrCompress = BitmapCompressExtKt.compress(bitmapDecodeFile, minWidth, minHeight, quality, rotate, getType());
            if (keepExif && this.bitmapFormat == Bitmap.CompressFormat.JPEG) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byteArrayOutputStream.write(bArrCompress);
                outputStream.write(new ExifKeeper(path).writeToOutputStream(context, byteArrayOutputStream).toByteArray());
                return;
            }
            outputStream.write(bArrCompress);
        } catch (OutOfMemoryError unused) {
            System.gc();
            handleFile(context, path, outputStream, minWidth, minHeight, quality, rotate, keepExif, inSampleSize * 2, numberOfRetries - 1);
        }
    }
}
