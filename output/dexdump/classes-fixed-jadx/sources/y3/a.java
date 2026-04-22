package y3;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f6128a = new ConcurrentHashMap();

    @Override // y3.c
    public final void a(Object obj, String str) {
        ConcurrentHashMap concurrentHashMap = this.f6128a;
        if (obj != null) {
            concurrentHashMap.put(str, obj);
        } else {
            concurrentHashMap.remove(str);
        }
    }

    @Override // y3.c
    public final Object getAttribute(String str) {
        return this.f6128a.get(str);
    }

    public final String toString() {
        return this.f6128a.toString();
    }
}
