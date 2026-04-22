package androidx.appcompat.widget;

import android.content.Context;
import android.content.ContextWrapper;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class w0 extends ContextWrapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f941a = new Object();

    public static void a(Context context) {
        if ((context instanceof w0) || (context.getResources() instanceof y0)) {
            return;
        }
        context.getResources();
        int i5 = f1.f782a;
    }
}
