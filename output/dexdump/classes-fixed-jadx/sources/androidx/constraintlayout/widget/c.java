package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.b;
import java.util.HashMap;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class c extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f1102a;

    public static class a extends ConstraintLayout.a {

        /* JADX INFO: renamed from: m0, reason: collision with root package name */
        public final float f1103m0;
        public final boolean n0;

        /* JADX INFO: renamed from: o0, reason: collision with root package name */
        public final float f1104o0;

        /* JADX INFO: renamed from: p0, reason: collision with root package name */
        public final float f1105p0;

        /* JADX INFO: renamed from: q0, reason: collision with root package name */
        public final float f1106q0;
        public final float r0;

        /* JADX INFO: renamed from: s0, reason: collision with root package name */
        public final float f1107s0;

        /* JADX INFO: renamed from: t0, reason: collision with root package name */
        public final float f1108t0;

        /* JADX INFO: renamed from: u0, reason: collision with root package name */
        public final float f1109u0;

        /* JADX INFO: renamed from: v0, reason: collision with root package name */
        public final float f1110v0;

        /* JADX INFO: renamed from: w0, reason: collision with root package name */
        public final float f1111w0;
        public final float x0;

        /* JADX INFO: renamed from: y0, reason: collision with root package name */
        public final float f1112y0;

        public a() {
            this.f1103m0 = 1.0f;
            this.n0 = false;
            this.f1104o0 = 0.0f;
            this.f1105p0 = 0.0f;
            this.f1106q0 = 0.0f;
            this.r0 = 0.0f;
            this.f1107s0 = 1.0f;
            this.f1108t0 = 1.0f;
            this.f1109u0 = 0.0f;
            this.f1110v0 = 0.0f;
            this.f1111w0 = 0.0f;
            this.x0 = 0.0f;
            this.f1112y0 = 0.0f;
        }

        public a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f1103m0 = 1.0f;
            this.n0 = false;
            this.f1104o0 = 0.0f;
            this.f1105p0 = 0.0f;
            this.f1106q0 = 0.0f;
            this.r0 = 0.0f;
            this.f1107s0 = 1.0f;
            this.f1108t0 = 1.0f;
            this.f1109u0 = 0.0f;
            this.f1110v0 = 0.0f;
            this.f1111w0 = 0.0f;
            this.x0 = 0.0f;
            this.f1112y0 = 0.0f;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, c.a.U);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i5 = 0; i5 < indexCount; i5++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i5);
                if (index == 15) {
                    this.f1103m0 = typedArrayObtainStyledAttributes.getFloat(index, this.f1103m0);
                } else if (index == 28) {
                    this.f1104o0 = typedArrayObtainStyledAttributes.getFloat(index, this.f1104o0);
                    this.n0 = true;
                } else if (index == 23) {
                    this.f1106q0 = typedArrayObtainStyledAttributes.getFloat(index, this.f1106q0);
                } else if (index == 24) {
                    this.r0 = typedArrayObtainStyledAttributes.getFloat(index, this.r0);
                } else if (index == 22) {
                    this.f1105p0 = typedArrayObtainStyledAttributes.getFloat(index, this.f1105p0);
                } else if (index == 20) {
                    this.f1107s0 = typedArrayObtainStyledAttributes.getFloat(index, this.f1107s0);
                } else if (index == 21) {
                    this.f1108t0 = typedArrayObtainStyledAttributes.getFloat(index, this.f1108t0);
                } else if (index == 16) {
                    this.f1109u0 = typedArrayObtainStyledAttributes.getFloat(index, this.f1109u0);
                } else if (index == 17) {
                    this.f1110v0 = typedArrayObtainStyledAttributes.getFloat(index, this.f1110v0);
                } else if (index == 18) {
                    this.f1111w0 = typedArrayObtainStyledAttributes.getFloat(index, this.f1111w0);
                } else if (index == 19) {
                    this.x0 = typedArrayObtainStyledAttributes.getFloat(index, this.x0);
                } else if (index == 27) {
                    this.f1112y0 = typedArrayObtainStyledAttributes.getFloat(index, this.f1112y0);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new a();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new a(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ConstraintLayout.a(layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z5, int i5, int i6, int i7, int i8) {
    }

    public b getConstraintSet() {
        if (this.f1102a == null) {
            this.f1102a = new b();
        }
        b bVar = this.f1102a;
        bVar.getClass();
        int childCount = getChildCount();
        HashMap<Integer, b.a> map = bVar.f1042c;
        map.clear();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            a aVar = (a) childAt.getLayoutParams();
            int id = childAt.getId();
            if (bVar.f1041b && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!map.containsKey(Integer.valueOf(id))) {
                map.put(Integer.valueOf(id), new b.a());
            }
            b.a aVar2 = map.get(Integer.valueOf(id));
            if (childAt instanceof androidx.constraintlayout.widget.a) {
                androidx.constraintlayout.widget.a aVar3 = (androidx.constraintlayout.widget.a) childAt;
                aVar2.c(id, aVar);
                if (aVar3 instanceof Barrier) {
                    b.C0010b c0010b = aVar2.f1046d;
                    c0010b.f1054c0 = 1;
                    Barrier barrier = (Barrier) aVar3;
                    c0010b.f1050a0 = barrier.getType();
                    c0010b.f1056d0 = barrier.getReferencedIds();
                    c0010b.f1052b0 = barrier.getMargin();
                }
            }
            aVar2.c(id, aVar);
        }
        return this.f1102a;
    }
}
