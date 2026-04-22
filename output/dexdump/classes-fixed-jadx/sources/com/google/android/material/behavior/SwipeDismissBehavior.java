package com.google.android.material.behavior;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import g0.p;
import g0.v;
import h0.d;
import java.util.WeakHashMap;
import m0.c;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class SwipeDismissBehavior<V extends View> extends CoordinatorLayout.c<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f2039a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f2040b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2041c = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f2042d = 0.5f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f2043e = 0.0f;
    public float f = 0.5f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f2044g = new a();

    public class a extends c.AbstractC0056c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2045a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f2046b = -1;

        public a() {
        }

        @Override // m0.c.AbstractC0056c
        public final int b(View view, int i5) {
            return view.getTop();
        }

        @Override // m0.c.AbstractC0056c
        public final int c(View view) {
            return view.getWidth();
        }

        @Override // m0.c.AbstractC0056c
        public final void e(View view, int i5) {
            this.f2046b = i5;
            this.f2045a = view.getLeft();
            ViewParent parent = view.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }

        @Override // m0.c.AbstractC0056c
        public final void f(int i5) {
            SwipeDismissBehavior.this.getClass();
        }

        /* JADX WARN: Removed duplicated region for block: B:27:0x0053  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x0055  */
        @Override // m0.c.AbstractC0056c
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void h(View view, float f, float f5) {
            boolean z5;
            int i5;
            this.f2046b = -1;
            int width = view.getWidth();
            SwipeDismissBehavior swipeDismissBehavior = SwipeDismissBehavior.this;
            boolean z6 = true;
            if (f != 0.0f) {
                WeakHashMap<View, v> weakHashMap = p.f3208a;
                boolean z7 = view.getLayoutDirection() == 1;
                int i6 = swipeDismissBehavior.f2041c;
                z5 = i6 == 2 || (i6 != 0 ? !(i6 != 1 || (!z7 ? f < 0.0f : f > 0.0f)) : !(!z7 ? f > 0.0f : f < 0.0f));
            } else {
                if (Math.abs(view.getLeft() - this.f2045a) >= Math.round(view.getWidth() * swipeDismissBehavior.f2042d)) {
                }
            }
            if (z5) {
                int left = view.getLeft();
                int i7 = this.f2045a;
                i5 = left < i7 ? i7 - width : i7 + width;
            } else {
                i5 = this.f2045a;
                z6 = false;
            }
            if (swipeDismissBehavior.f2039a.q(i5, view.getTop())) {
                b bVar = new b(view, z6);
                WeakHashMap<View, v> weakHashMap2 = p.f3208a;
                view.postOnAnimation(bVar);
            }
        }

        @Override // m0.c.AbstractC0056c
        public final boolean i(View view, int i5) {
            int i6 = this.f2046b;
            return (i6 == -1 || i6 == i5) && SwipeDismissBehavior.this.s(view);
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0019  */
        /* JADX WARN: Removed duplicated region for block: B:13:0x0021  */
        @Override // m0.c.AbstractC0056c
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final int a(View view, int i5) {
            int width;
            int width2;
            WeakHashMap<View, v> weakHashMap = p.f3208a;
            boolean z5 = view.getLayoutDirection() == 1;
            int i6 = SwipeDismissBehavior.this.f2041c;
            if (i6 == 0) {
                if (z5) {
                    width = this.f2045a - view.getWidth();
                    width2 = this.f2045a;
                } else {
                    width = this.f2045a;
                    width2 = view.getWidth() + width;
                }
            } else if (i6 != 1) {
                width = this.f2045a - view.getWidth();
                width2 = view.getWidth() + this.f2045a;
            } else if (z5) {
            }
            return Math.min(Math.max(width, i5), width2);
        }

        @Override // m0.c.AbstractC0056c
        public final void g(View view, int i5, int i6) {
            float f = this.f2045a;
            float width = view.getWidth();
            SwipeDismissBehavior swipeDismissBehavior = SwipeDismissBehavior.this;
            float f5 = (width * swipeDismissBehavior.f2043e) + f;
            float width2 = (view.getWidth() * swipeDismissBehavior.f) + this.f2045a;
            float f6 = i5;
            if (f6 <= f5) {
                view.setAlpha(1.0f);
            } else if (f6 >= width2) {
                view.setAlpha(0.0f);
            } else {
                view.setAlpha(Math.min(Math.max(0.0f, 1.0f - ((f6 - f5) / (width2 - f5))), 1.0f));
            }
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final View f2048a;

        public b(View view, boolean z5) {
            this.f2048a = view;
        }

        @Override // java.lang.Runnable
        public final void run() {
            c cVar = SwipeDismissBehavior.this.f2039a;
            if (cVar == null || !cVar.g()) {
                return;
            }
            WeakHashMap<View, v> weakHashMap = p.f3208a;
            this.f2048a.postOnAnimation(this);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean r(CoordinatorLayout coordinatorLayout, V v5, MotionEvent motionEvent) {
        c cVar = this.f2039a;
        if (cVar == null) {
            return false;
        }
        cVar.k(motionEvent);
        return true;
    }

    public boolean s(View view) {
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean g(CoordinatorLayout coordinatorLayout, V v5, MotionEvent motionEvent) {
        boolean zP = this.f2040b;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            zP = coordinatorLayout.p(v5, (int) motionEvent.getX(), (int) motionEvent.getY());
            this.f2040b = zP;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f2040b = false;
        }
        if (!zP) {
            return false;
        }
        if (this.f2039a == null) {
            this.f2039a = new c(coordinatorLayout.getContext(), coordinatorLayout, this.f2044g);
        }
        return this.f2039a.r(motionEvent);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean h(CoordinatorLayout coordinatorLayout, V v5, int i5) {
        WeakHashMap<View, v> weakHashMap = p.f3208a;
        if (v5.getImportantForAccessibility() == 0) {
            v5.setImportantForAccessibility(1);
            p.k(v5, 1048576);
            p.g(v5, 0);
            if (s(v5)) {
                p.l(v5, d.a.f3352j, new b1.b(this));
            }
        }
        return false;
    }
}
