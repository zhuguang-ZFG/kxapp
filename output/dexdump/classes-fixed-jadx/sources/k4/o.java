package k4;

import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c0 f3662a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f3663b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<Certificate> f3664c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<Certificate> f3665d;

    public o(c0 c0Var, h hVar, List<Certificate> list, List<Certificate> list2) {
        this.f3662a = c0Var;
        this.f3663b = hVar;
        this.f3664c = list;
        this.f3665d = list2;
    }

    public static o a(SSLSession sSLSession) throws IOException {
        Certificate[] peerCertificates;
        String cipherSuite = sSLSession.getCipherSuite();
        if (cipherSuite == null) {
            throw new IllegalStateException("cipherSuite == null");
        }
        if ("SSL_NULL_WITH_NULL_NULL".equals(cipherSuite)) {
            throw new IOException("cipherSuite == SSL_NULL_WITH_NULL_NULL");
        }
        h hVarA = h.a(cipherSuite);
        String protocol = sSLSession.getProtocol();
        if (protocol == null) {
            throw new IllegalStateException("tlsVersion == null");
        }
        if ("NONE".equals(protocol)) {
            throw new IOException("tlsVersion == NONE");
        }
        c0 c0VarA = c0.a(protocol);
        try {
            peerCertificates = sSLSession.getPeerCertificates();
        } catch (SSLPeerUnverifiedException unused) {
            peerCertificates = null;
        }
        List listN = peerCertificates != null ? l4.e.n(peerCertificates) : Collections.emptyList();
        Certificate[] localCertificates = sSLSession.getLocalCertificates();
        return new o(c0VarA, hVarA, listN, localCertificates != null ? l4.e.n(localCertificates) : Collections.emptyList());
    }

    public static ArrayList b(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Certificate certificate = (Certificate) it.next();
            arrayList.add(certificate instanceof X509Certificate ? String.valueOf(((X509Certificate) certificate).getSubjectDN()) : certificate.getType());
        }
        return arrayList;
    }

    public final boolean equals(@Nullable Object obj) {
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return this.f3662a.equals(oVar.f3662a) && this.f3663b.equals(oVar.f3663b) && this.f3664c.equals(oVar.f3664c) && this.f3665d.equals(oVar.f3665d);
    }

    public final int hashCode() {
        return this.f3665d.hashCode() + ((this.f3664c.hashCode() + ((this.f3663b.hashCode() + ((this.f3662a.hashCode() + 527) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Handshake{tlsVersion=" + this.f3662a + " cipherSuite=" + this.f3663b + " peerCertificates=" + b(this.f3664c) + " localCertificates=" + b(this.f3665d) + '}';
    }
}
