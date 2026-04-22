package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.b;
import com.kvenjoy.kdraw.R;
import g0.p;
import g0.v;
import java.util.HashMap;
import java.util.WeakHashMap;
import v1.g;
import v1.i;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class c extends ConstraintLayout {
    public final a t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f2476u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public v1.f f2477v;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            c.this.h();
        }
    }

    public c(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        h();
    }

    @Override // android.view.View
    public final void setBackgroundColor(int i5) {
        this.f2477v.j(ColorStateList.valueOf(i5));
    }

    public c(Context context, AttributeSet attributeSet, int i5) {
        super(context, attributeSet, i5);
        LayoutInflater.from(context).inflate(R.layout.material_radial_view_group, this);
        v1.f fVar = new v1.f();
        this.f2477v = fVar;
        g gVar = new g(0.5f);
        i iVar = fVar.f5220a.f5240a;
        iVar.getClass();
        i.a aVar = new i.a(iVar);
        aVar.f5275e = gVar;
        aVar.f = gVar;
        aVar.f5276g = gVar;
        aVar.f5277h = gVar;
        fVar.setShapeAppearanceModel(new i(aVar));
        this.f2477v.j(ColorStateList.valueOf(-1));
        v1.f fVar2 = this.f2477v;
        WeakHashMap<View, v> weakHashMap = p.f3208a;
        setBackground(fVar2);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, v.a.F, i5, 0);
        this.f2476u = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.t = new a();
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public final void addView(View view, int i5, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i5, layoutParams);
        if (view.getId() == -1) {
            WeakHashMap<View, v> weakHashMap = p.f3208a;
            view.setId(View.generateViewId());
        }
        Handler handler = getHandler();
        if (handler != null) {
            a aVar = this.t;
            handler.removeCallbacks(aVar);
            handler.post(aVar);
        }
    }

    public final void h() {
        int childCount = getChildCount();
        int i5 = 1;
        for (int i6 = 0; i6 < childCount; i6++) {
            if ("skip".equals(getChildAt(i6).getTag())) {
                i5++;
            }
        }
        androidx.constraintlayout.widget.b bVar = new androidx.constraintlayout.widget.b();
        bVar.b(this);
        float f = 0.0f;
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            if (childAt.getId() != 2131296441 && !"skip".equals(childAt.getTag())) {
                int id = childAt.getId();
                int i8 = this.f2476u;
                HashMap<Integer, b.a> map = bVar.f1042c;
                if (!map.containsKey(Integer.valueOf(id))) {
                    map.put(Integer.valueOf(id), new b.a());
                }
                b.C0010b c0010b = map.get(Integer.valueOf(id)).f1046d;
                c0010b.f1077w = R.id.circle_center;
                c0010b.f1078x = i8;
                c0010b.f1079y = f;
                f = (360.0f / (childCount - i5)) + f;
            }
        }
        bVar.a(this);
        setConstraintSet(null);
        requestLayout();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        Handler handler = getHandler();
        if (handler != null) {
            a aVar = this.t;
            handler.removeCallbacks(aVar);
            handler.post(aVar);
        }
    }
}
