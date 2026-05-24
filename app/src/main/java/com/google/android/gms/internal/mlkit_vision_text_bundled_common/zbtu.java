package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import java.io.IOException;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.mlkit:text-recognition-bundled-common@@17.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zbtu {
    private static final zbtu zbb = new zbtu(true);
    final zbwh zba = new zbwa();
    private boolean zbc;
    private boolean zbd;

    private zbtu() {
    }

    static int zba(zbww zbwwVar, int i, Object obj) {
        int iZbd;
        int iZbD;
        int iZbD2 = zbtk.zbD(i << 3);
        if (zbwwVar == zbww.GROUP) {
            zbuo.zbd((zbvm) obj);
            iZbD2 += iZbD2;
        }
        zbwx zbwxVar = zbwx.INT;
        int iZbE = 4;
        switch (zbwwVar) {
            case DOUBLE:
                ((Double) obj).doubleValue();
                iZbE = 8;
                return iZbD2 + iZbE;
            case FLOAT:
                ((Float) obj).floatValue();
                return iZbD2 + iZbE;
            case INT64:
                iZbE = zbtk.zbE(((Long) obj).longValue());
                return iZbD2 + iZbE;
            case UINT64:
                iZbE = zbtk.zbE(((Long) obj).longValue());
                return iZbD2 + iZbE;
            case INT32:
                iZbE = zbtk.zbE(((Integer) obj).intValue());
                return iZbD2 + iZbE;
            case FIXED64:
                ((Long) obj).longValue();
                iZbE = 8;
                return iZbD2 + iZbE;
            case FIXED32:
                ((Integer) obj).intValue();
                return iZbD2 + iZbE;
            case BOOL:
                ((Boolean) obj).booleanValue();
                iZbE = 1;
                return iZbD2 + iZbE;
            case STRING:
                if (!(obj instanceof zbtc)) {
                    iZbE = zbtk.zbC((String) obj);
                    return iZbD2 + iZbE;
                }
                iZbd = ((zbtc) obj).zbd();
                iZbD = zbtk.zbD(iZbd);
                iZbE = iZbD + iZbd;
                return iZbD2 + iZbE;
            case GROUP:
                iZbE = ((zbvm) obj).zbo();
                return iZbD2 + iZbE;
            case MESSAGE:
                if (!(obj instanceof zbuv)) {
                    iZbE = zbtk.zbA((zbvm) obj);
                    return iZbD2 + iZbE;
                }
                iZbd = ((zbuv) obj).zba();
                iZbD = zbtk.zbD(iZbd);
                iZbE = iZbD + iZbd;
                return iZbD2 + iZbE;
            case BYTES:
                if (obj instanceof zbtc) {
                    iZbd = ((zbtc) obj).zbd();
                    iZbD = zbtk.zbD(iZbd);
                } else {
                    iZbd = ((byte[]) obj).length;
                    iZbD = zbtk.zbD(iZbd);
                }
                iZbE = iZbD + iZbd;
                return iZbD2 + iZbE;
            case UINT32:
                iZbE = zbtk.zbD(((Integer) obj).intValue());
                return iZbD2 + iZbE;
            case ENUM:
                iZbE = obj instanceof zbuh ? zbtk.zbE(((zbuh) obj).zba()) : zbtk.zbE(((Integer) obj).intValue());
                return iZbD2 + iZbE;
            case SFIXED32:
                ((Integer) obj).intValue();
                return iZbD2 + iZbE;
            case SFIXED64:
                ((Long) obj).longValue();
                iZbE = 8;
                return iZbD2 + iZbE;
            case SINT32:
                int iIntValue = ((Integer) obj).intValue();
                iZbE = zbtk.zbD((iIntValue >> 31) ^ (iIntValue + iIntValue));
                return iZbD2 + iZbE;
            case SINT64:
                long jLongValue = ((Long) obj).longValue();
                iZbE = zbtk.zbE((jLongValue >> 63) ^ (jLongValue + jLongValue));
                return iZbD2 + iZbE;
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static int zbb(zbtt zbttVar, Object obj) {
        zbww zbwwVarZbd = zbttVar.zbd();
        zbttVar.zba();
        zbttVar.zbg();
        return zba(zbwwVarZbd, 32149011, obj);
    }

    public static zbtu zbe() {
        return zbb;
    }

    static void zbk(zbtk zbtkVar, zbww zbwwVar, int i, Object obj) throws IOException {
        if (zbwwVar == zbww.GROUP) {
            zbvm zbvmVar = (zbvm) obj;
            zbuo.zbd(zbvmVar);
            zbtkVar.zbu(i, 3);
            zbvmVar.zbL(zbtkVar);
            zbtkVar.zbu(i, 4);
            return;
        }
        zbtkVar.zbu(i, zbwwVar.zba());
        zbwx zbwxVar = zbwx.INT;
        switch (zbwwVar) {
            case DOUBLE:
                zbtkVar.zbk(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case FLOAT:
                zbtkVar.zbi(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case INT64:
                zbtkVar.zby(((Long) obj).longValue());
                break;
            case UINT64:
                zbtkVar.zby(((Long) obj).longValue());
                break;
            case INT32:
                zbtkVar.zbm(((Integer) obj).intValue());
                break;
            case FIXED64:
                zbtkVar.zbk(((Long) obj).longValue());
                break;
            case FIXED32:
                zbtkVar.zbi(((Integer) obj).intValue());
                break;
            case BOOL:
                zbtkVar.zbb(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case STRING:
                if (!(obj instanceof zbtc)) {
                    zbtkVar.zbt((String) obj);
                } else {
                    zbtkVar.zbg((zbtc) obj);
                }
                break;
            case GROUP:
                ((zbvm) obj).zbL(zbtkVar);
                break;
            case MESSAGE:
                zbtkVar.zbp((zbvm) obj);
                break;
            case BYTES:
                if (!(obj instanceof zbtc)) {
                    byte[] bArr = (byte[]) obj;
                    zbtkVar.zbe(bArr, 0, bArr.length);
                } else {
                    zbtkVar.zbg((zbtc) obj);
                }
                break;
            case UINT32:
                zbtkVar.zbw(((Integer) obj).intValue());
                break;
            case ENUM:
                if (!(obj instanceof zbuh)) {
                    zbtkVar.zbm(((Integer) obj).intValue());
                } else {
                    zbtkVar.zbm(((zbuh) obj).zba());
                }
                break;
            case SFIXED32:
                zbtkVar.zbi(((Integer) obj).intValue());
                break;
            case SFIXED64:
                zbtkVar.zbk(((Long) obj).longValue());
                break;
            case SINT32:
                int iIntValue = ((Integer) obj).intValue();
                zbtkVar.zbw((iIntValue >> 31) ^ (iIntValue + iIntValue));
                break;
            case SINT64:
                long jLongValue = ((Long) obj).longValue();
                zbtkVar.zby((jLongValue >> 63) ^ (jLongValue + jLongValue));
                break;
        }
    }

    private static Object zbn(Object obj) {
        if (obj instanceof zbvr) {
            return ((zbvr) obj).zbc();
        }
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        return bArr2;
    }

    private final void zbo(Map.Entry entry) {
        zbtt zbttVar = (zbtt) entry.getKey();
        Object value = entry.getValue();
        boolean z = value instanceof zbuv;
        zbttVar.zbg();
        if (zbttVar.zbe() != zbwx.MESSAGE) {
            if (z) {
                throw new IllegalStateException("Lazy fields must be message-valued");
            }
            this.zba.put(zbttVar, zbn(value));
            return;
        }
        Object objZbf = zbf(zbttVar);
        if (objZbf == null) {
            this.zba.put(zbttVar, zbn(value));
            if (z) {
                this.zbd = true;
                return;
            }
            return;
        }
        if (z) {
            throw null;
        }
        this.zba.put(zbttVar, objZbf instanceof zbvr ? zbttVar.zbc((zbvr) objZbf, (zbvr) value) : zbttVar.zbb(((zbvm) objZbf).zbK(), (zbvm) value).zbk());
    }

    private static boolean zbp(Map.Entry entry) {
        zbtt zbttVar = (zbtt) entry.getKey();
        if (zbttVar.zbe() != zbwx.MESSAGE) {
            return true;
        }
        zbttVar.zbg();
        Object value = entry.getValue();
        if (value instanceof zbvn) {
            return ((zbvn) value).zbp();
        }
        if (value instanceof zbuv) {
            return true;
        }
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    private static final int zbq(Map.Entry entry) {
        int i;
        int iZbD;
        int iZbD2;
        zbtt zbttVar = (zbtt) entry.getKey();
        Object value = entry.getValue();
        if (zbttVar.zbe() != zbwx.MESSAGE) {
            return zbb(zbttVar, value);
        }
        zbttVar.zbg();
        zbttVar.zbf();
        if (value instanceof zbuv) {
            ((zbtt) entry.getKey()).zba();
            int iZbD3 = zbtk.zbD(8);
            i = iZbD3 + iZbD3;
            iZbD = zbtk.zbD(16) + zbtk.zbD(32149011);
            int iZbD4 = zbtk.zbD(24);
            int iZba = ((zbuv) value).zba();
            iZbD2 = iZbD4 + zbtk.zbD(iZba) + iZba;
        } else {
            ((zbtt) entry.getKey()).zba();
            int iZbD5 = zbtk.zbD(8);
            i = iZbD5 + iZbD5;
            iZbD = zbtk.zbD(16) + zbtk.zbD(32149011);
            iZbD2 = zbtk.zbD(24) + zbtk.zbA((zbvm) value);
        }
        return i + iZbD + iZbD2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zbtu) {
            return this.zba.equals(((zbtu) obj).zba);
        }
        return false;
    }

    public final int hashCode() {
        return this.zba.hashCode();
    }

    public final int zbc() {
        int iZbc = this.zba.zbc();
        int iZbq = 0;
        for (int i = 0; i < iZbc; i++) {
            iZbq += zbq(this.zba.zbg(i));
        }
        Iterator it2 = this.zba.zbd().iterator();
        while (it2.hasNext()) {
            iZbq += zbq((Map.Entry) it2.next());
        }
        return iZbq;
    }

    /* JADX INFO: renamed from: zbd, reason: merged with bridge method [inline-methods] */
    public final zbtu clone() {
        zbtu zbtuVar = new zbtu();
        int iZbc = this.zba.zbc();
        for (int i = 0; i < iZbc; i++) {
            Map.Entry entryZbg = this.zba.zbg(i);
            zbtuVar.zbj((zbtt) ((zbwb) entryZbg).zba(), entryZbg.getValue());
        }
        for (Map.Entry entry : this.zba.zbd()) {
            zbtuVar.zbj((zbtt) entry.getKey(), entry.getValue());
        }
        zbtuVar.zbd = this.zbd;
        return zbtuVar;
    }

    public final Object zbf(zbtt zbttVar) {
        Object obj = this.zba.get(zbttVar);
        if (!(obj instanceof zbuv)) {
            return obj;
        }
        throw null;
    }

    public final Iterator zbg() {
        return this.zba.isEmpty() ? Collections.emptyIterator() : this.zbd ? new zbuu(this.zba.entrySet().iterator()) : this.zba.entrySet().iterator();
    }

    public final void zbh() {
        if (this.zbc) {
            return;
        }
        int iZbc = this.zba.zbc();
        for (int i = 0; i < iZbc; i++) {
            Map.Entry entryZbg = this.zba.zbg(i);
            if (entryZbg.getValue() instanceof zbuf) {
                ((zbuf) entryZbg.getValue()).zbB();
            }
        }
        this.zba.zba();
        this.zbc = true;
    }

    public final void zbi(zbtu zbtuVar) {
        int iZbc = zbtuVar.zba.zbc();
        for (int i = 0; i < iZbc; i++) {
            zbo(zbtuVar.zba.zbg(i));
        }
        Iterator it2 = zbtuVar.zba.zbd().iterator();
        while (it2.hasNext()) {
            zbo((Map.Entry) it2.next());
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002b, code lost:
    
        if ((r4 instanceof com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuh) == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0034, code lost:
    
        if ((r4 instanceof byte[]) == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0048, code lost:
    
        if (r0 == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0022, code lost:
    
        if ((r4 instanceof com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuv) == false) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void zbj(com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtt r3, java.lang.Object r4) {
        /*
            r2 = this;
            r3.zbg()
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbww r0 = r3.zbd()
            byte[] r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuo.zbb
            r4.getClass()
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbww r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbww.DOUBLE
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwx r1 = com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwx.INT
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwx r0 = r0.zbb()
            int r0 = r0.ordinal()
            switch(r0) {
                case 0: goto L46;
                case 1: goto L43;
                case 2: goto L40;
                case 3: goto L3d;
                case 4: goto L3a;
                case 5: goto L37;
                case 6: goto L2e;
                case 7: goto L25;
                case 8: goto L1c;
                default: goto L1b;
            }
        L1b:
            goto L57
        L1c:
            boolean r0 = r4 instanceof com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbvm
            if (r0 != 0) goto L4a
            boolean r0 = r4 instanceof com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuv
            if (r0 == 0) goto L57
            goto L4a
        L25:
            boolean r0 = r4 instanceof java.lang.Integer
            if (r0 != 0) goto L4a
            boolean r0 = r4 instanceof com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuh
            if (r0 == 0) goto L57
            goto L4a
        L2e:
            boolean r0 = r4 instanceof com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtc
            if (r0 != 0) goto L4a
            boolean r0 = r4 instanceof byte[]
            if (r0 == 0) goto L57
            goto L4a
        L37:
            boolean r0 = r4 instanceof java.lang.String
            goto L48
        L3a:
            boolean r0 = r4 instanceof java.lang.Boolean
            goto L48
        L3d:
            boolean r0 = r4 instanceof java.lang.Double
            goto L48
        L40:
            boolean r0 = r4 instanceof java.lang.Float
            goto L48
        L43:
            boolean r0 = r4 instanceof java.lang.Long
            goto L48
        L46:
            boolean r0 = r4 instanceof java.lang.Integer
        L48:
            if (r0 == 0) goto L57
        L4a:
            boolean r0 = r4 instanceof com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbuv
            if (r0 == 0) goto L51
            r0 = 1
            r2.zbd = r0
        L51:
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwh r0 = r2.zba
            r0.put(r3, r4)
            return
        L57:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r3.zba()
            r1 = 32149011(0x1ea8e13, float:8.616189E-38)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbww r3 = r3.zbd()
            com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbwx r3 = r3.zbb()
            java.lang.Class r4 = r4.getClass()
            java.lang.String r4 = r4.getName()
            java.lang.Object[] r3 = new java.lang.Object[]{r1, r3, r4}
            java.lang.String r4 = "Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n"
            java.lang.String r3 = java.lang.String.format(r4, r3)
            r0.<init>(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtu.zbj(com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbtt, java.lang.Object):void");
    }

    public final boolean zbl() {
        return this.zbc;
    }

    public final boolean zbm() {
        int iZbc = this.zba.zbc();
        for (int i = 0; i < iZbc; i++) {
            if (!zbp(this.zba.zbg(i))) {
                return false;
            }
        }
        Iterator it2 = this.zba.zbd().iterator();
        while (it2.hasNext()) {
            if (!zbp((Map.Entry) it2.next())) {
                return false;
            }
        }
        return true;
    }

    private zbtu(boolean z) {
        zbh();
        zbh();
    }
}
