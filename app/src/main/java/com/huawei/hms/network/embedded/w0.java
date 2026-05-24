package com.huawei.hms.network.embedded;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.os.SystemClock;
import android.text.TextUtils;
import com.huawei.hms.framework.common.ContextHolder;
import com.huawei.hms.framework.common.EmuiUtil;
import com.huawei.hms.framework.common.IoUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.network.conf.api.ConfigAPI;
import com.huawei.hms.network.inner.api.NetworkService;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class w0 implements i0 {
    public static final String A = "protocol";
    public static final String B = "networkType";
    public static final int F = 24;
    public static final long G = 30000;
    public static final String H = ",";
    public static final String I = ":";
    public static final String M = "connect_time_2s.model";
    public static final String N = "connect_time_4s.model";
    public static final String O = "connect_time_fail.model";
    public static final String m = "ConnectTimeoutModelData";
    public static final String q = "ttfb";
    public static final String u = "networkChange";
    public float a = 0.94f;
    public float b = 0.95f;
    public float c = 0.8f;
    public LinkedHashMap<Long, u0> d = new LinkedHashMap<>();
    public y0 e = null;
    public int[] f = new int[24];
    public int[] g = new int[24];
    public c h = null;
    public c i = null;
    public c j = null;
    public int k = 0;
    public final Object l = new Object();
    public static final String n = "table_connecttimeout";
    public static final String o = "starttime";
    public static final String p = "connecttime";
    public static final String J = String.format(Locale.ENGLISH, "create table if not exists %s(%s long, %s long, %s long)", n, o, p, "ttfb");
    public static final String r = "table_laststatus";
    public static final String s = "wifiSignalStrength";
    public static final String t = "mobileSignalStrength";
    public static final String v = "callStartNetworkType";
    public static final String w = "rcReqStartTime";
    public static final String x = "csRsrq";
    public static final String y = "csRssnr";
    public static final String z = "csRssi";
    public static final String K = String.format(Locale.ENGLISH, "create table if not exists %s(%s integer, %s integer, %s integer, %s integer, %s long, %s long, %s long, %s integer, %s integer, %s integer, %s varchar(128), %s integer)", r, s, t, "networkChange", v, w, p, "ttfb", x, y, z, "protocol", "networkType");
    public static final String C = "table_timezone";
    public static final String D = "timezoneArray";
    public static final String E = "timezoneCountArray";
    public static final String L = String.format(Locale.ENGLISH, "create table if not exists %s(%s varchar(168), %s varchar(264))", C, D, E);

    public class a implements Runnable {
        public final /* synthetic */ List a;

        public a(List list) {
            this.a = list;
        }

        @Override // java.lang.Runnable
        public void run() {
            w0.this.a((List<Long>) this.a);
        }
    }

    private String a(int[] iArr) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < iArr.length; i++) {
            if (i != iArr.length - 1) {
                stringBuffer.append(iArr[i] + ",");
            } else {
                stringBuffer.append(iArr[i]);
            }
        }
        return stringBuffer.toString();
    }

    private void a(long j) {
        if (j <= 30000) {
            int iK = k();
            int[] iArr = this.f;
            long j2 = iArr[iK];
            int[] iArr2 = this.g;
            int i = iArr2[iK];
            if (j2 == 0) {
                iArr[iK] = (int) j;
            } else {
                iArr[iK] = (int) (((j2 * ((long) i)) + j) / ((long) (i + 1)));
            }
            iArr2[iK] = i + 1;
        }
    }

    private void a(String str, long j) {
        long jElapsedRealtime = SystemClock.elapsedRealtime() - j;
        HashMap map = new HashMap();
        map.put(l0.h, d0.e);
        map.put(l0.o, str);
        map.put(l0.p, String.valueOf(jElapsedRealtime));
        l0.a(map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(List<Long> list) {
        Logger.e(m, " deleteDb");
        int size = list.size();
        String[] strArr = new String[size];
        for (int i = 0; i < list.size(); i++) {
            strArr[i] = String.valueOf(list.get(i));
        }
        SQLiteDatabase sQLiteDatabaseD = e0.f().d();
        if (sQLiteDatabaseD != null) {
            try {
                try {
                    sQLiteDatabaseD.beginTransaction();
                    for (int i2 = 0; i2 < size; i2++) {
                        e0.f().a(n, "starttime = ?", new String[]{strArr[i2]});
                    }
                    sQLiteDatabaseD.setTransactionSuccessful();
                } catch (Throwable unused) {
                    Logger.w(m, "Transaction will roll back in deleteDb");
                }
            } finally {
                sQLiteDatabaseD.endTransaction();
            }
        }
    }

    private boolean a(int i) {
        return (i == -1 || i == 1 || i == 5) ? false : true;
    }

    private boolean a(c cVar, q qVar, float f) {
        float[] fArrB = cVar.b(qVar);
        return fArrB.length > 0 && fArrB[0] > f;
    }

    private void b(SQLiteDatabase sQLiteDatabase) {
        Logger.i(m, "connectTimeout modle create status table");
        try {
            sQLiteDatabase.execSQL(K);
        } catch (SQLException unused) {
            Logger.e(m, "execSQL fail on create status table");
        }
    }

    private void c(SQLiteDatabase sQLiteDatabase) {
        Logger.i(m, "connectTimeout modle create time table");
        try {
            sQLiteDatabase.execSQL(J);
        } catch (SQLException unused) {
            Logger.e(m, "execSQL fail on create time table");
        }
    }

    private void d(SQLiteDatabase sQLiteDatabase) {
        Logger.i(m, "connectTimeout timezone create time table");
        try {
            sQLiteDatabase.execSQL(L);
        } catch (SQLException unused) {
            Logger.e(m, "execSQL fail on create timezone table");
        }
    }

    private void h() {
        Cursor cursor = null;
        try {
            Cursor cursorA = e0.f().a(n);
            if (cursorA != null) {
                try {
                    int columnIndex = cursorA.getColumnIndex(o);
                    int columnIndex2 = cursorA.getColumnIndex(p);
                    int columnIndex3 = cursorA.getColumnIndex("ttfb");
                    while (cursorA.moveToNext()) {
                        ContentValues contentValues = new ContentValues();
                        contentValues.put(o, Long.valueOf(cursorA.getLong(columnIndex)));
                        contentValues.put(p, Long.valueOf(cursorA.getLong(columnIndex2)));
                        contentValues.put("ttfb", Long.valueOf(cursorA.getLong(columnIndex3)));
                        e0.f().a(n, contentValues);
                    }
                    if (e0.f().a(e0.f().c(), n, (String) null, (String[]) null) == 1) {
                        Logger.i(m, "InitModel checkTableConnecttimeoutData success");
                    }
                } catch (Throwable unused) {
                    cursor = cursorA;
                    try {
                        Logger.e(m, "meet exception when checkTableConnecttimeoutData");
                        return;
                    } finally {
                        IoUtils.close(cursor);
                    }
                }
            }
            IoUtils.close(cursorA);
        } catch (Throwable unused2) {
        }
    }

    private void i() {
        String str;
        Cursor cursor;
        String str2 = "networkType";
        String str3 = t;
        try {
            Cursor cursorA = e0.f().a(r);
            if (cursorA != null) {
                try {
                    int columnIndex = cursorA.getColumnIndex(s);
                    try {
                        int columnIndex2 = cursorA.getColumnIndex(t);
                        String str4 = r;
                        int columnIndex3 = cursorA.getColumnIndex("networkChange");
                        String str5 = "networkChange";
                        int columnIndex4 = cursorA.getColumnIndex(v);
                        String str6 = v;
                        int columnIndex5 = cursorA.getColumnIndex(w);
                        String str7 = w;
                        int columnIndex6 = cursorA.getColumnIndex(p);
                        String str8 = p;
                        int columnIndex7 = cursorA.getColumnIndex("ttfb");
                        String str9 = "ttfb";
                        int columnIndex8 = cursorA.getColumnIndex(x);
                        String str10 = x;
                        int columnIndex9 = cursorA.getColumnIndex(y);
                        String str11 = y;
                        int columnIndex10 = cursorA.getColumnIndex(z);
                        String str12 = z;
                        int columnIndex11 = cursorA.getColumnIndex("protocol");
                        String str13 = "protocol";
                        int columnIndex12 = cursorA.getColumnIndex("networkType");
                        while (cursorA.moveToNext()) {
                            String str14 = str2;
                            ContentValues contentValues = new ContentValues();
                            int i = columnIndex;
                            contentValues.put(s, Integer.valueOf(cursorA.getInt(columnIndex)));
                            contentValues.put(str3, Integer.valueOf(cursorA.getInt(columnIndex2)));
                            String str15 = str3;
                            String str16 = str5;
                            contentValues.put(str16, Integer.valueOf(cursorA.getInt(columnIndex3)));
                            Integer numValueOf = Integer.valueOf(cursorA.getInt(columnIndex4));
                            int i2 = columnIndex4;
                            String str17 = str6;
                            contentValues.put(str17, numValueOf);
                            Long lValueOf = Long.valueOf(cursorA.getLong(columnIndex5));
                            int i3 = columnIndex5;
                            String str18 = str7;
                            contentValues.put(str18, lValueOf);
                            Long lValueOf2 = Long.valueOf(cursorA.getLong(columnIndex6));
                            int i4 = columnIndex6;
                            String str19 = str8;
                            contentValues.put(str19, lValueOf2);
                            Long lValueOf3 = Long.valueOf(cursorA.getLong(columnIndex7));
                            int i5 = columnIndex7;
                            String str20 = str9;
                            contentValues.put(str20, lValueOf3);
                            Integer numValueOf2 = Integer.valueOf(cursorA.getInt(columnIndex8));
                            int i6 = columnIndex8;
                            String str21 = str10;
                            contentValues.put(str21, numValueOf2);
                            Integer numValueOf3 = Integer.valueOf(cursorA.getInt(columnIndex9));
                            int i7 = columnIndex9;
                            String str22 = str11;
                            contentValues.put(str22, numValueOf3);
                            Integer numValueOf4 = Integer.valueOf(cursorA.getInt(columnIndex10));
                            int i8 = columnIndex10;
                            String str23 = str12;
                            contentValues.put(str23, numValueOf4);
                            String string = cursorA.getString(columnIndex11);
                            int i9 = columnIndex11;
                            String str24 = str13;
                            contentValues.put(str24, string);
                            int i10 = columnIndex12;
                            contentValues.put(str14, Integer.valueOf(cursorA.getInt(columnIndex12)));
                            String str25 = str4;
                            e0.f().a(str25, contentValues);
                            str4 = str25;
                            columnIndex12 = i10;
                            str2 = str14;
                            columnIndex = i;
                            str13 = str24;
                            columnIndex11 = i9;
                            str12 = str23;
                            columnIndex10 = i8;
                            str11 = str22;
                            columnIndex9 = i7;
                            str10 = str21;
                            columnIndex8 = i6;
                            str9 = str20;
                            columnIndex7 = i5;
                            str8 = str19;
                            columnIndex6 = i4;
                            str7 = str18;
                            columnIndex5 = i3;
                            str6 = str17;
                            columnIndex4 = i2;
                            str5 = str16;
                            str3 = str15;
                        }
                        if (e0.f().a(e0.f().c(), str4, (String) null, (String[]) null) == 1) {
                            str = m;
                            try {
                                Logger.i(str, "InitModel checkTableLaststatusData success");
                            } catch (Throwable unused) {
                                cursor = cursorA;
                                try {
                                    Logger.e(str, "meet exception when checkTableLaststatusData");
                                    return;
                                } finally {
                                    IoUtils.close(cursor);
                                }
                            }
                        }
                    } catch (Throwable unused2) {
                        str = m;
                    }
                } catch (Throwable unused3) {
                    str = m;
                }
            }
            IoUtils.close(cursorA);
        } catch (Throwable unused4) {
            str = m;
            cursor = null;
        }
    }

    private void j() {
        Cursor cursor = null;
        try {
            Cursor cursorA = e0.f().a(C);
            if (cursorA != null) {
                try {
                    int columnIndex = cursorA.getColumnIndex(D);
                    int columnIndex2 = cursorA.getColumnIndex(E);
                    while (cursorA.moveToNext()) {
                        ContentValues contentValues = new ContentValues();
                        contentValues.put(D, cursorA.getString(columnIndex));
                        contentValues.put(E, cursorA.getString(columnIndex2));
                        e0.f().a(C, contentValues);
                    }
                    if (e0.f().a(e0.f().c(), C, (String) null, (String[]) null) == 1) {
                        Logger.i(m, "InitModel checkTableTimezoneData success");
                    }
                } catch (Throwable unused) {
                    cursor = cursorA;
                    try {
                        Logger.e(m, "meet exception when checkTableTimezoneData");
                        return;
                    } finally {
                        IoUtils.close(cursor);
                    }
                }
            }
            IoUtils.close(cursorA);
        } catch (Throwable unused2) {
        }
    }

    private int k() {
        return Integer.parseInt(new SimpleDateFormat("HH", Locale.ENGLISH).format(new Date()));
    }

    private void l() {
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<Long, u0>> it2 = this.d.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry<Long, u0> next = it2.next();
            if (System.currentTimeMillis() - next.getKey().longValue() <= 600000) {
                break;
            }
            arrayList.add(next.getKey());
            it2.remove();
        }
        if (arrayList.size() != 0) {
            g0.a().a(new a(arrayList));
        }
    }

    @Override // com.huawei.hms.network.embedded.i0
    public void a() {
        i();
        h();
        j();
    }

    @Override // com.huawei.hms.network.embedded.i0
    public void a(SQLiteDatabase sQLiteDatabase) {
        c(sQLiteDatabase);
        b(sQLiteDatabase);
        d(sQLiteDatabase);
    }

    @Override // com.huawei.hms.network.embedded.i0
    public void a(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }

    public void a(y0 y0Var) {
        Logger.i(m, "addNetworkStatusCache");
        synchronized (this.l) {
            SQLiteDatabase sQLiteDatabaseD = e0.f().d();
            if (sQLiteDatabaseD == null) {
                return;
            }
            this.e = y0Var;
            this.d.put(Long.valueOf(y0Var.j()), new u0(y0Var.j(), y0Var.b(), y0Var.k()));
            a(y0Var.b());
            try {
                try {
                    sQLiteDatabaseD.beginTransaction();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put(o, Long.valueOf(y0Var.j()));
                    contentValues.put(p, Long.valueOf(y0Var.b()));
                    contentValues.put("ttfb", Long.valueOf(y0Var.k()));
                    e0.f().a(n, contentValues);
                    e0.f().a(r, null, null);
                    ContentValues contentValues2 = new ContentValues();
                    contentValues2.put(s, Integer.valueOf(y0Var.l()));
                    contentValues2.put(t, Integer.valueOf(y0Var.f()));
                    contentValues2.put("networkChange", Integer.valueOf(y0Var.g()));
                    contentValues2.put(v, Integer.valueOf(y0Var.a()));
                    contentValues2.put(w, Long.valueOf(y0Var.j()));
                    contentValues2.put(p, Long.valueOf(y0Var.b()));
                    contentValues2.put("ttfb", Long.valueOf(y0Var.k()));
                    contentValues2.put(x, Integer.valueOf(y0Var.c()));
                    contentValues2.put(y, Integer.valueOf(y0Var.e()));
                    contentValues2.put(z, Integer.valueOf(y0Var.d()));
                    contentValues2.put("protocol", y0Var.i());
                    contentValues2.put("networkType", Integer.valueOf(y0Var.h()));
                    e0.f().a(r, contentValues2);
                    if (y0Var.b() <= 30000) {
                        e0.f().a(C, null, null);
                        ContentValues contentValues3 = new ContentValues();
                        contentValues3.put(D, a(this.f));
                        contentValues3.put(E, a(this.g));
                        e0.f().a(C, contentValues3);
                    }
                    sQLiteDatabaseD.setTransactionSuccessful();
                } finally {
                    sQLiteDatabaseD.endTransaction();
                }
            } catch (Throwable unused) {
                Logger.w(m, "Transaction will roll back in addNetworkStatusCache");
            }
        }
    }

    @Override // com.huawei.hms.network.embedded.i0
    public void a(Object obj) {
    }

    @Override // com.huawei.hms.network.embedded.i0
    public Object b() {
        Cursor cursorA;
        LinkedHashMap<Long, u0> linkedHashMap;
        synchronized (this.l) {
            this.d.clear();
            try {
                cursorA = e0.f().a(n, null, null, null, null, null, null);
                try {
                    int columnIndex = cursorA.getColumnIndex(o);
                    int columnIndex2 = cursorA.getColumnIndex(p);
                    int columnIndex3 = cursorA.getColumnIndex("ttfb");
                    Logger.i(m, "size " + cursorA.getCount());
                    while (cursorA.moveToNext()) {
                        long j = cursorA.getLong(columnIndex);
                        this.d.put(Long.valueOf(j), new u0(j, cursorA.getLong(columnIndex2), cursorA.getLong(columnIndex3)));
                    }
                } catch (Throwable unused) {
                    try {
                        Logger.e(m, "meet exception when getting connecttimeout model data");
                    } finally {
                        IoUtils.close(cursorA);
                    }
                }
            } catch (Throwable unused2) {
                cursorA = null;
            }
            linkedHashMap = this.d;
        }
        return linkedHashMap;
    }

    @Override // com.huawei.hms.network.embedded.i0
    public Object c() {
        Cursor cursorA;
        y0 y0Var;
        synchronized (this.l) {
            try {
                cursorA = e0.f().a(r, null, null, null, null, null, null);
                try {
                    int columnIndex = cursorA.getColumnIndex(s);
                    int columnIndex2 = cursorA.getColumnIndex(t);
                    int columnIndex3 = cursorA.getColumnIndex("networkChange");
                    int columnIndex4 = cursorA.getColumnIndex(v);
                    int columnIndex5 = cursorA.getColumnIndex(w);
                    int columnIndex6 = cursorA.getColumnIndex(p);
                    int columnIndex7 = cursorA.getColumnIndex("ttfb");
                    int columnIndex8 = cursorA.getColumnIndex(x);
                    int columnIndex9 = cursorA.getColumnIndex(y);
                    int columnIndex10 = cursorA.getColumnIndex(z);
                    int columnIndex11 = cursorA.getColumnIndex("protocol");
                    int columnIndex12 = cursorA.getColumnIndex("networkType");
                    int i = columnIndex11;
                    Logger.i(m, "size " + cursorA.getCount());
                    while (cursorA.moveToNext()) {
                        y0 y0Var2 = new y0();
                        this.e = y0Var2;
                        y0Var2.h(cursorA.getInt(columnIndex));
                        this.e.e(cursorA.getInt(columnIndex2));
                        this.e.f(cursorA.getInt(columnIndex3));
                        this.e.a(cursorA.getInt(columnIndex4));
                        int i2 = columnIndex;
                        int i3 = columnIndex2;
                        this.e.b(cursorA.getLong(columnIndex5));
                        this.e.a(cursorA.getLong(columnIndex6));
                        this.e.c(cursorA.getLong(columnIndex7));
                        this.e.b(cursorA.getInt(columnIndex8));
                        this.e.d(cursorA.getInt(columnIndex9));
                        this.e.c(cursorA.getInt(columnIndex10));
                        int i4 = i;
                        this.e.a(cursorA.getString(i4));
                        int i5 = columnIndex12;
                        this.e.g(cursorA.getInt(i5));
                        i = i4;
                        columnIndex = i2;
                        columnIndex12 = i5;
                        columnIndex2 = i3;
                    }
                } catch (Throwable unused) {
                    try {
                        this.e = null;
                        Logger.e(m, "meet exception when getting connecttimeout status data");
                    } finally {
                        IoUtils.close(cursorA);
                    }
                }
            } catch (Throwable unused2) {
                cursorA = null;
            }
            y0Var = this.e;
        }
        return y0Var;
    }

    @Override // com.huawei.hms.network.embedded.i0
    public void clear() {
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x03de A[Catch: all -> 0x0416, TryCatch #1 {all -> 0x0416, blocks: (B:11:0x001e, B:13:0x002d, B:16:0x0033, B:45:0x014f, B:55:0x01e5, B:62:0x0214, B:77:0x0334, B:79:0x033e, B:80:0x0345, B:82:0x0347, B:84:0x0353, B:85:0x0358, B:87:0x035a, B:95:0x0372, B:97:0x03b2, B:99:0x03d7, B:100:0x03de, B:101:0x03e3, B:121:0x0417, B:58:0x01fb, B:30:0x00fd, B:40:0x012a, B:105:0x03e9, B:107:0x0400, B:112:0x040b, B:117:0x0412), top: B:127:0x001e }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x03d7 A[Catch: all -> 0x0416, TryCatch #1 {all -> 0x0416, blocks: (B:11:0x001e, B:13:0x002d, B:16:0x0033, B:45:0x014f, B:55:0x01e5, B:62:0x0214, B:77:0x0334, B:79:0x033e, B:80:0x0345, B:82:0x0347, B:84:0x0353, B:85:0x0358, B:87:0x035a, B:95:0x0372, B:97:0x03b2, B:99:0x03d7, B:100:0x03de, B:101:0x03e3, B:121:0x0417, B:58:0x01fb, B:30:0x00fd, B:40:0x012a, B:105:0x03e9, B:107:0x0400, B:112:0x040b, B:117:0x0412), top: B:127:0x001e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int d() throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1059
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.network.embedded.w0.d():int");
    }

    public void e() {
        Cursor cursorA;
        synchronized (this.l) {
            try {
                cursorA = e0.f().a(C, null, null, null, null, null, null);
            } catch (Throwable unused) {
                cursorA = null;
            }
            try {
                int columnIndex = cursorA.getColumnIndex(D);
                int columnIndex2 = cursorA.getColumnIndex(E);
                Logger.i(m, "time zone size " + cursorA.getCount());
                while (cursorA.moveToNext()) {
                    String[] strArrSplit = cursorA.getString(columnIndex).split(",");
                    if (strArrSplit.length == 24) {
                        for (int i = 0; i < strArrSplit.length; i++) {
                            this.f[i] = Integer.parseInt(strArrSplit[i]);
                        }
                    }
                    String[] strArrSplit2 = cursorA.getString(columnIndex2).split(",");
                    if (strArrSplit2.length == 24) {
                        for (int i2 = 0; i2 < strArrSplit2.length; i2++) {
                            this.g[i2] = Integer.parseInt(strArrSplit2[i2]);
                        }
                    }
                }
            } catch (Throwable unused2) {
                try {
                    Logger.e(m, "meet exception when getting timezone data");
                } finally {
                    IoUtils.close(cursorA);
                }
            }
        }
    }

    public boolean f() {
        Logger.i(m, "initPredictor");
        String str = ContextHolder.getAppContext().getFilesDir().getPath() + File.separator + c0.I + File.separator;
        String str2 = str + M;
        String str3 = str + N;
        String str4 = str + O;
        File file = new File(str2);
        File file2 = new File(str3);
        File file3 = new File(str4);
        if (!file.exists() || !file2.exists() || !file3.exists()) {
            Logger.e(m, "initPredictor fail because model file not exists");
            return false;
        }
        synchronized (this.l) {
            try {
                try {
                    try {
                        try {
                            this.h = new c(new FileInputStream(file));
                            this.i = new c(new FileInputStream(file2));
                            this.j = new c(new FileInputStream(file3));
                        } catch (IOException unused) {
                            Logger.e(m, "initPredictor meet io exception");
                            return false;
                        } catch (NoClassDefFoundError unused2) {
                            Logger.e(m, "initPredictor meet no class error");
                            return false;
                        }
                    } catch (FileNotFoundException unused3) {
                        Logger.e(m, "initPredictor meet model not find");
                        return false;
                    }
                } catch (VerifyError unused4) {
                    Logger.e(m, "initPredictor meet verify error");
                    return false;
                }
            } catch (RuntimeException unused5) {
                Logger.e(m, "initPredictor meet runtime exception");
            }
        }
        this.k = EmuiUtil.getEMUIVersionCode();
        Logger.i(m, "initPredictor success");
        return true;
    }

    public void g() {
        String strReplaceAll = String.valueOf(ConfigAPI.getValue(NetworkService.Constants.AI_CONNECTTIMEOUT_THRESHOLD)).replaceAll(" ", "");
        if (TextUtils.isEmpty(strReplaceAll)) {
            Logger.i(m, "remote thresholds is null, use default value");
            return;
        }
        String[] strArrSplit = strReplaceAll.split(",");
        HashMap map = new HashMap();
        for (String str : strArrSplit) {
            String[] strArrSplit2 = str.split(":");
            map.put(strArrSplit2[0], Float.valueOf(Float.parseFloat(strArrSplit2[1])));
        }
        if (map.containsKey(d0.r)) {
            this.a = ((Float) map.get(d0.r)).floatValue();
        }
        if (map.containsKey(d0.s)) {
            this.b = ((Float) map.get(d0.s)).floatValue();
        }
        if (map.containsKey(d0.t)) {
            this.c = ((Float) map.get(d0.t)).floatValue();
        }
    }
}
