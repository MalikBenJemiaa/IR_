package com.huawei.hms.network.base.common.trans;

import com.huawei.hms.framework.common.StringUtils;
import java.io.OutputStream;
import java.util.concurrent.atomic.AtomicLong;
import javax.annotation.Nonnull;

/* JADX INFO: loaded from: classes4.dex */
public class CounterOutputStream extends OutputStream {
    private final AtomicLong a = new AtomicLong(0);

    public long getLenth() {
        return this.a.get();
    }

    @Override // java.io.OutputStream
    public void write(int i) {
        this.a.addAndGet(StringUtils.getBytes(String.valueOf(i)).length);
    }

    @Override // java.io.OutputStream
    public void write(@Nonnull byte[] bArr) {
        this.a.addAndGet(bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(@Nonnull byte[] bArr, int i, int i2) {
        this.a.addAndGet(i2);
    }
}
