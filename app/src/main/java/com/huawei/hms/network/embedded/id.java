package com.huawei.hms.network.embedded;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.channels.WritableByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes4.dex */
public interface id extends ee, WritableByteChannel {
    long a(fe feVar) throws IOException;

    hd a();

    id a(int i) throws IOException;

    id a(fe feVar, long j) throws IOException;

    id a(String str) throws IOException;

    id a(String str, int i, int i2) throws IOException;

    id a(String str, int i, int i2, Charset charset) throws IOException;

    id a(String str, Charset charset) throws IOException;

    id b(int i) throws IOException;

    id b(long j) throws IOException;

    id b(kd kdVar) throws IOException;

    id c(int i) throws IOException;

    id d(long j) throws IOException;

    @Override // com.huawei.hms.network.embedded.ee, java.io.Flushable
    void flush() throws IOException;

    OutputStream g();

    id h() throws IOException;

    id h(long j) throws IOException;

    id n() throws IOException;

    id write(byte[] bArr) throws IOException;

    id write(byte[] bArr, int i, int i2) throws IOException;

    id writeByte(int i) throws IOException;

    id writeInt(int i) throws IOException;

    id writeLong(long j) throws IOException;

    id writeShort(int i) throws IOException;
}
