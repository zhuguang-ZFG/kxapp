package c3;

import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class d<I> implements b<I> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f1985a;

    public d(Map<String, I> map) {
        this.f1985a = new ConcurrentHashMap(map);
    }

    @Override // c3.b
    public final I a(String str) {
        if (str == null) {
            return null;
        }
        return (I) this.f1985a.get(str.toLowerCase(Locale.ROOT));
    }

    public final String toString() {
        return this.f1985a.toString();
    }
}
