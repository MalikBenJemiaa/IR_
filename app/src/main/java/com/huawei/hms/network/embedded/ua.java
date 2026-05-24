package com.huawei.hms.network.embedded;

import java.io.IOException;
import java.nio.channels.FileChannel;

/* JADX INFO: loaded from: classes4.dex */
public final class ua {
    public final FileChannel a;

    public ua(FileChannel fileChannel) {
        this.a = fileChannel;
    }

    public void a(long j, hd hdVar, long j2) throws IOException {
        if (j2 < 0) {
            throw new IndexOutOfBoundsException();
        }
        long j3 = j;
        long j4 = j2;
        while (j4 > 0) {
            long jTransferTo = this.a.transferTo(j3, j4, hdVar);
            j3 += jTransferTo;
            j4 -= jTransferTo;
        }
    }

    public void b(long j, hd hdVar, long j2) throws IOException {
        if (j2 < 0 || j2 > hdVar.B()) {
            throw new IndexOutOfBoundsException();
        }
        long j3 = j;
        long j4 = j2;
        while (j4 > 0) {
            long jTransferFrom = this.a.transferFrom(hdVar, j3, j4);
            j3 += jTransferFrom;
            j4 -= jTransferFrom;
        }
    }
}
