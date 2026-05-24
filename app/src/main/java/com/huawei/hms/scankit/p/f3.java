package com.huawei.hms.scankit.p;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.util.Log;
import android.util.SparseArray;
import com.huawei.hms.framework.common.SystemPropUtils;
import com.huawei.hms.framework.common.hianalytics.WiseOpenHianalyticsData;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.huawei.hms.ml.scan.HmsScan;
import com.huawei.hms.ml.scan.HmsScanBase;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: HaLog.java */
/* JADX INFO: loaded from: classes4.dex */
abstract class f3 {
    static String d = "FORMAT_UNKNOWN";
    static String e = "OTHER";
    static SparseArray<String> f = new a();
    static SparseArray<String> g = new b();
    Context a;
    LinkedHashMap<String, String> b = new LinkedHashMap<>();
    volatile long c;

    /* JADX INFO: compiled from: HaLog.java */
    class a extends SparseArray<String> {
        a() {
            put(HmsScanBase.AZTEC_SCAN_TYPE, "AZTEC");
            put(HmsScanBase.CODABAR_SCAN_TYPE, "CODABAR");
            put(HmsScanBase.CODE39_SCAN_TYPE, "CODE39");
            put(HmsScanBase.CODE93_SCAN_TYPE, "CODE93");
            put(HmsScanBase.CODE128_SCAN_TYPE, "CODE128");
            put(HmsScanBase.DATAMATRIX_SCAN_TYPE, "DATAMATRIX");
            put(HmsScanBase.EAN8_SCAN_TYPE, "EAN8");
            put(HmsScanBase.EAN13_SCAN_TYPE, "EAN13");
            put(HmsScanBase.ITF14_SCAN_TYPE, "ITF14");
            put(HmsScanBase.PDF417_SCAN_TYPE, "PDF417");
            put(HmsScanBase.QRCODE_SCAN_TYPE, "QRCODE");
            put(HmsScanBase.UPCCODE_A_SCAN_TYPE, "UPCCODE_A");
            put(HmsScanBase.UPCCODE_E_SCAN_TYPE, "UPCCODE_E");
            put(HmsScanBase.FORMAT_UNKNOWN, f3.d);
        }
    }

    /* JADX INFO: compiled from: HaLog.java */
    class b extends SparseArray<String> {
        b() {
            put(HmsScan.ARTICLE_NUMBER_FORM, "ARTICLE_NUMBER");
            put(HmsScan.EMAIL_CONTENT_FORM, "EMAIL_CONTENT");
            put(HmsScan.TEL_PHONE_NUMBER_FORM, "TEL_PHONE_NUMBER");
            put(HmsScan.PURE_TEXT_FORM, "PURE_TEXT");
            put(HmsScan.SMS_FORM, "SMS");
            put(HmsScan.URL_FORM, "URL");
            put(HmsScan.WIFI_CONNECT_INFO_FORM, "WIFI_CONNECT_INFO");
            put(HmsScan.EVENT_INFO_FORM, "EVENT_INFO");
            put(HmsScan.CONTACT_DETAIL_FORM, "CONTACT_DETAIL");
            put(HmsScan.DRIVER_INFO_FORM, "DRIVER_INFO");
            put(HmsScan.LOCATION_COORDINATE_FORM, "LOCATION_COORDINATE");
            put(HmsScan.ISBN_NUMBER_FORM, "ISBN_NUMBER");
            put(-1, f3.e);
        }
    }

    f3(Bundle bundle, Context context) {
        this.a = context;
        b(bundle);
    }

