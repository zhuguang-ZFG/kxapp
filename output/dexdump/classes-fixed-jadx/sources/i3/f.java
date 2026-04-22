package i3;

import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import java.util.Locale;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3440a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3441b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3442c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f3443d;

    public f(String str, int i5, String str2, boolean z5) {
        c.a.U(str, HttpHeaders.HOST);
        c.a.X(i5, "Port");
        c.a.Z(str2, "Path");
        this.f3440a = str.toLowerCase(Locale.ROOT);
        this.f3441b = i5;
        if (c.a.P(str2)) {
            this.f3442c = "/";
        } else {
            this.f3442c = str2;
        }
        this.f3443d = z5;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        if (this.f3443d) {
            sb.append("(secure)");
        }
        sb.append(this.f3440a);
        sb.append(':');
        sb.append(Integer.toString(this.f3441b));
        sb.append(this.f3442c);
        sb.append(']');
        return sb.toString();
    }
}
