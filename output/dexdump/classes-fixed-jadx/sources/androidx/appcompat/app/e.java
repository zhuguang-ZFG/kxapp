package androidx.appcompat.app;

import android.view.View;
import android.widget.AbsListView;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class e implements AbsListView.OnScrollListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f193a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f194c;

    public e(View view, View view2) {
        this.f193a = view;
        this.f194c = view2;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i5, int i6, int i7) {
        AlertController.b(absListView, this.f193a, this.f194c);
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i5) {
    }
}
