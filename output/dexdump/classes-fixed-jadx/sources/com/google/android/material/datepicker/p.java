package com.google.android.material.datepicker;

import android.view.View;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class p implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f2261a;

    public p(o oVar) {
        this.f2261a = oVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        o oVar = this.f2261a;
        oVar.f2257r.setEnabled(oVar.f2247g.f());
        oVar.f2255p.toggle();
        oVar.f(oVar.f2255p);
        oVar.d();
    }
}
