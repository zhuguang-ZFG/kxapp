package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.google.android.material.floatingactionbutton.d;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class b extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f2307a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f2308b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d.f f2309c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f2310d;

    public b(d dVar, boolean z5, a aVar) {
        this.f2310d = dVar;
        this.f2308b = z5;
        this.f2309c = aVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.f2307a = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        d dVar = this.f2310d;
        dVar.t = 0;
        dVar.f2326n = null;
        if (this.f2307a) {
            return;
        }
        boolean z5 = this.f2308b;
        dVar.f2334x.b(z5 ? 8 : 4, z5);
        d.f fVar = this.f2309c;
        if (fVar != null) {
            a aVar = (a) fVar;
            aVar.f2305a.a(aVar.f2306b);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        d dVar = this.f2310d;
        dVar.f2334x.b(0, this.f2308b);
        dVar.t = 1;
        dVar.f2326n = animator;
        this.f2307a = false;
    }
}
