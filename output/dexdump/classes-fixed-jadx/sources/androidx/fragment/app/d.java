package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.l;
import androidx.fragment.app.p0;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class d extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f1269a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f1270b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f1271c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p0.b f1272d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l.a f1273e;

    public d(ViewGroup viewGroup, View view, boolean z5, p0.b bVar, l.a aVar) {
        this.f1269a = viewGroup;
        this.f1270b = view;
        this.f1271c = z5;
        this.f1272d = bVar;
        this.f1273e = aVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ViewGroup viewGroup = this.f1269a;
        View view = this.f1270b;
        viewGroup.endViewTransition(view);
        if (this.f1271c) {
            androidx.activity.b.b(this.f1272d.f1367a, view);
        }
        this.f1273e.a();
    }
}
