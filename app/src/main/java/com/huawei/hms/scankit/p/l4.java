package com.huawei.hms.scankit.p;

import com.huawei.hms.hmsscankit.WriterException;
import com.huawei.hms.scankit.aiscan.common.BarcodeFormat;
import java.util.Map;

/* JADX INFO: compiled from: MultiFormatWriter.java */
/* JADX INFO: loaded from: classes4.dex */
public final class l4 implements k7 {

    /* JADX INFO: compiled from: MultiFormatWriter.java */
    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[BarcodeFormat.values().length];
            a = iArr;
            try {
                iArr[BarcodeFormat.EAN_8.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[BarcodeFormat.UPC_E.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[BarcodeFormat.EAN_13.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[BarcodeFormat.UPC_A.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[BarcodeFormat.QR_CODE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[BarcodeFormat.CODE_39.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[BarcodeFormat.CODE_93.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[BarcodeFormat.CODE_128.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[BarcodeFormat.ITF.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[BarcodeFormat.PDF_417.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[BarcodeFormat.CODABAR.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[BarcodeFormat.DATA_MATRIX.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                a[BarcodeFormat.AZTEC.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    @Override // com.huawei.hms.scankit.p.k7
    public s a(String str, BarcodeFormat barcodeFormat, int i, int i2, Map<l2, ?> map) throws WriterException {
        k7 i2Var;
        switch (a.a[barcodeFormat.ordinal()]) {
            case 1:
                i2Var = new i2();
                break;
            case 2:
                i2Var = new z6();
                break;
            case 3:
                i2Var = new g2();
                break;
            case 4:
                i2Var = new s6();
                break;
            case 5:
                i2Var = new s5();
                break;
            case 6:
                i2Var = new s0();
                break;
            case 7:
                i2Var = new u0();
                break;
            case 8:
                i2Var = new q0();
                break;
            case 9:
                i2Var = new u3();
                break;
            case 10:
                i2Var = new c5();
                break;
            case 11:
                i2Var = new o0();
                break;
            case 12:
                i2Var = new e1();
                break;
            case 13:
                i2Var = new i();
                break;
            default:
                throw new IllegalArgumentException("No encoder available for format " + barcodeFormat);
        }
        return i2Var.a(str, barcodeFormat, i, i2, map);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(18:12|(2:15|(1:17)(2:18|(1:36)(1:14)))(0)|37|(8:39|(1:42)|43|(1:46)|47|(1:50)|51|(1:53)(1:54))|55|(1:57)(2:59|(1:61)(4:62|(1:64)(1:(1:67)(2:68|(1:70)(2:71|(1:73)(2:74|(1:76)(2:77|(1:79)(2:80|(1:82)(2:83|(1:85)(2:86|(1:88)(2:89|(1:91)(2:92|(1:94)(1:95)))))))))))|65|(10:231|104|230|(3:235|107|(5:109|110|(1:112)(10:233|113|114|(4:116|(3:118|(2:128|(2:130|250)(2:131|248))(4:126|240|127|249)|132)|247|133)|246|134|135|244|136|(2:190|191)(2:192|193))|222|223))|158|238|159|(1:161)(11:162|(4:164|(3:166|(2:168|254)(2:169|253)|170)|252|171)|251|172|173|242|174|175|237|(2:187|188)(3:181|(2:183|184)(1:186)|185)|(0)(0))|218|219)(2:102|103)))|58|(1:97)|231|104|230|(3:235|107|(0))|158|238|159|(0)(0)|218|219) */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x02c0, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x02c4, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:210:0x02c8, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x02c9, code lost:
    
        r8 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:212:0x02cc, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:216:0x02e2, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:220:0x02f8, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Not initialized variable reg: 17, insn: 0x02c9: MOVE (r8 I:??[OBJECT, ARRAY]) = (r17 I:??[OBJECT, ARRAY]), block:B:211:0x02c9 */
    /* JADX WARN: Removed duplicated region for block: B:109:0x012f A[Catch: Exception -> 0x0214, IllegalArgumentException -> 0x0218, OutOfMemoryError -> 0x02f8, TRY_LEAVE, TryCatch #17 {OutOfMemoryError -> 0x02f8, blocks: (B:104:0x0125, B:107:0x012b, B:109:0x012f, B:113:0x014d), top: B:231:0x0125 }] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x022c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:162:0x022d A[Catch: Exception -> 0x02c0, IllegalArgumentException -> 0x02c4, OutOfMemoryError -> 0x02c8, TryCatch #1 {OutOfMemoryError -> 0x02c8, blocks: (B:127:0x01bd, B:132:0x01d7, B:128:0x01c4, B:130:0x01cc, B:131:0x01d2, B:133:0x01dc, B:134:0x01e1, B:159:0x0226, B:162:0x022d, B:166:0x023f, B:168:0x0245, B:170:0x0250, B:169:0x024b, B:171:0x0253, B:172:0x0256), top: B:230:0x0127 }] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x02a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.graphics.Bitmap a(java.lang.String r29, int r30, int r31, int r32, com.huawei.hms.ml.scan.HmsBuildBitmapOption r33) throws com.huawei.hms.hmsscankit.WriterException {
        /*
            Method dump skipped, instruction units count: 823
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.scankit.p.l4.a(java.lang.String, int, int, int, com.huawei.hms.ml.scan.HmsBuildBitmapOption):android.graphics.Bitmap");
    }
}
