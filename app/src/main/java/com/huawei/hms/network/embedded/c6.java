package com.huawei.hms.network.embedded;

import com.huawei.hms.framework.common.IoUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.network.embedded.m3;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public class c6 extends aa {
    public static final String b = "OkRequestBody";
    public final m3.e a;

    public c6(m3.e eVar) {
        this.a = eVar;
    }

    @Override // com.huawei.hms.network.embedded.aa
    public long contentLength() throws IOException {
        return this.a.contentLength();
    }

    @Override // com.huawei.hms.network.embedded.aa
    @Nullable
    public u9 contentType() {
        String strContentType = this.a.contentType();
        if (strContentType == null) {
            return null;
        }
        return u9.b(strContentType);
    }

    @Override // com.huawei.hms.network.embedded.aa
    public boolean isDuplex() {
        return this.a.isDuplex();
    }

    @Override // com.huawei.hms.network.embedded.aa
    public void writeTo(id idVar) throws IOException {
        d6 d6Var = new d6(idVar);
        try {
            this.a.writeTo(d6Var);
            if (isDuplex()) {
                return;
            }
            d6Var.close();
        } catch (FileNotFoundException e) {
            Logger.w(b, "the requestBody with writeTo has error! and the FileNotFound must be changed to InterruptedIOException");
            IoUtils.closeSecure((OutputStream) d6Var);
            throw new InterruptedIOException(e.getMessage());
        } catch (IOException e2) {
            Logger.w(b, "the requestBody with writeTo has other error");
            IoUtils.closeSecure((OutputStream) d6Var);
            throw e2;
        }
    }
}
