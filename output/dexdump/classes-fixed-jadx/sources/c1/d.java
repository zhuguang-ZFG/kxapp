package c1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import androidx.appcompat.widget.ActionMenuView;
import com.google.android.material.bottomappbar.BottomAppBar;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class d extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1966a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ActionMenuView f1967b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f1968c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f1969d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BottomAppBar f1970e;

    public d(BottomAppBar bottomAppBar, ActionMenuView actionMenuView, int i5, boolean z5) {
        this.f1970e = bottomAppBar;
        this.f1967b = actionMenuView;
        this.f1968c = i5;
        this.f1969d = z5;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.f1966a = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        if (this.f1966a) {
            return;
        }
        BottomAppBar bottomAppBar = this.f1970e;
        int i5 = bottomAppBar.V;
        boolean z5 = i5 != 0;
        if (i5 != 0) {
            bottomAppBar.V = 0;
            bottomAppBar.getMenu().clear();
            bottomAppBar.k(i5);
        }
        bottomAppBar.z(this.f1967b, this.f1968c, this.f1969d, z5);
    }
}
