package com.huawei.hms.network.embedded;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.NetworkKitSQLiteOpenHelper;
import com.huawei.hms.network.inner.api.PolicyNetworkService;
import com.tekartik.sqflite.Constant;
import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
public class e0 {
    public static final String a = "e0";
    public static final String b = "restclient_dynamic_AI.db";
    public static final String c = "restclient_AI.db";
    public static String d = "restclient_AI.db";
    public static String e;

    public static class b {
        public static final e0 a = new e0();
    }

    public e0() {
        f0.c().a(NetworkKitSQLiteOpenHelper.getInstance().getNetworkKitWritableDatabase());
    }

    public static void a(Bundle bundle) {
        e = NetworkKitSQLiteOpenHelper.getInstance().getDbName();
        if (bundle.getBoolean(PolicyNetworkService.NetworkServiceConstants.IS_DYNAMIC)) {
            d = b;
        }
    }

    private boolean e() {
        SQLiteDatabase networkKitReadableDatabase = NetworkKitSQLiteOpenHelper.getInstance().getNetworkKitReadableDatabase();
        if (networkKitReadableDatabase == null) {
            return false;
        }
        String strReplace = networkKitReadableDatabase.getPath().replace(e, d);
        NetworkKitSQLiteOpenHelper.getInstance().deleteDbFileByPath(strReplace + NetworkKitSQLiteOpenHelper.getInstance().getDbNameSuffix());
        return NetworkKitSQLiteOpenHelper.getInstance().deleteDbFileByPath(strReplace);
    }

    public static e0 f() {
        return b.a;
    }

    private boolean g() {
        SQLiteDatabase networkKitReadableDatabase = NetworkKitSQLiteOpenHelper.getInstance().getNetworkKitReadableDatabase();
        if (networkKitReadableDatabase != null) {
            return new File(networkKitReadableDatabase.getPath().replace(e, d)).exists();
        }
        return false;
    }

    public int a(String str, ContentValues contentValues, String str2, String[] strArr) {
        Logger.i(a, Constant.METHOD_UPDATE);
        SQLiteDatabase sQLiteDatabaseD = d();
        if (sQLiteDatabaseD != null) {
            return sQLiteDatabaseD.update(str, contentValues, str2, strArr);
        }
        return -1;
    }

    public int a(String str, String str2, String str3, String[] strArr) {
        SQLiteDatabase dbByName = NetworkKitSQLiteOpenHelper.getInstance().getDbByName(str);
        if (dbByName != null) {
            return dbByName.delete(str2, str3, strArr);
        }
        return -1;
    }

    public int a(String str, String str2, String[] strArr) {
        SQLiteDatabase sQLiteDatabaseD = d();
        if (sQLiteDatabaseD != null) {
            return sQLiteDatabaseD.delete(str, str2, strArr);
        }
        return -1;
    }

    public long a(String str, ContentValues contentValues) {
        SQLiteDatabase sQLiteDatabaseD = d();
        if (sQLiteDatabaseD != null) {
            return sQLiteDatabaseD.insert(str, null, contentValues);
        }
        return -1L;
    }

    public Cursor a(String str) {
        String str2;
        if (!NetworkKitSQLiteOpenHelper.getInstance().tabbleIsExistInDB(d, str)) {
            return null;
        }
        try {
            str2 = str;
            try {
                return f().a(f().c(), str2, (String[]) null, (String) null, (String[]) null, (String) null, (String) null, (String) null);
            } catch (Throwable unused) {
                Logger.e(a, "meet exception when getCursorByTableName table:" + str2);
                return null;
            }
        } catch (Throwable unused2) {
            str2 = str;
        }
    }

    public Cursor a(String str, String str2, String[] strArr, String str3, String[] strArr2, String str4, String str5, String str6) {
        return a(str, str2, strArr, str3, strArr2, str4, str5, str6, null);
    }

    public Cursor a(String str, String str2, String[] strArr, String str3, String[] strArr2, String str4, String str5, String str6, String str7) {
        Logger.i(a, "query form DB " + str);
        SQLiteDatabase dbByName = NetworkKitSQLiteOpenHelper.getInstance().getDbByName(str);
        if (dbByName != null) {
            return dbByName.query(str2, strArr, str3, strArr2, str4, str5, str6, str7);
        }
        return null;
    }

    public Cursor a(String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5) {
        return a(str, strArr, str2, strArr2, str3, str4, str5, (String) null);
    }

    public Cursor a(String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5, String str6) {
        Logger.i(a, "query");
        SQLiteDatabase networkKitReadableDatabase = NetworkKitSQLiteOpenHelper.getInstance().getNetworkKitReadableDatabase();
        if (networkKitReadableDatabase != null) {
            return networkKitReadableDatabase.query(str, strArr, str2, strArr2, str3, str4, str5, str6);
        }
        return null;
    }

    public void a() {
        if (!f().g()) {
            Logger.i(a, "checkDate, old db is not exists");
            return;
        }
        Logger.e(a, "checkDate, start deal old data");
        f0.c().a();
        e();
    }

    public void b() {
        Logger.i(a, "clearUnusedDb");
        SQLiteDatabase networkkitUnusedDbDB = NetworkKitSQLiteOpenHelper.getInstance().getNetworkkitUnusedDbDB();
        if (networkkitUnusedDbDB != null) {
            try {
                try {
                    networkkitUnusedDbDB.beginTransaction();
                    networkkitUnusedDbDB.delete(h1.f, null, null);
                    networkkitUnusedDbDB.delete(r0.e, null, null);
                    networkkitUnusedDbDB.setTransactionSuccessful();
                } finally {
                    networkkitUnusedDbDB.endTransaction();
                }
            } catch (Throwable unused) {
                Logger.w(a, "Transaction will roll back in clear unused db data");
            }
        }
    }

    public String c() {
        return d;
    }

    public SQLiteDatabase d() {
        return NetworkKitSQLiteOpenHelper.getInstance().getNetworkKitWritableDatabase();
    }
}
