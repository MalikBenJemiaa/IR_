package com.huawei.hms.network.embedded;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public interface kc {
    public static final kc a = new a();

    public class a implements kc {
        @Override // com.huawei.hms.network.embedded.kc
        public void a(File file, File file2) throws IOException {
            b(file2);
            if (!file.renameTo(file2)) {
                throw new IOException("failed to rename " + file + " to " + file2);
            }
        }

        @Override // com.huawei.hms.network.embedded.kc
        public boolean a(File file) {
            return file.exists();
        }

        @Override // com.huawei.hms.network.embedded.kc
        public void b(File file) throws IOException {
            if (!file.delete() && file.exists()) {
                throw new IOException("failed to delete " + file);
            }
        }

        @Override // com.huawei.hms.network.embedded.kc
        public fe c(File file) throws FileNotFoundException {
            return ud.c(file);
        }

        @Override // com.huawei.hms.network.embedded.kc
        public long d(File file) {
            return file.length();
        }

        @Override // com.huawei.hms.network.embedded.kc
        public ee e(File file) throws FileNotFoundException {
            try {
                return ud.b(file);
            } catch (FileNotFoundException unused) {
                file.getParentFile().mkdirs();
                return ud.b(file);
            }
        }

        @Override // com.huawei.hms.network.embedded.kc
        public void f(File file) throws IOException {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                throw new IOException("not a readable directory: " + file);
            }
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    f(file2);
                }
                if (!file2.delete()) {
                    throw new IOException("failed to delete " + file2);
                }
            }
        }

        @Override // com.huawei.hms.network.embedded.kc
        public ee g(File file) throws FileNotFoundException {
            try {
                return ud.a(file);
            } catch (FileNotFoundException unused) {
                file.getParentFile().mkdirs();
                return ud.a(file);
            }
        }
    }

    void a(File file, File file2) throws IOException;

    boolean a(File file);

    void b(File file) throws IOException;

    fe c(File file) throws FileNotFoundException;

    long d(File file);

    ee e(File file) throws FileNotFoundException;

    void f(File file) throws IOException;

    ee g(File file) throws FileNotFoundException;
}
