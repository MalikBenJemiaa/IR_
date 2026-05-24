package com.huawei.hms.network.base.common;

import androidx.browser.trusted.sharing.ShareTarget;
import com.google.common.net.HttpHeaders;
import com.huawei.hms.framework.common.IoUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.StringUtils;
import com.huawei.hms.network.base.common.trans.ByteString;
import com.huawei.hms.network.base.common.trans.CounterOutputStream;
import com.huawei.hms.network.httpclient.RequestBody;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import javax.annotation.Nullable;
import kotlin.text.Typography;

/* JADX INFO: loaded from: classes4.dex */
public class MultipartBody extends RequestBody {
    private static final String f = "MultipartBody";
    private final MediaType a;
    private final ByteString b;
    private final List<Part> c;
    private final MediaType d;
    private long e = -1;
    public static final MediaType MIXED = MediaType.get("multipart/mixed");
    public static final MediaType ALTERNATIVE = MediaType.get("multipart/alternative");
    public static final MediaType DIGEST = MediaType.get("multipart/digest");
    public static final MediaType PARALLEL = MediaType.get("multipart/parallel");
    public static final MediaType FORM = MediaType.get(ShareTarget.ENCODING_TYPE_MULTIPART);
    private static final byte[] g = {58, 32};
    private static final byte[] h = {13, 10};
    private static final byte[] i = {45, 45};

    public static final class Builder {
        private final ByteString a;
        private final List<Part> b;
        private MediaType c;

        public Builder() {
            this(UUID.randomUUID().toString());
        }

        public Builder(String str) {
            this.b = new ArrayList();
            this.c = MultipartBody.MIXED;
            this.a = ByteString.encodeUtf8(str);
        }

        public Builder addFormDataPart(String str, String str2) {
            return addPart(Part.createFormData(str, str2));
        }

        public Builder addFormDataPart(String str, @Nullable String str2, RequestBody requestBody) {
            return addPart(Part.createFormData(str, str2, requestBody));
        }

        public Builder addPart(@Nullable Headers headers, RequestBody requestBody) {
            return addPart(Part.create(headers, requestBody));
        }

        public Builder addPart(Part part) {
            if (part == null) {
                throw new NullPointerException("part == null");
            }
            this.b.add(part);
            return this;
        }

        public Builder addPart(RequestBody requestBody) {
            return addPart(Part.create(requestBody));
        }

        public MultipartBody build() {
            if (this.b.isEmpty()) {
                throw new IllegalStateException("Multipart body must have at least one part.");
            }
            return new MultipartBody(this);
        }

        public Builder setType(MediaType mediaType) {
            if (mediaType == null) {
                throw new NullPointerException("type == null");
            }
            if (!mediaType.type().equals("multipart")) {
                throw new IllegalArgumentException("multipart != " + this.c);
            }
            this.c = mediaType;
            return this;
        }
    }

    public static final class Part {

        @Nullable
        final Headers a;
        final RequestBody b;

        private Part(@Nullable Headers headers, RequestBody requestBody) {
            this.a = headers;
            this.b = requestBody;
        }

        public static Part create(@Nullable Headers headers, RequestBody requestBody) {
            if (requestBody == null) {
                throw new NullPointerException("body == null");
            }
            if (headers != null && headers.get("Content-Type") != null) {
                throw new IllegalArgumentException("Unexpected header: Content-Type");
            }
            if (headers == null || headers.get("Content-Length") == null) {
                return new Part(headers, requestBody);
            }
            throw new IllegalArgumentException("Unexpected header: Content-Length");
        }

        public static Part create(RequestBody requestBody) {
            return create(null, requestBody);
        }

        public static Part createFormData(String str, String str2) {
            return createFormData(str, null, RequestBodyProviders.create((MediaType) null, str2));
        }

        public static Part createFormData(String str, @Nullable String str2, RequestBody requestBody) {
            if (str == null) {
                throw new NullPointerException("name == null");
            }
            StringBuilder sb = new StringBuilder("form-data; name=");
            MultipartBody.a(sb, str);
            if (str2 != null) {
                sb.append("; filename=");
                MultipartBody.a(sb, str2);
            }
            return create(Headers.of(HttpHeaders.CONTENT_DISPOSITION, sb.toString()), requestBody);
        }

