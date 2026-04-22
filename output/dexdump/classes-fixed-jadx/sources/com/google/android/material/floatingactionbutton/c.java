package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.google.android.material.floatingactionbutton.d;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class c extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f2311a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d.f f2312b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f2313c;

    public c(d dVar, boolean z5, a aVar) {
        this.f2313c = dVar;
        this.f2311a = z5;
        this.f2312b = aVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        d dVar = this.f2313c;
        dVar.t = 0;
        dVar.f2326n = null;
        d.f fVar = this.f2312b;
        if (fVar != null) {
            ((a) fVar).f2305a.b();
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        d dVar = this.f2313c;
        dVar.f2334x.b(0, this.f2311a);
        dVar.t = 2;
        dVar.f2326n = animator;
    }
}
