package d0;

import android.util.Base64;
import java.util.List;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2863a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2864b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f2865c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<List<byte[]>> f2866d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f2867e;

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("FontRequest {mProviderAuthority: " + this.f2863a + ", mProviderPackage: " + this.f2864b + ", mQuery: " + this.f2865c + ", mCertificates:");
        int i5 = 0;
        while (true) {
            List<List<byte[]>> list = this.f2866d;
            if (i5 >= list.size()) {
                sb.append("}mCertificatesArray: 0");
                return sb.toString();
            }
            sb.append(" [");
            List<byte[]> list2 = list.get(i5);
            for (int i6 = 0; i6 < list2.size(); i6++) {
                sb.append(" \"");
                sb.append(Base64.encodeToString(list2.get(i6), 0));
                sb.append("\"");
            }
            sb.append(" ]");
            i5++;
        }
    }

    public e(String str, String str2, String str3, List<List<byte[]>> list) {
        this.f2863a = str;
        this.f2864b = str2;
        this.f2865c = str3;
        list.getClass();
        this.f2866d = list;
        this.f2867e = str + "-" + str2 + "-" + str3;
    }
}