        public RequestBody body() {
            return this.b;
        }

        @Nullable
        public Headers headers() {
            return this.a;
        }
    }

    MultipartBody(Builder builder) {
        this.c = builder.b;
        ByteString byteString = builder.a;
        this.b = byteString;
        MediaType mediaType = builder.c;
        this.a = mediaType;
        this.d = MediaType.get(mediaType + "; boundary=" + byteString.utf8());
    }

    private long a(OutputStream outputStream, boolean z) throws IOException {
        CounterOutputStream counterOutputStream = new CounterOutputStream();
        if (z) {
            outputStream = counterOutputStream;
        }
        int size = this.c.size();
        long lenth = 0;
        for (int i2 = 0; i2 < size; i2++) {
            Part part = this.c.get(i2);
            Headers headers = part.a;
            RequestBody requestBody = part.b;
            outputStream.write(i);
            outputStream.write(StringUtils.getBytes(boundary()));
            outputStream.write(h);
            if (headers != null) {
                int size2 = headers.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    outputStream.write(StringUtils.getBytes(headers.name(i3)));
                    outputStream.write(g);
                    outputStream.write(StringUtils.getBytes(headers.value(i3)));
                    outputStream.write(h);
                }
            }
            String strContentType = requestBody.contentType();
            if (strContentType != null) {
                outputStream.write(StringUtils.getBytes("Content-Type: "));
                outputStream.write(StringUtils.getBytes(strContentType));
                outputStream.write(h);
            }
            long jContentLength = requestBody.contentLength();
            if (jContentLength != -1) {
                outputStream.write(StringUtils.getBytes("Content-Length: "));
                outputStream.write(StringUtils.getBytes(jContentLength));
                outputStream.write(h);
            } else if (z) {
                return -1L;
            }
            byte[] bArr = h;
            outputStream.write(bArr);
            if (z) {
                lenth += jContentLength;
            } else {
                requestBody.writeTo(outputStream);
            }
            outputStream.write(bArr);
        }
        byte[] bArr2 = i;
        outputStream.write(bArr2);
        outputStream.write(StringUtils.getBytes(boundary()));
        outputStream.write(bArr2);
        outputStream.write(h);
        if (z) {
            lenth += counterOutputStream.getLenth();
            IoUtils.closeSecure((OutputStream) counterOutputStream);
        }
        Logger.v(f, "the length of the requestBody is %s", Long.valueOf(lenth));
        return lenth;
    }

    static StringBuilder a(StringBuilder sb, String str) {
        String str2;
        sb.append(Typography.quote);
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt == '\n') {
                str2 = "%0A";
            } else if (cCharAt == '\r') {
                str2 = "%0D";
            } else if (cCharAt != '\"') {
                sb.append(cCharAt);
            } else {
                str2 = "%22";
            }
            sb.append(str2);
        }
        sb.append(Typography.quote);
        return sb;
    }

    public String boundary() {
        return this.b.utf8();
    }

    @Override // com.huawei.hms.network.httpclient.RequestBody
    public long contentLength() {
        long j = this.e;
        if (j != -1) {
            return j;
        }
        this.e = a((OutputStream) null, true);
        Logger.i(f, "get the contentLength,and the contentLength =" + this.e);
        return this.e;
    }

    @Override // com.huawei.hms.network.httpclient.RequestBody
    public String contentType() {
        MediaType mediaType = this.d;
        if (mediaType == null) {
            return null;
        }
        return mediaType.toString();
    }

    public Part part(int i2) {
        return this.c.get(i2);
    }

    public List<Part> parts() {
        return this.c;
    }

    public int size() {
        return this.c.size();
    }

    public MediaType type() {
        return this.a;
    }

    @Override // com.huawei.hms.network.httpclient.RequestBody
    public void writeTo(OutputStream outputStream) throws IOException {
        a(outputStream, false);
    }
}
