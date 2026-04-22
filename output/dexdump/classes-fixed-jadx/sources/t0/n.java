package t0;

import android.os.Build;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f4914a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final boolean f4915b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final boolean f4916c;

    static {
        int i5 = Build.VERSION.SDK_INT;
        f4914a = true;
        f4915b = true;
        f4916c = i5 >= 28;
    }
}
