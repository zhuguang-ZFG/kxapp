package b2;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class k extends m implements Iterable<m> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f1913a = new ArrayList();

    public final boolean equals(Object obj) {
        return obj == this || ((obj instanceof k) && ((k) obj).f1913a.equals(this.f1913a));
    }

    public final int hashCode() {
        return this.f1913a.hashCode();
    }

    @Override // java.lang.Iterable
    public final Iterator<m> iterator() {
        return this.f1913a.iterator();
    }
}
