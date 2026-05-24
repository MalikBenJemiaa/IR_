package com.huawei.hms.network.embedded;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.hianalytics.HianalyticsHelper;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class q7 {
    public static final String e = "DispatcherMessage";
    public Handler a = null;
    public final ConcurrentHashMap<Integer, u6> b;
    public List<Integer> c;
    public HandlerThread d;

    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            try {
                u6 u6Var = (u6) q7.this.b.get(Integer.valueOf(message.what));
                if (u6Var == null) {
                    Logger.i(q7.e, "please register firstly");
                } else {
                    Logger.v(q7.e, "the handler message will obtain, what =" + message.what);
                    u6Var.a(message.obj);
                }
            } catch (RuntimeException unused) {
                Logger.i(q7.e, "the handler has exception!");
            } catch (Throwable th) {
                HianalyticsHelper.getInstance().reportException(th, "crash");
            }
        }
    }

    public q7() {
        ConcurrentHashMap<Integer, u6> concurrentHashMap = new ConcurrentHashMap<>();
        this.b = concurrentHashMap;
        this.c = Collections.unmodifiableList(new ArrayList(Arrays.asList(1001)));
        HandlerThread handlerThread = new HandlerThread("netdiag_thread");
        this.d = handlerThread;
        handlerThread.start();
        concurrentHashMap.put(1003, v6.b());
        concurrentHashMap.put(1002, w6.b());
        concurrentHashMap.put(1001, x6.d());
    }

    private synchronized Handler b() {
        Handler handler = this.a;
        if (handler != null) {
            return handler;
        }
        Looper looper = this.d.getLooper();
        if (looper == null) {
            return null;
        }
        a aVar = new a(looper);
        this.a = aVar;
        return aVar;
    }

    public synchronized void a() {
        a(this.c);
    }

    public void a(int i) {
        this.b.remove(Integer.valueOf(i));
    }

    public void a(int i, u6 u6Var) {
        this.b.put(Integer.valueOf(i), u6Var);
    }

    public synchronized void a(Message message) {
        if (b() != null) {
            b().handleMessage(message);
        } else {
            Logger.i(e, "hander is null,this time will abort!");
        }
    }

    public synchronized void a(List<Integer> list) {
        for (int i = 0; i < list.size(); i++) {
            Message messageObtain = Message.obtain();
            messageObtain.what = list.get(i).intValue();
            b(messageObtain);
        }
    }

    public synchronized void b(Message message) {
        if (b() != null) {
            b().sendMessage(message);
        } else {
            Logger.i(e, "hander is null,this time will abort!");
        }
    }
}
