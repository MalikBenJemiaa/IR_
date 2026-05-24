package com.huawei.hms.network.embedded;

import com.google.common.net.HttpHeaders;
import com.huawei.hms.network.embedded.t9;
import com.huawei.hms.network.embedded.z9;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import javax.annotation.Nullable;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;

/* JADX INFO: loaded from: classes4.dex */
public final class tb implements t9 {
    public static final int b = 20;
    public final w9 a;

    public tb(w9 w9Var) {
        this.a = w9Var;
    }

    private int a(ba baVar, int i) {
        String strB = baVar.b("Retry-After");
        if (strB == null) {
            return i;
        }
        if (strB.matches("\\d+")) {
            return Integer.valueOf(strB).intValue();
        }
        return Integer.MAX_VALUE;
    }

    private z9 a(ba baVar, @Nullable da daVar) throws IOException {
        String strB;
        s9 s9VarD;
        if (baVar == null) {
            throw new IllegalStateException();
        }
        int iW = baVar.w();
        String strH = baVar.H().h();
        if (iW == 307 || iW == 308) {
            if (!strH.equals("GET") && !strH.equals("HEAD")) {
                return null;
            }
        } else {
            if (iW == 401) {
                return this.a.a().b(daVar, baVar);
            }
            if (iW == 503) {
                if ((baVar.E() == null || baVar.E().w() != 503) && a(baVar, Integer.MAX_VALUE) == 0) {
                    return baVar.H();
                }
                return null;
            }
            if (iW == 407) {
                if ((daVar != null ? daVar.b() : this.a.w()).type() == Proxy.Type.HTTP) {
                    return this.a.x().b(daVar, baVar);
                }
                throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
            }
            if (iW == 408) {
                if (!this.a.A()) {
                    return null;
                }
                aa aaVarB = baVar.H().b();
                if (aaVarB != null && aaVarB.isOneShot()) {
                    return null;
                }
                if ((baVar.E() == null || baVar.E().w() != 408) && a(baVar, 0) <= 0) {
                    return baVar.H();
                }
                return null;
            }
            switch (iW) {
                case 300:
                case 301:
                case 302:
                case 303:
                    break;
                default:
                    return null;
            }
        }
        if (!this.a.m() || (strB = baVar.b("Location")) == null || (s9VarD = baVar.H().k().d(strB)) == null) {
            return null;
        }
        if (!s9VarD.s().equals(baVar.H().k().s()) && !this.a.n()) {
            return null;
        }
        z9.a aVarI = baVar.H().i();
        if (pb.b(strH)) {
            boolean zD = pb.d(strH);
            if (pb.c(strH)) {
                aVarI.a("GET", (aa) null);
            } else {
                aVarI.a(strH, zD ? baVar.H().b() : null);
            }
            if (!zD) {
                aVarI.b(HttpHeaders.TRANSFER_ENCODING);
                aVarI.b("Content-Length");
                aVarI.b("Content-Type");
            }
        }
        if (!la.a(baVar.H().k(), s9VarD)) {
            aVarI.b("Authorization");
        }
        return aVarI.a(s9VarD).a();
    }

    private boolean a(IOException iOException, jb jbVar, boolean z, z9 z9Var) {
        if (jbVar.getExchangeFinder() != null && jbVar.getSelection() != null) {
            jbVar.getSelection().h();
        }
        if (this.a.A()) {
            return !(z && a(iOException, z9Var)) && a(iOException, z) && jbVar.canRetry();
        }
        return false;
    }

    private boolean a(IOException iOException, z9 z9Var) {
        aa aaVarB = z9Var.b();
        return (aaVarB != null && aaVarB.isOneShot()) || (iOException instanceof FileNotFoundException);
    }

    private boolean a(IOException iOException, boolean z) {
        if (iOException instanceof ProtocolException) {
            return false;
        }
        return iOException instanceof InterruptedIOException ? (iOException instanceof SocketTimeoutException) && !z : (((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) ? false : true;
    }

    @Override // com.huawei.hms.network.embedded.t9
    public ba intercept(t9.a aVar) throws IOException {
        bb bbVarA;
        z9 z9VarA;
        z9 z9VarRequest = aVar.request();
        qb qbVar = (qb) aVar;
        jb jbVarF = qbVar.f();
        StringBuffer stringBuffer = new StringBuffer("{");
        int i = 0;
        ba baVar = null;
        while (true) {
            jbVarF.prepareToConnect(z9VarRequest);
            if (jbVarF.isCanceled()) {
                throw new IOException("Canceled");
            }
            try {
                try {
                    ba baVarA = qbVar.a(z9VarRequest, jbVarF, null);
                    if (baVar != null) {
                        baVarA = baVarA.D().c(baVar.D().a((ca) null).a()).a();
                    }
                    baVar = baVarA;
                    bbVarA = ia.a.a(baVar);
                    z9VarA = a(baVar, bbVarA != null ? bbVarA.b().b() : null);
                } catch (hb e) {
                    if (!a(e.c(), jbVarF, false, z9VarRequest)) {
                        throw e.b();
                    }
                } catch (IOException e2) {
                    if (!a(e2, jbVarF, true ^ (e2 instanceof wb), z9VarRequest)) {
                        throw e2;
                    }
                }
                if (z9VarA == null) {
                    if (bbVarA != null && bbVarA.f()) {
                        jbVarF.timeoutEarlyExit();
                    }
                    if (stringBuffer.length() > 1) {
                        return baVar.D().a(u4.S, stringBuffer.delete(stringBuffer.length() - 2, stringBuffer.length()).append("}").toString()).a();
                    }
                    return baVar;
                }
                aa aaVarB = z9VarA.b();
                if (aaVarB != null && aaVarB.isOneShot()) {
                    return baVar;
                }
                la.a(baVar.s());
                if (jbVarF.hasExchange()) {
                    bbVarA.c();
                }
                i++;
                if (i > 20) {
                    throw new ProtocolException("Too many follow-up requests: " + i);
                }
                if (baVar.w() >= 300 && baVar.w() < 400) {
                    stringBuffer.append(z9VarA.k().h()).append("=").append(baVar.w()).append(", ");
                }
                z9VarRequest = z9VarA;
            } finally {
                jbVarF.exchangeDoneDueToException();
            }
        }
    }
}
