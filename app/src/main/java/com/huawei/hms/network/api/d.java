package com.huawei.hms.network.api;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import com.huawei.hms.framework.common.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class d extends ContextWrapper {
    private static final String e = "NetworkKitContextWrapper";
    private final ClassLoader a;
    private final Resources b;
    private final Resources c;
    PackageInfo d;

    public d(Context context, String[] strArr) {
        super(context);
        this.a = new b(a.a(context, strArr), a.b(context, strArr), context.getClassLoader());
        this.c = a(strArr);
        this.b = context.getResources();
        Logger.i(e, "Create dynamicContext success.");
    }

    private Resources a(String[] strArr) {
        if (strArr != null && strArr.length > 0) {
            PackageInfo packageArchiveInfo = getBaseContext().getPackageManager().getPackageArchiveInfo(strArr[0], 128);
            this.d = packageArchiveInfo;
            ApplicationInfo applicationInfo = packageArchiveInfo.applicationInfo;
            applicationInfo.publicSourceDir = strArr[0];
            applicationInfo.sourceDir = strArr[0];
            applicationInfo.splitPublicSourceDirs = strArr;
            applicationInfo.splitSourceDirs = strArr;
            try {
                return getBaseContext().getPackageManager().getResourcesForApplication(this.d.applicationInfo);
            } catch (PackageManager.NameNotFoundException e2) {
                Logger.e(e, "NameNotFoundException:", e2);
            }
        }
        return null;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final ClassLoader getClassLoader() {
        return this.a;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public String getPackageName() {
        return this.d.packageName;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Resources getResources() {
        Resources resources = this.c;
        return resources == null ? this.b : resources;
    }
}
