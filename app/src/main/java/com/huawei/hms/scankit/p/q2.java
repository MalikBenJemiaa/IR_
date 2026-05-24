package com.huawei.hms.scankit.p;

import androidx.appcompat.app.AppCompatDelegate;
import androidx.media3.extractor.metadata.dvbsi.AppInfoTableDecoder;
import androidx.media3.extractor.ts.PsExtractor;
import androidx.media3.extractor.ts.TsExtractor;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.facebook.internal.FacebookRequestErrorClassification;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.mlkit.common.MlKitException;

/* JADX INFO: compiled from: ErrorCorrection.java */
/* JADX INFO: loaded from: classes4.dex */
public final class q2 {
    private static final int[] a = {5, 7, 10, 11, 12, 14, 18, 20, 24, 28, 36, 42, 48, 56, 62, 68};
    private static final int[][] b = {new int[]{228, 48, 15, 111, 62}, new int[]{23, 68, 144, TsExtractor.TS_STREAM_TYPE_SPLICE_INFO, PsExtractor.VIDEO_STREAM_MASK, 92, 254}, new int[]{28, 24, 185, 166, 223, 248, AppInfoTableDecoder.APPLICATION_INFORMATION_TABLE_ID, 255, 110, 61}, new int[]{175, TsExtractor.TS_STREAM_TYPE_DTS, MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR, 12, 194, 168, 39, 245, 60, 97, 120}, new int[]{41, 153, 158, 91, 61, 42, 142, 213, 97, 178, 100, 242}, new int[]{156, 97, PsExtractor.AUDIO_STREAM, 252, 95, 9, 157, 119, TsExtractor.TS_STREAM_TYPE_DTS, 45, 18, 186, 83, 185}, new int[]{83, 195, 100, 39, TsExtractor.TS_PACKET_SIZE, 75, 66, 61, 241, 213, AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY, TsExtractor.TS_STREAM_TYPE_AC3, 94, 254, 225, 48, 90, TsExtractor.TS_PACKET_SIZE}, new int[]{15, 195, 244, 9, 233, 71, 168, 2, TsExtractor.TS_PACKET_SIZE, 160, 153, 145, 253, 79, AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, 82, 27, 174, 186, TsExtractor.TS_STREAM_TYPE_AC4}, new int[]{52, FacebookRequestErrorClassification.EC_INVALID_TOKEN, 88, MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR, AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY, 39, 176, 21, 155, 197, 251, 223, 155, 21, 5, TsExtractor.TS_STREAM_TYPE_AC4, 254, 124, 12, 181, 184, 96, 50, 193}, new int[]{211, 231, 43, 97, 71, 96, 103, 174, 37, 151, 170, 53, 75, 34, 249, 121, 17, TsExtractor.TS_STREAM_TYPE_DTS, 110, 213, 141, TsExtractor.TS_STREAM_TYPE_DTS_HD, 120, 151, 233, 168, 93, 255}, new int[]{245, 127, 242, 218, TsExtractor.TS_STREAM_TYPE_HDMV_DTS, ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION, 162, 181, 102, 120, 84, 179, 220, 251, 80, 182, 229, 18, 2, 4, 68, 33, 101, 137, 95, 119, ModuleDescriptor.MODULE_VERSION, 44, 175, 184, 59, 25, 225, 98, 81, 112}, new int[]{77, 193, 137, 31, 19, 38, 22, 153, 247, 105, 122, 2, 245, 133, 242, 8, 175, 95, 100, 9, 167, 105, 214, 111, 57, 121, 21, 1, 253, 57, 54, 101, 248, MlKitException.CODE_SCANNER_CAMERA_PERMISSION_NOT_GRANTED, 69, 50, com.huawei.hms.network.embedded.c1.s, 177, 226, 5, 9, 5}, new int[]{245, 132, TsExtractor.TS_STREAM_TYPE_AC4, 223, 96, 32, 117, 22, 238, 133, 238, 231, MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR, TsExtractor.TS_PACKET_SIZE, 237, 87, 191, 106, 16, 147, 118, 23, 37, 90, 170, MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR, 131, 88, 120, 100, 66, TsExtractor.TS_STREAM_TYPE_DTS, 186, PsExtractor.VIDEO_STREAM_MASK, 82, 44, 176, 87, 187, 147, 160, 175, 69, 213, 92, 253, 225, 19}, new int[]{175, 9, 223, 238, 12, 17, 220, 208, 100, 29, 175, 170, 230, PsExtractor.AUDIO_STREAM, 215, 235, com.huawei.hms.network.embedded.c1.s, 159, 36, 223, 38, 200, 132, 54, 228, 146, 218, 234, 117, MlKitException.CODE_SCANNER_APP_NAME_UNAVAILABLE, 29, 232, 144, 238, 22, com.huawei.hms.network.embedded.c1.s, MlKitException.CODE_SCANNER_CANCELLED, 117, 62, MlKitException.CODE_SCANNER_GOOGLE_PLAY_SERVICES_VERSION_TOO_OLD, 164, 13, 137, 245, 127, 67, 247, 28, 155, 43, MlKitException.CODE_SCANNER_APP_NAME_UNAVAILABLE, 107, 233, 53, 143, 46}, new int[]{242, 93, 169, 50, 144, 210, 39, 118, MlKitException.CODE_SCANNER_CAMERA_PERMISSION_NOT_GRANTED, TsExtractor.TS_PACKET_SIZE, MlKitException.CODE_SCANNER_CANCELLED, PsExtractor.PRIVATE_STREAM_1, 143, AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, 196, 37, 185, 112, TsExtractor.TS_STREAM_TYPE_SPLICE_INFO, 230, 245, 63, 197, FacebookRequestErrorClassification.EC_INVALID_TOKEN, ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION, 106, 185, 221, 175, 64, 114, 71, 161, 44, 147, 6, 27, 218, 51, 63, 87, 10, 40, TsExtractor.TS_STREAM_TYPE_HDMV_DTS, TsExtractor.TS_PACKET_SIZE, 17, 163, 31, 176, 170, 4, 107, 232, 7, 94, 166, 224, 124, 86, 47, 11, 204}, new int[]{220, 228, 173, 89, 251, 149, 159, 56, 89, 33, 147, 244, 154, 36, 73, 127, 213, TsExtractor.TS_STREAM_TYPE_DTS_HD, 248, 180, 234, 197, 158, 177, 68, 122, 93, 213, 15, 160, 227, 236, 66, TsExtractor.TS_STREAM_TYPE_DTS_UHD, 153, 185, MlKitException.CODE_SCANNER_CAMERA_PERMISSION_NOT_GRANTED, 167, 179, 25, 220, 232, 96, 210, 231, TsExtractor.TS_STREAM_TYPE_DTS_HD, 223, 239, 181, 241, 59, 52, TsExtractor.TS_STREAM_TYPE_AC4, 25, 49, 232, 211, PsExtractor.PRIVATE_STREAM_1, 64, 54, AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, 153, 132, 63, 96, 103, 82, 186}};
    private static final int[] c = new int[256];
    private static final int[] d = new int[255];

