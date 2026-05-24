package com.mr.flutter.plugin.filepicker;

import android.net.Uri;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public class FileInfo {
    final byte[] bytes;
    final String name;
    final String path;
    final long size;
    final Uri uri;

    public FileInfo(String str, String str2, Uri uri, long j, byte[] bArr) {
        this.path = str;
        this.name = str2;
        this.size = j;
        this.bytes = bArr;
        this.uri = uri;
    }

    public static class Builder {
        private byte[] bytes;
        private String name;
        private String path;
        private long size;
        private Uri uri;

        public Builder withPath(String str) {
            this.path = str;
            return this;
        }

        public Builder withName(String str) {
            this.name = str;
            return this;
        }

        public Builder withSize(long j) {
            this.size = j;
            return this;
        }

        public Builder withData(byte[] bArr) {
            this.bytes = bArr;
            return this;
        }

        public Builder withUri(Uri uri) {
            this.uri = uri;
            return this;
        }

        public FileInfo build() {
            return new FileInfo(this.path, this.name, this.uri, this.size, this.bytes);
        }
    }

    public HashMap<String, Object> toMap() {
        HashMap<String, Object> map = new HashMap<>();
        map.put("path", this.path);
        map.put("name", this.name);
        map.put("size", Long.valueOf(this.size));
        map.put("bytes", this.bytes);
        map.put(Constants.IDENTIFIER, this.uri.toString());
        return map;
    }
}
