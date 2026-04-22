package z0;

import android.view.View;
import g0.p;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f6209a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6210b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f6211c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6212d;

    public e(View view) {
        this.f6209a = view;
    }

    public final void a() {
        int i5 = this.f6212d;
        View view = this.f6209a;
        p.i(view, i5 - (view.getTop() - this.f6210b));
        p.h(view, 0 - (view.getLeft() - this.f6211c));
    }
}
