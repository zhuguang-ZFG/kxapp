package z0;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import g0.p;
import g0.v;
import g0.y;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public abstract class c extends d<View> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f6204c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f6205d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6206e;
    public int f;

    public c() {
        this.f6204c = new Rect();
        this.f6205d = new Rect();
        this.f6206e = 0;
    }

    public c(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f6204c = new Rect();
        this.f6205d = new Rect();
        this.f6206e = 0;
    }

    @Override // z0.d
    public final void t(CoordinatorLayout coordinatorLayout, View view, int i5) {
        AppBarLayout appBarLayoutU = u(coordinatorLayout.e(view));
        int bottom = 0;
        if (appBarLayoutU != null) {
            CoordinatorLayout.f fVar = (CoordinatorLayout.f) view.getLayoutParams();
            int paddingLeft = coordinatorLayout.getPaddingLeft() + ((ViewGroup.MarginLayoutParams) fVar).leftMargin;
            int bottom2 = appBarLayoutU.getBottom() + ((ViewGroup.MarginLayoutParams) fVar).topMargin;
            int width = (coordinatorLayout.getWidth() - coordinatorLayout.getPaddingRight()) - ((ViewGroup.MarginLayoutParams) fVar).rightMargin;
            int bottom3 = ((appBarLayoutU.getBottom() + coordinatorLayout.getHeight()) - coordinatorLayout.getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin;
            Rect rect = this.f6204c;
            rect.set(paddingLeft, bottom2, width, bottom3);
            y lastWindowInsets = coordinatorLayout.getLastWindowInsets();
            if (lastWindowInsets != null) {
                WeakHashMap<View, v> weakHashMap = p.f3208a;
                if (coordinatorLayout.getFitsSystemWindows() && !view.getFitsSystemWindows()) {
                    rect.left = lastWindowInsets.b() + rect.left;
                    rect.right -= lastWindowInsets.c();
                }
            }
            Rect rect2 = this.f6205d;
            int i6 = fVar.f1141c;
            Gravity.apply(i6 == 0 ? 8388659 : i6, view.getMeasuredWidth(), view.getMeasuredHeight(), rect, rect2, i5);
            if (this.f != 0) {
                float fV = v(appBarLayoutU);
                int i7 = this.f;
                bottom = c.a.t((int) (fV * i7), 0, i7);
            }
            view.layout(rect2.left, rect2.top - bottom, rect2.right, rect2.bottom - bottom);
            bottom = rect2.top - appBarLayoutU.getBottom();
        } else {
            coordinatorLayout.r(view, i5);
        }
        this.f6206e = bottom;
    }

    public abstract AppBarLayout u(ArrayList arrayList);

    public float v(View view) {
        return 1.0f;
    }

    public int w(View view) {
        return view.getMeasuredHeight();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean i(CoordinatorLayout coordinatorLayout, View view, int i5, int i6, int i7) {
        AppBarLayout appBarLayoutU;
        int i8;
        y lastWindowInsets;
        int i9 = view.getLayoutParams().height;
        if ((i9 == -1 || i9 == -2) && (appBarLayoutU = u(coordinatorLayout.e(view))) != null) {
            int size = View.MeasureSpec.getSize(i7);
            if (size > 0) {
                WeakHashMap<View, v> weakHashMap = p.f3208a;
                if (appBarLayoutU.getFitsSystemWindows() && (lastWindowInsets = coordinatorLayout.getLastWindowInsets()) != null) {
                    size += lastWindowInsets.a() + lastWindowInsets.d();
                }
            } else {
                size = coordinatorLayout.getHeight();
            }
            int iW = (w(appBarLayoutU) + size) - appBarLayoutU.getMeasuredHeight();
            if (i9 == -1) {
                i8 = 1073741824;
            } else {
                i8 = Integer.MIN_VALUE;
            }
            coordinatorLayout.s(view, i5, i6, View.MeasureSpec.makeMeasureSpec(iW, i8));
            return true;
        }
        return false;
    }
}
