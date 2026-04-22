package com.google.android.material.bottomsheet;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.AbsSavedState;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.kvenjoy.kdraw.R;
import g0.a;
import g0.p;
import g0.v;
import h0.d;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.WeakHashMap;
import m0.c;
import p1.n;
import v1.f;
import v1.i;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class BottomSheetBehavior<V extends View> extends CoordinatorLayout.c<V> {
    public int A;
    public final float B;
    public boolean C;
    public boolean D;
    public boolean E;
    public int F;
    public m0.c G;
    public boolean H;
    public int I;
    public boolean J;
    public int K;
    public int L;
    public int M;
    public WeakReference<V> N;
    public WeakReference<View> O;
    public final ArrayList<d> P;
    public VelocityTracker Q;
    public int R;
    public int S;
    public boolean T;
    public HashMap U;
    public int V;
    public final c W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2062a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f2063b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f2064c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2065d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f2066e;
    public int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f2067g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f2068h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public v1.f f2069i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2070j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f2071k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f2072l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f2073m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f2074n;
    public final boolean o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f2075p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f2076q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f2077r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public i f2078s;
    public boolean t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public BottomSheetBehavior<V>.f f2079u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public ValueAnimator f2080v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f2081w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f2082x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f2083y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public float f2084z;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f2085a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ ViewGroup.LayoutParams f2086c;

        public a(View view, ViewGroup.LayoutParams layoutParams) {
            this.f2085a = view;
            this.f2086c = layoutParams;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f2085a.setLayoutParams(this.f2086c);
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f2087a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f2088c;

        public b(View view, int i5) {
            this.f2087a = view;
            this.f2088c = i5;
        }

        @Override // java.lang.Runnable
        public final void run() {
            BottomSheetBehavior.this.E(this.f2087a, this.f2088c);
        }
    }

    public class c extends c.AbstractC0056c {
        public c() {
        }

        @Override // m0.c.AbstractC0056c
        public final int a(View view, int i5) {
            return view.getLeft();
        }

        @Override // m0.c.AbstractC0056c
        public final int b(View view, int i5) {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            return c.a.t(i5, bottomSheetBehavior.y(), bottomSheetBehavior.C ? bottomSheetBehavior.M : bottomSheetBehavior.A);
        }

        @Override // m0.c.AbstractC0056c
        public final int d() {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            return bottomSheetBehavior.C ? bottomSheetBehavior.M : bottomSheetBehavior.A;
        }

        @Override // m0.c.AbstractC0056c
        public final void f(int i5) {
            if (i5 == 1) {
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                if (bottomSheetBehavior.E) {
                    bottomSheetBehavior.D(1);
                }
            }
        }

        @Override // m0.c.AbstractC0056c
        public final void g(View view, int i5, int i6) {
            BottomSheetBehavior.this.v(i6);
        }

        /* JADX WARN: Code restructure failed: missing block: B:28:0x006b, code lost:
        
            if (java.lang.Math.abs(r6.getTop() - r2.y()) < java.lang.Math.abs(r6.getTop() - r2.f2083y)) goto L51;
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x00b1, code lost:
        
            if (java.lang.Math.abs(r7 - r2.f2082x) < java.lang.Math.abs(r7 - r2.A)) goto L45;
         */
        /* JADX WARN: Code restructure failed: missing block: B:50:0x00c3, code lost:
        
            if (r7 < java.lang.Math.abs(r7 - r2.A)) goto L51;
         */
        /* JADX WARN: Code restructure failed: missing block: B:51:0x00c5, code lost:
        
            r7 = r2.y();
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x0015, code lost:
        
            if (r7 > r8) goto L57;
         */
        @Override // m0.c.AbstractC0056c
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void h(View view, float f, float f5) {
            int i5;
            int iY;
            int i6 = 6;
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            if (f5 >= 0.0f) {
                if (bottomSheetBehavior.C && bottomSheetBehavior.G(view, f5)) {
                    if (Math.abs(f) >= Math.abs(f5) || f5 <= 500.0f) {
                        if (!(view.getTop() > (bottomSheetBehavior.y() + bottomSheetBehavior.M) / 2)) {
                            if (!bottomSheetBehavior.f2063b) {
                            }
                            iY = bottomSheetBehavior.f2082x;
                        }
                    }
                    i5 = bottomSheetBehavior.M;
                    i6 = 5;
                } else if (f5 == 0.0f || Math.abs(f) > Math.abs(f5)) {
                    int top = view.getTop();
                    if (!bottomSheetBehavior.f2063b) {
                        int i7 = bottomSheetBehavior.f2083y;
                        if (top >= i7) {
                            if (Math.abs(top - i7) < Math.abs(top - bottomSheetBehavior.A)) {
                            }
                        }
                        i5 = bottomSheetBehavior.f2083y;
                    }
                    i5 = bottomSheetBehavior.A;
                    i6 = 4;
                } else {
                    if (!bottomSheetBehavior.f2063b) {
                        int top2 = view.getTop();
                        if (Math.abs(top2 - bottomSheetBehavior.f2083y) < Math.abs(top2 - bottomSheetBehavior.A)) {
                            i5 = bottomSheetBehavior.f2083y;
                        }
                    }
                    i5 = bottomSheetBehavior.A;
                    i6 = 4;
                }
                bottomSheetBehavior.H(view, i6, i5, true);
            }
            if (!bottomSheetBehavior.f2063b) {
                int top3 = view.getTop();
                i5 = bottomSheetBehavior.f2083y;
            }
            iY = bottomSheetBehavior.f2082x;
            i5 = iY;
            i6 = 3;
            bottomSheetBehavior.H(view, i6, i5, true);
        }

        @Override // m0.c.AbstractC0056c
        public final boolean i(View view, int i5) {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            int i6 = bottomSheetBehavior.F;
            if (i6 == 1 || bottomSheetBehavior.T) {
                return false;
            }
            if (i6 == 3 && bottomSheetBehavior.R == i5) {
                WeakReference<View> weakReference = bottomSheetBehavior.O;
                View view2 = weakReference != null ? weakReference.get() : null;
                if (view2 != null && view2.canScrollVertically(-1)) {
                    return false;
                }
            }
            WeakReference<V> weakReference2 = bottomSheetBehavior.N;
            return weakReference2 != null && weakReference2.get() == view;
        }
    }

    public static abstract class d {
        public abstract void a();

        public abstract void b();
    }

    public static class e extends l0.a {
        public static final Parcelable.Creator<e> CREATOR = new a();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f2091d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f2092e;
        public final boolean f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f2093g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final boolean f2094h;

        public static class a implements Parcelable.ClassLoaderCreator<e> {
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new e(parcel, (ClassLoader) null);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i5) {
                return new e[i5];
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final e createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new e(parcel, classLoader);
            }
        }

        public e(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f2091d = parcel.readInt();
            this.f2092e = parcel.readInt();
            this.f = parcel.readInt() == 1;
            this.f2093g = parcel.readInt() == 1;
            this.f2094h = parcel.readInt() == 1;
        }

        @Override // l0.a, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i5) {
            parcel.writeParcelable(this.f3800a, i5);
            parcel.writeInt(this.f2091d);
            parcel.writeInt(this.f2092e);
            parcel.writeInt(this.f ? 1 : 0);
            parcel.writeInt(this.f2093g ? 1 : 0);
            parcel.writeInt(this.f2094h ? 1 : 0);
        }

        public e(AbsSavedState absSavedState, BottomSheetBehavior bottomSheetBehavior) {
            super(absSavedState);
            this.f2091d = bottomSheetBehavior.F;
            this.f2092e = bottomSheetBehavior.f2065d;
            this.f = bottomSheetBehavior.f2063b;
            this.f2093g = bottomSheetBehavior.C;
            this.f2094h = bottomSheetBehavior.D;
        }
    }

    public class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final View f2095a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f2096c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f2097d;

        public f(View view, int i5) {
            this.f2095a = view;
            this.f2097d = i5;
        }

        @Override // java.lang.Runnable
        public final void run() {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            m0.c cVar = bottomSheetBehavior.G;
            if (cVar == null || !cVar.g()) {
                bottomSheetBehavior.D(this.f2097d);
            } else {
                WeakHashMap<View, v> weakHashMap = p.f3208a;
                this.f2095a.postOnAnimation(this);
            }
            this.f2096c = false;
        }
    }

    public BottomSheetBehavior() {
        this.f2062a = 0;
        this.f2063b = true;
        this.f2070j = -1;
        this.f2079u = null;
        this.f2084z = 0.5f;
        this.B = -1.0f;
        this.E = true;
        this.F = 4;
        this.P = new ArrayList<>();
        this.V = -1;
        this.W = new c();
    }

    public final void A(int i5) {
        if (i5 < 0) {
            throw new IllegalArgumentException("offset must be greater than or equal to 0");
        }
        this.f2081w = i5;
    }

    public final void B(int i5) {
        boolean z5 = false;
        if (i5 == -1) {
            if (!this.f2066e) {
                this.f2066e = true;
                z5 = true;
            }
        } else if (this.f2066e || this.f2065d != i5) {
            this.f2066e = false;
            this.f2065d = Math.max(0, i5);
            z5 = true;
        }
        if (z5) {
            L();
        }
    }

    public final void C(int i5) {
        if (i5 == this.F) {
            return;
        }
        if (this.N != null) {
            F(i5);
            return;
        }
        if (i5 == 4 || i5 == 3 || i5 == 6 || (this.C && i5 == 5)) {
            this.F = i5;
        }
    }

    public final void D(int i5) {
        if (this.F == i5) {
            return;
        }
        this.F = i5;
        WeakReference<V> weakReference = this.N;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        int i6 = 0;
        if (i5 == 3) {
            K(true);
        } else if (i5 == 6 || i5 == 5 || i5 == 4) {
            K(false);
        }
        J(i5);
        while (true) {
            ArrayList<d> arrayList = this.P;
            if (i6 >= arrayList.size()) {
                I();
                return;
            } else {
                arrayList.get(i6).b();
                i6++;
            }
        }
    }

    public final void E(View view, int i5) {
        int iY;
        int i6;
        if (i5 == 4) {
            iY = this.A;
        } else if (i5 == 6) {
            iY = this.f2083y;
            if (this.f2063b && iY <= (i6 = this.f2082x)) {
                i5 = 3;
                iY = i6;
            }
        } else if (i5 == 3) {
            iY = y();
        } else {
            if (!this.C || i5 != 5) {
                throw new IllegalArgumentException(androidx.activity.b.i("Illegal state argument: ", i5));
            }
            iY = this.M;
        }
        H(view, i5, iY, false);
    }

    public final boolean G(View view, float f5) {
        if (this.D) {
            return true;
        }
        if (view.getTop() < this.A) {
            return false;
        }
        return Math.abs(((f5 * 0.1f) + ((float) view.getTop())) - ((float) this.A)) / ((float) t()) > 0.5f;
    }

    public final void J(int i5) {
        ValueAnimator valueAnimator;
        if (i5 == 2) {
            return;
        }
        boolean z5 = i5 == 3;
        if (this.t != z5) {
            this.t = z5;
            if (this.f2069i == null || (valueAnimator = this.f2080v) == null) {
                return;
            }
            if (valueAnimator.isRunning()) {
                this.f2080v.reverse();
                return;
            }
            float f5 = z5 ? 0.0f : 1.0f;
            this.f2080v.setFloatValues(1.0f - f5, f5);
            this.f2080v.start();
        }
    }

    public final void L() {
        V v5;
        if (this.N != null) {
            s();
            if (this.F != 4 || (v5 = this.N.get()) == null) {
                return;
            }
            v5.requestLayout();
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final void c(CoordinatorLayout.f fVar) {
        this.N = null;
        this.G = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final void f() {
        this.N = null;
        this.G = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean j(View view) {
        WeakReference<View> weakReference = this.O;
        return (weakReference == null || view != weakReference.get() || this.F == 3) ? false : true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final void k(CoordinatorLayout coordinatorLayout, V v5, View view, int i5, int i6, int[] iArr, int i7) {
        int i8;
        if (i7 == 1) {
            return;
        }
        WeakReference<View> weakReference = this.O;
        if (view != (weakReference != null ? weakReference.get() : null)) {
            return;
        }
        int top = v5.getTop();
        int i9 = top - i6;
        if (i6 > 0) {
            if (i9 < y()) {
                int iY = top - y();
                iArr[1] = iY;
                p.i(v5, -iY);
                i8 = 3;
                D(i8);
            } else {
                if (!this.E) {
                    return;
                }
                iArr[1] = i6;
                p.i(v5, -i6);
                D(1);
            }
        } else if (i6 < 0 && !view.canScrollVertically(-1)) {
            int i10 = this.A;
            if (i9 > i10 && !this.C) {
                int i11 = top - i10;
                iArr[1] = i11;
                p.i(v5, -i11);
                i8 = 4;
                D(i8);
            } else {
                if (!this.E) {
                    return;
                }
                iArr[1] = i6;
                p.i(v5, -i6);
                D(1);
            }
        }
        v(v5.getTop());
        this.I = i6;
        this.J = true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final void l(CoordinatorLayout coordinatorLayout, View view, int i5, int i6, int i7, int[] iArr) {
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean p(CoordinatorLayout coordinatorLayout, V v5, View view, View view2, int i5, int i6) {
        this.I = 0;
        this.J = false;
        return (i5 & 2) != 0;
    }

    public final void s() {
        int iT = t();
        if (this.f2063b) {
            this.A = Math.max(this.M - iT, this.f2082x);
        } else {
            this.A = this.M - iT;
        }
    }

    public final int t() {
        int i5;
        return this.f2066e ? Math.min(Math.max(this.f, this.M - ((this.L * 9) / 16)), this.K) + this.f2076q : (this.f2072l || this.f2073m || (i5 = this.f2071k) <= 0) ? this.f2065d + this.f2076q : Math.max(this.f2065d, i5 + this.f2067g);
    }

    public final void v(int i5) {
        if (this.N.get() != null) {
            ArrayList<d> arrayList = this.P;
            if (arrayList.isEmpty()) {
                return;
            }
            int i6 = this.A;
            if (i5 <= i6 && i6 != y()) {
                y();
            }
            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                arrayList.get(i7).a();
            }
        }
    }

    public final int y() {
        if (this.f2063b) {
            return this.f2082x;
        }
        return Math.max(this.f2081w, this.f2075p ? 0 : this.f2077r);
    }

    public static View w(View view) {
        WeakHashMap<View, v> weakHashMap = p.f3208a;
        if (view.isNestedScrollingEnabled()) {
            return view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View viewW = w(viewGroup.getChildAt(i5));
            if (viewW != null) {
                return viewW;
            }
        }
        return null;
    }

    public final void F(int i5) {
        V v5 = this.N.get();
        if (v5 == null) {
            return;
        }
        ViewParent parent = v5.getParent();
        if (parent != null && parent.isLayoutRequested()) {
            WeakHashMap<View, v> weakHashMap = p.f3208a;
            if (v5.isAttachedToWindow()) {
                v5.post(new b(v5, i5));
                return;
            }
        }
        E(v5, i5);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void H(View view, int i5, int i6, boolean z5) {
        m0.c cVar = this.G;
        boolean z6 = false;
        if (cVar != null) {
            if (!z5) {
                int left = view.getLeft();
                cVar.f3866r = view;
                cVar.f3853c = -1;
                boolean zI = cVar.i(left, i6, 0, 0);
                if (!zI && cVar.f3851a == 0 && cVar.f3866r != null) {
                    cVar.f3866r = null;
                }
                if (zI) {
                }
            } else if (cVar.q(view.getLeft(), i6)) {
                z6 = true;
            }
        }
        if (!z6) {
            D(i5);
            return;
        }
        D(2);
        J(i5);
        if (this.f2079u == null) {
            this.f2079u = new f(view, i5);
        }
        BottomSheetBehavior<V>.f fVar = this.f2079u;
        boolean z7 = fVar.f2096c;
        fVar.f2097d = i5;
        if (z7) {
            return;
        }
        WeakHashMap<View, v> weakHashMap = p.f3208a;
        view.postOnAnimation(fVar);
        this.f2079u.f2096c = true;
    }

    public final void I() {
        V v5;
        int i5;
        d.a aVar;
        WeakReference<V> weakReference = this.N;
        if (weakReference == null || (v5 = weakReference.get()) == null) {
            return;
        }
        p.k(v5, 524288);
        p.g(v5, 0);
        p.k(v5, 262144);
        p.g(v5, 0);
        p.k(v5, 1048576);
        p.g(v5, 0);
        int i6 = this.V;
        if (i6 != -1) {
            p.k(v5, i6);
            p.g(v5, 0);
        }
        if (!this.f2063b && this.F != 6) {
            String string = v5.getResources().getString(R.string.bottomsheet_action_expand_halfway);
            e1.c cVar = new e1.c(this, 6);
            ArrayList arrayListE = p.e(v5);
            int i7 = 0;
            int i8 = -1;
            while (true) {
                int[] iArr = p.f3212e;
                if (i7 >= iArr.length || i8 != -1) {
                    break;
                }
                int i9 = iArr[i7];
                boolean z5 = true;
                for (int i10 = 0; i10 < arrayListE.size(); i10++) {
                    z5 &= ((d.a) arrayListE.get(i10)).a() != i9;
                }
                if (z5) {
                    i8 = i9;
                }
                i7++;
            }
            if (i8 != -1) {
                d.a aVar2 = new d.a(null, i8, string, cVar, null);
                View.AccessibilityDelegate accessibilityDelegateC = p.c(v5);
                g0.a aVar3 = accessibilityDelegateC == null ? null : accessibilityDelegateC instanceof a.C0042a ? ((a.C0042a) accessibilityDelegateC).f3180a : new g0.a(accessibilityDelegateC);
                if (aVar3 == null) {
                    aVar3 = new g0.a();
                }
                p.n(v5, aVar3);
                p.k(v5, aVar2.a());
                p.e(v5).add(aVar2);
                p.g(v5, 0);
            }
            this.V = i8;
        }
        if (this.C && this.F != 5) {
            z(v5, d.a.f3352j, 5);
        }
        int i11 = this.F;
        if (i11 == 3) {
            i5 = this.f2063b ? 4 : 6;
            aVar = d.a.f3351i;
        } else {
            if (i11 != 4) {
                if (i11 != 6) {
                    return;
                }
                z(v5, d.a.f3351i, 4);
                z(v5, d.a.f3350h, 3);
                return;
            }
            i5 = this.f2063b ? 3 : 6;
            aVar = d.a.f3350h;
        }
        z(v5, aVar, i5);
    }

    public final void K(boolean z5) {
        WeakReference<V> weakReference = this.N;
        if (weakReference == null) {
            return;
        }
        ViewParent parent = weakReference.get().getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z5) {
                if (this.U != null) {
                    return;
                } else {
                    this.U = new HashMap(childCount);
                }
            }
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = coordinatorLayout.getChildAt(i5);
                if (childAt != this.N.get() && z5) {
                    this.U.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                }
            }
            if (z5) {
                return;
            }
            this.U = null;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean h(CoordinatorLayout coordinatorLayout, V v5, int i5) {
        int iY;
        v1.f fVar;
        WeakHashMap<View, v> weakHashMap = p.f3208a;
        if (coordinatorLayout.getFitsSystemWindows() && !v5.getFitsSystemWindows()) {
            v5.setFitsSystemWindows(true);
        }
        if (this.N == null) {
            this.f = coordinatorLayout.getResources().getDimensionPixelSize(R.dimen.design_bottom_sheet_peek_height_min);
            boolean z5 = (Build.VERSION.SDK_INT < 29 || this.f2072l || this.f2066e) ? false : true;
            if (this.f2073m || this.f2074n || this.o || z5) {
                n.a(v5, new e1.b(this, z5));
            }
            this.N = new WeakReference<>(v5);
            if (this.f2068h && (fVar = this.f2069i) != null) {
                v5.setBackground(fVar);
            }
            v1.f fVar2 = this.f2069i;
            if (fVar2 != null) {
                float elevation = this.B;
                if (elevation == -1.0f) {
                    elevation = v5.getElevation();
                }
                fVar2.i(elevation);
                boolean z6 = this.F == 3;
                this.t = z6;
                v1.f fVar3 = this.f2069i;
                float f5 = z6 ? 0.0f : 1.0f;
                f.b bVar = fVar3.f5220a;
                if (bVar.f5248j != f5) {
                    bVar.f5248j = f5;
                    fVar3.f = true;
                    fVar3.invalidateSelf();
                }
            }
            I();
            if (v5.getImportantForAccessibility() == 0) {
                v5.setImportantForAccessibility(1);
            }
            int measuredWidth = v5.getMeasuredWidth();
            int i6 = this.f2070j;
            if (measuredWidth > i6 && i6 != -1) {
                ViewGroup.LayoutParams layoutParams = v5.getLayoutParams();
                layoutParams.width = this.f2070j;
                v5.post(new a(v5, layoutParams));
            }
        }
        if (this.G == null) {
            this.G = new m0.c(coordinatorLayout.getContext(), coordinatorLayout, this.W);
        }
        int top = v5.getTop();
        coordinatorLayout.r(v5, i5);
        this.L = coordinatorLayout.getWidth();
        this.M = coordinatorLayout.getHeight();
        int height = v5.getHeight();
        this.K = height;
        int i7 = this.M;
        int i8 = i7 - height;
        int i9 = this.f2077r;
        if (i8 < i9) {
            if (this.f2075p) {
                this.K = i7;
            } else {
                this.K = i7 - i9;
            }
        }
        this.f2082x = Math.max(0, i7 - this.K);
        this.f2083y = (int) ((1.0f - this.f2084z) * this.M);
        s();
        int i10 = this.F;
        if (i10 == 3) {
            iY = y();
        } else if (i10 == 6) {
            iY = this.f2083y;
        } else if (this.C && i10 == 5) {
            iY = this.M;
        } else {
            if (i10 != 4) {
                if (i10 == 1 || i10 == 2) {
                    p.i(v5, top - v5.getTop());
                }
                this.O = new WeakReference<>(w(v5));
                return true;
            }
            iY = this.A;
        }
        p.i(v5, iY);
        this.O = new WeakReference<>(w(v5));
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final void n(View view, Parcelable parcelable) {
        e eVar = (e) parcelable;
        int i5 = this.f2062a;
        if (i5 != 0) {
            if (i5 == -1 || (i5 & 1) == 1) {
                this.f2065d = eVar.f2092e;
            }
            if (i5 == -1 || (i5 & 2) == 2) {
                this.f2063b = eVar.f;
            }
            if (i5 == -1 || (i5 & 4) == 4) {
                this.C = eVar.f2093g;
            }
            if (i5 == -1 || (i5 & 8) == 8) {
                this.D = eVar.f2094h;
            }
        }
        int i6 = eVar.f2091d;
        if (i6 == 1 || i6 == 2) {
            this.F = 4;
        } else {
            this.F = i6;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final Parcelable o(View view) {
        return new e(View.BaseSavedState.EMPTY_STATE, this);
    }

    public final void u(Context context, AttributeSet attributeSet, boolean z5, ColorStateList colorStateList) {
        if (this.f2068h) {
            v1.a aVar = new v1.a(0);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, v.a.A, R.attr.bottomSheetStyle, R.style.Widget_Design_BottomSheet_Modal);
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
            int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(1, 0);
            typedArrayObtainStyledAttributes.recycle();
            this.f2078s = new i(i.a(context, resourceId, resourceId2, aVar));
            v1.f fVar = new v1.f(this.f2078s);
            this.f2069i = fVar;
            fVar.h(context);
            if (z5 && colorStateList != null) {
                this.f2069i.j(colorStateList);
                return;
            }
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(android.R.attr.colorBackground, typedValue, true);
            this.f2069i.setTint(typedValue.data);
        }
    }

    public final void z(V v5, d.a aVar, int i5) {
        p.l(v5, aVar, new e1.c(this, i5));
    }

    public BottomSheetBehavior(Context context, AttributeSet attributeSet) {
        int dimensionPixelOffset;
        int i5;
        int i6;
        super(context, attributeSet);
        this.f2062a = 0;
        this.f2063b = true;
        this.f2070j = -1;
        this.f2079u = null;
        this.f2084z = 0.5f;
        this.B = -1.0f;
        this.E = true;
        this.F = 4;
        this.P = new ArrayList<>();
        this.V = -1;
        this.W = new c();
        this.f2067g = context.getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, v.a.f5191j);
        this.f2068h = typedArrayObtainStyledAttributes.hasValue(16);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(2);
        if (zHasValue) {
            u(context, attributeSet, zHasValue, s1.c.a(context, typedArrayObtainStyledAttributes, 2));
        } else {
            u(context, attributeSet, zHasValue, null);
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f2080v = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(500L);
        this.f2080v.addUpdateListener(new e1.a(this));
        this.B = typedArrayObtainStyledAttributes.getDimension(1, -1.0f);
        if (typedArrayObtainStyledAttributes.hasValue(0)) {
            this.f2070j = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1);
        }
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(8);
        if (typedValuePeekValue != null && (i6 = typedValuePeekValue.data) == -1) {
            B(i6);
        } else {
            B(typedArrayObtainStyledAttributes.getDimensionPixelSize(8, -1));
        }
        boolean z5 = typedArrayObtainStyledAttributes.getBoolean(7, false);
        if (this.C != z5) {
            this.C = z5;
            if (!z5 && this.F == 5) {
                C(4);
            }
            I();
        }
        this.f2072l = typedArrayObtainStyledAttributes.getBoolean(11, false);
        boolean z6 = typedArrayObtainStyledAttributes.getBoolean(5, true);
        if (this.f2063b != z6) {
            this.f2063b = z6;
            if (this.N != null) {
                s();
            }
            if (this.f2063b && this.F == 6) {
                i5 = 3;
            } else {
                i5 = this.F;
            }
            D(i5);
            I();
        }
        this.D = typedArrayObtainStyledAttributes.getBoolean(10, false);
        this.E = typedArrayObtainStyledAttributes.getBoolean(3, true);
        this.f2062a = typedArrayObtainStyledAttributes.getInt(9, 0);
        float f5 = typedArrayObtainStyledAttributes.getFloat(6, 0.5f);
        if (f5 > 0.0f && f5 < 1.0f) {
            this.f2084z = f5;
            if (this.N != null) {
                this.f2083y = (int) ((1.0f - f5) * this.M);
            }
            TypedValue typedValuePeekValue2 = typedArrayObtainStyledAttributes.peekValue(4);
            if (typedValuePeekValue2 != null && typedValuePeekValue2.type == 16) {
                dimensionPixelOffset = typedValuePeekValue2.data;
            } else {
                dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(4, 0);
            }
            A(dimensionPixelOffset);
            this.f2073m = typedArrayObtainStyledAttributes.getBoolean(12, false);
            this.f2074n = typedArrayObtainStyledAttributes.getBoolean(13, false);
            this.o = typedArrayObtainStyledAttributes.getBoolean(14, false);
            this.f2075p = typedArrayObtainStyledAttributes.getBoolean(15, true);
            typedArrayObtainStyledAttributes.recycle();
            this.f2064c = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
            return;
        }
        throw new IllegalArgumentException("ratio must be a float value between 0 and 1");
    }

    public static <V extends View> BottomSheetBehavior<V> x(V v5) {
        ViewGroup.LayoutParams layoutParams = v5.getLayoutParams();
        if (layoutParams instanceof CoordinatorLayout.f) {
            CoordinatorLayout.c cVar = ((CoordinatorLayout.f) layoutParams).f1139a;
            if (cVar instanceof BottomSheetBehavior) {
                return (BottomSheetBehavior) cVar;
            }
            throw new IllegalArgumentException("The view is not associated with BottomSheetBehavior");
        }
        throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean g(CoordinatorLayout coordinatorLayout, V v5, MotionEvent motionEvent) {
        boolean z5;
        View view;
        m0.c cVar;
        if (v5.isShown() && this.E) {
            int actionMasked = motionEvent.getActionMasked();
            View view2 = null;
            if (actionMasked == 0) {
                this.R = -1;
                VelocityTracker velocityTracker = this.Q;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    this.Q = null;
                }
            }
            if (this.Q == null) {
                this.Q = VelocityTracker.obtain();
            }
            this.Q.addMovement(motionEvent);
            if (actionMasked != 0) {
                if (actionMasked == 1 || actionMasked == 3) {
                    this.T = false;
                    this.R = -1;
                    if (this.H) {
                        this.H = false;
                        return false;
                    }
                }
            } else {
                int x5 = (int) motionEvent.getX();
                this.S = (int) motionEvent.getY();
                if (this.F != 2) {
                    WeakReference<View> weakReference = this.O;
                    if (weakReference != null) {
                        view = weakReference.get();
                    } else {
                        view = null;
                    }
                    if (view != null && coordinatorLayout.p(view, x5, this.S)) {
                        this.R = motionEvent.getPointerId(motionEvent.getActionIndex());
                        this.T = true;
                    }
                }
                if (this.R == -1 && !coordinatorLayout.p(v5, x5, this.S)) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                this.H = z5;
            }
            if (!this.H && (cVar = this.G) != null && cVar.r(motionEvent)) {
                return true;
            }
            WeakReference<View> weakReference2 = this.O;
            if (weakReference2 != null) {
                view2 = weakReference2.get();
            }
            if (actionMasked != 2 || view2 == null || this.H || this.F == 1 || coordinatorLayout.p(view2, (int) motionEvent.getX(), (int) motionEvent.getY()) || this.G == null || Math.abs(this.S - motionEvent.getY()) <= this.G.f3852b) {
                return false;
            }
            return true;
        }
        this.H = true;
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0081, code lost:
    
        if (r2 < java.lang.Math.abs(r2 - r1.A)) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0095, code lost:
    
        if (java.lang.Math.abs(r2 - r4) < java.lang.Math.abs(r2 - r1.A)) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00b0, code lost:
    
        if (java.lang.Math.abs(r2 - r1.f2083y) < java.lang.Math.abs(r2 - r1.A)) goto L50;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0055  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q(CoordinatorLayout coordinatorLayout, V v5, View view, int i5) {
        int i6;
        int iY;
        float yVelocity;
        int i7 = 3;
        if (v5.getTop() == y()) {
            D(3);
            return;
        }
        WeakReference<View> weakReference = this.O;
        if (weakReference != null && view == weakReference.get() && this.J) {
            if (this.I > 0) {
                if (!this.f2063b) {
                    int top = v5.getTop();
                    i6 = this.f2083y;
                    if (top <= i6) {
                        iY = y();
                    } else {
                        i7 = 6;
                        iY = i6;
                    }
                }
                iY = this.f2082x;
            } else if (this.C) {
                VelocityTracker velocityTracker = this.Q;
                if (velocityTracker == null) {
                    yVelocity = 0.0f;
                } else {
                    velocityTracker.computeCurrentVelocity(1000, this.f2064c);
                    yVelocity = this.Q.getYVelocity(this.R);
                }
                if (G(v5, yVelocity)) {
                    iY = this.M;
                    i7 = 5;
                }
            } else if (this.I == 0) {
                int top2 = v5.getTop();
                if (this.f2063b) {
                    if (Math.abs(top2 - this.f2082x) < Math.abs(top2 - this.A)) {
                        iY = this.f2082x;
                    }
                } else {
                    int i8 = this.f2083y;
                    if (top2 < i8) {
                    }
                    i6 = this.f2083y;
                    i7 = 6;
                    iY = i6;
                }
                iY = this.A;
                i7 = 4;
            } else {
                if (!this.f2063b) {
                    int top3 = v5.getTop();
                }
                iY = this.A;
                i7 = 4;
            }
            H(v5, i7, iY, false);
            this.J = false;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean r(CoordinatorLayout coordinatorLayout, V v5, MotionEvent motionEvent) {
        if (!v5.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.F == 1 && actionMasked == 0) {
            return true;
        }
        m0.c cVar = this.G;
        if (cVar != null) {
            cVar.k(motionEvent);
        }
        if (actionMasked == 0) {
            this.R = -1;
            VelocityTracker velocityTracker = this.Q;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.Q = null;
            }
        }
        if (this.Q == null) {
            this.Q = VelocityTracker.obtain();
        }
        this.Q.addMovement(motionEvent);
        if (this.G != null && actionMasked == 2 && !this.H) {
            float fAbs = Math.abs(this.S - motionEvent.getY());
            m0.c cVar2 = this.G;
            if (fAbs > cVar2.f3852b) {
                cVar2.b(v5, motionEvent.getPointerId(motionEvent.getActionIndex()));
            }
        }
        return !this.H;
    }
}
