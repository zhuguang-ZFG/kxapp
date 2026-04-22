package androidx.fragment.app;

import android.graphics.Rect;
import android.view.View;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k0 f1320a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f1321c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Rect f1322d;

    public i(k0 k0Var, View view, Rect rect) {
        this.f1320a = k0Var;
        this.f1321c = view;
        this.f1322d = rect;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f1320a.getClass();
        k0.g(this.f1321c, this.f1322d);
    }
}
