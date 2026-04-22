package i3;

import java.io.Serializable;
import java.util.Comparator;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class g implements Serializable, Comparator<c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f3444a = new g();

    @Override // java.util.Comparator
    public final int compare(c cVar, c cVar2) {
        c cVar3 = cVar2;
        String strE = cVar.e();
        if (strE == null) {
            strE = "/";
        }
        if (!strE.endsWith("/")) {
            strE = strE.concat("/");
        }
        String strE2 = cVar3.e();
        if (strE2 == null) {
            strE2 = "/";
        }
        if (!strE2.endsWith("/")) {
            strE2 = strE2.concat("/");
        }
        if (!strE.equals(strE2)) {
            if (strE.startsWith(strE2)) {
                return -1;
            }
            if (strE2.startsWith(strE)) {
                return 1;
            }
        }
        return 0;
    }
}