    private void b(Bundle bundle) {
        try {
            String packageName = this.a.getPackageName();
            this.b.put("package", packageName);
            if (bundle == null || !bundle.containsKey("appid")) {
                this.b.put("appid", packageName);
            } else {
                this.b.put("appid", bundle.getString("appid"));
            }
            PackageManager packageManager = this.a.getPackageManager();
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(packageName, 128);
            this.b.put("appName", applicationInfo.loadLabel(packageManager).toString());
            this.b.put("version", a(applicationInfo.metaData));
            String strD = d();
            this.b.put("hmscoreVersion", strD);
            this.b.put("isHMSCore", "unknown".equals(strD) ? "0" : "1");
        } catch (PackageManager.NameNotFoundException unused) {
            y3.b("HaLog", "PackageManager.NameNotFoundException");
        } catch (Exception unused2) {
            y3.b("HaLog", "initValue Exception");
        }
        try {
            this.b.put("sdkName", "scankit");
            this.b.put("algopt", b());
            this.b.put("isFullSdk", "LITESDK");
            this.b.put(WiseOpenHianalyticsData.UNION_APP_VERSION, c());
            if (l3.a) {
                this.b.put("apkVersion", l3.b);
            } else {
                this.b.put("apkVersion", "unknown");
            }
            this.b.put("service", "com.huawei.hms.scankit");
            this.b.put("operator", l3.b(this.a));
            this.b.put("networkType", l3.a(this.a));
            this.b.put("countryCode", l3.a(this.a, false));
            this.b.put("deviceType", l3.c());
            this.b.put("emuiVersion", l3.d());
            this.b.put("androidVersion", l3.a());
            this.b.put("deviceCategory", l3.b());
        } catch (RuntimeException unused3) {
            y3.b("HaLog", "initValue RuntimeException");
        } catch (Exception unused4) {
            y3.b("HaLog", "initValue Exception");
        }
    }

    private String c() {
        try {
            return this.a.getPackageManager().getPackageInfo(this.a.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException | Exception unused) {
            return "unknown";
        }
    }

    private String d() {
        try {
            return this.a.getPackageManager().getPackageInfo("com.huawei.hwid", 0).versionName;
        } catch (PackageManager.NameNotFoundException | Exception unused) {
            return "unknown";
        }
    }

    private boolean e() {
        try {
            String property = SystemPropUtils.getProperty("get", "ro.hw.country", "android.os.SystemProperties", GrsBaseInfo.CountryCodeSource.UNKNOWN);
            TelephonyManager telephonyManager = (TelephonyManager) this.a.getApplicationContext().getSystemService("phone");
            String networkCountryIso = telephonyManager.getNetworkCountryIso();
            String simCountryIso = telephonyManager.getSimCountryIso();
            if (com.huawei.hms.feature.dynamic.f.e.e.equalsIgnoreCase(property) && com.huawei.hms.feature.dynamic.f.e.e.equalsIgnoreCase(networkCountryIso)) {
                if (com.huawei.hms.feature.dynamic.f.e.e.equalsIgnoreCase(simCountryIso)) {
                    return true;
                }
            }
        } catch (RuntimeException | Exception unused) {
        }
        return false;
    }

    private boolean f() {
        return true;
    }

    boolean a() {
        if (c7.c(this.a)) {
            Log.i("HaLog", "allowLog: forbidLog ");
            return false;
        }
        Log.i("HaLog", "allowLog: allowLog ");
        try {
            if (!f() && !e()) {
                if (Settings.Secure.getInt(this.a.getContentResolver(), "hw_app_analytics_state", 0) != 1) {
                    return false;
                }
            }
            return true;
        } catch (RuntimeException | Exception unused) {
            return false;
        }
    }

    void g() {
        String str;
        y3.d("HaLog", "update HiAnalyticsLogUtils.apk_mode " + l3.a + " HiAnalyticsLogUtils.apkVersion " + l3.b);
        if (!l3.a || (str = l3.b) == null) {
            return;
        }
        this.b.put("apkVersion", str);
    }

    static String a(int i) {
        return f.get(i, d);
    }

    private String a(Bundle bundle) {
        String[] strArr = {"huawei_module_scankit_sdk_version", "com.huawei.hms.client.service.name:scan", "com.huawei.hms.client.service.name:scanplus", "com.huawei.hms.client.service.name:scankit"};
        if (bundle != null) {
            for (int i = 0; i < 4; i++) {
                String str = strArr[i];
                if (bundle.getString(str) != null) {
                    return bundle.getString(str);
                }
            }
            return "scankit:1.0.2.300";
        }
        return "scankit:1.0.2.300";
    }

    private String b() {
        if (Build.VERSION.SDK_INT == 24) {
            return "lite-noso";
        }
        return "lite";
    }

    static String b(int i) {
        return g.get(i, e);
    }
}
