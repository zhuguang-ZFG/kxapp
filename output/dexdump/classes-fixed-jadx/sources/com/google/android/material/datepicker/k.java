package com.google.android.material.datepicker;

import android.view.View;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class k implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f2237a;

    public k(g gVar) {
        this.f2237a = gVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        g gVar = this.f2237a;
        int i5 = gVar.f2223g;
        if (i5 == 2) {
            gVar.d(1);
        } else if (i5 == 1) {
            gVar.d(2);
        }
    }
}
