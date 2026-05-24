package com.huawei.hms.network.embedded;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.text.TextUtils;
import com.huawei.hms.framework.common.ContextHolder;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.networkkit.embedded.R;

/* JADX INFO: loaded from: classes4.dex */
public class t2 {
    public static final String d = "HttpDnsHelper";
    public static final String e = "httpdns_accountId";
    public String a;
    public String b;
    public String c;

    public String a() {
        ApplicationInfo applicationInfo;
        if (!TextUtils.isEmpty(this.c)) {
            return this.c;
        }
        try {
            applicationInfo = ContextHolder.getAppContext().getPackageManager().getApplicationInfo(ContextHolder.getAppContext().getPackageName(), 128);
        } catch (PackageManager.NameNotFoundException e2) {
            Logger.w(d, "NameNotFoundException: ", e2);
            applicationInfo = null;
        }
        if (applicationInfo == null) {
            Logger.w(d, "appInfo == null ");
            return "";
        }
        Object obj = applicationInfo.metaData.get(e);
        if (obj == null) {
            return "";
        }
        this.c = obj.toString();
        Logger.v(d, "get accountId form metaData：" + this.c);
        return this.c;
    }

    public String b() {
        if (TextUtils.isEmpty(this.b)) {
            this.b = Uri.parse(c()).getHost();
        }
        return this.b;
    }

    public String c() {
        if (TextUtils.isEmpty(this.a)) {
            this.a = ContextHolder.getResourceContext().getString(R.string.networkkit_httpdns_domain);
        }
        return this.a;
    }
}
