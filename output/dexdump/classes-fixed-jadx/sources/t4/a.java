package t4;

import d2.w;
import java.security.GeneralSecurityException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class a extends w {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f5013b;

    public a(d dVar) {
        this.f5013b = dVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof a) && ((a) obj).f5013b.equals(this.f5013b);
    }

    public final int hashCode() {
        return this.f5013b.hashCode();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0057 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0084 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:? A[LOOP:1: B:21:0x005e->B:51:?, LOOP_END, SYNTHETIC] */
    @Override // d2.w
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List b(String str, List list) throws SSLPeerUnverifiedException {
        boolean z5;
        boolean z6;
        ArrayDeque arrayDeque = new ArrayDeque(list);
        ArrayList arrayList = new ArrayList();
        arrayList.add((Certificate) arrayDeque.removeFirst());
        boolean z7 = false;
        for (int i5 = 0; i5 < 9; i5++) {
            X509Certificate x509Certificate = (X509Certificate) arrayList.get(arrayList.size() - 1);
            X509Certificate x509CertificateA = this.f5013b.a(x509Certificate);
            if (x509CertificateA == null) {
                Iterator it = arrayDeque.iterator();
                while (it.hasNext()) {
                    X509Certificate x509Certificate2 = (X509Certificate) it.next();
                    if (x509Certificate.getIssuerDN().equals(x509Certificate2.getSubjectDN())) {
                        try {
                            x509Certificate.verify(x509Certificate2.getPublicKey());
                            z5 = true;
                        } catch (GeneralSecurityException unused) {
                            z5 = false;
                        }
                        if (!z5) {
                        }
                    } else {
                        z5 = false;
                        if (!z5) {
                            it.remove();
                            arrayList.add(x509Certificate2);
                        }
                    }
                }
                if (z7) {
                    return arrayList;
                }
                throw new SSLPeerUnverifiedException("Failed to find a trusted cert that signed " + x509Certificate);
            }
            if (arrayList.size() > 1 || !x509Certificate.equals(x509CertificateA)) {
                arrayList.add(x509CertificateA);
            }
            if (x509CertificateA.getIssuerDN().equals(x509CertificateA.getSubjectDN())) {
                try {
                    x509CertificateA.verify(x509CertificateA.getPublicKey());
                    z6 = true;
                } catch (GeneralSecurityException unused2) {
                    z6 = false;
                }
                if (!z6) {
                }
            } else {
                z6 = false;
                if (!z6) {
                    return arrayList;
                }
                z7 = true;
            }
        }
        throw new SSLPeerUnverifiedException("Certificate chain too long: " + arrayList);
    }
}
