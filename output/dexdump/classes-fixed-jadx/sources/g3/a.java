package g3;

import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
@Deprecated
public abstract class a implements h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f3260b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c.a f3261a = new c.a(getClass());

    static {
        String[] strArr = {"ac", "co", "com", "ed", "edu", "go", "gouv", "gov", "info", "lg", "ne", "net", "or", "org"};
        f3260b = strArr;
        Arrays.sort(strArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean b(String str, String str2, boolean z5) {
        boolean z6;
        boolean zEndsWith;
        if (str == null) {
            return false;
        }
        Locale locale = Locale.ROOT;
        String lowerCase = str.toLowerCase(locale);
        String lowerCase2 = str2.toLowerCase(locale);
        String[] strArrSplit = lowerCase2.split("\\.");
        if (strArrSplit.length < 3 || !strArrSplit[0].endsWith("*")) {
            z6 = false;
        } else {
            if (z5) {
                if ((strArrSplit.length == 3 && strArrSplit[2].length() == 2 && Arrays.binarySearch(f3260b, strArrSplit[1]) >= 0) ? false : true) {
                }
            }
            z6 = true;
        }
        if (!z6) {
            return lowerCase.equals(lowerCase2);
        }
        String str3 = strArrSplit[0];
        if (str3.length() > 1) {
            String strSubstring = str3.substring(0, str3.length() - 1);
            zEndsWith = lowerCase.startsWith(strSubstring) && lowerCase.substring(strSubstring.length()).endsWith(lowerCase2.substring(str3.length()));
        } else {
            zEndsWith = lowerCase.endsWith(lowerCase2.substring(1));
        }
        if (!zEndsWith) {
            return false;
        }
        if (z5) {
            int i5 = 0;
            for (int i6 = 0; i6 < lowerCase.length(); i6++) {
                if (lowerCase.charAt(i6) == '.') {
                    i5++;
                }
            }
            int i7 = 0;
            for (int i8 = 0; i8 < lowerCase2.length(); i8++) {
                if (lowerCase2.charAt(i8) == '.') {
                    i7++;
                }
            }
            if (i5 != i7) {
                return false;
            }
        }
        return true;
    }

    public static void d(String str, String[] strArr, String[] strArr2, boolean z5) throws SSLException {
        List<String> listAsList = null;
        String str2 = (strArr == null || strArr.length <= 0) ? null : strArr[0];
        if (strArr2 != null && strArr2.length > 0) {
            listAsList = Arrays.asList(strArr2);
        }
        String strD = h3.a.a(str) ? d.d(str.toLowerCase(Locale.ROOT)) : str;
        if (listAsList == null) {
            if (str2 == null) {
                throw new SSLException(androidx.activity.b.l("Certificate subject for <", str, "> doesn't contain a common name and does not have alternative names"));
            }
            if (b(strD, h3.a.a(str2) ? d.d(str2) : str2, z5)) {
                return;
            }
            throw new SSLException("Certificate for <" + str + "> doesn't match common name of the certificate subject: " + str2);
        }
        for (String strD2 : listAsList) {
            if (h3.a.a(strD2)) {
                strD2 = d.d(strD2);
            }
            if (b(strD, strD2, z5)) {
                return;
            }
        }
        throw new SSLException("Certificate for <" + str + "> doesn't match any of the subject alternative names: " + listAsList);
    }

    @Override // javax.net.ssl.HostnameVerifier
    public final boolean verify(String str, SSLSession sSLSession) {
        try {
            c(str, (X509Certificate) sSLSession.getPeerCertificates()[0]);
            return true;
        } catch (SSLException unused) {
            this.f3261a.getClass();
            return false;
        }
    }

    public final void c(String str, X509Certificate x509Certificate) {
        ArrayList arrayListB = d.b(x509Certificate, (h3.a.f3367a.matcher(str).matches() || h3.a.a(str)) ? 7 : 2);
        String strA = new e(x509Certificate.getSubjectX500Principal()).a();
        String[] strArr = null;
        String[] strArr2 = strA != null ? new String[]{strA} : null;
        if (arrayListB != null && !arrayListB.isEmpty()) {
            strArr = (String[]) arrayListB.toArray(new String[arrayListB.size()]);
        }
        a(str, strArr2, strArr);
    }
}
