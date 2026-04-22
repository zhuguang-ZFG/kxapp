package h3;

import java.net.IDN;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f3370a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f3371b;

    public b(List list, List list2) {
        c.a.Z(list, "Domain suffix rules");
        this.f3370a = new ConcurrentHashMap(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            this.f3370a.put(str, str);
        }
        if (list2 == null) {
            this.f3371b = null;
            return;
        }
        this.f3371b = new ConcurrentHashMap(list2.size());
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            String str2 = (String) it2.next();
            this.f3371b.put(str2, str2);
        }
    }

    public final String a(String str) {
        if (str == null || str.startsWith(".")) {
            return null;
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        String str2 = null;
        while (lowerCase != null) {
            ConcurrentHashMap concurrentHashMap = this.f3371b;
            if (concurrentHashMap != null && concurrentHashMap.containsKey(IDN.toUnicode(lowerCase))) {
                return lowerCase;
            }
            ConcurrentHashMap concurrentHashMap2 = this.f3370a;
            if (concurrentHashMap2.containsKey(IDN.toUnicode(lowerCase))) {
                break;
            }
            int iIndexOf = lowerCase.indexOf(46);
            String strSubstring = iIndexOf != -1 ? lowerCase.substring(iIndexOf + 1) : null;
            if (strSubstring != null) {
                if (concurrentHashMap2.containsKey("*." + IDN.toUnicode(strSubstring))) {
                    break;
                }
            }
            if (iIndexOf != -1) {
                str2 = lowerCase;
            }
            lowerCase = strSubstring;
        }
        return str2;
    }
}
