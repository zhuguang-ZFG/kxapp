package g2;

import d2.o;
import java.lang.reflect.AccessibleObject;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f3256a;

    public abstract void a(AccessibleObject accessibleObject);

    static {
        f3256a = o.f2930a < 9 ? new a() : new c();
    }
}
