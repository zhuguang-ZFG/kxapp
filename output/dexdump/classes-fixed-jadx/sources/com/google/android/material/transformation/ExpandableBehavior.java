package com.google.android.material.transformation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import g0.p;
import g0.v;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
@Deprecated
public abstract class ExpandableBehavior extends CoordinatorLayout.c<View> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2482a;

    public class a implements ViewTreeObserver.OnPreDrawListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f2483a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f2484c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ n1.a f2485d;

        public a(View view, int i5, n1.a aVar) {
            this.f2483a = view;
            this.f2484c = i5;
            this.f2485d = aVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
            View view = this.f2483a;
            view.getViewTreeObserver().removeOnPreDrawListener(this);
            ExpandableBehavior expandableBehavior = ExpandableBehavior.this;
            if (expandableBehavior.f2482a == this.f2484c) {
                n1.a aVar = this.f2485d;
                expandableBehavior.s((View) aVar, view, aVar.a(), false);
            }
            return false;
        }
    }

    public ExpandableBehavior() {
        this.f2482a = 0;
    }

    public ExpandableBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2482a = 0;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public abstract boolean b(View view, View view2);

    public abstract void s(View view, View view2, boolean z5, boolean z6);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean d(CoordinatorLayout coordinatorLayout, View view, View view2) {
        int i5;
        n1.a aVar = (n1.a) view2;
        if (!(!aVar.a() ? this.f2482a != 1 : !((i5 = this.f2482a) == 0 || i5 == 2))) {
            return false;
        }
        this.f2482a = aVar.a() ? 1 : 2;
        s((View) aVar, view, aVar.a(), true);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean h(CoordinatorLayout coordinatorLayout, View view, int i5) {
        n1.a aVar;
        int i6;
        WeakHashMap<View, v> weakHashMap = p.f3208a;
        if (!view.isLaidOut()) {
            ArrayList arrayListE = coordinatorLayout.e(view);
            int size = arrayListE.size();
            int i7 = 0;
            while (true) {
                if (i7 >= size) {
                    aVar = null;
                    break;
                }
                View view2 = (View) arrayListE.get(i7);
                if (b(view, view2)) {
                    aVar = (n1.a) view2;
                    break;
                }
                i7++;
            }
            if (aVar != null) {
                if (!aVar.a() ? this.f2482a != 1 : !((i6 = this.f2482a) == 0 || i6 == 2)) {
                    int i8 = aVar.a() ? 1 : 2;
                    this.f2482a = i8;
                    view.getViewTreeObserver().addOnPreDrawListener(new a(view, i8, aVar));
                }
            }
        }
        return false;
    }
}
