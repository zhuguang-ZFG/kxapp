package j;

import d2.w;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class a extends w {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile a f3446c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f3447b = new b();

    public static a k() {
        if (f3446c != null) {
            return f3446c;
        }
        synchronized (a.class) {
            if (f3446c == null) {
                f3446c = new a();
            }
        }
        return f3446c;
    }
}
