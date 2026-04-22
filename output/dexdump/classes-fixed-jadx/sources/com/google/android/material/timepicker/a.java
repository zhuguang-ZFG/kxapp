package com.google.android.material.timepicker;

import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class a implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ClockFaceView f2474a;

    public a(ClockFaceView clockFaceView) {
        this.f2474a = clockFaceView;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        ClockFaceView clockFaceView = this.f2474a;
        if (!clockFaceView.isShown()) {
            return true;
        }
        clockFaceView.getViewTreeObserver().removeOnPreDrawListener(this);
        int height = ((clockFaceView.getHeight() / 2) - clockFaceView.f2459w.f2464c) - clockFaceView.D;
        if (height != clockFaceView.f2476u) {
            clockFaceView.f2476u = height;
            clockFaceView.h();
            int i5 = clockFaceView.f2476u;
            ClockHandView clockHandView = clockFaceView.f2459w;
            clockHandView.f2471k = i5;
            clockHandView.invalidate();
        }
        return true;
    }
}
