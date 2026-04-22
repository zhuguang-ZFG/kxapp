package g3;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class d implements HostnameVerifier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c.a f3264a = new c.a(d.class);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h3.b f3265b;

    public d(h3.b bVar) {
        this.f3265b = bVar;
    }

    public static ArrayList b(X509Certificate x509Certificate, int i5) {
        Collection<List<?>> subjectAlternativeNames;
        ArrayList arrayList = null;
        try {
            subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
        } catch (CertificateParsingException unused) {
            subjectAlternativeNames = null;
        }
        if (subjectAlternativeNames != null) {
            for (List<?> list : subjectAlternativeNames) {
                if (((Integer) list.get(0)).intValue() == i5) {
                    String str = (String) list.get(1);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(str);
                }
            }
        }
        return arrayList;
    }

    public static boolean c(String str, String str2, h3.b bVar) {
        if (bVar != null && str.contains(".")) {
            String strA = bVar.a(str2);
            if (!(strA != null && str.endsWith(strA) && (str.length() == strA.length() || str.charAt((str.length() - strA.length()) - 1) == '.'))) {
                return false;
            }
        }
        int iIndexOf = str2.indexOf(42);
        if (iIndexOf == -1) {
            return str.equalsIgnoreCase(str2);
        }
        String strSubstring = str2.substring(0, iIndexOf);
        String strSubstring2 = str2.substring(iIndexOf + 1);
        if (strSubstring.isEmpty() || str.startsWith(strSubstring)) {
            return (strSubstring2.isEmpty() || str.endsWith(strSubstring2)) && !str.substring(strSubstring.length(), str.length() - strSubstring2.length()).contains(".");
        }
        return false;
    }

    public static String d(String str) {
        if (str == null) {
            return str;
        }
        try {
            return InetAddress.getByName(str).getHostAddress();
        } catch (UnknownHostException unused) {
            return str;
        }
    }

    @Override // javax.net.ssl.HostnameVerifier
    public final boolean verify(String str, SSLSession sSLSession) {
        try {
            e(str, (X509Certificate) sSLSession.getPeerCertificates()[0]);
            return true;
        } catch (SSLException unused) {
            this.f3264a.getClass();
            return false;
        }
    }

    public final void e(String str, X509Certificate x509Certificate) throws SSLException {
        boolean zMatches = h3.a.f3367a.matcher(str).matches();
        boolean zA = h3.a.a(str);
        ArrayList arrayListB = b(x509Certificate, (zMatches || zA) ? 7 : 2);
        h3.b bVar = this.f3265b;
        if (arrayListB == null || arrayListB.isEmpty()) {
            String strA = new e(x509Certificate.getSubjectX500Principal()).a();
            if (strA == null) {
                throw new SSLException(androidx.activity.b.l("Certificate subject for <", str, "> doesn't contain a common name and does not have alternative names"));
            }
            if (c(str, strA, bVar)) {
                return;
            }
            throw new SSLException("Certificate for <" + str + "> doesn't match common name of the certificate subject: " + strA);
        }
        int i5 = 0;
        if (zMatches) {
            while (i5 < arrayListB.size()) {
                if (str.equals((String) arrayListB.get(i5))) {
                    return;
                } else {
                    i5++;
                }
            }
            throw new SSLException("Certificate for <" + str + "> doesn't match any of the subject alternative names: " + arrayListB);
        }
        if (zA) {
            String strD = d(str);
            while (i5 < arrayListB.size()) {
                if (strD.equals(d((String) arrayListB.get(i5)))) {
                    return;
                } else {
                    i5++;
                }
            }
            throw new SSLException("Certificate for <" + str + "> doesn't match any of the subject alternative names: " + arrayListB);
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        while (i5 < arrayListB.size()) {
            if (c(lowerCase, ((String) arrayListB.get(i5)).toLowerCase(Locale.ROOT), bVar)) {
                return;
            } else {
                i5++;
            }
        }
        throw new SSLException("Certificate for <" + str + "> doesn't match any of the subject alternative names: " + arrayListB);
    }
}
