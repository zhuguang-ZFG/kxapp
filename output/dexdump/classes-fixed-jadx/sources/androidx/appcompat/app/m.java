package androidx.appcompat.app;

import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.g1;
import com.alibaba.sdk.android.oss.common.OSSConstants;
import com.kvenjoy.kdraw.R;
import g0.p;
import g0.y;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class m implements g0.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f260a;

    public m(l lVar) {
        this.f260a = lVar;
    }

    @Override // g0.k
    public final g0.y a(View view, g0.y yVar) {
        boolean z5;
        g0.y yVarB;
        boolean z6;
        boolean z7;
        int iD = yVar.d();
        l lVar = this.f260a;
        lVar.getClass();
        int iD2 = yVar.d();
        ActionBarContextView actionBarContextView = lVar.f221p;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z5 = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) lVar.f221p.getLayoutParams();
            if (lVar.f221p.isShown()) {
                if (lVar.X == null) {
                    lVar.X = new Rect();
                    lVar.Y = new Rect();
                }
                Rect rect = lVar.X;
                Rect rect2 = lVar.Y;
                rect.set(yVar.b(), yVar.d(), yVar.c(), yVar.a());
                ViewGroup viewGroup = lVar.f226v;
                Method method = g1.f790a;
                if (method != null) {
                    try {
                        method.invoke(viewGroup, rect, rect2);
                    } catch (Exception e5) {
                        Log.d("ViewUtils", "Could not invoke computeFitSystemWindows", e5);
                    }
                }
                int i5 = rect.top;
                int i6 = rect.left;
                int i7 = rect.right;
                ViewGroup viewGroup2 = lVar.f226v;
                WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
                g0.y yVarA = Build.VERSION.SDK_INT >= 23 ? p.d.a(viewGroup2) : p.c.c(viewGroup2);
                int iB = yVarA == null ? 0 : yVarA.b();
                int iC = yVarA == null ? 0 : yVarA.c();
                if (marginLayoutParams.topMargin == i5 && marginLayoutParams.leftMargin == i6 && marginLayoutParams.rightMargin == i7) {
                    z7 = false;
                } else {
                    marginLayoutParams.topMargin = i5;
                    marginLayoutParams.leftMargin = i6;
                    marginLayoutParams.rightMargin = i7;
                    z7 = true;
                }
                Context context = lVar.f212e;
                if (i5 <= 0 || lVar.f228x != null) {
                    View view2 = lVar.f228x;
                    if (view2 != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view2.getLayoutParams();
                        int i8 = marginLayoutParams2.height;
                        int i9 = marginLayoutParams.topMargin;
                        if (i8 != i9 || marginLayoutParams2.leftMargin != iB || marginLayoutParams2.rightMargin != iC) {
                            marginLayoutParams2.height = i9;
                            marginLayoutParams2.leftMargin = iB;
                            marginLayoutParams2.rightMargin = iC;
                            lVar.f228x.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view3 = new View(context);
                    lVar.f228x = view3;
                    view3.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = iB;
                    layoutParams.rightMargin = iC;
                    lVar.f226v.addView(lVar.f228x, -1, layoutParams);
                }
                View view4 = lVar.f228x;
                z5 = view4 != null;
                if (z5 && view4.getVisibility() != 0) {
                    View view5 = lVar.f228x;
                    view5.setBackgroundColor(x.a.b(context, (view5.getWindowSystemUiVisibility() & OSSConstants.DEFAULT_BUFFER_SIZE) != 0 ? R.color.abc_decor_view_status_guard_light : R.color.abc_decor_view_status_guard));
                }
                if (!lVar.C && z5) {
                    iD2 = 0;
                }
            } else {
                if (marginLayoutParams.topMargin != 0) {
                    marginLayoutParams.topMargin = 0;
                    z6 = true;
                } else {
                    z6 = false;
                }
                z7 = z6;
                z5 = false;
            }
            if (z7) {
                lVar.f221p.setLayoutParams(marginLayoutParams);
            }
        }
        View view6 = lVar.f228x;
        if (view6 != null) {
            view6.setVisibility(z5 ? 0 : 8);
        }
        if (iD != iD2) {
            int iB2 = yVar.b();
            int iC2 = yVar.c();
            int iA = yVar.a();
            int i10 = Build.VERSION.SDK_INT;
            y.e dVar = i10 >= 30 ? new y.d(yVar) : i10 >= 29 ? new y.c(yVar) : new y.b(yVar);
            dVar.d(z.b.a(iB2, iD2, iC2, iA));
            yVarB = dVar.b();
        } else {
            yVarB = yVar;
        }
        WeakHashMap<View, g0.v> weakHashMap2 = g0.p.f3208a;
        WindowInsets windowInsetsF = yVarB.f();
        if (windowInsetsF == null) {
            return yVarB;
        }
        WindowInsets windowInsetsOnApplyWindowInsets = view.onApplyWindowInsets(windowInsetsF);
        return !windowInsetsOnApplyWindowInsets.equals(windowInsetsF) ? g0.y.g(windowInsetsOnApplyWindowInsets, view) : yVarB;
    }
}
