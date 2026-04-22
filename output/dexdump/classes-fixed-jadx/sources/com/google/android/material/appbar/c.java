package com.google.android.material.appbar;

import android.view.View;
import h0.f;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class c implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppBarLayout f2033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f2034b;

    public c(AppBarLayout appBarLayout, boolean z5) {
        this.f2033a = appBarLayout;
        this.f2034b = z5;
    }

    @Override // h0.f
    public final boolean a(View view) {
        this.f2033a.setExpanded(this.f2034b);
        return true;
    }
}
