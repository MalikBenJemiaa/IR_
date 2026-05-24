package com.onesignal.flutter;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodChannel;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
abstract class FlutterMessengerResponder {
    protected MethodChannel channel;
    Context context;
    BinaryMessenger messenger;

    FlutterMessengerResponder() {
    }

    void replySuccess(final MethodChannel.Result result, final Object obj) {
        runOnMainThread(new Runnable() { // from class: com.onesignal.flutter.FlutterMessengerResponder.1
            @Override // java.lang.Runnable
            public void run() {
                result.success(obj);
            }
        });
    }

    void replyError(final MethodChannel.Result result, final String str, final String str2, final Object obj) {
        runOnMainThread(new Runnable() { // from class: com.onesignal.flutter.FlutterMessengerResponder.2
            @Override // java.lang.Runnable
            public void run() {
                result.error(str, str2, obj);
            }
        });
    }

    void replyNotImplemented(final MethodChannel.Result result) {
        runOnMainThread(new Runnable() { // from class: com.onesignal.flutter.FlutterMessengerResponder.3
            @Override // java.lang.Runnable
            public void run() {
                result.notImplemented();
            }
        });
    }

    private void runOnMainThread(Runnable runnable) {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            runnable.run();
        } else {
            new Handler(Looper.getMainLooper()).post(runnable);
        }
    }

    void invokeMethodOnUiThread(final String str, final HashMap map) {
        runOnMainThread(new Runnable() { // from class: com.onesignal.flutter.FlutterMessengerResponder.4
            @Override // java.lang.Runnable
            public void run() {
                FlutterMessengerResponder.this.channel.invokeMethod(str, map);
            }
        });
    }
}
