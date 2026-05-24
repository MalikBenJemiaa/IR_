package com.huawei.hms.network.embedded;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import androidx.camera.video.AudioStats;
import com.huawei.hms.framework.common.IoUtils;
import com.huawei.hms.framework.common.Logger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class d1 implements i0 {
    public static final String c = "WebSocketPingModel";
    public static final long d = 604800000;
    public static final long e = 1800000;
    public static final String g = "mnc";
    public static final String h = "networkType";
    public static final String i = "domain";
    public static final String j = "ping";
    public static final String k = "pingStatus";
    public static final String m = "-";
    public Map<String, z0> a = new ConcurrentHashMap();
    public Map<String, List<b1>> b = new ConcurrentHashMap();
    public static final String f = "table_ping";
    public static final String l = "updateTime";
    public static final String n = String.format(Locale.ENGLISH, "create table if not exists %s(%s varchar(128), %s integer, %s varchar(128), %s integer, %s integer, %s long)", f, "mnc", "networkType", "domain", "ping", "pingStatus", l);

    private String a(String str, int i2) {
        return str + m + i2;
    }

    private boolean a(b1 b1Var) {
        return System.currentTimeMillis() - b1Var.b() < e;
    }

    private String b(String str, int i2, String str2) {
        return str + m + i2 + m + str2;
    }

    private void b(SQLiteDatabase sQLiteDatabase) {
        Logger.i("WebSocketPingModel", "ping modle create status table");
        try {
            sQLiteDatabase.execSQL(n);
        } catch (SQLException unused) {
            Logger.e("WebSocketPingModel", "execSQL fail on create ping table");
        }
    }

    private List<z0> e() {
        ArrayList arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            Cursor cursorA = e0.f().a(f);
            if (cursorA != null) {
                try {
                    int columnIndex = cursorA.getColumnIndex("mnc");
                    int columnIndex2 = cursorA.getColumnIndex("domain");
                    int columnIndex3 = cursorA.getColumnIndex("networkType");
                    int columnIndex4 = cursorA.getColumnIndex("ping");
                    int columnIndex5 = cursorA.getColumnIndex(l);
                    int columnIndex6 = cursorA.getColumnIndex("pingStatus");
                    while (cursorA.moveToNext()) {
                        z0 z0Var = new z0();
                        z0Var.b(cursorA.getString(columnIndex));
                        z0Var.a(cursorA.getInt(columnIndex3));
                        z0Var.a(cursorA.getString(columnIndex2));
                        z0Var.b(cursorA.getInt(columnIndex4));
                        z0Var.c(cursorA.getInt(columnIndex6));
                        z0Var.a(cursorA.getLong(columnIndex5));
                        arrayList.add(z0Var);
                    }
                    if (e0.f().a(e0.f().c(), f, (String) null, (String[]) null) == 1) {
                        Logger.i("WebSocketPingModel", "InitModel getModuleTrainDataFormDB success");
                    }
                } catch (Throwable unused) {
                    cursor = cursorA;
                    try {
                        Logger.e("WebSocketPingModel", "meet exception when getModuleTrainDataFormDB");
                        return arrayList;
                    } finally {
                        IoUtils.close(cursor);
                    }
                }
            }
            IoUtils.close(cursorA);
            return arrayList;
        } catch (Throwable unused2) {
        }
    }

    public int a(String str, int i2, String str2) {
        String strB = b(str, i2, str2);
        if (this.a.containsKey(strB)) {
            return this.a.get(strB).d();
        }
        return 0;
    }

    public Map<String, Integer> a(int i2, String str, int i3, String str2) {
        int iE;
        HashMap map = new HashMap();
        z0 z0Var = this.a.get(b(str, i3, str2));
        if (z0Var == null || System.currentTimeMillis() - z0Var.f() >= d) {
            map.put("ping", Integer.valueOf(i2));
            iE = 1;
        } else {
            map.put("ping", Integer.valueOf(z0Var.d()));
            iE = z0Var.e();
        }
        map.put("pingStatus", Integer.valueOf(iE));
        return map;
    }

    @Override // com.huawei.hms.network.embedded.i0
    public void a() {
        d();
    }

    @Override // com.huawei.hms.network.embedded.i0
    public void a(SQLiteDatabase sQLiteDatabase) {
        b(sQLiteDatabase);
    }

    @Override // com.huawei.hms.network.embedded.i0
    public void a(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
    }

    public void a(a1 a1Var) {
        if (a1Var.k() == 0 || a1Var.k() == -1) {
            return;
        }
        List<b1> arrayList = this.b.get(a(a1Var.h(), a1Var.k()));
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        arrayList.add(new b1(a1Var.k() == 1 ? a1Var.o() : a1Var.i(), System.currentTimeMillis()));
        this.b.put(a(a1Var.h(), a1Var.k()), arrayList);
    }

    @Override // com.huawei.hms.network.embedded.i0
    public void a(Object obj) {
    }

    public void a(String str, int i2, String str2, int i3, int i4) {
        Logger.v("WebSocketPingModel", "updateDbData, mnc:" + str + ", networkType:" + i2 + ", domain:" + str2 + ", ping:" + i3 + ", pingStatus:" + i4);
        SQLiteDatabase sQLiteDatabaseD = e0.f().d();
        if (sQLiteDatabaseD != null) {
            try {
                try {
                    sQLiteDatabaseD.beginTransaction();
                    ContentValues contentValues = new ContentValues();
                    if (this.a.containsKey(b(str, i2, str2))) {
                        contentValues.put("ping", Integer.valueOf(i3));
                        contentValues.put("pingStatus", Integer.valueOf(i4));
                        contentValues.put(l, Long.valueOf(System.currentTimeMillis()));
                        e0.f().a(f, contentValues, "mnc=? AND networkType=? AND domain=?", new String[]{str, i2 + "", str2});
                    } else {
                        contentValues.put("mnc", str);
                        contentValues.put("networkType", Integer.valueOf(i2));
                        contentValues.put("domain", str2);
                        contentValues.put("ping", Integer.valueOf(i3));
                        contentValues.put("pingStatus", Integer.valueOf(i4));
                        contentValues.put(l, Long.valueOf(System.currentTimeMillis()));
                        e0.f().a(f, contentValues);
                    }
                    sQLiteDatabaseD.setTransactionSuccessful();
                } catch (Throwable unused) {
                    Logger.w("WebSocketPingModel", "Transaction will roll back in update ping mode data");
                }
                sQLiteDatabaseD.endTransaction();
                this.a.put(b(str, i2, str2), new z0(str, i2, str2, i3, i4, System.currentTimeMillis()));
            } catch (Throwable th) {
                sQLiteDatabaseD.endTransaction();
                throw th;
            }
        }
    }

    public synchronized float b(a1 a1Var) {
        List<b1> list = this.b.get(a(a1Var.h(), a1Var.k()));
        if (list == null) {
            return 0.0f;
        }
        Iterator<b1> it2 = list.iterator();
        while (it2.hasNext()) {
            if (!a(it2.next())) {
                it2.remove();
            }
        }
        if (list.size() < 2) {
            return 0.0f;
        }
        double dPow = AudioStats.AUDIO_AMPLITUDE_NONE;
        double dA = 0.0d;
        for (int i2 = 0; i2 < list.size(); i2++) {
            dA += list.get(i2).a();
        }
        double size = dA / ((double) list.size());
        for (int i3 = 0; i3 < list.size(); i3++) {
            dPow += Math.pow(list.get(i3).a() - size, 2.0d);
        }
        float size2 = (float) (dPow / ((double) (list.size() - 1)));
        Logger.v("WebSocketPingModel", "movingSpeed is " + size2);
        return size2;
    }

    @Override // com.huawei.hms.network.embedded.i0
    public Object b() {
        Cursor cursorA;
        try {
            cursorA = e0.f().a(f, null, null, null, null, null, null);
            try {
                int columnIndex = cursorA.getColumnIndex("mnc");
                int columnIndex2 = cursorA.getColumnIndex("networkType");
                int columnIndex3 = cursorA.getColumnIndex("domain");
                int columnIndex4 = cursorA.getColumnIndex("ping");
                int columnIndex5 = cursorA.getColumnIndex("pingStatus");
                int columnIndex6 = cursorA.getColumnIndex(l);
                Logger.i("WebSocketPingModel", "size " + cursorA.getCount());
                while (cursorA.moveToNext()) {
                    z0 z0Var = new z0();
                    z0Var.b(cursorA.getString(columnIndex));
                    z0Var.a(cursorA.getInt(columnIndex2));
                    z0Var.a(cursorA.getString(columnIndex3));
                    z0Var.b(cursorA.getInt(columnIndex4));
                    z0Var.c(cursorA.getInt(columnIndex5));
                    z0Var.a(cursorA.getLong(columnIndex6));
                    this.a.put(b(z0Var.b(), z0Var.c(), z0Var.a()), z0Var);
                }
            } catch (Throwable unused) {
                try {
                    Logger.e("WebSocketPingModel", "meet exception when getting ping model train data");
                } catch (Throwable th) {
                    IoUtils.close(cursorA);
                    throw th;
                }
            }
        } catch (Throwable unused2) {
            cursorA = null;
        }
        IoUtils.close(cursorA);
        return this.a;
    }

    @Override // com.huawei.hms.network.embedded.i0
    public Object c() {
        return null;
    }

    @Override // com.huawei.hms.network.embedded.i0
    public void clear() {
    }

    public void d() {
        List<z0> listE = e();
        if (listE.isEmpty()) {
            return;
        }
        for (z0 z0Var : listE) {
            a(z0Var.b(), z0Var.c(), z0Var.a(), z0Var.d(), z0Var.e());
        }
    }
}
