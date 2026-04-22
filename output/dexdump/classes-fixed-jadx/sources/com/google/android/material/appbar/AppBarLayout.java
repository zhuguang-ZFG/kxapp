package com.google.android.material.appbar;

import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.AbsSavedState;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.ScrollView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.kvenjoy.kdraw.R;
import g0.f;
import g0.p;
import g0.v;
import h0.d;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import n.h;
import z0.e;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class AppBarLayout extends LinearLayout implements CoordinatorLayout.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2003a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2004c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2005d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2006e;
    public boolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f2007g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2008h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f2009i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f2010j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f2011k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public WeakReference<View> f2012l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ValueAnimator f2013m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int[] f2014n;
    public Drawable o;

    public static class BaseBehavior<T extends AppBarLayout> extends z0.b<T> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f2015j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f2016k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public ValueAnimator f2017l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f2018m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public boolean f2019n;
        public float o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public WeakReference<View> f2020p;

        public static class a extends l0.a {
            public static final Parcelable.Creator<a> CREATOR = new C0020a();

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public int f2021d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public float f2022e;
            public boolean f;

            /* JADX INFO: renamed from: com.google.android.material.appbar.AppBarLayout$BaseBehavior$a$a, reason: collision with other inner class name */
            public static class C0020a implements Parcelable.ClassLoaderCreator<a> {
                @Override // android.os.Parcelable.Creator
                public final Object createFromParcel(Parcel parcel) {
                    return new a(parcel, null);
                }

                @Override // android.os.Parcelable.Creator
                public final Object[] newArray(int i5) {
                    return new a[i5];
                }

                @Override // android.os.Parcelable.ClassLoaderCreator
                public final a createFromParcel(Parcel parcel, ClassLoader classLoader) {
                    return new a(parcel, classLoader);
                }
            }

            public a(Parcel parcel, ClassLoader classLoader) {
                super(parcel, classLoader);
                this.f2021d = parcel.readInt();
                this.f2022e = parcel.readFloat();
                this.f = parcel.readByte() != 0;
            }

            public a(AbsSavedState absSavedState) {
                super(absSavedState);
            }

            @Override // l0.a, android.os.Parcelable
            public final void writeToParcel(Parcel parcel, int i5) {
                parcel.writeParcelable(this.f3800a, i5);
                parcel.writeInt(this.f2021d);
                parcel.writeFloat(this.f2022e);
                parcel.writeByte(this.f ? (byte) 1 : (byte) 0);
            }
        }

        public BaseBehavior() {
            this.f2018m = -1;
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f2018m = -1;
        }

        public static View C(CoordinatorLayout coordinatorLayout) {
            int childCount = coordinatorLayout.getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = coordinatorLayout.getChildAt(i5);
                if ((childAt instanceof f) || (childAt instanceof ListView) || (childAt instanceof ScrollView)) {
                    return childAt;
                }
            }
            return null;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final /* bridge */ /* synthetic */ void k(CoordinatorLayout coordinatorLayout, View view, View view2, int i5, int i6, int[] iArr, int i7) {
            D(coordinatorLayout, (AppBarLayout) view, view2, i6, iArr);
        }

        @Override // z0.b
        public final int x() {
            return s() + this.f2015j;
        }

        public final void D(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i5, int[] iArr) {
            int i6;
            int downNestedPreScrollRange;
            if (i5 != 0) {
                if (i5 < 0) {
                    int i7 = -appBarLayout.getTotalScrollRange();
                    i6 = i7;
                    downNestedPreScrollRange = appBarLayout.getDownNestedPreScrollRange() + i7;
                } else {
                    i6 = -appBarLayout.getUpNestedPreScrollRange();
                    downNestedPreScrollRange = 0;
                }
                if (i6 != downNestedPreScrollRange) {
                    iArr[1] = z(coordinatorLayout, appBarLayout, x() - i5, i6, downNestedPreScrollRange);
                }
            }
            if (appBarLayout.f2010j) {
                appBarLayout.b(appBarLayout.c(view));
            }
        }

        public final void F(CoordinatorLayout coordinatorLayout, T t) {
            d.a aVar = d.a.f;
            p.k(coordinatorLayout, aVar.a());
            p.g(coordinatorLayout, 0);
            d.a aVar2 = d.a.f3349g;
            p.k(coordinatorLayout, aVar2.a());
            p.g(coordinatorLayout, 0);
            View viewC = C(coordinatorLayout);
            if (viewC == null || t.getTotalScrollRange() == 0 || !(((CoordinatorLayout.f) viewC.getLayoutParams()).f1139a instanceof ScrollingViewBehavior)) {
                return;
            }
            if (x() != (-t.getTotalScrollRange()) && viewC.canScrollVertically(1)) {
                p.l(coordinatorLayout, aVar, new c(t, false));
            }
            if (x() != 0) {
                if (!viewC.canScrollVertically(-1)) {
                    p.l(coordinatorLayout, aVar2, new c(t, true));
                    return;
                }
                int i5 = -t.getDownNestedPreScrollRange();
                if (i5 != 0) {
                    p.l(coordinatorLayout, aVar2, new b(this, coordinatorLayout, t, viewC, i5));
                }
            }
        }

        @Override // z0.d, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final boolean h(CoordinatorLayout coordinatorLayout, View view, int i5) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            super.h(coordinatorLayout, appBarLayout, i5);
            int pendingAction = appBarLayout.getPendingAction();
            int i6 = this.f2018m;
            if (i6 >= 0 && (pendingAction & 8) == 0) {
                View childAt = appBarLayout.getChildAt(i6);
                int i7 = -childAt.getBottom();
                A(coordinatorLayout, appBarLayout, this.f2019n ? appBarLayout.getTopInset() + childAt.getMinimumHeight() + i7 : Math.round(childAt.getHeight() * this.o) + i7);
            } else if (pendingAction != 0) {
                boolean z5 = (pendingAction & 4) != 0;
                if ((pendingAction & 2) != 0) {
                    int i8 = -appBarLayout.getUpNestedPreScrollRange();
                    if (z5) {
                        B(coordinatorLayout, appBarLayout, i8);
                    } else {
                        A(coordinatorLayout, appBarLayout, i8);
                    }
                } else if ((pendingAction & 1) != 0) {
                    if (z5) {
                        B(coordinatorLayout, appBarLayout, 0);
                    } else {
                        A(coordinatorLayout, appBarLayout, 0);
                    }
                }
            }
            appBarLayout.f2007g = 0;
            this.f2018m = -1;
            int iT = c.a.t(s(), -appBarLayout.getTotalScrollRange(), 0);
            e eVar = this.f6207a;
            if (eVar == null) {
                this.f6208b = iT;
            } else if (eVar.f6212d != iT) {
                eVar.f6212d = iT;
                eVar.a();
            }
            G(coordinatorLayout, appBarLayout, s(), 0, true);
            appBarLayout.f2003a = s();
            if (!appBarLayout.willNotDraw()) {
                WeakHashMap<View, v> weakHashMap = p.f3208a;
                appBarLayout.postInvalidateOnAnimation();
            }
            F(coordinatorLayout, appBarLayout);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final boolean i(CoordinatorLayout coordinatorLayout, View view, int i5, int i6, int i7) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            if (((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.f) appBarLayout.getLayoutParams())).height != -2) {
                return false;
            }
            coordinatorLayout.s(appBarLayout, i5, i6, View.MeasureSpec.makeMeasureSpec(0, 0));
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final void l(CoordinatorLayout coordinatorLayout, View view, int i5, int i6, int i7, int[] iArr) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            if (i7 < 0) {
                iArr[1] = z(coordinatorLayout, appBarLayout, x() - i7, -appBarLayout.getDownNestedScrollRange(), 0);
            }
            if (i7 == 0) {
                F(coordinatorLayout, appBarLayout);
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final void n(View view, Parcelable parcelable) {
            if (!(parcelable instanceof a)) {
                this.f2018m = -1;
                return;
            }
            a aVar = (a) parcelable;
            this.f2018m = aVar.f2021d;
            this.o = aVar.f2022e;
            this.f2019n = aVar.f;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final Parcelable o(View view) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            AbsSavedState absSavedState = View.BaseSavedState.EMPTY_STATE;
            int iS = s();
            int childCount = appBarLayout.getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = appBarLayout.getChildAt(i5);
                int bottom = childAt.getBottom() + iS;
                if (childAt.getTop() + iS <= 0 && bottom >= 0) {
                    a aVar = new a(absSavedState);
                    aVar.f2021d = i5;
                    WeakHashMap<View, v> weakHashMap = p.f3208a;
                    aVar.f = bottom == appBarLayout.getTopInset() + childAt.getMinimumHeight();
                    aVar.f2022e = bottom / childAt.getHeight();
                    return aVar;
                }
            }
            return absSavedState;
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x002b  */
        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final boolean p(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i5, int i6) {
            ValueAnimator valueAnimator;
            AppBarLayout appBarLayout = (AppBarLayout) view;
            int i7 = i5 & 2;
            boolean z5 = false;
            if (i7 != 0) {
                if (appBarLayout.f2010j) {
                    z5 = true;
                } else {
                    if ((appBarLayout.getTotalScrollRange() != 0) && coordinatorLayout.getHeight() - view2.getHeight() <= appBarLayout.getHeight()) {
                    }
                }
            }
            if (z5 && (valueAnimator = this.f2017l) != null) {
                valueAnimator.cancel();
            }
            this.f2020p = null;
            this.f2016k = i6;
            return z5;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final void q(CoordinatorLayout coordinatorLayout, View view, View view2, int i5) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            if (this.f2016k == 0 || i5 == 1) {
                E(coordinatorLayout, appBarLayout);
                if (appBarLayout.f2010j) {
                    appBarLayout.b(appBarLayout.c(view2));
                }
            }
            this.f2020p = new WeakReference<>(view2);
        }

        @Override // z0.b
        public final boolean u(View view) {
            View view2;
            WeakReference<View> weakReference = this.f2020p;
            return weakReference == null || !((view2 = weakReference.get()) == null || !view2.isShown() || view2.canScrollVertically(-1));
        }

        @Override // z0.b
        public final int v(View view) {
            return -((AppBarLayout) view).getDownNestedScrollRange();
        }

        @Override // z0.b
        public final int w(View view) {
            return ((AppBarLayout) view).getTotalScrollRange();
        }

        @Override // z0.b
        public final void y(View view, CoordinatorLayout coordinatorLayout) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            E(coordinatorLayout, appBarLayout);
            if (appBarLayout.f2010j) {
                appBarLayout.b(appBarLayout.c(C(coordinatorLayout)));
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:32:0x0090  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x009d  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x00a8  */
        /* JADX WARN: Removed duplicated region for block: B:44:0x00bb  */
        /* JADX WARN: Removed duplicated region for block: B:46:0x00c2  */
        @Override // z0.b
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final int z(CoordinatorLayout coordinatorLayout, View view, int i5, int i6, int i7) {
            int top;
            e eVar;
            boolean z5;
            int topInset;
            AppBarLayout appBarLayout = (AppBarLayout) view;
            int iX = x();
            int i8 = 0;
            if (i6 == 0 || iX < i6 || iX > i7) {
                this.f2015j = 0;
            } else {
                int iT = c.a.t(i5, i6, i7);
                if (iX != iT) {
                    if (appBarLayout.f) {
                        int iAbs = Math.abs(iT);
                        int childCount = appBarLayout.getChildCount();
                        int i9 = 0;
                        while (true) {
                            if (i9 >= childCount) {
                                break;
                            }
                            View childAt = appBarLayout.getChildAt(i9);
                            a aVar = (a) childAt.getLayoutParams();
                            Interpolator interpolator = aVar.f2024b;
                            if (iAbs < childAt.getTop() || iAbs > childAt.getBottom()) {
                                i9++;
                            } else if (interpolator != null) {
                                int i10 = aVar.f2023a;
                                if ((i10 & 1) != 0) {
                                    topInset = childAt.getHeight() + ((LinearLayout.LayoutParams) aVar).topMargin + ((LinearLayout.LayoutParams) aVar).bottomMargin + 0;
                                    if ((i10 & 2) != 0) {
                                        WeakHashMap<View, v> weakHashMap = p.f3208a;
                                        topInset -= childAt.getMinimumHeight();
                                    }
                                } else {
                                    topInset = 0;
                                }
                                WeakHashMap<View, v> weakHashMap2 = p.f3208a;
                                if (childAt.getFitsSystemWindows()) {
                                    topInset -= appBarLayout.getTopInset();
                                }
                                if (topInset > 0) {
                                    float f = topInset;
                                    top = (childAt.getTop() + Math.round(interpolator.getInterpolation((iAbs - childAt.getTop()) / f) * f)) * Integer.signum(iT);
                                }
                            }
                        }
                        top = iT;
                        eVar = this.f6207a;
                        if (eVar == null) {
                            if (eVar.f6212d != top) {
                                eVar.f6212d = top;
                                eVar.a();
                                z5 = true;
                            }
                            int i11 = iX - iT;
                            this.f2015j = iT - top;
                            if (!z5 && appBarLayout.f) {
                                coordinatorLayout.c(appBarLayout);
                            }
                            appBarLayout.f2003a = s();
                            if (!appBarLayout.willNotDraw()) {
                                WeakHashMap<View, v> weakHashMap3 = p.f3208a;
                                appBarLayout.postInvalidateOnAnimation();
                            }
                            G(coordinatorLayout, appBarLayout, iT, iT < iX ? -1 : 1, false);
                            i8 = i11;
                        } else {
                            this.f6208b = top;
                        }
                        z5 = false;
                        int i112 = iX - iT;
                        this.f2015j = iT - top;
                        if (!z5) {
                            coordinatorLayout.c(appBarLayout);
                        }
                        appBarLayout.f2003a = s();
                        if (!appBarLayout.willNotDraw()) {
                        }
                        G(coordinatorLayout, appBarLayout, iT, iT < iX ? -1 : 1, false);
                        i8 = i112;
                    } else {
                        top = iT;
                        eVar = this.f6207a;
                        if (eVar == null) {
                        }
                        z5 = false;
                        int i1122 = iX - iT;
                        this.f2015j = iT - top;
                        if (!z5) {
                        }
                        appBarLayout.f2003a = s();
                        if (!appBarLayout.willNotDraw()) {
                        }
                        G(coordinatorLayout, appBarLayout, iT, iT < iX ? -1 : 1, false);
                        i8 = i1122;
                    }
                }
            }
            F(coordinatorLayout, appBarLayout);
            return i8;
        }

        /* JADX WARN: Removed duplicated region for block: B:27:0x005e  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static void G(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i5, int i6, boolean z5) {
            View childAt;
            boolean zC;
            int iAbs = Math.abs(i5);
            int childCount = appBarLayout.getChildCount();
            boolean z6 = false;
            int i7 = 0;
            while (true) {
                if (i7 < childCount) {
                    childAt = appBarLayout.getChildAt(i7);
                    if (iAbs >= childAt.getTop() && iAbs <= childAt.getBottom()) {
                        break;
                    } else {
                        i7++;
                    }
                } else {
                    childAt = null;
                    break;
                }
            }
            if (childAt != null) {
                int i8 = ((a) childAt.getLayoutParams()).f2023a;
                if ((i8 & 1) != 0) {
                    WeakHashMap<View, v> weakHashMap = p.f3208a;
                    int minimumHeight = childAt.getMinimumHeight();
                    if (i6 <= 0 || (i8 & 12) == 0 ? !((i8 & 2) == 0 || (-i5) < (childAt.getBottom() - minimumHeight) - appBarLayout.getTopInset()) : (-i5) >= (childAt.getBottom() - minimumHeight) - appBarLayout.getTopInset()) {
                        zC = true;
                    } else {
                        zC = false;
                    }
                }
                if (appBarLayout.f2010j) {
                    zC = appBarLayout.c(C(coordinatorLayout));
                }
                boolean zB = appBarLayout.b(zC);
                if (!z5) {
                    if (zB) {
                        List list = (List) ((h) coordinatorLayout.f1122c.f5017b).getOrDefault(appBarLayout, null);
                        ArrayList arrayList = coordinatorLayout.f1124e;
                        arrayList.clear();
                        if (list != null) {
                            arrayList.addAll(list);
                        }
                        int size = arrayList.size();
                        int i9 = 0;
                        while (true) {
                            if (i9 >= size) {
                                break;
                            }
                            CoordinatorLayout.c cVar = ((CoordinatorLayout.f) ((View) arrayList.get(i9)).getLayoutParams()).f1139a;
                            if (cVar instanceof ScrollingViewBehavior) {
                                if (((ScrollingViewBehavior) cVar).f != 0) {
                                    z6 = true;
                                }
                            } else {
                                i9++;
                            }
                        }
                        if (!z6) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                appBarLayout.jumpDrawablesToCurrentState();
            }
        }

        public final void B(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i5) {
            int height;
            int iAbs = Math.abs(x() - i5);
            float fAbs = Math.abs(0.0f);
            float f = iAbs;
            if (fAbs > 0.0f) {
                height = Math.round((f / fAbs) * 1000.0f) * 3;
            } else {
                height = (int) (((f / appBarLayout.getHeight()) + 1.0f) * 150.0f);
            }
            int iX = x();
            if (iX == i5) {
                ValueAnimator valueAnimator = this.f2017l;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    this.f2017l.cancel();
                    return;
                }
                return;
            }
            ValueAnimator valueAnimator2 = this.f2017l;
            if (valueAnimator2 == null) {
                ValueAnimator valueAnimator3 = new ValueAnimator();
                this.f2017l = valueAnimator3;
                valueAnimator3.setInterpolator(y0.a.f6061e);
                this.f2017l.addUpdateListener(new com.google.android.material.appbar.a(this, coordinatorLayout, appBarLayout));
            } else {
                valueAnimator2.cancel();
            }
            this.f2017l.setDuration(Math.min(height, 600));
            this.f2017l.setIntValues(iX, i5);
            this.f2017l.start();
        }

        public final void E(CoordinatorLayout coordinatorLayout, T t) {
            boolean z5;
            boolean z6;
            boolean z7;
            boolean z8;
            int iX = x();
            int childCount = t.getChildCount();
            int i5 = 0;
            while (true) {
                z5 = true;
                if (i5 < childCount) {
                    View childAt = t.getChildAt(i5);
                    int top = childAt.getTop();
                    int bottom = childAt.getBottom();
                    a aVar = (a) childAt.getLayoutParams();
                    if ((aVar.f2023a & 32) == 32) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (z8) {
                        top -= ((LinearLayout.LayoutParams) aVar).topMargin;
                        bottom += ((LinearLayout.LayoutParams) aVar).bottomMargin;
                    }
                    int i6 = -iX;
                    if (top <= i6 && bottom >= i6) {
                        break;
                    } else {
                        i5++;
                    }
                } else {
                    i5 = -1;
                    break;
                }
            }
            if (i5 >= 0) {
                View childAt2 = t.getChildAt(i5);
                a aVar2 = (a) childAt2.getLayoutParams();
                int i7 = aVar2.f2023a;
                if ((i7 & 17) == 17) {
                    int i8 = -childAt2.getTop();
                    int minimumHeight = -childAt2.getBottom();
                    if (i5 == t.getChildCount() - 1) {
                        minimumHeight += t.getTopInset();
                    }
                    if ((i7 & 2) == 2) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (z6) {
                        WeakHashMap<View, v> weakHashMap = p.f3208a;
                        minimumHeight += childAt2.getMinimumHeight();
                    } else {
                        if ((i7 & 5) == 5) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (z7) {
                            WeakHashMap<View, v> weakHashMap2 = p.f3208a;
                            int minimumHeight2 = childAt2.getMinimumHeight() + minimumHeight;
                            if (iX < minimumHeight2) {
                                i8 = minimumHeight2;
                            } else {
                                minimumHeight = minimumHeight2;
                            }
                        }
                    }
                    if ((i7 & 32) != 32) {
                        z5 = false;
                    }
                    if (z5) {
                        i8 += ((LinearLayout.LayoutParams) aVar2).topMargin;
                        minimumHeight -= ((LinearLayout.LayoutParams) aVar2).bottomMargin;
                    }
                    if (iX < (minimumHeight + i8) / 2) {
                        i8 = minimumHeight;
                    }
                    B(coordinatorLayout, t, c.a.t(i8, -t.getTotalScrollRange(), 0));
                }
            }
        }
    }

    public static class Behavior extends BaseBehavior<AppBarLayout> {
        public Behavior() {
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    public static class ScrollingViewBehavior extends z0.c {
        public ScrollingViewBehavior() {
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final boolean b(View view, View view2) {
            return view2 instanceof AppBarLayout;
        }

        @Override // z0.c
        public final AppBarLayout u(ArrayList arrayList) {
            int size = arrayList.size();
            for (int i5 = 0; i5 < size; i5++) {
                View view = (View) arrayList.get(i5);
                if (view instanceof AppBarLayout) {
                    return (AppBarLayout) view;
                }
            }
            return null;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final void e(CoordinatorLayout coordinatorLayout, View view) {
            if (view instanceof AppBarLayout) {
                p.k(coordinatorLayout, d.a.f.a());
                p.g(coordinatorLayout, 0);
                p.k(coordinatorLayout, d.a.f3349g.a());
                p.g(coordinatorLayout, 0);
            }
        }

        @Override // z0.c
        public final float v(View view) {
            int i5;
            if (view instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) view;
                int totalScrollRange = appBarLayout.getTotalScrollRange();
                int downNestedPreScrollRange = appBarLayout.getDownNestedPreScrollRange();
                CoordinatorLayout.c cVar = ((CoordinatorLayout.f) appBarLayout.getLayoutParams()).f1139a;
                int iX = cVar instanceof BaseBehavior ? ((BaseBehavior) cVar).x() : 0;
                if ((downNestedPreScrollRange == 0 || totalScrollRange + iX > downNestedPreScrollRange) && (i5 = totalScrollRange - downNestedPreScrollRange) != 0) {
                    return (iX / i5) + 1.0f;
                }
            }
            return 0.0f;
        }

        @Override // z0.c
        public final int w(View view) {
            return view instanceof AppBarLayout ? ((AppBarLayout) view).getTotalScrollRange() : view.getMeasuredHeight();
        }

        public ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, v.a.G);
            this.f = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
            typedArrayObtainStyledAttributes.recycle();
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final boolean d(CoordinatorLayout coordinatorLayout, View view, View view2) {
            int iT;
            CoordinatorLayout.c cVar = ((CoordinatorLayout.f) view2.getLayoutParams()).f1139a;
            if (cVar instanceof BaseBehavior) {
                int bottom = (view2.getBottom() - view.getTop()) + ((BaseBehavior) cVar).f2015j + this.f6206e;
                if (this.f == 0) {
                    iT = 0;
                } else {
                    float fV = v(view2);
                    int i5 = this.f;
                    iT = c.a.t((int) (fV * i5), 0, i5);
                }
                p.i(view, bottom - iT);
            }
            if (view2 instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) view2;
                if (appBarLayout.f2010j) {
                    appBarLayout.b(appBarLayout.c(view));
                }
            }
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final boolean m(CoordinatorLayout coordinatorLayout, View view, Rect rect, boolean z5) {
            AppBarLayout appBarLayout;
            ArrayList arrayListE = coordinatorLayout.e(view);
            int size = arrayListE.size();
            int i5 = 0;
            int i6 = 0;
            while (true) {
                if (i6 < size) {
                    View view2 = (View) arrayListE.get(i6);
                    if (view2 instanceof AppBarLayout) {
                        appBarLayout = (AppBarLayout) view2;
                        break;
                    }
                    i6++;
                } else {
                    appBarLayout = null;
                    break;
                }
            }
            if (appBarLayout != null) {
                rect.offset(view.getLeft(), view.getTop());
                int width = coordinatorLayout.getWidth();
                int height = coordinatorLayout.getHeight();
                Rect rect2 = this.f6204c;
                rect2.set(0, 0, width, height);
                if (!rect2.contains(rect)) {
                    if (!z5) {
                        i5 = 4;
                    }
                    appBarLayout.f2007g = 2 | i5 | 8;
                    appBarLayout.requestLayout();
                    return true;
                }
            }
            return false;
        }
    }

    public static class a extends LinearLayout.LayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f2023a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Interpolator f2024b;

        public a() {
            super(-1, -2);
            this.f2023a = 1;
        }

        public a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f2023a = 1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, v.a.f5189h);
            this.f2023a = typedArrayObtainStyledAttributes.getInt(0, 0);
            if (typedArrayObtainStyledAttributes.hasValue(1)) {
                this.f2024b = AnimationUtils.loadInterpolator(context, typedArrayObtainStyledAttributes.getResourceId(1, 0));
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        public a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f2023a = 1;
        }

        public a(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f2023a = 1;
        }

        public a(LinearLayout.LayoutParams layoutParams) {
            super(layoutParams);
            this.f2023a = 1;
        }
    }

    public static a a(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LinearLayout.LayoutParams ? new a((LinearLayout.LayoutParams) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new a((ViewGroup.MarginLayoutParams) layoutParams) : new a(layoutParams);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof a;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.o;
        if (drawable != null && drawable.isStateful() && drawable.setState(drawableState)) {
            invalidateDrawable(drawable);
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new a();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new a(getContext(), attributeSet);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return a(layoutParams);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ LinearLayout.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return a(layoutParams);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public CoordinatorLayout.c<AppBarLayout> getBehavior() {
        return new Behavior();
    }

    public int getLiftOnScrollTargetViewId() {
        return this.f2011k;
    }

    public int getPendingAction() {
        return this.f2007g;
    }

    public Drawable getStatusBarForeground() {
        return this.o;
    }

    @Deprecated
    public float getTargetElevation() {
        return 0.0f;
    }

    public final int getTopInset() {
        return 0;
    }

    public int getUpNestedPreScrollRange() {
        return getTotalScrollRange();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i5) {
        if (this.f2014n == null) {
            this.f2014n = new int[4];
        }
        int[] iArr = this.f2014n;
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i5 + iArr.length);
        boolean z5 = this.f2008h;
        iArr[0] = z5 ? R.attr.state_liftable : -2130969312;
        iArr[1] = (z5 && this.f2009i) ? R.attr.state_lifted : -2130969313;
        iArr[2] = z5 ? R.attr.state_collapsible : -2130969310;
        iArr[3] = (z5 && this.f2009i) ? R.attr.state_collapsed : -2130969309;
        return View.mergeDrawableStates(iArrOnCreateDrawableState, iArr);
    }

    public void setLiftOnScroll(boolean z5) {
        this.f2010j = z5;
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i5) {
        if (i5 != 1) {
            throw new IllegalArgumentException("AppBarLayout is always vertical and does not support horizontal orientation");
        }
        super.setOrientation(i5);
    }

    public void setStatusBarForegroundColor(int i5) {
        setStatusBarForeground(new ColorDrawable(i5));
    }

    public void setStatusBarForegroundResource(int i5) {
        setStatusBarForeground(d.a.c(getContext(), i5));
    }

    @Deprecated
    public void setTargetElevation(float f) {
        int integer = getResources().getInteger(R.integer.app_bar_elevation_anim_duration);
        StateListAnimator stateListAnimator = new StateListAnimator();
        long j5 = integer;
        stateListAnimator.addState(new int[]{android.R.attr.enabled, R.attr.state_liftable, -2130969313}, ObjectAnimator.ofFloat(this, "elevation", 0.0f).setDuration(j5));
        stateListAnimator.addState(new int[]{android.R.attr.enabled}, ObjectAnimator.ofFloat(this, "elevation", f).setDuration(j5));
        stateListAnimator.addState(new int[0], ObjectAnimator.ofFloat(this, "elevation", 0.0f).setDuration(0L));
        setStateListAnimator(stateListAnimator);
    }

    @Override // android.view.View
    public void setVisibility(int i5) {
        super.setVisibility(i5);
        boolean z5 = i5 == 0;
        Drawable drawable = this.o;
        if (drawable != null) {
            drawable.setVisible(z5, false);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.o;
    }

    public final boolean b(boolean z5) {
        if (this.f2009i == z5) {
            return false;
        }
        this.f2009i = z5;
        refreshDrawableState();
        if (this.f2010j && (getBackground() instanceof v1.f)) {
            v1.f fVar = (v1.f) getBackground();
            float dimension = getResources().getDimension(R.dimen.design_appbar_elevation);
            float f = z5 ? 0.0f : dimension;
            if (!z5) {
                dimension = 0.0f;
            }
            ValueAnimator valueAnimator = this.f2013m;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, dimension);
            this.f2013m = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(getResources().getInteger(R.integer.app_bar_elevation_anim_duration));
            this.f2013m.setInterpolator(y0.a.f6057a);
            this.f2013m.addUpdateListener(new z0.a(fVar));
            this.f2013m.start();
        }
        return true;
    }

    public final boolean c(View view) {
        int i5;
        if (this.f2012l == null && (i5 = this.f2011k) != -1) {
            View viewFindViewById = view != null ? view.findViewById(i5) : null;
            if (viewFindViewById == null && (getParent() instanceof ViewGroup)) {
                viewFindViewById = ((ViewGroup) getParent()).findViewById(this.f2011k);
            }
            if (viewFindViewById != null) {
                this.f2012l = new WeakReference<>(viewFindViewById);
            }
        }
        WeakReference<View> weakReference = this.f2012l;
        View view2 = weakReference != null ? weakReference.get() : null;
        if (view2 != null) {
            view = view2;
        }
        return view != null && (view.canScrollVertically(-1) || view.getScrollY() > 0);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final LinearLayout.LayoutParams generateDefaultLayoutParams() {
        return new a();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final LinearLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new a(getContext(), attributeSet);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int getDownNestedPreScrollRange() {
        int iMin;
        int minimumHeight;
        int i5 = this.f2005d;
        if (i5 != -1) {
            return i5;
        }
        int i6 = 0;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            a aVar = (a) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int i7 = aVar.f2023a;
            if ((i7 & 5) != 5) {
                if (i6 > 0) {
                    break;
                }
            } else {
                int i8 = ((LinearLayout.LayoutParams) aVar).topMargin + ((LinearLayout.LayoutParams) aVar).bottomMargin;
                if ((i7 & 8) != 0) {
                    WeakHashMap<View, v> weakHashMap = p.f3208a;
                    minimumHeight = childAt.getMinimumHeight();
                } else if ((i7 & 2) != 0) {
                    WeakHashMap<View, v> weakHashMap2 = p.f3208a;
                    minimumHeight = measuredHeight - childAt.getMinimumHeight();
                } else {
                    iMin = i8 + measuredHeight;
                    if (childCount == 0) {
                        WeakHashMap<View, v> weakHashMap3 = p.f3208a;
                        if (childAt.getFitsSystemWindows()) {
                            iMin = Math.min(iMin, measuredHeight - getTopInset());
                        }
                    }
                    i6 += iMin;
                }
                iMin = minimumHeight + i8;
                if (childCount == 0) {
                }
                i6 += iMin;
            }
        }
        int iMax = Math.max(0, i6);
        this.f2005d = iMax;
        return iMax;
    }

    public int getDownNestedScrollRange() {
        int i5 = this.f2006e;
        if (i5 != -1) {
            return i5;
        }
        int childCount = getChildCount();
        int i6 = 0;
        int minimumHeight = 0;
        while (true) {
            if (i6 >= childCount) {
                break;
            }
            View childAt = getChildAt(i6);
            a aVar = (a) childAt.getLayoutParams();
            int measuredHeight = ((LinearLayout.LayoutParams) aVar).topMargin + ((LinearLayout.LayoutParams) aVar).bottomMargin + childAt.getMeasuredHeight();
            int i7 = aVar.f2023a;
            if ((i7 & 1) == 0) {
                break;
            }
            minimumHeight += measuredHeight;
            if ((i7 & 2) != 0) {
                WeakHashMap<View, v> weakHashMap = p.f3208a;
                minimumHeight -= childAt.getMinimumHeight();
                break;
            }
            i6++;
        }
        int iMax = Math.max(0, minimumHeight);
        this.f2006e = iMax;
        return iMax;
    }

    public final int getTotalScrollRange() {
        int i5 = this.f2004c;
        if (i5 != -1) {
            return i5;
        }
        int childCount = getChildCount();
        int i6 = 0;
        int minimumHeight = 0;
        while (true) {
            if (i6 >= childCount) {
                break;
            }
            View childAt = getChildAt(i6);
            a aVar = (a) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int i7 = aVar.f2023a;
            if ((i7 & 1) == 0) {
                break;
            }
            int topInset = measuredHeight + ((LinearLayout.LayoutParams) aVar).topMargin + ((LinearLayout.LayoutParams) aVar).bottomMargin + minimumHeight;
            if (i6 == 0) {
                WeakHashMap<View, v> weakHashMap = p.f3208a;
                if (childAt.getFitsSystemWindows()) {
                    topInset -= getTopInset();
                }
            }
            minimumHeight = topInset;
            if ((i7 & 2) != 0) {
                WeakHashMap<View, v> weakHashMap2 = p.f3208a;
                minimumHeight -= childAt.getMinimumHeight();
                break;
            }
            i6++;
        }
        int iMax = Math.max(0, minimumHeight);
        this.f2004c = iMax;
        return iMax;
    }

    public void setExpanded(boolean z5) {
        WeakHashMap<View, v> weakHashMap = p.f3208a;
        this.f2007g = (z5 ? 1 : 2) | (isLaidOut() ? 4 : 0) | 8;
        requestLayout();
    }

    public void setLiftOnScrollTargetViewId(int i5) {
        this.f2011k = i5;
        WeakReference<View> weakReference = this.f2012l;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f2012l = null;
    }

    public void setStatusBarForeground(Drawable drawable) {
        Drawable drawable2 = this.o;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.o = drawableMutate;
            boolean z5 = false;
            if (drawableMutate != null) {
                if (drawableMutate.isStateful()) {
                    this.o.setState(getDrawableState());
                }
                Drawable drawable3 = this.o;
                WeakHashMap<View, v> weakHashMap = p.f3208a;
                a0.b.c(drawable3, getLayoutDirection());
                this.o.setVisible(getVisibility() == 0, false);
                this.o.setCallback(this);
            }
            if (this.o != null && getTopInset() > 0) {
                z5 = true;
            }
            setWillNotDraw(!z5);
            WeakHashMap<View, v> weakHashMap2 = p.f3208a;
            postInvalidateOnAnimation();
        }
    }

    public final boolean d() {
        if (getChildCount() <= 0) {
            return false;
        }
        View childAt = getChildAt(0);
        if (childAt.getVisibility() == 8) {
            return false;
        }
        WeakHashMap<View, v> weakHashMap = p.f3208a;
        if (childAt.getFitsSystemWindows()) {
            return false;
        }
        return true;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        boolean z5;
        super.draw(canvas);
        if (this.o != null && getTopInset() > 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (z5) {
            int iSave = canvas.save();
            canvas.translate(0.0f, -this.f2003a);
            this.o.draw(canvas);
            canvas.restoreToCount(iSave);
        }
    }

    public final int getMinimumHeightForVisibleOverlappingContent() {
        int topInset = getTopInset();
        WeakHashMap<View, v> weakHashMap = p.f3208a;
        int minimumHeight = getMinimumHeight();
        if (minimumHeight == 0) {
            int childCount = getChildCount();
            if (childCount >= 1) {
                minimumHeight = getChildAt(childCount - 1).getMinimumHeight();
            } else {
                minimumHeight = 0;
            }
            if (minimumHeight == 0) {
                return getHeight() / 3;
            }
        }
        return (minimumHeight * 2) + topInset;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable background = getBackground();
        if (background instanceof v1.f) {
            c.a.m0(this, (v1.f) background);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        WeakReference<View> weakReference = this.f2012l;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f2012l = null;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z5, int i5, int i6, int i7, int i8) {
        boolean z6;
        boolean z7;
        super.onLayout(z5, i5, i6, i7, i8);
        WeakHashMap<View, v> weakHashMap = p.f3208a;
        boolean z8 = true;
        if (getFitsSystemWindows() && d()) {
            int topInset = getTopInset();
            for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                p.i(getChildAt(childCount), topInset);
            }
        }
        this.f2004c = -1;
        this.f2005d = -1;
        this.f2006e = -1;
        this.f = false;
        int childCount2 = getChildCount();
        int i9 = 0;
        while (true) {
            if (i9 >= childCount2) {
                break;
            }
            if (((a) getChildAt(i9).getLayoutParams()).f2024b != null) {
                this.f = true;
                break;
            }
            i9++;
        }
        Drawable drawable = this.o;
        if (drawable != null) {
            drawable.setBounds(0, 0, getWidth(), getTopInset());
        }
        if (!this.f2010j) {
            int childCount3 = getChildCount();
            int i10 = 0;
            while (true) {
                if (i10 < childCount3) {
                    int i11 = ((a) getChildAt(i10).getLayoutParams()).f2023a;
                    if ((i11 & 1) == 1 && (i11 & 10) != 0) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (z7) {
                        z6 = true;
                        break;
                    }
                    i10++;
                } else {
                    z6 = false;
                    break;
                }
            }
            if (!z6) {
                z8 = false;
            }
        }
        if (this.f2008h != z8) {
            this.f2008h = z8;
            refreshDrawableState();
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i5, int i6) {
        super.onMeasure(i5, i6);
        int mode = View.MeasureSpec.getMode(i6);
        if (mode != 1073741824) {
            WeakHashMap<View, v> weakHashMap = p.f3208a;
            if (getFitsSystemWindows() && d()) {
                int measuredHeight = getMeasuredHeight();
                if (mode != Integer.MIN_VALUE) {
                    if (mode == 0) {
                        measuredHeight += getTopInset();
                    }
                } else {
                    measuredHeight = c.a.t(getTopInset() + getMeasuredHeight(), 0, View.MeasureSpec.getSize(i6));
                }
                setMeasuredDimension(getMeasuredWidth(), measuredHeight);
            }
        }
        this.f2004c = -1;
        this.f2005d = -1;
        this.f2006e = -1;
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        Drawable background = getBackground();
        if (background instanceof v1.f) {
            ((v1.f) background).i(f);
        }
    }
}
