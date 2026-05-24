package com.huawei.hms.network;

import android.content.Context;
import com.huawei.hms.feature.dynamic.DynamicModule;
import com.huawei.hms.framework.common.ExecutorsUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.PLSharedPreferences;
import com.huawei.hms.framework.common.StringUtils;
import com.huawei.hms.framework.common.Utils;
import com.huawei.hms.framework.common.hianalytics.LinkedHashMapPack;
import com.huawei.hms.network.api.d;
import com.huawei.hms.network.core.api.R;
import com.huawei.hms.network.embedded.z4;
import java.lang.reflect.InvocationTargetException;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class RemoteInitializer {
    private static final String b = "RemoteInitializer";
    private static final String c = "com.huawei.hms.feature.DynamicModuleInitializer";
    private static final String d = "initializeModule";
    private static final String e = "huawei_module_networkkit";
    private Context a;

    class a implements Runnable {
        final /* synthetic */ Context a;
        final /* synthetic */ ExecutorService b;

        /* JADX INFO: renamed from: com.huawei.hms.network.RemoteInitializer$a$a, reason: collision with other inner class name */
        class RunnableC0062a implements Runnable {
            final /* synthetic */ LinkedHashMapPack a;

            RunnableC0062a(LinkedHashMapPack linkedHashMapPack) {
                this.a = linkedHashMapPack;
            }

            @Override // java.lang.Runnable
            public void run() {
                PLSharedPreferences pLSharedPreferences = new PLSharedPreferences(a.this.a, b.i);
                for (Map.Entry<String, String> entry : this.a.getAll().entrySet()) {
                    pLSharedPreferences.putString(entry.getKey(), entry.getValue());
                }
            }
        }

        a(Context context, ExecutorService executorService) {
            this.a = context;
            this.b = executorService;
        }

        @Override // java.lang.Runnable
        public void run() {
            LinkedHashMapPack linkedHashMapPack = new LinkedHashMapPack();
            boolean z = false;
            linkedHashMapPack.put("req_start_time", Utils.getCurrentTime(false));
            long currentTime = Utils.getCurrentTime(true);
            Context contextA = RemoteInitializer.this.a(RemoteInitializer.e, this.a, linkedHashMapPack);
            RemoteInitializer.this.a = contextA;
            if (contextA != null) {
                String[] stringArray = this.a.getResources().getStringArray(R.array.huawei_module_network_services);
                if (stringArray.length > 0) {
                    String[] strArr = new String[stringArray.length + 1];
                    strArr[0] = contextA.getPackageCodePath();
                    JSONArray jSONArray = new JSONArray();
                    int length = stringArray.length;
                    int i = 0;
                    int i2 = 0;
                    while (i < length) {
                        String str = stringArray[i];
                        LinkedHashMapPack linkedHashMapPack2 = new LinkedHashMapPack();
                        linkedHashMapPack2.put("split_module", str);
                        boolean z2 = z;
                        Context contextA2 = RemoteInitializer.this.a(str, this.a, linkedHashMapPack2);
                        jSONArray.put(new JSONObject(linkedHashMapPack2.getAll()));
                        if (contextA2 != null) {
                            Logger.w(RemoteInitializer.b, "load module " + str + " success");
                            i2++;
                            strArr[i2] = contextA2.getPackageCodePath();
                        }
                        i++;
                        z = z2;
                    }
                    boolean z3 = z;
                    linkedHashMapPack.put(z4.SPILT_MODULES_MSG, jSONArray.toString());
                    if (i2 > 0) {
                        RemoteInitializer.this.a = new d(this.a, strArr);
                        try {
                            Class<?> clsLoadClass = RemoteInitializer.this.a.getClassLoader().loadClass(RemoteInitializer.c);
                            Class<?>[] clsArr = new Class[1];
                            clsArr[z3 ? 1 : 0] = Context.class;
                            clsLoadClass.getDeclaredMethod(RemoteInitializer.d, clsArr).invoke(null, RemoteInitializer.this.a);
                        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
                            Logger.w(RemoteInitializer.b, "initializeModule reflection call failed" + StringUtils.anonymizeMessage(e.getMessage()));
                        }
                    }
                }
            }
            linkedHashMapPack.put("total_time", Utils.getCurrentTime(true) - currentTime);
            this.b.execute(new RunnableC0062a(linkedHashMapPack));
        }
    }

    public static class b {
        private static final String a = "req_start_time";
        private static final String b = "total_time";
        private static final String c = "error_code";
        private static final String d = "exception_name";
        private static final String e = "message";
        private static final String f = "split_modules_msg";
        private static final String g = "split_module";
        public static final String h = "kit_version";
        public static final String i = "network_load_analytics";
        private static final int j = 10000900;
        private static final int k = 10000901;
    }

    RemoteInitializer() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Context a(String str, Context context, LinkedHashMapPack linkedHashMapPack) {
        DynamicModule.enable3rdPhone(str, true);
        DynamicModule.enableLowEMUI(str, true);
        try {
            Context moduleContext = DynamicModule.loadV2(context, DynamicModule.PREFER_REMOTE, str).getModuleContext();
            linkedHashMapPack.put("error_code", 10000900L);
            return moduleContext;
        } catch (DynamicModule.LoadingException e2) {
            linkedHashMapPack.put("exception_name", e2.getClass().getName());
            linkedHashMapPack.put("message", StringUtils.anonymizeMessage(e2.getMessage()));
            linkedHashMapPack.put("error_code", 10000901L);
            Logger.w(b, " load module " + str + " failed " + StringUtils.anonymizeMessage(e2.getMessage()));
            return null;
        }
    }

    Context getRemoteContext() {
        return this.a;
    }

    public synchronized Future init(Context context) {
        ExecutorService executorServiceNewSingleThreadExecutor;
        executorServiceNewSingleThreadExecutor = ExecutorsUtils.newSingleThreadExecutor("Loading_NetworkKit");
        return executorServiceNewSingleThreadExecutor.submit(new a(context, executorServiceNewSingleThreadExecutor));
    }

    boolean isInited() {
        return this.a != null;
    }
}
