package u2;

import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import java.util.Locale;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5115a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5116b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f5117c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f5118d;

    static {
        new d(null, null, null, -1);
    }

    public d(String str, String str2, String str3, int i5) {
        this.f5117c = str == null ? null : str.toLowerCase(Locale.ROOT);
        this.f5118d = i5 < 0 ? -1 : i5;
        this.f5116b = str2 == null ? null : str2;
        this.f5115a = str3 != null ? str3.toUpperCase(Locale.ROOT) : null;
    }

    public d(t2.m mVar, String str) {
        c.a.Z(mVar, HttpHeaders.HOST);
        Locale locale = Locale.ROOT;
        this.f5117c = mVar.f4955a.toLowerCase(locale);
        int i5 = mVar.f4957d;
        this.f5118d = i5 < 0 ? -1 : i5;
        this.f5116b = null;
        this.f5115a = str != null ? str.toUpperCase(locale) : null;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return super.equals(obj);
        }
        d dVar = (d) obj;
        return c.a.z(this.f5117c, dVar.f5117c) && this.f5118d == dVar.f5118d && c.a.z(this.f5116b, dVar.f5116b) && c.a.z(this.f5115a, dVar.f5115a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        String str = this.f5115a;
        if (str != null) {
            sb.append(str.toUpperCase(Locale.ROOT));
            sb.append(' ');
        }
        String str2 = this.f5116b;
        if (str2 != null) {
            sb.append('\'');
            sb.append(str2);
            sb.append('\'');
        } else {
            sb.append("<any realm>");
        }
        String str3 = this.f5117c;
        if (str3 != null) {
            sb.append('@');
            sb.append(str3);
            int i5 = this.f5118d;
            if (i5 >= 0) {
                sb.append(':');
                sb.append(i5);
            }
        }
        return sb.toString();
    }

    public final int hashCode() {
        return c.a.O(c.a.O((c.a.O(17, this.f5117c) * 37) + this.f5118d, this.f5116b), this.f5115a);
    }
}
