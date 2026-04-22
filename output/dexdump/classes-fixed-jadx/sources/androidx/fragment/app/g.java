package androidx.fragment.app;

import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.l;
import c0.a;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class g implements a.InterfaceC0018a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f1304a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f1305b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l.a f1306c;

    public g(View view, ViewGroup viewGroup, l.a aVar) {
        this.f1304a = view;
        this.f1305b = viewGroup;
        this.f1306c = aVar;
    }

    @Override // c0.a.InterfaceC0018a
    public final void onCancel() {
        View view = this.f1304a;
        view.clearAnimation();
        this.f1305b.endViewTransition(view);
        this.f1306c.a();
    }
}
