package com.google.android.material.datepicker;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class n extends g0.a {
    @Override // g0.a
    public final void d(View view, h0.d dVar) {
        View.AccessibilityDelegate accessibilityDelegate = this.f3178a;
        AccessibilityNodeInfo accessibilityNodeInfo = dVar.f3345a;
        accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo(null);
    }
}
