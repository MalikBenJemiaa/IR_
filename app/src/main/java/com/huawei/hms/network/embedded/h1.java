package com.huawei.hms.network.embedded;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.huawei.hms.framework.common.IoUtils;
import com.huawei.hms.framework.common.Logger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class h1 implements i0 {
    public static final String e = "h1";
    public static final String g = "domain";
    public static final String h = "score";
    public int a = 20;
    public ArrayList<String> b = null;
    public HashMap<String, int[]> c = new HashMap<>();
    public final Object d = new Object();
    public static final String f = "table_init";
    public static final String i = "conticnt";
    public static final String j = String.format(Locale.ENGLISH, "create table if not exists %s(%s varchar(128), %s integer, %s integer, primary key (%s))", f, "domain", "score", i, "domain");

    @Override // com.huawei.hms.network.embedded.i0
    public void a() {
        d();
    }

    @Override // com.huawei.hms.network.embedded.i0
    public void a(SQLiteDatabase sQLiteDatabase) {
        try {
            Logger.i(e, "InitModel create table");
            sQLiteDatabase.execSQL(j);
        } catch (SQLException unused) {
            Logger.e(e, "execSQL fail on create table");
        }
    }

    @Override // com.huawei.hms.network.embedded.i0
    public void a(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
    }

    @Override // com.huawei.hms.network.embedded.i0
    public void a(Object obj) {
        HashMap map = (HashMap) obj;
        ContentValues contentValues = new ContentValues();
        SQLiteDatabase sQLiteDatabaseD = e0.f().d();
        if (sQLiteDatabaseD != null) {
            try {
                try {
                    sQLiteDatabaseD.beginTransaction();
                    Logger.i(e, "initModel update count:" + map.size());
                    e0.f().a(f, null, null);
                    for (Map.Entry entry : map.entrySet()) {
                        int i2 = ((int[]) entry.getValue())[0];
                        int i3 = ((int[]) entry.getValue())[1];
                        contentValues.put("domain", (String) entry.getKey());
                        contentValues.put("score", Integer.valueOf(i2));
                        contentValues.put(i, Integer.valueOf(i3));
                        e0.f().a(f, contentValues);
                    }
                    sQLiteDatabaseD.setTransactionSuccessful();
                } catch (Throwable unused) {
                    Logger.w(e, "Transaction will roll back in update initModel trainData ");
                }
            } finally {
                sQLiteDatabaseD.endTransaction();
            }
        }
    }

    @Override // com.huawei.hms.network.embedded.i0
    public Object b() {
        Cursor cursorA;
        HashMap<String, int[]> map;
        synchronized (this.d) {
            try {
                cursorA = e0.f().a(f, null, null, null, null, null, null);
                try {
                    int columnIndex = cursorA.getColumnIndex("domain");
                    int columnIndex2 = cursorA.getColumnIndex("score");
                    int columnIndex3 = cursorA.getColumnIndex(i);
                    Logger.i(e, "size " + cursorA.getCount());
                    while (cursorA.moveToNext()) {
                        this.c.put(cursorA.getString(columnIndex), new int[]{cursorA.getInt(columnIndex2), cursorA.getInt(columnIndex3)});
                    }
                } catch (Throwable unused) {
                    try {
                        Logger.e(e, "meet exception when getting init model train data");
                    } finally {
                        IoUtils.close(cursorA);
                    }
                }
            } catch (Throwable unused2) {
                cursorA = null;
            }
            map = this.c;
        }
        return map;
    }

    @Override // com.huawei.hms.network.embedded.i0
    public Object c() {
        ArrayList<String> arrayList;
        Cursor cursorA;
        ArrayList<String> arrayList2 = this.b;
        if (arrayList2 != null) {
            return arrayList2;
        }
        synchronized (this.d) {
            if (this.b == null) {
                this.b = new ArrayList<>();
                try {
                    cursorA = e0.f().a(f, new String[]{"domain"}, (String) null, (String[]) null, (String) null, (String) null, "score DESC", Integer.toString(this.a));
                    if (cursorA != null) {
                        try {
                            int columnIndex = cursorA.getColumnIndex("domain");
                            Logger.i(e, "size " + cursorA.getCount());
                            while (cursorA.moveToNext()) {
                                this.b.add(cursorA.getString(columnIndex));
                            }
                        } catch (Throwable unused) {
                            try {
                                Logger.e(e, "meet exception when getting init model execute data");
                            } finally {
                                IoUtils.close(cursorA);
                            }
                        }
                    }
                } catch (Throwable unused2) {
                    cursorA = null;
                }
            }
            arrayList = this.b;
        }
        return arrayList;
    }

    @Override // com.huawei.hms.network.embedded.i0
    public void clear() {
        synchronized (this.d) {
            this.b = new ArrayList<>();
            this.c.clear();
        }
    }

    public void d() {
        Cursor cursor = null;
        try {
            Cursor cursorA = e0.f().a(f);
            if (cursorA != null) {
                try {
                    int columnIndex = cursorA.getColumnIndex("domain");
                    int columnIndex2 = cursorA.getColumnIndex("score");
                    int columnIndex3 = cursorA.getColumnIndex(i);
                    while (cursorA.moveToNext()) {
                        String string = cursorA.getString(columnIndex);
                        int i2 = cursorA.getInt(columnIndex2);
                        int i3 = cursorA.getInt(columnIndex3);
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("domain", string);
                        contentValues.put("score", Integer.valueOf(i2));
                        contentValues.put(i, Integer.valueOf(i3));
                        e0.f().a(f, contentValues);
                    }
                    if (e0.f().a(e0.f().c(), f, (String) null, (String[]) null) == 1) {
                        Logger.i(e, "InitModel checkTableInitData success");
                    }
                } catch (Throwable unused) {
                    cursor = cursorA;
                    try {
                        Logger.e(e, "meet exception when checkTableInitData");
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
