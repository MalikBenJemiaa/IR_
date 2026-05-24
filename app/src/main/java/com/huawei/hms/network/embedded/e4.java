package com.huawei.hms.network.embedded;

import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.StringUtils;
import com.huawei.hms.network.httpclient.RequestBody;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.util.concurrent.LinkedBlockingQueue;
import org.chromium.net.BidirectionalStream;

/* JADX INFO: loaded from: classes4.dex */
public class e4 extends OutputStream {
    public static final String d = "CronetOutputStream";
    public final BidirectionalStream a;
    public final RequestBody b;
    public LinkedBlockingQueue<Object> c;

    public e4(BidirectionalStream bidirectionalStream, RequestBody requestBody, LinkedBlockingQueue<Object> linkedBlockingQueue) {
        this.a = bidirectionalStream;
        this.b = requestBody;
        this.c = linkedBlockingQueue;
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        write(StringUtils.getBytes(String.valueOf(i)));
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        try {
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i2);
            byteBufferAllocateDirect.put(bArr, i, i2).flip();
            this.a.write(byteBufferAllocateDirect, this.b.endOfStream());
            this.a.flush();
            this.c.put(Integer.valueOf(i2));
        } catch (IllegalArgumentException | InterruptedException unused) {
            Logger.w("CronetOutputStream", "stream writing exception or queue put exception");
        }
    }
}
