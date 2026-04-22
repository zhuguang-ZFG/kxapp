package com.google.android.material.datepicker;

import android.view.View;
import com.kvenjoy.kdraw.R;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class i extends g0.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f2233d;

    public i(g gVar) {
        this.f2233d = gVar;
    }

    @Override // g0.a
    public final void d(View view, h0.d dVar) {
        this.f3178a.onInitializeAccessibilityNodeInfo(view, dVar.f3345a);
        g gVar = this.f2233d;
        dVar.i(gVar.getString(gVar.f2228l.getVisibility() == 0 ? R.string.mtrl_picker_toggle_to_year_selection : R.string.mtrl_picker_toggle_to_day_selection));
    }
}
