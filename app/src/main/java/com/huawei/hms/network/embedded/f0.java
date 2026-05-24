package com.huawei.hms.network.embedded;

import android.database.sqlite.SQLiteDatabase;
import com.huawei.hms.framework.common.Logger;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class f0 {
    public static final String b = "AIDataManager";
    public Map<String, i0> a;

    public static class b {
        public static final f0 a = new f0();
    }

    public f0() {
        this.a = new ConcurrentHashMap();
    }

    public static f0 c() {
        return b.a;
    }

    public Object a(String str) {
        return b(str).b();
    }

    public void a() {
        Iterator<i0> it2 = this.a.values().iterator();
        while (it2.hasNext()) {
            it2.next().a();
        }
    }

    public void a(SQLiteDatabase sQLiteDatabase) {
        Iterator<i0> it2 = this.a.values().iterator();
        while (it2.hasNext()) {
            it2.next().a(sQLiteDatabase);
        }
    }

    public void a(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        Iterator<i0> it2 = this.a.values().iterator();
        while (it2.hasNext()) {
            it2.next().a(sQLiteDatabase, i, i2);
        }
    }

    public void a(String str, i0 i0Var) {
        this.a.put(str, i0Var);
    }

    public i0 b(String str) {
        return this.a.get(str);
    }

    public void b() {
        Logger.i(b, "clear pre connect data");
        SQLiteDatabase sQLiteDatabaseD = e0.f().d();
        if (sQLiteDatabaseD != null) {
            try {
                try {
                    sQLiteDatabaseD.beginTransaction();
                    e0.f().a(h1.f, null, null);
                    e0.f().a(r0.e, null, null);
                    sQLiteDatabaseD.setTransactionSuccessful();
                } catch (Throwable unused) {
                    Logger.w(b, "Transaction will roll back in clear data");
                }
                sQLiteDatabaseD.endTransaction();
                Iterator<i0> it2 = this.a.values().iterator();
                while (it2.hasNext()) {
                    it2.next().clear();
                }
                e0.f().b();
            } catch (Throwable th) {
                sQLiteDatabaseD.endTransaction();
                throw th;
            }
        }
    }
}