    static {
        int i = 1;
        for (int i2 = 0; i2 < 255; i2++) {
            int[] iArr = d;
            if (c7.a(iArr, i2)) {
                iArr[i2] = i;
            }
            int[] iArr2 = c;
            if (c7.a(iArr2, i)) {
                iArr2[i] = i2;
            }
            i *= 2;
            if (i >= 256) {
                i ^= 301;
            }
        }
    }

    public static String a(String str, k6 k6Var) {
        if (str.length() != k6Var.a()) {
            throw new IllegalArgumentException("The number of codewords does not match the selected symbol");
        }
        StringBuilder sb = new StringBuilder(k6Var.a() + k6Var.b());
        sb.append(str);
        int iD = k6Var.d();
        if (iD == 1) {
            sb.append(a(str, k6Var.b()));
        } else {
            sb.setLength(sb.capacity());
            int[] iArr = new int[iD];
            int[] iArr2 = new int[iD];
            int[] iArr3 = new int[iD];
            int i = 0;
            while (i < iD) {
                int i2 = i + 1;
                iArr[i] = k6Var.a(i2);
                iArr2[i] = k6Var.b(i2);
                iArr3[i] = 0;
                if (i > 0) {
                    iArr3[i] = iArr3[i - 1] + iArr[i];
                }
                i = i2;
            }
            for (int i3 = 0; i3 < iD; i3++) {
                StringBuilder sb2 = new StringBuilder(iArr[i3]);
                for (int i4 = i3; i4 < k6Var.a(); i4 += iD) {
                    sb2.append(str.charAt(i4));
                }
                String strA = a(sb2.toString(), iArr2[i3]);
                int i5 = i3;
                int i6 = 0;
                while (i5 < iArr2[i3] * iD) {
                    sb.setCharAt(k6Var.a() + i5, strA.charAt(i6));
                    i5 += iD;
                    i6++;
                }
            }
        }
        return sb.toString();
    }

    private static String a(CharSequence charSequence, int i) {
        return a(charSequence, 0, charSequence.length(), i);
    }

    private static String a(CharSequence charSequence, int i, int i2, int i3) {
        int i4;
        int i5;
        int i6 = 0;
        while (true) {
            int[] iArr = a;
            if (i6 >= iArr.length) {
                i6 = -1;
                break;
            }
            if (iArr[i6] == i3) {
                break;
            }
            i6++;
        }
        if (i6 >= 0) {
            int[] iArr2 = b[i6];
            char[] cArr = new char[i3];
            for (int i7 = 0; i7 < i3; i7++) {
                cArr[i7] = 0;
            }
            for (int i8 = i; i8 < i + i2; i8++) {
                int i9 = i3 - 1;
                int iCharAt = cArr[i9] ^ charSequence.charAt(i8);
                while (i9 > 0) {
                    if (iCharAt != 0 && (i5 = iArr2[i9]) != 0) {
                        char c2 = cArr[i9 - 1];
                        int[] iArr3 = d;
                        int[] iArr4 = c;
                        cArr[i9] = (char) (iArr3[(iArr4[iCharAt] + iArr4[i5]) % 255] ^ c2);
                    } else {
                        cArr[i9] = cArr[i9 - 1];
                    }
                    i9--;
                }
                if (iCharAt != 0 && (i4 = iArr2[0]) != 0) {
                    int[] iArr5 = d;
                    int[] iArr6 = c;
                    cArr[0] = (char) iArr5[(iArr6[iCharAt] + iArr6[i4]) % 255];
                } else {
                    cArr[0] = 0;
                }
            }
            char[] cArr2 = new char[i3];
            for (int i10 = 0; i10 < i3; i10++) {
                cArr2[i10] = cArr[(i3 - i10) - 1];
            }
            return String.valueOf(cArr2);
        }
        throw new IllegalArgumentException("Illegal number of error correction codewords specified: " + i3);
    }
}
