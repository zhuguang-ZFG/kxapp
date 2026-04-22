package t0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TypeConverter;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import java.util.HashMap;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class b extends t0.h {
    public static final c A;
    public static final d B;
    public static final e C;
    public static final f D;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final String[] f4853y = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final C0069b f4854z;

    public static class a extends Property<Drawable, PointF> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Rect f4855a;

        public a() {
            super(PointF.class, "boundsOrigin");
            this.f4855a = new Rect();
        }

        @Override // android.util.Property
        public final PointF get(Drawable drawable) {
            drawable.copyBounds(this.f4855a);
            return new PointF(r0.left, r0.top);
        }

        @Override // android.util.Property
        public final void set(Drawable drawable, PointF pointF) {
            Drawable drawable2 = drawable;
            PointF pointF2 = pointF;
            Rect rect = this.f4855a;
            drawable2.copyBounds(rect);
            rect.offsetTo(Math.round(pointF2.x), Math.round(pointF2.y));
            drawable2.setBounds(rect);
        }
    }

    /* JADX INFO: renamed from: t0.b$b, reason: collision with other inner class name */
    public static class C0069b extends Property<i, PointF> {
        public C0069b() {
            super(PointF.class, "topLeft");
        }

        @Override // android.util.Property
        public final /* bridge */ /* synthetic */ PointF get(i iVar) {
            return null;
        }

        @Override // android.util.Property
        public final void set(i iVar, PointF pointF) {
            i iVar2 = iVar;
            PointF pointF2 = pointF;
            iVar2.getClass();
            iVar2.f4858a = Math.round(pointF2.x);
            int iRound = Math.round(pointF2.y);
            iVar2.f4859b = iRound;
            int i5 = iVar2.f + 1;
            iVar2.f = i5;
            if (i5 == iVar2.f4863g) {
                q.a(iVar2.f4862e, iVar2.f4858a, iRound, iVar2.f4860c, iVar2.f4861d);
                iVar2.f = 0;
                iVar2.f4863g = 0;
            }
        }
    }

    public static class c extends Property<i, PointF> {
        public c() {
            super(PointF.class, "bottomRight");
        }

        @Override // android.util.Property
        public final /* bridge */ /* synthetic */ PointF get(i iVar) {
            return null;
        }

        @Override // android.util.Property
        public final void set(i iVar, PointF pointF) {
            i iVar2 = iVar;
            PointF pointF2 = pointF;
            iVar2.getClass();
            iVar2.f4860c = Math.round(pointF2.x);
            int iRound = Math.round(pointF2.y);
            iVar2.f4861d = iRound;
            int i5 = iVar2.f4863g + 1;
            iVar2.f4863g = i5;
            if (iVar2.f == i5) {
                q.a(iVar2.f4862e, iVar2.f4858a, iVar2.f4859b, iVar2.f4860c, iRound);
                iVar2.f = 0;
                iVar2.f4863g = 0;
            }
        }
    }

    public static class d extends Property<View, PointF> {
        public d() {
            super(PointF.class, "bottomRight");
        }

        @Override // android.util.Property
        public final /* bridge */ /* synthetic */ PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        public final void set(View view, PointF pointF) {
            View view2 = view;
            PointF pointF2 = pointF;
            q.a(view2, view2.getLeft(), view2.getTop(), Math.round(pointF2.x), Math.round(pointF2.y));
        }
    }

    public static class e extends Property<View, PointF> {
        public e() {
            super(PointF.class, "topLeft");
        }

        @Override // android.util.Property
        public final /* bridge */ /* synthetic */ PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        public final void set(View view, PointF pointF) {
            View view2 = view;
            PointF pointF2 = pointF;
            q.a(view2, Math.round(pointF2.x), Math.round(pointF2.y), view2.getRight(), view2.getBottom());
        }
    }

    public static class f extends Property<View, PointF> {
        public f() {
            super(PointF.class, RequestParameters.POSITION);
        }

        @Override // android.util.Property
        public final /* bridge */ /* synthetic */ PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        public final void set(View view, PointF pointF) {
            View view2 = view;
            PointF pointF2 = pointF;
            int iRound = Math.round(pointF2.x);
            int iRound2 = Math.round(pointF2.y);
            q.a(view2, iRound, iRound2, view2.getWidth() + iRound, view2.getHeight() + iRound2);
        }
    }

    public class g extends AnimatorListenerAdapter {
        private i mViewBounds;

        public g(i iVar) {
            this.mViewBounds = iVar;
        }
    }

    public class h extends k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f4856a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ViewGroup f4857b;

        public h(ViewGroup viewGroup) {
            this.f4857b = viewGroup;
        }

        @Override // t0.k, t0.h.d
        public final void b() {
            p.a(this.f4857b, false);
        }

        @Override // t0.k, t0.h.d
        public final void c() {
            p.a(this.f4857b, true);
        }

        @Override // t0.k, t0.h.d
        public final void d() {
            p.a(this.f4857b, false);
            this.f4856a = true;
        }

        @Override // t0.h.d
        public final void e(t0.h hVar) {
            if (!this.f4856a) {
                p.a(this.f4857b, false);
            }
            hVar.v(this);
        }
    }

    public static class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f4858a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f4859b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f4860c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f4861d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final View f4862e;
        public int f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f4863g;

        public i(View view) {
            this.f4862e = view;
        }
    }

    static {
        new a();
        f4854z = new C0069b();
        A = new c();
        B = new d();
        C = new e();
        D = new f();
    }

    @Override // t0.h
    public final void d(o oVar) {
        H(oVar);
    }

    @Override // t0.h
    public final void g(o oVar) {
        H(oVar);
    }

    @Override // t0.h
    public final String[] p() {
        return f4853y;
    }

    public final void H(o oVar) {
        WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
        View view = oVar.f4918b;
        if (!view.isLaidOut() && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        HashMap map = oVar.f4917a;
        map.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        map.put("android:changeBounds:parent", view.getParent());
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x010e  */
    @Override // t0.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Animator k(ViewGroup viewGroup, o oVar, o oVar2) {
        int i5;
        b bVar;
        Path pathF;
        Property property;
        Animator animatorOfObject;
        if (oVar == null || oVar2 == null) {
            return null;
        }
        HashMap map = oVar.f4917a;
        HashMap map2 = oVar2.f4917a;
        ViewGroup viewGroup2 = (ViewGroup) map.get("android:changeBounds:parent");
        ViewGroup viewGroup3 = (ViewGroup) map2.get("android:changeBounds:parent");
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        Rect rect = (Rect) map.get("android:changeBounds:bounds");
        Rect rect2 = (Rect) map2.get("android:changeBounds:bounds");
        int i6 = rect.left;
        int i7 = rect2.left;
        int i8 = rect.top;
        int i9 = rect2.top;
        int i10 = rect.right;
        int i11 = rect2.right;
        int i12 = rect.bottom;
        int i13 = rect2.bottom;
        int i14 = i10 - i6;
        int i15 = i12 - i8;
        int i16 = i11 - i7;
        int i17 = i13 - i9;
        Rect rect3 = (Rect) map.get("android:changeBounds:clip");
        Rect rect4 = (Rect) map2.get("android:changeBounds:clip");
        if ((i14 == 0 || i15 == 0) && (i16 == 0 || i17 == 0)) {
            i5 = 0;
        } else {
            i5 = (i6 == i7 && i8 == i9) ? 0 : 1;
            if (i10 != i11 || i12 != i13) {
                i5++;
            }
        }
        if ((rect3 != null && !rect3.equals(rect4)) || (rect3 == null && rect4 != null)) {
            i5++;
        }
        int i18 = i5;
        if (i18 <= 0) {
            return null;
        }
        View view = oVar2.f4918b;
        q.a(view, i6, i8, i10, i12);
        if (i18 != 2) {
            bVar = this;
            if (i6 == i7 && i8 == i9) {
                pathF = bVar.f4894u.f(i10, i12, i11, i13);
                property = B;
            } else {
                pathF = bVar.f4894u.f(i6, i8, i7, i9);
                property = C;
            }
        } else {
            if (i14 != i16 || i15 != i17) {
                bVar = this;
                i iVar = new i(view);
                ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(iVar, f4854z, (TypeConverter) null, bVar.f4894u.f(i6, i8, i7, i9));
                ObjectAnimator objectAnimatorOfObject2 = ObjectAnimator.ofObject(iVar, A, (TypeConverter) null, bVar.f4894u.f(i10, i12, i11, i13));
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(objectAnimatorOfObject, objectAnimatorOfObject2);
                animatorSet.addListener(new g(iVar));
                animatorOfObject = animatorSet;
                if (view.getParent() instanceof ViewGroup) {
                    ViewGroup viewGroup4 = (ViewGroup) view.getParent();
                    p.a(viewGroup4, true);
                    bVar.a(new h(viewGroup4));
                }
                return animatorOfObject;
            }
            bVar = this;
            pathF = bVar.f4894u.f(i6, i8, i7, i9);
            property = D;
        }
        animatorOfObject = ObjectAnimator.ofObject(view, (Property<View, V>) property, (TypeConverter) null, pathF);
        if (view.getParent() instanceof ViewGroup) {
        }
        return animatorOfObject;
    }
}
