package a4;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f70a = "cz.msebera.android.httpclient.client";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f71b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f72c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f73d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f74e;

    public c(String str, String str2, String str3, String str4) {
        this.f71b = str == null ? "UNAVAILABLE" : str;
        this.f72c = str2 == null ? "UNAVAILABLE" : str2;
        this.f73d = str3 == null ? "UNAVAILABLE" : str3;
        this.f74e = str4 == null ? "UNAVAILABLE" : str4;
    }

    public final String toString() {
        String str = this.f70a;
        int length = str.length() + 20;
        String str2 = this.f71b;
        int length2 = str2.length() + length;
        String str3 = this.f72c;
        int length3 = str3.length() + length2;
        String str4 = this.f73d;
        int length4 = str4.length() + length3;
        String str5 = this.f74e;
        StringBuilder sb = new StringBuilder(str5.length() + length4);
        sb.append("VersionInfo(");
        sb.append(str);
        sb.append(':');
        sb.append(str2);
        if (!"UNAVAILABLE".equals(str3)) {
            sb.append(':');
            sb.append(str3);
        }
        if (!"UNAVAILABLE".equals(str4)) {
            sb.append(':');
            sb.append(str4);
        }
        sb.append(')');
        if (!"UNAVAILABLE".equals(str5)) {
            sb.append('@');
            sb.append(str5);
        }
        return sb.toString();
    }
}
