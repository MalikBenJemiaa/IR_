package com.huawei.hms.scankit.p;

import android.content.Context;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: MsModel.java */
/* JADX INFO: loaded from: classes4.dex */
public class h4 {
    private static byte[] a;
    private static byte[] b;
    private static byte[] c;

    public static byte[] a() {
        return b;
    }

    public static byte[] b() {
        return c;
    }

    public static void c(Context context, String str) {
        y3.d("MsModel", "load model...." + str);
        if (a != null) {
            return;
        }
        InputStream inputStreamOpen = null;
        try {
            try {
                try {
                    inputStreamOpen = context.getAssets().open(str);
                    y3.d("MsModel", "inputStream" + inputStreamOpen);
                    byte[] bArr = new byte[inputStreamOpen.available()];
                    inputStreamOpen.read(bArr);
                    inputStreamOpen.close();
                    a = bArr;
                    inputStreamOpen.close();
                } catch (IOException unused) {
                    y3.b("MsModel", "loadModel IOException");
                    if (inputStreamOpen != null) {
                        inputStreamOpen.close();
                    }
                } catch (Exception unused2) {
                    y3.b("MsModel", "loadModel Exception");
                    if (inputStreamOpen != null) {
                        inputStreamOpen.close();
                    }
                }
            } catch (Throwable th) {
                if (inputStreamOpen != null) {
                    try {
                        inputStreamOpen.close();
                    } catch (IOException unused3) {
                        y3.b("MsModel", "loadModel inputStream.close() IOException");
                    }
                }
                throw th;
            }
        } catch (IOException unused4) {
            y3.b("MsModel", "loadModel inputStream.close() IOException");
        }
    }

    public static void a(Context context, String str) {
        y3.d("MsModel", "load angle model...." + str);
        if (b != null) {
            return;
        }
        InputStream inputStreamOpen = null;
        try {
            try {
                try {
                    inputStreamOpen = context.getAssets().open(str);
                    y3.d("MsModel", "3inputStream" + inputStreamOpen);
                    byte[] bArr = new byte[inputStreamOpen.available()];
                    inputStreamOpen.read(bArr);
                    inputStreamOpen.close();
                    b = bArr;
                    inputStreamOpen.close();
                } catch (IOException unused) {
                    y3.b("MsModel", "loadAngleModel IOException");
                    if (inputStreamOpen != null) {
                        inputStreamOpen.close();
                    }
                } catch (Exception unused2) {
                    y3.b("MsModel", "loadAngleModel Exception");
                    if (inputStreamOpen != null) {
                        inputStreamOpen.close();
                    }
                }
            } catch (Throwable th) {
                if (inputStreamOpen != null) {
                    try {
                        inputStreamOpen.close();
                    } catch (IOException unused3) {
                        y3.b("MsModel", "loadAngleModel inputStream.close() IOException");
                    }
                }
                throw th;
            }
        } catch (IOException unused4) {
            y3.b("MsModel", "loadAngleModel inputStream.close() IOException");
        }
    }

    public static void b(Context context, String str) {
        y3.d("MsModel", "load corner model...." + str);
        if (c != null) {
            return;
        }
        InputStream inputStreamOpen = null;
        try {
            try {
                try {
                    inputStreamOpen = context.getAssets().open(str);
                    y3.d("MsModel", "4inputStream" + inputStreamOpen);
                    byte[] bArr = new byte[inputStreamOpen.available()];
                    inputStreamOpen.read(bArr);
                    inputStreamOpen.close();
                    c = bArr;
                    inputStreamOpen.close();
                } catch (IOException unused) {
                    y3.b("MsModel", "loadConerModel IOException");
                    if (inputStreamOpen != null) {
                        inputStreamOpen.close();
                    }
                } catch (Exception unused2) {
                    y3.b("MsModel", "loadConerModel Exception");
                    if (inputStreamOpen != null) {
                        inputStreamOpen.close();
                    }
                }
            } catch (Throwable th) {
                if (inputStreamOpen != null) {
                    try {
                        inputStreamOpen.close();
                    } catch (IOException unused3) {
                        y3.b("MsModel", "loadConerModel inputStream.close() IOException");
                    }
                }
                throw th;
            }
        } catch (IOException unused4) {
            y3.b("MsModel", "loadConerModel inputStream.close() IOException");
        }
    }

    public static byte[] c() {
        return a;
    }
}
