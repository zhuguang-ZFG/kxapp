package j3;

import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class d implements Iterable<i> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedList f3505a = new LinkedList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f3506c = new HashMap();

    public final void a(i iVar) {
        if (iVar == null) {
            return;
        }
        String lowerCase = iVar.f3509a.toLowerCase(Locale.ROOT);
        HashMap map = this.f3506c;
        List linkedList = (List) map.get(lowerCase);
        if (linkedList == null) {
            linkedList = new LinkedList();
            map.put(lowerCase, linkedList);
        }
        linkedList.add(iVar);
        this.f3505a.add(iVar);
    }

    public final i b(String str) {
        List list = (List) this.f3506c.get(str.toLowerCase(Locale.ROOT));
        if (list == null || list.isEmpty()) {
            return null;
        }
        return (i) list.get(0);
    }

    @Override // java.lang.Iterable
    public final Iterator<i> iterator() {
        return Collections.unmodifiableList(this.f3505a).iterator();
    }

    public final String toString() {
        return this.f3505a.toString();
    }
}
