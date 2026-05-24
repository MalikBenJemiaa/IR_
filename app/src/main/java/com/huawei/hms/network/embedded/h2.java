package com.huawei.hms.network.embedded;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import com.huawei.hms.framework.common.ContextHolder;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.NetworkKitSQLiteOpenHelper;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class h2 {
    public static final String a = "FileCacheManager";
    public static final String b = "restclient_dns.db";
    public static final String c = "restclient_dynamic_dns.db";
    public static String d = "restclient_dns.db";
    public static final String f = "dns_domain";
    public static final String g = "domain";
    public static final String h = "ip";
    public static final String i = "ttl";
    public static final String j = "source";
    public static volatile SQLiteDatabase l;
    public static final String e = "createTime";
    public static final String[] k = {"domain", "ip", "ttl", "source", e};

    static {
        if (ContextHolder.getKitContext() != null) {
            d = c;
        }
    }

    public static g2 a(String str, r2 r2Var) {
        JSONObject jSONObject;
        g2 g2Var;
        g2 g2Var2 = null;
        if (d2.b(r2Var)) {
            return null;
        }
        try {
            jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            Iterator<String> it2 = r2Var.d().iterator();
            while (it2.hasNext()) {
                jSONArray.put(it2.next());
            }
            jSONObject.put("address", jSONArray);
            g2Var = new g2();
        } catch (JSONException unused) {
        }
        try {
            g2Var.e = r2Var.e();
            g2Var.a = str;
            g2Var.b = jSONObject.toString();
            g2Var.d = r2Var.b();
            return g2Var;
        } catch (JSONException unused2) {
            g2Var2 = g2Var;
            Logger.w(a, "ConvertAddress Failed:" + r2Var.toString());
            return g2Var2;
        }
    }

    public static r2 a(g2 g2Var) {
        r2 r2Var = new r2();
        try {
            JSONArray jSONArray = new JSONObject(g2Var.b).getJSONArray("address");
            int length = jSONArray.length();
            for (int i2 = 0; i2 < length; i2++) {
                r2Var.a(jSONArray.getString(i2));
            }
        } catch (JSONException unused) {
            Logger.w(a, "ConvertAddress Failed:" + g2Var.toString());
        }
        r2Var.b(g2Var.c);
        r2Var.a(g2Var.d);
        r2Var.b(g2Var.e);
        r2Var.a(1);
        return r2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x008d A[PHI: r4
  0x008d: PHI (r4v3 android.database.Cursor) = (r4v2 android.database.Cursor), (r4v4 android.database.Cursor) binds: [B:23:0x008b, B:17:0x0066] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.huawei.hms.network.embedded.r2 a(java.lang.String r14) {
        /*
            com.huawei.hms.network.embedded.r2 r1 = new com.huawei.hms.network.embedded.r2
            r1.<init>()
            boolean r0 = android.text.TextUtils.isEmpty(r14)
            java.lang.String r2 = "FileCacheManager"
            if (r0 == 0) goto L13
            java.lang.String r14 = "invalid parameter: domain is null"
            com.huawei.hms.framework.common.Logger.w(r2, r14)
            return r1
        L13:
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r4 = 0
            android.database.sqlite.SQLiteDatabase r5 = d()     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L6c
            java.lang.String r6 = "dns_domain"
            java.lang.String[] r7 = com.huawei.hms.network.embedded.h2.k     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L6c
            java.lang.String r8 = "domain=?"
            r0 = 1
            java.lang.String[] r9 = new java.lang.String[r0]     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L6c
            r13 = 0
            r9[r13] = r14     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L6c
            r11 = 0
            r12 = 0
            r10 = 0
            android.database.Cursor r4 = r5.query(r6, r7, r8, r9, r10, r11, r12)     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L6c
            int r5 = r4.getCount()     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L6c
            if (r5 <= 0) goto L66
        L36:
            boolean r5 = r4.moveToNext()     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L6c
            if (r5 == 0) goto L66
            com.huawei.hms.network.embedded.g2 r5 = new com.huawei.hms.network.embedded.g2     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L6c
            r5.<init>()     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L6c
            java.lang.String r6 = r4.getString(r13)     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L6c
            r5.a = r6     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L6c
            java.lang.String r6 = r4.getString(r0)     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L6c
            r5.b = r6     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L6c
            r6 = 2
            long r6 = r4.getLong(r6)     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L6c
            r5.c = r6     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L6c
            r6 = 3
            int r6 = r4.getInt(r6)     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L6c
            r5.e = r6     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L6c
            r6 = 4
            long r6 = r4.getLong(r6)     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L6c
            r5.d = r6     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L6c
            r3.add(r5)     // Catch: java.lang.Throwable -> L69 java.lang.Exception -> L6c
            goto L36
        L66:
            if (r4 == 0) goto L90
            goto L8d
        L69:
            r0 = move-exception
            r14 = r0
            goto Lb0
        L6c:
            r0 = move-exception
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L69
            r5.<init>()     // Catch: java.lang.Throwable -> L69
            java.lang.String r6 = "query exception:"
            java.lang.StringBuilder r5 = r5.append(r6)     // Catch: java.lang.Throwable -> L69
            java.lang.Class r0 = r0.getClass()     // Catch: java.lang.Throwable -> L69
            java.lang.String r0 = r0.getSimpleName()     // Catch: java.lang.Throwable -> L69
            java.lang.StringBuilder r0 = r5.append(r0)     // Catch: java.lang.Throwable -> L69
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L69
            com.huawei.hms.framework.common.Logger.w(r2, r0)     // Catch: java.lang.Throwable -> L69
            if (r4 == 0) goto L90
        L8d:
            r4.close()
        L90:
            java.util.Iterator r0 = r3.iterator()
        L94:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto Laf
            java.lang.Object r2 = r0.next()
            com.huawei.hms.network.embedded.g2 r2 = (com.huawei.hms.network.embedded.g2) r2
            boolean r3 = r2.a()
            if (r3 == 0) goto Laa
            b(r14)
            goto L94
        Laa:
            com.huawei.hms.network.embedded.r2 r1 = a(r2)
            goto L94
        Laf:
            return r1
        Lb0:
            if (r4 == 0) goto Lb5
            r4.close()
        Lb5:
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.network.embedded.h2.a(java.lang.String):com.huawei.hms.network.embedded.r2");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.HashMap<java.lang.String, com.huawei.hms.network.embedded.r2> a(android.database.sqlite.SQLiteDatabase r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 219
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.network.embedded.h2.a(android.database.sqlite.SQLiteDatabase):java.util.HashMap");
    }

    public static void a() {
        if (l != null) {
            String strReplace = l.getPath().replace(NetworkKitSQLiteOpenHelper.getInstance().getDbName(), d);
            if (new File(strReplace).exists()) {
                HashMap<String, r2> mapC = c();
                if (!mapC.isEmpty()) {
                    for (Map.Entry<String, r2> entry : mapC.entrySet()) {
                        b(entry.getKey(), entry.getValue());
                    }
                }
                NetworkKitSQLiteOpenHelper.getInstance().deleteDbFileByPath(strReplace);
                NetworkKitSQLiteOpenHelper.getInstance().deleteDbFileByPath(strReplace + NetworkKitSQLiteOpenHelper.getInstance().getDbNameSuffix());
            }
        }
    }

    public static boolean a(SQLiteDatabase sQLiteDatabase, g2 g2Var) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("domain", g2Var.a);
        contentValues.put("ip", g2Var.b);
        contentValues.put("ttl", Long.valueOf(g2Var.c));
        contentValues.put("source", Integer.valueOf(g2Var.e));
        contentValues.put(e, Long.valueOf(g2Var.d));
        return sQLiteDatabase.replace(f, "", contentValues) > 0;
    }

    public static HashMap<String, r2> b() {
        return a(d());
    }

    public static boolean b(String str) {
        if (TextUtils.isEmpty(str)) {
            Logger.w(a, "invalid parameter: domain is null");
            return false;
        }
        Logger.v(a, "file cache remove operation:" + str);
        try {
            return d().delete(f, "domain=?", new String[]{str}) >= 0;
        } catch (Exception e2) {
            Logger.i(a, "remove exception:" + e2.getClass().getSimpleName());
            return false;
        }
    }

    public static boolean b(String str, r2 r2Var) {
        if (TextUtils.isEmpty(str)) {
            Logger.w(a, "invalid parameter: domain is null");
            return false;
        }
        Logger.v(a, "insertOrUpdateAddress: %s", str);
        g2 g2VarA = a(str, r2Var);
        if (g2VarA == null) {
            Logger.w(a, "convert address failed, domain:", str);
            return false;
        }
        try {
            SQLiteDatabase sQLiteDatabaseD = d();
            sQLiteDatabaseD.delete(f, "domain=?", new String[]{str});
            return a(sQLiteDatabaseD, g2VarA);
        } catch (Exception e2) {
            Logger.w(a, "insert exception:" + e2.getClass().getSimpleName());
            return false;
        }
    }

    public static HashMap<String, r2> c() {
        return a(NetworkKitSQLiteOpenHelper.getInstance().getDbByName(d));
    }

    public static SQLiteDatabase d() throws SQLiteException {
        if (y1.k().b() == null) {
            throw new SQLiteException("Can't acce ss database");
        }
        synchronized (h2.class) {
            if (l == null) {
                l = NetworkKitSQLiteOpenHelper.getInstance().getNetworkKitWritableDatabase();
                if (l != null) {
                    l.execSQL("Create table if not exists dns_domain( _id INTEGER PRIMARY KEY AUTOINCREMENT, domain TEXT UNIQUE, ip TEXT, ttl TEXT, source INTEGER, createTime INTEGER);");
                    a();
                }
            }
        }
        if (l != null) {
            return l;
        }
        throw new SQLiteException("Can't access database");
    }

    public static boolean e() {
        Logger.v(a, "file cache removeAll operation");
        try {
            d().execSQL("delete from dns_domain");
            SQLiteDatabase networkkitUnusedDbDB = NetworkKitSQLiteOpenHelper.getInstance().getNetworkkitUnusedDbDB();
            if (networkkitUnusedDbDB != null) {
                networkkitUnusedDbDB.execSQL("delete from dns_domain");
            }
            return true;
        } catch (Exception e2) {
            Logger.i(a, "remove exception:" + e2.getClass().getSimpleName());
            return false;
        }
    }
}
