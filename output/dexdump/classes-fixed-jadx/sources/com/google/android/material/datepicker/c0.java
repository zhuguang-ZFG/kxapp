package com.google.android.material.datepicker;

import android.view.View;
import java.util.Calendar;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class c0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2211a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d0 f2212c;

    public c0(d0 d0Var, int i5) {
        this.f2212c = d0Var;
        this.f2211a = i5;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        d0 d0Var = this.f2212c;
        s sVarJ = s.j(this.f2211a, d0Var.f2213c.f.f2267c);
        g<?> gVar = d0Var.f2213c;
        a aVar = gVar.f2222e;
        s sVar = aVar.f2186a;
        Calendar calendar = sVar.f2266a;
        Calendar calendar2 = sVarJ.f2266a;
        if (calendar2.compareTo(calendar) < 0) {
            sVarJ = sVar;
        } else {
            s sVar2 = aVar.f2187c;
            if (calendar2.compareTo(sVar2.f2266a) > 0) {
                sVarJ = sVar2;
            }
        }
        gVar.c(sVarJ);
        gVar.d(1);
    }
}
