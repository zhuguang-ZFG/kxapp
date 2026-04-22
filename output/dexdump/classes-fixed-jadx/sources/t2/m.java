package t2;

import java.io.Serializable;
import java.net.InetAddress;
import java.util.Locale;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class m implements Cloneable, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4955a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f4956c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f4957d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f4958e;
    public final InetAddress f;

    public m() {
        throw null;
    }

    public m(String str, int i5, String str2) {
        if (str == null) {
            throw new IllegalArgumentException("Host name may not be null");
        }
        boolean z5 = false;
        int i6 = 0;
        while (true) {
            if (i6 >= str.length()) {
                break;
            }
            if (Character.isWhitespace(str.charAt(i6))) {
                z5 = true;
                break;
            }
            i6++;
        }
        if (z5) {
            throw new IllegalArgumentException("Host name may not contain blanks");
        }
        this.f4955a = str;
        Locale locale = Locale.ROOT;
        this.f4956c = str.toLowerCase(locale);
        this.f4958e = str2 != null ? str2.toLowerCase(locale) : "http";
        this.f4957d = i5;
        this.f = null;
    }

    public final String a() {
        String str = this.f4955a;
        int i5 = this.f4957d;
        if (i5 == -1) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str.length() + 6);
        sb.append(str);
        sb.append(":");
        sb.append(Integer.toString(i5));
        return sb.toString();
    }

    public final String b() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f4958e);
        sb.append("://");
        sb.append(this.f4955a);
        int i5 = this.f4957d;
        if (i5 != -1) {
            sb.append(':');
            sb.append(Integer.toString(i5));
        }
        return sb.toString();
    }

    public final Object clone() {
        return super.clone();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        if (this.f4956c.equals(mVar.f4956c) && this.f4957d == mVar.f4957d && this.f4958e.equals(mVar.f4958e)) {
            InetAddress inetAddress = mVar.f;
            InetAddress inetAddress2 = this.f;
            if (inetAddress2 == null) {
                if (inetAddress == null) {
                    return true;
                }
            } else if (inetAddress2.equals(inetAddress)) {
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        return b();
    }

    public final int hashCode() {
        int iO = c.a.O((c.a.O(17, this.f4956c) * 37) + this.f4957d, this.f4958e);
        InetAddress inetAddress = this.f;
        return inetAddress != null ? c.a.O(iO, inetAddress) : iO;
    }

    public m(InetAddress inetAddress, int i5, String str) {
        String hostName = inetAddress.getHostName();
        this.f = inetAddress;
        c.a.Z(hostName, "Hostname");
        this.f4955a = hostName;
        Locale locale = Locale.ROOT;
        this.f4956c = hostName.toLowerCase(locale);
        this.f4958e = str != null ? str.toLowerCase(locale) : "http";
        this.f4957d = i5;
    }
}
