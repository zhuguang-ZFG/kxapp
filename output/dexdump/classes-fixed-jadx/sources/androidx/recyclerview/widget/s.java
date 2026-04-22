package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public abstract class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RecyclerView.l f1875a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1876b = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f1877c = new Rect();

    public s(RecyclerView.l lVar) {
        this.f1875a = lVar;
    }

    public abstract int b(View view);

    public abstract int c(View view);

    public abstract int d(View view);

    public abstract int e(View view);

    public abstract int f();

    public abstract int g();

    public abstract int h();

    public abstract int i();

    public abstract int j();

    public abstract int k();

    public abstract int l();

    public abstract int m(View view);

    public abstract int n(View view);

    public abstract void o(int i5);

    public static s a(RecyclerView.l lVar, int i5) {
        if (i5 == 0) {
            return new q(lVar);
        }
        if (i5 == 1) {
            return new r(lVar);
        }
        throw new IllegalArgumentException("invalid orientation");
    }
}
