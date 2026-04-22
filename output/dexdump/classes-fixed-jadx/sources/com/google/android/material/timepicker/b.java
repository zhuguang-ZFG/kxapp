package com.google.android.material.timepicker;

import android.os.Build;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import com.kvenjoy.kdraw.R;
import h0.d;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class b extends g0.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ClockFaceView f2475d;

    public b(ClockFaceView clockFaceView) {
        this.f2475d = clockFaceView;
    }

    @Override // g0.a
    public final void d(View view, h0.d dVar) {
        View.AccessibilityDelegate accessibilityDelegate = this.f3178a;
        AccessibilityNodeInfo accessibilityNodeInfo = dVar.f3345a;
        accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        int iIntValue = ((Integer) view.getTag(R.id.material_value_index)).intValue();
        if (iIntValue > 0) {
            TextView textView = this.f2475d.f2462z.get(iIntValue - 1);
            if (Build.VERSION.SDK_INT >= 22) {
                accessibilityNodeInfo.setTraversalAfter(textView);
            }
        }
        dVar.h(d.b.a(0, 1, iIntValue, 1, view.isSelected()));
    }
}
