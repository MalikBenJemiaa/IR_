package com.huawei.hms.network.embedded;

import com.huawei.hms.framework.common.ExecutorsUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.network.embedded.m3;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import org.chromium.net.UploadDataProvider;
import org.chromium.net.UploadDataSink;

/* JADX INFO: loaded from: classes4.dex */
public class b6 extends UploadDataProvider {
    public static final String e = "CronetUploadDataProvide";
    public static final int h = 2;
    public final LinkedBlockingQueue<Object> a = new LinkedBlockingQueue<>(2);
    public m3.d b;
    public m3.e c;
    public ByteBuffer d;
    public static final byte[] g = new byte[0];
    public static final String f = "cronet_upload_task";
    public static ExecutorService i = ExecutorsUtils.newCachedThreadPool(f);

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                b6.this.c.writeTo(new a6(b6.this.a));
            } catch (FileNotFoundException unused) {
                Logger.w(b6.e, "An IOException occurs during stream writing.");
                try {
                    b6.this.a.put(b6.g);
                } catch (InterruptedException e) {
                    Logger.w(b6.e, "An IOException occurs during stream writing.", e);
                }
            } catch (IOException e2) {
                e = e2;
                Logger.w(b6.e, "An IOException occurs during stream writing.", e);
                b6.this.a.put(b6.g);
            } catch (Exception e3) {
                e = e3;
                Logger.w(b6.e, "An IOException occurs during stream writing.", e);
                b6.this.a.put(b6.g);
            }
        }
    }

    public b6(m3.d dVar) {
        this.b = dVar;
        this.c = dVar.getBody();
        i.execute(new a());
    }

    private int t() {
        return this.b.getNetConfig().getWriteTimeout();
    }

    public long getLength() throws IOException {
        if (this.c.contentLength() == 0) {
            Logger.w(e, "maybe the requestBody's contentLength be not override");
        }
        return this.c.contentLength();
    }

    public void read(UploadDataSink uploadDataSink, ByteBuffer byteBuffer) throws IOException {
        try {
            Object objPoll = this.a.poll(t(), TimeUnit.MILLISECONDS);
            if (g.equals(objPoll)) {
                throw new IOException("An exception occurred when writing the request body.");
            }
            ByteBuffer byteBufferWrap = ByteBuffer.wrap((byte[]) objPoll);
            this.d = byteBufferWrap;
            byteBuffer.put(byteBufferWrap);
            uploadDataSink.onReadSucceeded(false);
        } catch (InterruptedException e2) {
            Logger.w(e, "An Interrupted exception occurs when read interrupted in updaloadDataProvider.");
            throw new IOException("An exception occurs when read interrupted in updaloadDataProvider", e2);
        } catch (RuntimeException e3) {
            Logger.w(e, "An Runtime exception occurs when read in updaloadDataProvider.", e3);
            throw new IOException("An exception occurs when read in updaloadDataProvider", e3);
        } catch (Exception e4) {
            Logger.w(e, "Exception occurs when read in updaloadDataProvider.", e4);
            throw new IOException("Exception occurs when read in updaloadDataProvider", e4);
        }
    }

    public void rewind(UploadDataSink uploadDataSink) throws IOException {
        this.d.position(0);
        uploadDataSink.onRewindSucceeded();
    }
}
