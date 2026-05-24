package com.huawei.hms.network.embedded;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.huawei.hms.framework.common.IoUtils;
import com.huawei.hms.framework.common.Logger;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class r0 implements i0 {
    public static final String d = "r0";
    public static final String f = "domain";
    public static final String h = "score";
    public Map<String, Map<String, Integer>> a;
    public Map<String, List<Map.Entry<String, Integer>>> b;
    public final Object c = new Object();
    public static final String e = "table_domainrelation";
    public static final String g = "relationdomain";
    public static final String i = String.format(Locale.ENGLISH, "create table if not exists %s(%s varchar(128), %s varchar(128), %s integer)", e, "domain", g, "score");

    private void b(SQLiteDatabase sQLiteDatabase) {
        try {
            sQLiteDatabase.execSQL(i);
        } catch (SQLException unused) {
            Logger.e(d, "execSQL fail on create table");
        }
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

    @Override // com.huawei.hms.network.embedded.i0
    public void a(Object obj) {
        Map map = (Map) obj;
        SQLiteDatabase sQLiteDatabaseD = e0.f().d();
        if (map == null || map.size() == 0 || sQLiteDatabaseD == null) {
            return;
        }
        sQLiteDatabaseD.beginTransaction();
        try {
            try {
                Logger.i(d, "domainRelationModel update count:" + map.size());
                for (p0 p0Var : map.values()) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("score", Integer.valueOf(p0Var.c()));
                    if (p0Var.d() == 0) {
                        contentValues.put("domain", p0Var.a());
                        contentValues.put(g, p0Var.b());
                        e0.f().a(e, contentValues);
                    } else {
                        e0.f().a(e, contentValues, "domain=? AND relationdomain=?", new String[]{p0Var.a(), p0Var.b()});
                    }
                }
                sQLiteDatabaseD.setTransactionSuccessful();
            } catch (Throwable unused) {
                Logger.w(d, "Transaction will roll back in update relationModel trainData ");
            }
        } finally {
            sQLiteDatabaseD.endTransaction();
        }
    }

    @Override // com.huawei.hms.network.embedded.i0
    public Object b() {
        Map<String, Map<String, Integer>> map;
        Cursor cursorA;
        Map<String, Map<String, Integer>> map2 = this.a;
        if (map2 != null) {
            return map2;
        }
        synchronized (this.c) {
            if (this.a == null) {
                this.a = new HashMap();
                try {
                    cursorA = e0.f().a(e, null, null, null, null, null, null);
                    try {
                        int columnIndex = cursorA.getColumnIndex("domain");
                        int columnIndex2 = cursorA.getColumnIndex(g);
                        int columnIndex3 = cursorA.getColumnIndex("score");
                        Logger.i(d, "size " + cursorA.getCount());
                        while (cursorA.moveToNext()) {
                            String string = cursorA.getString(columnIndex);
                            String string2 = cursorA.getString(columnIndex2);
                            int i2 = cursorA.getInt(columnIndex3);
                            if (!this.a.containsKey(string)) {
                                this.a.put(string, new HashMap());
                            }
                            this.a.get(string).put(string2, Integer.valueOf(i2));
                        }
                    } catch (Throwable unused) {
                        try {
                            Logger.e(d, "meet exception when getting init model train data");
                        } finally {
                            IoUtils.close(cursorA);
                        }
                    }
                } catch (Throwable unused2) {
                    cursorA = null;
                }
            }
            map = this.a;
        }
        return map;
    }

    @Override // com.huawei.hms.network.embedded.i0
    public Object c() {
        Map<String, List<Map.Entry<String, Integer>>> map;
        Map<String, List<Map.Entry<String, Integer>>> map2 = this.b;
        if (map2 != null) {
            return map2;
        }
        synchronized (this.c) {
            if (this.b == null) {
                this.b = new HashMap();
                Cursor cursorA = null;
                try {
                    for (String str : this.a.keySet()) {
                        cursorA = e0.f().a(e, new String[]{"domain", g, "score"}, "domain=?", new String[]{str}, null, null, "score DESC");
                        int columnIndex = cursorA.getColumnIndex(g);
                        int columnIndex2 = cursorA.getColumnIndex("score");
                        Logger.i(d, "size " + cursorA.getCount());
                        while (cursorA.moveToNext()) {
                            if (!this.b.containsKey(str)) {
                                this.b.put(str, new ArrayList());
                            }
                            this.b.get(str).add(new AbstractMap.SimpleEntry(cursorA.getString(columnIndex), Integer.valueOf(cursorA.getInt(columnIndex2))));
                        }
                    }
                    IoUtils.close(cursorA);
                } catch (Throwable unused) {
                    Cursor cursor = cursorA;
                    try {
                        Logger.e(d, "meet exception when getting init model execute data");
                        IoUtils.close(cursor);
                    } catch (Throwable th) {
                        IoUtils.close(cursor);
                        throw th;
                    }
                }
            }
            map = this.b;
        }
        return map;
    }

    @Override // com.huawei.hms.network.embedded.i0
    public void clear() {
        synchronized (this.c) {
            this.a = new HashMap();
            this.b = new HashMap();
        }
    }

    public void d() {
        Cursor cursor = null;
        try {
            Cursor cursorA = e0.f().a(e);
            if (cursorA != null) {
                try {
                    int columnIndex = cursorA.getColumnIndex("domain");
                    int columnIndex2 = cursorA.getColumnIndex(g);
                    int columnIndex3 = cursorA.getColumnIndex("score");
                    while (cursorA.moveToNext()) {
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("domain", cursorA.getString(columnIndex));
                        contentValues.put(g, cursorA.getString(columnIndex2));
                        contentValues.put("score", Integer.valueOf(cursorA.getInt(columnIndex3)));
                        e0.f().a(e, contentValues);
                    }
                    if (e0.f().a(e0.f().c(), e, (String) null, (String[]) null) == 1) {
                        Logger.i(d, "InitModel checkTableDomainrelationData success");
                    }
                } catch (Throwable unused) {
                    cursor = cursorA;
                    try {
                        Logger.e(d, "meet exception when checkTableDomainrelationData");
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
}
