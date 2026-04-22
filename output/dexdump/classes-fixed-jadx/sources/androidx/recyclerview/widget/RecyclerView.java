package androidx.recyclerview.widget;

import android.R;
import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Observable;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.Trace;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Display;
import android.view.FocusFinder;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import androidx.recyclerview.widget.a;
import androidx.recyclerview.widget.b;
import androidx.recyclerview.widget.b0;
import androidx.recyclerview.widget.c0;
import androidx.recyclerview.widget.k;
import androidx.recyclerview.widget.m;
import androidx.recyclerview.widget.x;
import com.alibaba.sdk.android.oss.common.OSSConstants;
import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import g0.a;
import h0.d;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class RecyclerView extends ViewGroup implements g0.f {

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public static final int[] f1558t0 = {R.attr.nestedScrollingEnabled};

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public static final boolean f1559u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public static final boolean f1560v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public static final Class<?>[] f1561w0;
    public static final b x0;
    public boolean A;
    public int B;
    public int C;
    public h D;
    public EdgeEffect E;
    public EdgeEffect F;
    public EdgeEffect G;
    public EdgeEffect H;
    public i I;
    public int J;
    public int K;
    public VelocityTracker L;
    public int M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public n R;
    public final int S;
    public final int T;
    public final float U;
    public final float V;
    public boolean W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f1562a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final y f1563a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public androidx.recyclerview.widget.m f1564b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final r f1565c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final m.b f1566c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public u f1567d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final w f1568d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public androidx.recyclerview.widget.a f1569e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public p f1570e0;
    public androidx.recyclerview.widget.b f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public ArrayList f1571f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c0 f1572g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public boolean f1573g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1574h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public boolean f1575h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Rect f1576i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final j f1577i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Rect f1578j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public boolean f1579j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final RectF f1580k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public androidx.recyclerview.widget.x f1581k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public d f1582l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final int[] f1583l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public l f1584m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public g0.g f1585m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ArrayList<k> f1586n;
    public final int[] n0;
    public final ArrayList<o> o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final int[] f1587o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public o f1588p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final int[] f1589p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f1590q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public final ArrayList f1591q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f1592r;
    public final a r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f1593s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public final c f1594s0;
    public int t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f1595u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f1596v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f1597w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f1598x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final AccessibilityManager f1599y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f1600z;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            long j5;
            RecyclerView recyclerView = RecyclerView.this;
            i iVar = recyclerView.I;
            if (iVar != null) {
                androidx.recyclerview.widget.k kVar = (androidx.recyclerview.widget.k) iVar;
                ArrayList<z> arrayList = kVar.f1797h;
                boolean z5 = !arrayList.isEmpty();
                ArrayList<k.b> arrayList2 = kVar.f1799j;
                boolean z6 = !arrayList2.isEmpty();
                ArrayList<k.a> arrayList3 = kVar.f1800k;
                boolean z7 = !arrayList3.isEmpty();
                ArrayList<z> arrayList4 = kVar.f1798i;
                boolean z8 = !arrayList4.isEmpty();
                if (z5 || z6 || z8 || z7) {
                    Iterator<z> it = arrayList.iterator();
                    while (true) {
                        boolean zHasNext = it.hasNext();
                        j5 = kVar.f1608d;
                        if (!zHasNext) {
                            break;
                        }
                        z next = it.next();
                        View view = next.f1684a;
                        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
                        kVar.f1805q.add(next);
                        viewPropertyAnimatorAnimate.setDuration(j5).alpha(0.0f).setListener(new androidx.recyclerview.widget.f(view, viewPropertyAnimatorAnimate, kVar, next)).start();
                        it = it;
                    }
                    arrayList.clear();
                    if (z6) {
                        ArrayList<k.b> arrayList5 = new ArrayList<>();
                        arrayList5.addAll(arrayList2);
                        kVar.f1802m.add(arrayList5);
                        arrayList2.clear();
                        androidx.recyclerview.widget.c cVar = new androidx.recyclerview.widget.c(kVar, arrayList5);
                        if (z5) {
                            View view2 = arrayList5.get(0).f1812a.f1684a;
                            WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
                            view2.postOnAnimationDelayed(cVar, j5);
                        } else {
                            cVar.run();
                        }
                    }
                    if (z7) {
                        ArrayList<k.a> arrayList6 = new ArrayList<>();
                        arrayList6.addAll(arrayList3);
                        kVar.f1803n.add(arrayList6);
                        arrayList3.clear();
                        androidx.recyclerview.widget.d dVar = new androidx.recyclerview.widget.d(kVar, arrayList6);
                        if (z5) {
                            View view3 = arrayList6.get(0).f1807a.f1684a;
                            WeakHashMap<View, g0.v> weakHashMap2 = g0.p.f3208a;
                            view3.postOnAnimationDelayed(dVar, j5);
                        } else {
                            dVar.run();
                        }
                    }
                    if (z8) {
                        ArrayList<z> arrayList7 = new ArrayList<>();
                        arrayList7.addAll(arrayList4);
                        kVar.f1801l.add(arrayList7);
                        arrayList4.clear();
                        androidx.recyclerview.widget.e eVar = new androidx.recyclerview.widget.e(kVar, arrayList7);
                        if (z5 || z6 || z7) {
                            if (!z5) {
                                j5 = 0;
                            }
                            long jMax = Math.max(z6 ? kVar.f1609e : 0L, z7 ? kVar.f : 0L) + j5;
                            View view4 = arrayList7.get(0).f1684a;
                            WeakHashMap<View, g0.v> weakHashMap3 = g0.p.f3208a;
                            view4.postOnAnimationDelayed(eVar, jMax);
                        } else {
                            eVar.run();
                        }
                    }
                }
            }
            recyclerView.f1579j0 = false;
        }
    }

    public static class b implements Interpolator {
        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f) {
            float f5 = f - 1.0f;
            return (f5 * f5 * f5 * f5 * f5) + 1.0f;
        }
    }

    public class c {
        public c() {
        }
    }

    public static abstract class d<VH extends z> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final e f1603a = new e();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f1604b = false;

        public abstract int a();

        public long b(int i5) {
            return -1L;
        }

        public abstract void c(VH vh, int i5);

        public abstract z d(RecyclerView recyclerView);
    }

    public static class e extends Observable<f> {
        public final boolean a() {
            return !((Observable) this).mObservers.isEmpty();
        }

        public final void b() {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((f) ((Observable) this).mObservers.get(size)).a();
            }
        }
    }

    public static abstract class f {
        public void a() {
        }
    }

    public interface g {
    }

    public static class h {
    }

    public static abstract class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public b f1605a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ArrayList<a> f1606b = new ArrayList<>();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f1607c = 120;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f1608d = 120;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final long f1609e = 250;
        public final long f = 250;

        public interface a {
            void a();
        }

        public interface b {
        }

        public static class c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f1610a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f1611b;

            public final void a(z zVar) {
                View view = zVar.f1684a;
                this.f1610a = view.getLeft();
                this.f1611b = view.getTop();
                view.getRight();
                view.getBottom();
            }
        }

        public abstract boolean a(z zVar, z zVar2, c cVar, c cVar2);

        public abstract void d(z zVar);

        public abstract void e();

        public abstract boolean f();

        public static void b(z zVar) {
            RecyclerView recyclerView;
            int i5 = zVar.f1692j & 14;
            if (zVar.g() || (i5 & 4) != 0 || (recyclerView = zVar.f1699r) == null) {
                return;
            }
            recyclerView.F(zVar);
        }

        public final void c(z zVar) {
            b bVar = this.f1605a;
            if (bVar != null) {
                j jVar = (j) bVar;
                boolean z5 = true;
                zVar.n(true);
                if (zVar.f1690h != null && zVar.f1691i == null) {
                    zVar.f1690h = null;
                }
                zVar.f1691i = null;
                if ((zVar.f1692j & 16) != 0) {
                    return;
                }
                RecyclerView recyclerView = RecyclerView.this;
                recyclerView.b0();
                androidx.recyclerview.widget.b bVar2 = recyclerView.f;
                androidx.recyclerview.widget.v vVar = (androidx.recyclerview.widget.v) bVar2.f1751a;
                RecyclerView recyclerView2 = vVar.f1881a;
                View view = zVar.f1684a;
                int iIndexOfChild = recyclerView2.indexOfChild(view);
                if (iIndexOfChild == -1) {
                    bVar2.k(view);
                } else {
                    b.a aVar = bVar2.f1752b;
                    if (aVar.d(iIndexOfChild)) {
                        aVar.f(iIndexOfChild);
                        bVar2.k(view);
                        vVar.b(iIndexOfChild);
                    } else {
                        z5 = false;
                    }
                }
                if (z5) {
                    z zVarI = RecyclerView.I(view);
                    r rVar = recyclerView.f1565c;
                    rVar.j(zVarI);
                    rVar.g(zVarI);
                }
                recyclerView.c0(!z5);
                if (z5 || !zVar.k()) {
                    return;
                }
                recyclerView.removeDetachedView(view, false);
            }
        }
    }

    public class j implements i.b {
        public j() {
        }
    }

    public static abstract class k {
        public void d(RecyclerView recyclerView) {
        }

        public void e(Canvas canvas) {
        }
    }

    public static abstract class l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public androidx.recyclerview.widget.b f1613a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public RecyclerView f1614b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final b0 f1615c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final b0 f1616d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public v f1617e;
        public boolean f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f1618g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final boolean f1619h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final boolean f1620i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f1621j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f1622k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f1623l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f1624m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f1625n;
        public int o;

        public class a implements b0.b {
            public a() {
            }

            @Override // androidx.recyclerview.widget.b0.b
            public final View c(int i5) {
                return l.this.u(i5);
            }

            @Override // androidx.recyclerview.widget.b0.b
            public final int d() {
                return l.this.A();
            }

            @Override // androidx.recyclerview.widget.b0.b
            public final int a() {
                l lVar = l.this;
                return lVar.f1625n - lVar.B();
            }

            @Override // androidx.recyclerview.widget.b0.b
            public final int b(View view) {
                m mVar = (m) view.getLayoutParams();
                l.this.getClass();
                return (view.getLeft() - ((m) view.getLayoutParams()).f1633b.left) - ((ViewGroup.MarginLayoutParams) mVar).leftMargin;
            }

            @Override // androidx.recyclerview.widget.b0.b
            public final int e(View view) {
                m mVar = (m) view.getLayoutParams();
                l.this.getClass();
                return view.getRight() + ((m) view.getLayoutParams()).f1633b.right + ((ViewGroup.MarginLayoutParams) mVar).rightMargin;
            }
        }

        public class b implements b0.b {
            public b() {
            }

            @Override // androidx.recyclerview.widget.b0.b
            public final View c(int i5) {
                return l.this.u(i5);
            }

            @Override // androidx.recyclerview.widget.b0.b
            public final int d() {
                return l.this.C();
            }

            @Override // androidx.recyclerview.widget.b0.b
            public final int a() {
                l lVar = l.this;
                return lVar.o - lVar.z();
            }

            @Override // androidx.recyclerview.widget.b0.b
            public final int b(View view) {
                m mVar = (m) view.getLayoutParams();
                l.this.getClass();
                return (view.getTop() - ((m) view.getLayoutParams()).f1633b.top) - ((ViewGroup.MarginLayoutParams) mVar).topMargin;
            }

            @Override // androidx.recyclerview.widget.b0.b
            public final int e(View view) {
                m mVar = (m) view.getLayoutParams();
                l.this.getClass();
                return view.getBottom() + ((m) view.getLayoutParams()).f1633b.bottom + ((ViewGroup.MarginLayoutParams) mVar).bottomMargin;
            }
        }

        public interface c {
        }

        public static class d {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f1628a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f1629b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public boolean f1630c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public boolean f1631d;
        }

        public l() {
            a aVar = new a();
            b bVar = new b();
            this.f1615c = new b0(aVar);
            this.f1616d = new b0(bVar);
            this.f = false;
            this.f1618g = false;
            this.f1619h = true;
            this.f1620i = true;
        }

        public static int D(View view) {
            return ((m) view.getLayoutParams()).a();
        }

        public static d E(Context context, AttributeSet attributeSet, int i5, int i6) {
            d dVar = new d();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, c.a.Q, i5, i6);
            dVar.f1628a = typedArrayObtainStyledAttributes.getInt(0, 1);
            dVar.f1629b = typedArrayObtainStyledAttributes.getInt(10, 1);
            dVar.f1630c = typedArrayObtainStyledAttributes.getBoolean(9, false);
            dVar.f1631d = typedArrayObtainStyledAttributes.getBoolean(11, false);
            typedArrayObtainStyledAttributes.recycle();
            return dVar;
        }

        public static boolean I(int i5, int i6, int i7) {
            int mode = View.MeasureSpec.getMode(i6);
            int size = View.MeasureSpec.getSize(i6);
            if (i7 > 0 && i5 != i7) {
                return false;
            }
            if (mode == Integer.MIN_VALUE) {
                return size >= i5;
            }
            if (mode != 0) {
                return mode == 1073741824 && size == i5;
            }
            return true;
        }

        public static void J(View view, int i5, int i6, int i7, int i8) {
            m mVar = (m) view.getLayoutParams();
            Rect rect = mVar.f1633b;
            view.layout(i5 + rect.left + ((ViewGroup.MarginLayoutParams) mVar).leftMargin, i6 + rect.top + ((ViewGroup.MarginLayoutParams) mVar).topMargin, (i7 - rect.right) - ((ViewGroup.MarginLayoutParams) mVar).rightMargin, (i8 - rect.bottom) - ((ViewGroup.MarginLayoutParams) mVar).bottomMargin);
        }

        public static int g(int i5, int i6, int i7) {
            int mode = View.MeasureSpec.getMode(i5);
            int size = View.MeasureSpec.getSize(i5);
            return mode != Integer.MIN_VALUE ? mode != 1073741824 ? Math.max(i6, i7) : size : Math.min(size, Math.max(i6, i7));
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x0021  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x0031  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static int w(boolean z5, int i5, int i6, int i7, int i8) {
            int iMax = Math.max(0, i5 - i7);
            if (z5) {
                if (i8 < 0) {
                    if (i8 != -1 || (i6 != Integer.MIN_VALUE && (i6 == 0 || i6 != 1073741824))) {
                        i6 = 0;
                        i8 = 0;
                    } else {
                        i8 = iMax;
                    }
                }
                i6 = 1073741824;
            } else if (i8 >= 0) {
                i6 = 1073741824;
            } else if (i8 != -1) {
                if (i8 == -2) {
                    if (i6 == Integer.MIN_VALUE || i6 == 1073741824) {
                        i8 = iMax;
                        i6 = Integer.MIN_VALUE;
                    } else {
                        i8 = iMax;
                        i6 = 0;
                    }
                }
            }
            return View.MeasureSpec.makeMeasureSpec(i8, i6);
        }

        public final int A() {
            RecyclerView recyclerView = this.f1614b;
            if (recyclerView != null) {
                return recyclerView.getPaddingLeft();
            }
            return 0;
        }

        public final int B() {
            RecyclerView recyclerView = this.f1614b;
            if (recyclerView != null) {
                return recyclerView.getPaddingRight();
            }
            return 0;
        }

        public final int C() {
            RecyclerView recyclerView = this.f1614b;
            if (recyclerView != null) {
                return recyclerView.getPaddingTop();
            }
            return 0;
        }

        public int F(r rVar, w wVar) {
            RecyclerView recyclerView = this.f1614b;
            if (recyclerView == null || recyclerView.f1582l == null || !e()) {
                return 1;
            }
            return this.f1614b.f1582l.a();
        }

        public final void G(View view, Rect rect) {
            Matrix matrix;
            Rect rect2 = ((m) view.getLayoutParams()).f1633b;
            rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
            if (this.f1614b != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
                RectF rectF = this.f1614b.f1580k;
                rectF.set(rect);
                matrix.mapRect(rectF);
                rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
            }
            rect.offset(view.getLeft(), view.getTop());
        }

        public boolean H() {
            return false;
        }

        public void M(RecyclerView recyclerView) {
        }

        public View N(View view, int i5, r rVar, w wVar) {
            return null;
        }

        public final void P(View view, h0.d dVar) {
            z zVarI = RecyclerView.I(view);
            if (zVarI == null || zVarI.i() || this.f1613a.j(zVarI.f1684a)) {
                return;
            }
            RecyclerView recyclerView = this.f1614b;
            Q(recyclerView.f1565c, recyclerView.f1568d0, view, dVar);
        }

        public void Q(r rVar, w wVar, View view, h0.d dVar) {
            dVar.h(d.b.a(e() ? D(view) : 0, 1, d() ? D(view) : 0, 1, false));
        }

        public void R(int i5, int i6) {
        }

        public void S() {
        }

        public void T(int i5, int i6) {
        }

        public void U(int i5, int i6) {
        }

        public void V(int i5, int i6) {
        }

        public void W(r rVar, w wVar) {
            Log.e("RecyclerView", "You must override onLayoutChildren(Recycler recycler, State state) ");
        }

        public void X(w wVar) {
        }

        public void Y(Parcelable parcelable) {
        }

        public Parcelable Z() {
            return null;
        }

        public void a0(int i5) {
        }

        public void c(String str) {
            RecyclerView recyclerView = this.f1614b;
            if (recyclerView != null) {
                recyclerView.i(str);
            }
        }

        public boolean d() {
            return false;
        }

        public boolean e() {
            return false;
        }

        public boolean f(m mVar) {
            return mVar != null;
        }

        public final void g0() {
            RecyclerView recyclerView = this.f1614b;
            if (recyclerView != null) {
                recyclerView.requestLayout();
            }
        }

        public void h(int i5, int i6, w wVar, c cVar) {
        }

        public int h0(int i5, r rVar, w wVar) {
            return 0;
        }

        public void i(int i5, c cVar) {
        }

        public void i0(int i5) {
        }

        public int j(w wVar) {
            return 0;
        }

        public int j0(int i5, r rVar, w wVar) {
            return 0;
        }

        public int k(w wVar) {
            return 0;
        }

        public final void k0(RecyclerView recyclerView) {
            l0(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
        }

        public int l(w wVar) {
            return 0;
        }

        public final void l0(int i5, int i6) {
            this.f1625n = View.MeasureSpec.getSize(i5);
            int mode = View.MeasureSpec.getMode(i5);
            this.f1623l = mode;
            if (mode == 0 && !RecyclerView.f1559u0) {
                this.f1625n = 0;
            }
            this.o = View.MeasureSpec.getSize(i6);
            int mode2 = View.MeasureSpec.getMode(i6);
            this.f1624m = mode2;
            if (mode2 != 0 || RecyclerView.f1559u0) {
                return;
            }
            this.o = 0;
        }

        public int m(w wVar) {
            return 0;
        }

        public int n(w wVar) {
            return 0;
        }

        public final void n0(int i5, int i6) {
            int iV = v();
            if (iV == 0) {
                this.f1614b.n(i5, i6);
                return;
            }
            int i7 = Integer.MAX_VALUE;
            int i8 = Integer.MAX_VALUE;
            int i9 = Integer.MIN_VALUE;
            int i10 = Integer.MIN_VALUE;
            for (int i11 = 0; i11 < iV; i11++) {
                View viewU = u(i11);
                Rect rect = this.f1614b.f1576i;
                y(viewU, rect);
                int i12 = rect.left;
                if (i12 < i7) {
                    i7 = i12;
                }
                int i13 = rect.right;
                if (i13 > i9) {
                    i9 = i13;
                }
                int i14 = rect.top;
                if (i14 < i8) {
                    i8 = i14;
                }
                int i15 = rect.bottom;
                if (i15 > i10) {
                    i10 = i15;
                }
            }
            this.f1614b.f1576i.set(i7, i8, i9, i10);
            m0(this.f1614b.f1576i, i5, i6);
        }

        public int o(w wVar) {
            return 0;
        }

        public final void o0(RecyclerView recyclerView) {
            int height;
            if (recyclerView == null) {
                this.f1614b = null;
                this.f1613a = null;
                height = 0;
                this.f1625n = 0;
            } else {
                this.f1614b = recyclerView;
                this.f1613a = recyclerView.f;
                this.f1625n = recyclerView.getWidth();
                height = recyclerView.getHeight();
            }
            this.o = height;
            this.f1623l = 1073741824;
            this.f1624m = 1073741824;
        }

        public final boolean p0(View view, int i5, int i6, m mVar) {
            return (!view.isLayoutRequested() && this.f1619h && I(view.getWidth(), i5, ((ViewGroup.MarginLayoutParams) mVar).width) && I(view.getHeight(), i6, ((ViewGroup.MarginLayoutParams) mVar).height)) ? false : true;
        }

        public boolean q0() {
            return false;
        }

        public abstract m r();

        public final boolean r0(View view, int i5, int i6, m mVar) {
            return (this.f1619h && I(view.getMeasuredWidth(), i5, ((ViewGroup.MarginLayoutParams) mVar).width) && I(view.getMeasuredHeight(), i6, ((ViewGroup.MarginLayoutParams) mVar).height)) ? false : true;
        }

        public m s(Context context, AttributeSet attributeSet) {
            return new m(context, attributeSet);
        }

        public void s0(RecyclerView recyclerView, int i5) {
            Log.e("RecyclerView", "You must override smoothScrollToPosition to support smooth scrolling");
        }

        public m t(ViewGroup.LayoutParams layoutParams) {
            return layoutParams instanceof m ? new m((m) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new m((ViewGroup.MarginLayoutParams) layoutParams) : new m(layoutParams);
        }

        public final View u(int i5) {
            androidx.recyclerview.widget.b bVar = this.f1613a;
            if (bVar != null) {
                return bVar.d(i5);
            }
            return null;
        }

        public boolean u0() {
            return false;
        }

        public final int v() {
            androidx.recyclerview.widget.b bVar = this.f1613a;
            if (bVar != null) {
                return bVar.e();
            }
            return 0;
        }

        public int x(r rVar, w wVar) {
            RecyclerView recyclerView = this.f1614b;
            if (recyclerView == null || recyclerView.f1582l == null || !d()) {
                return 1;
            }
            return this.f1614b.f1582l.a();
        }

        public final int z() {
            RecyclerView recyclerView = this.f1614b;
            if (recyclerView != null) {
                return recyclerView.getPaddingBottom();
            }
            return 0;
        }

        public static void y(View view, Rect rect) {
            int[] iArr = RecyclerView.f1558t0;
            m mVar = (m) view.getLayoutParams();
            Rect rect2 = mVar.f1633b;
            rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) mVar).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) mVar).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) mVar).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) mVar).bottomMargin);
        }

        public void K(int i5) {
            RecyclerView recyclerView = this.f1614b;
            if (recyclerView != null) {
                int iE = recyclerView.f.e();
                for (int i6 = 0; i6 < iE; i6++) {
                    recyclerView.f.d(i6).offsetLeftAndRight(i5);
                }
            }
        }

        public void L(int i5) {
            RecyclerView recyclerView = this.f1614b;
            if (recyclerView != null) {
                int iE = recyclerView.f.e();
                for (int i6 = 0; i6 < iE; i6++) {
                    recyclerView.f.d(i6).offsetTopAndBottom(i5);
                }
            }
        }

        public void O(AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.f1614b;
            r rVar = recyclerView.f1565c;
            w wVar = recyclerView.f1568d0;
            if (recyclerView == null || accessibilityEvent == null) {
                return;
            }
            boolean z5 = true;
            if (!recyclerView.canScrollVertically(1) && !this.f1614b.canScrollVertically(-1) && !this.f1614b.canScrollHorizontally(-1) && !this.f1614b.canScrollHorizontally(1)) {
                z5 = false;
            }
            accessibilityEvent.setScrollable(z5);
            d dVar = this.f1614b.f1582l;
            if (dVar != null) {
                accessibilityEvent.setItemCount(dVar.a());
            }
        }

        public final void c0(r rVar) {
            ArrayList<z> arrayList;
            int size = rVar.f1642a.size();
            int i5 = size - 1;
            while (true) {
                arrayList = rVar.f1642a;
                if (i5 < 0) {
                    break;
                }
                View view = arrayList.get(i5).f1684a;
                z zVarI = RecyclerView.I(view);
                if (!zVarI.o()) {
                    zVarI.n(false);
                    if (zVarI.k()) {
                        this.f1614b.removeDetachedView(view, false);
                    }
                    i iVar = this.f1614b.I;
                    if (iVar != null) {
                        iVar.d(zVarI);
                    }
                    zVarI.n(true);
                    z zVarI2 = RecyclerView.I(view);
                    zVarI2.f1696n = null;
                    zVarI2.o = false;
                    zVarI2.f1692j &= -33;
                    rVar.g(zVarI2);
                }
                i5--;
            }
            arrayList.clear();
            ArrayList<z> arrayList2 = rVar.f1643b;
            if (arrayList2 != null) {
                arrayList2.clear();
            }
            if (size > 0) {
                this.f1614b.invalidate();
            }
        }

        public final void d0(View view, r rVar) {
            androidx.recyclerview.widget.b bVar = this.f1613a;
            androidx.recyclerview.widget.v vVar = (androidx.recyclerview.widget.v) bVar.f1751a;
            int iIndexOfChild = vVar.f1881a.indexOfChild(view);
            if (iIndexOfChild >= 0) {
                if (bVar.f1752b.f(iIndexOfChild)) {
                    bVar.k(view);
                }
                vVar.b(iIndexOfChild);
            }
            rVar.f(view);
        }

        public final void t0(androidx.recyclerview.widget.o oVar) {
            v vVar = this.f1617e;
            if (vVar != null && oVar != vVar && vVar.f1655e) {
                vVar.d();
            }
            this.f1617e = oVar;
            RecyclerView recyclerView = this.f1614b;
            y yVar = recyclerView.f1563a0;
            RecyclerView.this.removeCallbacks(yVar);
            yVar.f1679d.abortAnimation();
            if (oVar.f1657h) {
                Log.w("RecyclerView", "An instance of " + oVar.getClass().getSimpleName() + " was started more than once. Each instance of" + oVar.getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
            }
            oVar.f1652b = recyclerView;
            oVar.f1653c = this;
            int i5 = oVar.f1651a;
            if (i5 == -1) {
                throw new IllegalArgumentException("Invalid target position");
            }
            recyclerView.f1568d0.f1664a = i5;
            oVar.f1655e = true;
            oVar.f1654d = true;
            oVar.f = recyclerView.f1584m.q(i5);
            oVar.f1652b.f1563a0.a();
            oVar.f1657h = true;
        }

        /* JADX WARN: Removed duplicated region for block: B:24:0x0066  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x0070  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x0078  */
        /* JADX WARN: Removed duplicated region for block: B:42:0x00e6  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void b(View view, int i5, boolean z5) {
            int iB;
            z zVarI = RecyclerView.I(view);
            if (!z5 && !zVarI.i()) {
                this.f1614b.f1572g.b(zVarI);
            } else {
                n.h<z, c0.a> hVar = this.f1614b.f1572g.f1765a;
                c0.a orDefault = hVar.getOrDefault(zVarI, null);
                if (orDefault == null) {
                    orDefault = c0.a.a();
                    hVar.put(zVarI, orDefault);
                }
                orDefault.f1768a |= 1;
            }
            m mVar = (m) view.getLayoutParams();
            if (!zVarI.p() && !zVarI.j()) {
                int iC = -1;
                if (view.getParent() == this.f1614b) {
                    androidx.recyclerview.widget.b bVar = this.f1613a;
                    int iIndexOfChild = ((androidx.recyclerview.widget.v) bVar.f1751a).f1881a.indexOfChild(view);
                    if (iIndexOfChild != -1) {
                        b.a aVar = bVar.f1752b;
                        if (!aVar.d(iIndexOfChild)) {
                            iB = iIndexOfChild - aVar.b(iIndexOfChild);
                        }
                        if (i5 == -1) {
                        }
                        if (iB == -1) {
                        }
                    } else {
                        iB = -1;
                        if (i5 == -1) {
                            i5 = this.f1613a.e();
                        }
                        if (iB == -1) {
                            if (iB != i5) {
                                l lVar = this.f1614b.f1584m;
                                View viewU = lVar.u(iB);
                                if (viewU != null) {
                                    lVar.u(iB);
                                    lVar.f1613a.c(iB);
                                    m mVar2 = (m) viewU.getLayoutParams();
                                    z zVarI2 = RecyclerView.I(viewU);
                                    if (zVarI2.i()) {
                                        n.h<z, c0.a> hVar2 = lVar.f1614b.f1572g.f1765a;
                                        c0.a orDefault2 = hVar2.getOrDefault(zVarI2, null);
                                        if (orDefault2 == null) {
                                            orDefault2 = c0.a.a();
                                            hVar2.put(zVarI2, orDefault2);
                                        }
                                        orDefault2.f1768a = 1 | orDefault2.f1768a;
                                    } else {
                                        lVar.f1614b.f1572g.b(zVarI2);
                                    }
                                    lVar.f1613a.b(viewU, i5, mVar2, zVarI2.i());
                                } else {
                                    throw new IllegalArgumentException("Cannot move a child from non-existing index:" + iB + lVar.f1614b.toString());
                                }
                            }
                        } else {
                            throw new IllegalStateException("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:" + this.f1614b.indexOfChild(view) + this.f1614b.y());
                        }
                    }
                } else {
                    this.f1613a.a(view, i5, false);
                    mVar.f1634c = true;
                    v vVar = this.f1617e;
                    if (vVar != null && vVar.f1655e) {
                        vVar.f1652b.getClass();
                        z zVarI3 = RecyclerView.I(view);
                        if (zVarI3 != null) {
                            iC = zVarI3.c();
                        }
                        if (iC == vVar.f1651a) {
                            vVar.f = view;
                        }
                    }
                }
            } else {
                if (zVarI.j()) {
                    zVarI.f1696n.j(zVarI);
                } else {
                    zVarI.f1692j &= -33;
                }
                this.f1613a.b(view, i5, view.getLayoutParams(), false);
            }
            if (mVar.f1635d) {
                zVarI.f1684a.invalidate();
                mVar.f1635d = false;
            }
        }

        public final void b0(r rVar) {
            int iV = v();
            while (true) {
                iV--;
                if (iV >= 0) {
                    if (!RecyclerView.I(u(iV)).o()) {
                        View viewU = u(iV);
                        e0(iV);
                        rVar.f(viewU);
                    }
                } else {
                    return;
                }
            }
        }

        public final void e0(int i5) {
            if (u(i5) != null) {
                androidx.recyclerview.widget.b bVar = this.f1613a;
                int iF = bVar.f(i5);
                androidx.recyclerview.widget.v vVar = (androidx.recyclerview.widget.v) bVar.f1751a;
                View childAt = vVar.f1881a.getChildAt(iF);
                if (childAt != null) {
                    if (bVar.f1752b.f(iF)) {
                        bVar.k(childAt);
                    }
                    vVar.b(iF);
                }
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:28:0x00ac  */
        /* JADX WARN: Removed duplicated region for block: B:30:0x00af  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final boolean f0(RecyclerView recyclerView, View view, Rect rect, boolean z5, boolean z6) {
            boolean z7;
            int iA = A();
            int iC = C();
            int iB = this.f1625n - B();
            int iZ = this.o - z();
            int left = (view.getLeft() + rect.left) - view.getScrollX();
            int top = (view.getTop() + rect.top) - view.getScrollY();
            int iWidth = rect.width() + left;
            int iHeight = rect.height() + top;
            int i5 = left - iA;
            int iMin = Math.min(0, i5);
            int i6 = top - iC;
            int iMin2 = Math.min(0, i6);
            int i7 = iWidth - iB;
            int iMax = Math.max(0, i7);
            int iMax2 = Math.max(0, iHeight - iZ);
            RecyclerView recyclerView2 = this.f1614b;
            WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
            if (recyclerView2.getLayoutDirection() == 1) {
                if (iMax == 0) {
                    iMax = Math.max(iMin, i7);
                }
            } else {
                if (iMin == 0) {
                    iMin = Math.min(i5, iMax);
                }
                iMax = iMin;
            }
            if (iMin2 == 0) {
                iMin2 = Math.min(i6, iMax2);
            }
            if (z6) {
                View focusedChild = recyclerView.getFocusedChild();
                if (focusedChild != null) {
                    int iA2 = A();
                    int iC2 = C();
                    int iB2 = this.f1625n - B();
                    int iZ2 = this.o - z();
                    Rect rect2 = this.f1614b.f1576i;
                    y(focusedChild, rect2);
                    if (rect2.left - iMax < iB2 && rect2.right - iMax > iA2 && rect2.top - iMin2 < iZ2 && rect2.bottom - iMin2 > iC2) {
                        z7 = true;
                    }
                    if (z7) {
                    }
                } else {
                    z7 = false;
                    if (z7) {
                    }
                }
            } else if (iMax != 0 || iMin2 != 0) {
                if (z5) {
                    recyclerView.scrollBy(iMax, iMin2);
                } else {
                    recyclerView.a0(iMax, iMin2, false);
                }
                return true;
            }
            return false;
        }

        public void m0(Rect rect, int i5, int i6) {
            int iB = B() + A() + rect.width();
            int iZ = z() + C() + rect.height();
            RecyclerView recyclerView = this.f1614b;
            WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
            this.f1614b.setMeasuredDimension(g(i5, iB, recyclerView.getMinimumWidth()), g(i6, iZ, this.f1614b.getMinimumHeight()));
        }

        public final void p(r rVar) {
            int iV = v();
            while (true) {
                iV--;
                if (iV >= 0) {
                    View viewU = u(iV);
                    z zVarI = RecyclerView.I(viewU);
                    if (!zVarI.o()) {
                        if (zVarI.g() && !zVarI.i() && !this.f1614b.f1582l.f1604b) {
                            e0(iV);
                            rVar.g(zVarI);
                        } else {
                            u(iV);
                            this.f1613a.c(iV);
                            rVar.h(viewU);
                            this.f1614b.f1572g.b(zVarI);
                        }
                    }
                } else {
                    return;
                }
            }
        }

        public View q(int i5) {
            int iV = v();
            for (int i6 = 0; i6 < iV; i6++) {
                View viewU = u(i6);
                z zVarI = RecyclerView.I(viewU);
                if (zVarI != null && zVarI.c() == i5 && !zVarI.o() && (this.f1614b.f1568d0.f1669g || !zVarI.i())) {
                    return viewU;
                }
            }
            return null;
        }
    }

    public static class m extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public z f1632a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Rect f1633b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f1634c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f1635d;

        public m(int i5, int i6) {
            super(i5, i6);
            this.f1633b = new Rect();
            this.f1634c = true;
            this.f1635d = false;
        }

        public m(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f1633b = new Rect();
            this.f1634c = true;
            this.f1635d = false;
        }

        public m(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f1633b = new Rect();
            this.f1634c = true;
            this.f1635d = false;
        }

        public m(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f1633b = new Rect();
            this.f1634c = true;
            this.f1635d = false;
        }

        public m(m mVar) {
            super((ViewGroup.LayoutParams) mVar);
            this.f1633b = new Rect();
            this.f1634c = true;
            this.f1635d = false;
        }

        public final int a() {
            return this.f1632a.c();
        }

        public final boolean c() {
            return this.f1632a.i();
        }

        public final boolean b() {
            return (this.f1632a.f1692j & 2) != 0;
        }
    }

    public static abstract class n {
    }

    public interface o {
        void a(MotionEvent motionEvent);

        boolean b(MotionEvent motionEvent);

        void c();
    }

    public static abstract class p {
        public void a(RecyclerView recyclerView, int i5) {
        }

        public void b(RecyclerView recyclerView, int i5, int i6) {
        }
    }

    public static class q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final SparseArray<a> f1636a = new SparseArray<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1637b = 0;

        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final ArrayList<z> f1638a = new ArrayList<>();

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final int f1639b = 5;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public long f1640c = 0;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public long f1641d = 0;
        }

        public final a a(int i5) {
            SparseArray<a> sparseArray = this.f1636a;
            a aVar = sparseArray.get(i5);
            if (aVar != null) {
                return aVar;
            }
            a aVar2 = new a();
            sparseArray.put(i5, aVar2);
            return aVar2;
        }
    }

    public final class r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList<z> f1642a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ArrayList<z> f1643b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ArrayList<z> f1644c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final List<z> f1645d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f1646e;
        public int f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public q f1647g;

        public r() {
            ArrayList<z> arrayList = new ArrayList<>();
            this.f1642a = arrayList;
            this.f1643b = null;
            this.f1644c = new ArrayList<>();
            this.f1645d = Collections.unmodifiableList(arrayList);
            this.f1646e = 2;
            this.f = 2;
        }

        public final q c() {
            if (this.f1647g == null) {
                this.f1647g = new q();
            }
            return this.f1647g;
        }

        public final void e(int i5) {
            ArrayList<z> arrayList = this.f1644c;
            a(arrayList.get(i5), true);
            arrayList.remove(i5);
        }

        public final void k() {
            l lVar = RecyclerView.this.f1584m;
            this.f = this.f1646e + (lVar != null ? lVar.f1621j : 0);
            ArrayList<z> arrayList = this.f1644c;
            for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.f; size--) {
                e(size);
            }
        }

        public final int b(int i5) {
            RecyclerView recyclerView = RecyclerView.this;
            if (i5 >= 0 && i5 < recyclerView.f1568d0.b()) {
                return !recyclerView.f1568d0.f1669g ? i5 : recyclerView.f1569e.f(i5, 0);
            }
            throw new IndexOutOfBoundsException("invalid position " + i5 + ". State item count is " + recyclerView.f1568d0.b() + recyclerView.y());
        }

        public final void d() {
            ArrayList<z> arrayList = this.f1644c;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                e(size);
            }
            arrayList.clear();
            if (RecyclerView.f1560v0) {
                m.b bVar = RecyclerView.this.f1566c0;
                int[] iArr = bVar.f1852c;
                if (iArr != null) {
                    Arrays.fill(iArr, -1);
                }
                bVar.f1853d = 0;
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:112:0x01d6  */
        /* JADX WARN: Removed duplicated region for block: B:117:0x01e9  */
        /* JADX WARN: Removed duplicated region for block: B:179:0x030e  */
        /* JADX WARN: Removed duplicated region for block: B:181:0x0311  */
        /* JADX WARN: Removed duplicated region for block: B:217:0x03d3 A[PHI: r4 r8
  0x03d3: PHI (r4v5 boolean) = (r4v4 boolean), (r4v8 boolean) binds: [B:131:0x0232, B:183:0x0317] A[DONT_GENERATE, DONT_INLINE]
  0x03d3: PHI (r8v3 androidx.recyclerview.widget.RecyclerView$z) = (r8v2 androidx.recyclerview.widget.RecyclerView$z), (r8v21 androidx.recyclerview.widget.RecyclerView$z) binds: [B:131:0x0232, B:183:0x0317] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:243:0x0429  */
        /* JADX WARN: Removed duplicated region for block: B:302:0x0523  */
        /* JADX WARN: Removed duplicated region for block: B:303:0x0528  */
        /* JADX WARN: Removed duplicated region for block: B:310:0x0541 A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:312:0x0544  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x0080  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x0082  */
        /* JADX WARN: Removed duplicated region for block: B:77:0x012d  */
        /* JADX WARN: Removed duplicated region for block: B:80:0x0137  */
        /* JADX WARN: Removed duplicated region for block: B:81:0x0145  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final z i(long j5, int i5) {
            boolean z5;
            z zVar;
            g0.a aVar;
            z zVarD;
            boolean z6;
            boolean z7;
            boolean z8;
            boolean z9;
            ViewGroup.LayoutParams layoutParams;
            m mVar;
            ViewGroup.LayoutParams layoutParamsGenerateLayoutParams;
            RecyclerView recyclerViewD;
            z zVarRemove;
            View view;
            z zVarI;
            int iB;
            boolean z10;
            int size;
            int iF;
            RecyclerView recyclerView = RecyclerView.this;
            if (i5 < 0 || i5 >= recyclerView.f1568d0.b()) {
                throw new IndexOutOfBoundsException("Invalid item position " + i5 + "(" + i5 + "). Item count:" + recyclerView.f1568d0.b() + recyclerView.y());
            }
            w wVar = recyclerView.f1568d0;
            if (wVar.f1669g) {
                ArrayList<z> arrayList = this.f1643b;
                if (arrayList == null || (size = arrayList.size()) == 0) {
                    zVar = null;
                    z5 = zVar == null;
                } else {
                    int i6 = 0;
                    while (true) {
                        if (i6 < size) {
                            zVar = this.f1643b.get(i6);
                            if (!zVar.p() && zVar.c() == i5) {
                                zVar.b(32);
                                break;
                            }
                            i6++;
                        } else if (recyclerView.f1582l.f1604b && (iF = recyclerView.f1569e.f(i5, 0)) > 0 && iF < recyclerView.f1582l.a()) {
                            long jB = recyclerView.f1582l.b(iF);
                            for (int i7 = 0; i7 < size; i7++) {
                                z zVar2 = this.f1643b.get(i7);
                                if (!zVar2.p() && zVar2.f1688e == jB) {
                                    zVar2.b(32);
                                    zVar = zVar2;
                                    break;
                                }
                            }
                        }
                    }
                    zVar = null;
                    if (zVar == null) {
                    }
                }
            } else {
                z5 = false;
                zVar = null;
            }
            ArrayList<z> arrayList2 = this.f1644c;
            ArrayList<z> arrayList3 = this.f1642a;
            if (zVar == null) {
                int size2 = arrayList3.size();
                for (int i8 = 0; i8 < size2; i8++) {
                    z zVar3 = arrayList3.get(i8);
                    if (!zVar3.p() && zVar3.c() == i5 && !zVar3.g() && (wVar.f1669g || !zVar3.i())) {
                        zVar3.b(32);
                        zVar = zVar3;
                        break;
                    }
                }
                androidx.recyclerview.widget.b bVar = recyclerView.f;
                ArrayList arrayList4 = bVar.f1753c;
                int size3 = arrayList4.size();
                int i9 = 0;
                while (true) {
                    if (i9 >= size3) {
                        view = null;
                        break;
                    }
                    view = (View) arrayList4.get(i9);
                    ((androidx.recyclerview.widget.v) bVar.f1751a).getClass();
                    z zVarI2 = RecyclerView.I(view);
                    if (zVarI2.c() == i5 && !zVarI2.g() && !zVarI2.i()) {
                        break;
                    }
                    i9++;
                }
                if (view != null) {
                    zVarI = RecyclerView.I(view);
                    androidx.recyclerview.widget.b bVar2 = recyclerView.f;
                    int iIndexOfChild = ((androidx.recyclerview.widget.v) bVar2.f1751a).f1881a.indexOfChild(view);
                    if (iIndexOfChild < 0) {
                        throw new IllegalArgumentException("view is not a child, cannot hide " + view);
                    }
                    b.a aVar2 = bVar2.f1752b;
                    if (!aVar2.d(iIndexOfChild)) {
                        throw new RuntimeException("trying to unhide a view that was not hidden" + view);
                    }
                    aVar2.a(iIndexOfChild);
                    bVar2.k(view);
                    androidx.recyclerview.widget.b bVar3 = recyclerView.f;
                    int iIndexOfChild2 = ((androidx.recyclerview.widget.v) bVar3.f1751a).f1881a.indexOfChild(view);
                    if (iIndexOfChild2 == -1) {
                        iB = -1;
                        if (iB != -1) {
                            throw new IllegalStateException("layout index should not be -1 after unhiding a view:" + zVarI + recyclerView.y());
                        }
                        recyclerView.f.c(iB);
                        h(view);
                        zVarI.b(8224);
                    } else {
                        b.a aVar3 = bVar3.f1752b;
                        if (!aVar3.d(iIndexOfChild2)) {
                            iB = iIndexOfChild2 - aVar3.b(iIndexOfChild2);
                        }
                        if (iB != -1) {
                        }
                    }
                } else {
                    int size4 = arrayList2.size();
                    for (int i10 = 0; i10 < size4; i10++) {
                        z zVar4 = arrayList2.get(i10);
                        if (!zVar4.g() && zVar4.c() == i5 && !zVar4.e()) {
                            arrayList2.remove(i10);
                            zVar = zVar4;
                            break;
                        }
                    }
                    zVarI = null;
                }
                zVar = zVarI;
                if (zVar != null) {
                    if (zVar.i()) {
                        z10 = wVar.f1669g;
                    } else {
                        int i11 = zVar.f1686c;
                        if (i11 < 0 || i11 >= recyclerView.f1582l.a()) {
                            throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + zVar + recyclerView.y());
                        }
                        if (!wVar.f1669g) {
                            recyclerView.f1582l.getClass();
                            if (zVar.f != 0) {
                                z10 = false;
                            } else {
                                d dVar = recyclerView.f1582l;
                                if (!dVar.f1604b || zVar.f1688e == dVar.b(zVar.f1686c)) {
                                    z10 = true;
                                }
                            }
                        }
                    }
                    if (z10) {
                        z5 = true;
                    } else {
                        zVar.b(4);
                        if (zVar.j()) {
                            recyclerView.removeDetachedView(zVar.f1684a, false);
                            zVar.f1696n.j(zVar);
                        } else if (zVar.p()) {
                            zVar.f1692j &= -33;
                        }
                        g(zVar);
                        zVar = null;
                    }
                }
            }
            if (zVar != null) {
                aVar = null;
                zVarD = zVar;
            } else {
                int iF2 = recyclerView.f1569e.f(i5, 0);
                if (iF2 < 0 || iF2 >= recyclerView.f1582l.a()) {
                    throw new IndexOutOfBoundsException("Inconsistency detected. Invalid item position " + i5 + "(offset:" + iF2 + ").state:" + wVar.b() + recyclerView.y());
                }
                recyclerView.f1582l.getClass();
                d dVar2 = recyclerView.f1582l;
                if (dVar2.f1604b) {
                    long jB2 = dVar2.b(iF2);
                    int size5 = arrayList3.size() - 1;
                    while (true) {
                        if (size5 >= 0) {
                            z zVar5 = arrayList3.get(size5);
                            if (zVar5.f1688e == jB2 && !zVar5.p()) {
                                if (zVar5.f == 0) {
                                    zVar5.b(32);
                                    if (zVar5.i() && !wVar.f1669g) {
                                        zVar5.f1692j = (zVar5.f1692j & (-15)) | 2;
                                    }
                                    zVar = zVar5;
                                } else {
                                    arrayList3.remove(size5);
                                    View view2 = zVar5.f1684a;
                                    recyclerView.removeDetachedView(view2, false);
                                    z zVarI3 = RecyclerView.I(view2);
                                    zVarI3.f1696n = null;
                                    zVarI3.o = false;
                                    zVarI3.f1692j &= -33;
                                    g(zVarI3);
                                }
                            }
                            size5--;
                        } else {
                            int size6 = arrayList2.size() - 1;
                            while (true) {
                                if (size6 < 0) {
                                    break;
                                }
                                z zVar6 = arrayList2.get(size6);
                                if (zVar6.f1688e != jB2 || zVar6.e()) {
                                    size6--;
                                } else if (zVar6.f == 0) {
                                    arrayList2.remove(size6);
                                    zVar = zVar6;
                                } else {
                                    e(size6);
                                }
                            }
                            zVar = null;
                        }
                    }
                    if (zVar != null) {
                        zVar.f1686c = iF2;
                        z5 = true;
                    }
                }
                if (zVar == null) {
                    q.a aVar4 = c().f1636a.get(0);
                    if (aVar4 != null) {
                        ArrayList<z> arrayList5 = aVar4.f1638a;
                        if (arrayList5.isEmpty()) {
                            zVarRemove = null;
                            if (zVarRemove != null) {
                            }
                            zVar = zVarRemove;
                        } else {
                            for (int size7 = arrayList5.size() - 1; size7 >= 0; size7--) {
                                if (!arrayList5.get(size7).e()) {
                                    zVarRemove = arrayList5.remove(size7);
                                    break;
                                }
                            }
                            zVarRemove = null;
                            if (zVarRemove != null) {
                                zVarRemove.m();
                                int[] iArr = RecyclerView.f1558t0;
                            }
                            zVar = zVarRemove;
                        }
                    }
                }
                if (zVar == null) {
                    long nanoTime = recyclerView.getNanoTime();
                    if (j5 != Long.MAX_VALUE) {
                        long j6 = this.f1647g.a(0).f1640c;
                        if (!(j6 == 0 || j6 + nanoTime < j5)) {
                            return null;
                        }
                    }
                    aVar = null;
                    d dVar3 = recyclerView.f1582l;
                    dVar3.getClass();
                    try {
                        int i12 = c0.b.f1960a;
                        Trace.beginSection("RV CreateView");
                        zVarD = dVar3.d(recyclerView);
                        if (zVarD.f1684a.getParent() != null) {
                            throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
                        }
                        zVarD.f = 0;
                        Trace.endSection();
                        if (RecyclerView.f1560v0 && (recyclerViewD = RecyclerView.D(zVarD.f1684a)) != null) {
                            zVarD.f1685b = new WeakReference<>(recyclerViewD);
                        }
                        long nanoTime2 = recyclerView.getNanoTime() - nanoTime;
                        q.a aVarA = this.f1647g.a(0);
                        long j7 = aVarA.f1640c;
                        if (j7 != 0) {
                            nanoTime2 = (nanoTime2 / 4) + ((j7 / 4) * 3);
                        }
                        aVarA.f1640c = nanoTime2;
                    } catch (Throwable th) {
                        int i13 = c0.b.f1960a;
                        Trace.endSection();
                        throw th;
                    }
                }
            }
            if (z5 && !wVar.f1669g) {
                int i14 = zVarD.f1692j;
                if ((i14 & OSSConstants.DEFAULT_BUFFER_SIZE) != 0) {
                    zVarD.f1692j = (i14 & (-8193)) | 0;
                    if (wVar.f1672j) {
                        i.b(zVarD);
                        i iVar = recyclerView.I;
                        zVarD.d();
                        iVar.getClass();
                        i.c cVar = new i.c();
                        cVar.a(zVarD);
                        recyclerView.U(zVarD, cVar);
                    }
                }
            }
            if (!wVar.f1669g || !zVarD.f()) {
                if (!zVarD.f()) {
                    int iF3 = recyclerView.f1569e.f(i5, 0);
                    zVarD.f1699r = recyclerView;
                    int i15 = zVarD.f;
                    long nanoTime3 = recyclerView.getNanoTime();
                    if (j5 != Long.MAX_VALUE) {
                        long j8 = this.f1647g.a(i15).f1641d;
                        if (!(j8 == 0 || j8 + nanoTime3 < j5)) {
                        }
                    }
                    d dVar4 = recyclerView.f1582l;
                    dVar4.getClass();
                    zVarD.f1686c = iF3;
                    if (dVar4.f1604b) {
                        zVarD.f1688e = dVar4.b(iF3);
                    }
                    zVarD.f1692j = (zVarD.f1692j & (-520)) | 1;
                    int i16 = c0.b.f1960a;
                    Trace.beginSection("RV OnBindView");
                    zVarD.d();
                    dVar4.c(zVarD, iF3);
                    ArrayList arrayList6 = zVarD.f1693k;
                    if (arrayList6 != null) {
                        arrayList6.clear();
                    }
                    zVarD.f1692j &= -1025;
                    View view3 = zVarD.f1684a;
                    ViewGroup.LayoutParams layoutParams2 = view3.getLayoutParams();
                    if (layoutParams2 instanceof m) {
                        ((m) layoutParams2).f1634c = true;
                    }
                    Trace.endSection();
                    long nanoTime4 = recyclerView.getNanoTime() - nanoTime3;
                    q.a aVarA2 = this.f1647g.a(zVarD.f);
                    long j9 = aVarA2.f1641d;
                    if (j9 != 0) {
                        nanoTime4 = (nanoTime4 / 4) + ((j9 / 4) * 3);
                    }
                    aVarA2.f1641d = nanoTime4;
                    AccessibilityManager accessibilityManager = recyclerView.f1599y;
                    if (accessibilityManager != null && accessibilityManager.isEnabled()) {
                        WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
                        if (view3.getImportantForAccessibility() == 0) {
                            z9 = true;
                            view3.setImportantForAccessibility(1);
                        } else {
                            z9 = true;
                        }
                        androidx.recyclerview.widget.x xVar = recyclerView.f1581k0;
                        if (xVar != null) {
                            x.a aVar5 = xVar.f1884e;
                            if (aVar5 instanceof x.a) {
                                aVar5.getClass();
                                View.AccessibilityDelegate accessibilityDelegateC = g0.p.c(view3);
                                if (accessibilityDelegateC != null) {
                                    aVar = accessibilityDelegateC instanceof a.C0042a ? ((a.C0042a) accessibilityDelegateC).f3180a : new g0.a(accessibilityDelegateC);
                                }
                                if (aVar != null && aVar != aVar5) {
                                    aVar5.f1886e.put(view3, aVar);
                                }
                            }
                            g0.p.n(view3, aVar5);
                        }
                        z6 = z9;
                    } else {
                        z6 = true;
                    }
                    if (wVar.f1669g) {
                        zVarD.f1689g = i5;
                    }
                    z7 = true;
                    z8 = z6;
                } else if (((2 & zVarD.f1692j) != 0) || zVarD.g()) {
                }
                layoutParams = zVarD.f1684a.getLayoutParams();
                if (layoutParams != null) {
                    layoutParamsGenerateLayoutParams = recyclerView.generateDefaultLayoutParams();
                } else {
                    if (recyclerView.checkLayoutParams(layoutParams)) {
                        mVar = (m) layoutParams;
                        mVar.f1632a = zVarD;
                        if (!z5 || !z7) {
                            z8 = false;
                        }
                        mVar.f1635d = z8;
                        return zVarD;
                    }
                    layoutParamsGenerateLayoutParams = recyclerView.generateLayoutParams(layoutParams);
                }
                mVar = (m) layoutParamsGenerateLayoutParams;
                zVarD.f1684a.setLayoutParams(mVar);
                mVar.f1632a = zVarD;
                if (!z5) {
                    z8 = false;
                }
                mVar.f1635d = z8;
                return zVarD;
            }
            zVarD.f1689g = i5;
            z7 = false;
            z8 = true;
            layoutParams = zVarD.f1684a.getLayoutParams();
            if (layoutParams != null) {
            }
            mVar = (m) layoutParamsGenerateLayoutParams;
            zVarD.f1684a.setLayoutParams(mVar);
            mVar.f1632a = zVarD;
            if (!z5) {
            }
            mVar.f1635d = z8;
            return zVarD;
        }

        public final void j(z zVar) {
            (zVar.o ? this.f1643b : this.f1642a).remove(zVar);
            zVar.f1696n = null;
            zVar.o = false;
            zVar.f1692j &= -33;
        }

        public final void a(z zVar, boolean z5) {
            g0.a aVar;
            RecyclerView.j(zVar);
            RecyclerView recyclerView = RecyclerView.this;
            androidx.recyclerview.widget.x xVar = recyclerView.f1581k0;
            if (xVar != null) {
                x.a aVar2 = xVar.f1884e;
                boolean z6 = aVar2 instanceof x.a;
                View view = zVar.f1684a;
                if (z6) {
                    aVar = (g0.a) aVar2.f1886e.remove(view);
                } else {
                    aVar = null;
                }
                g0.p.n(view, aVar);
            }
            if (z5 && recyclerView.f1568d0 != null) {
                recyclerView.f1572g.c(zVar);
            }
            zVar.f1699r = null;
            q qVarC = c();
            qVarC.getClass();
            int i5 = zVar.f;
            ArrayList<z> arrayList = qVarC.a(i5).f1638a;
            if (qVarC.f1636a.get(i5).f1639b > arrayList.size()) {
                zVar.m();
                arrayList.add(zVar);
            }
        }

        public final void f(View view) {
            z zVarI = RecyclerView.I(view);
            boolean zK = zVarI.k();
            RecyclerView recyclerView = RecyclerView.this;
            if (zK) {
                recyclerView.removeDetachedView(view, false);
            }
            if (zVarI.j()) {
                zVarI.f1696n.j(zVarI);
            } else if (zVarI.p()) {
                zVarI.f1692j &= -33;
            }
            g(zVarI);
            if (recyclerView.I != null && !zVarI.h()) {
                recyclerView.I.d(zVarI);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x0030  */
        /* JADX WARN: Removed duplicated region for block: B:43:0x007c A[LOOP:1: B:43:0x007c->B:82:?, LOOP_START, PHI: r5
  0x007c: PHI (r5v4 int) = (r5v2 int), (r5v5 int) binds: [B:42:0x007a, B:82:?] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:57:0x00a7  */
        /* JADX WARN: Removed duplicated region for block: B:59:0x00aa  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void g(z zVar) {
            boolean z5;
            boolean z6;
            boolean z7;
            boolean z8;
            boolean z9;
            boolean zJ = zVar.j();
            boolean z10 = false;
            RecyclerView recyclerView = RecyclerView.this;
            View view = zVar.f1684a;
            if (!zJ && view.getParent() == null) {
                if (!zVar.k()) {
                    if (!zVar.o()) {
                        if ((zVar.f1692j & 16) == 0) {
                            WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
                            if (view.hasTransientState()) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                        }
                        d dVar = recyclerView.f1582l;
                        if (zVar.h()) {
                            if (this.f > 0) {
                                if ((zVar.f1692j & 526) != 0) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                if (!z7) {
                                    ArrayList<z> arrayList = this.f1644c;
                                    int size = arrayList.size();
                                    if (size >= this.f && size > 0) {
                                        e(0);
                                        size--;
                                    }
                                    if (RecyclerView.f1560v0 && size > 0) {
                                        int i5 = zVar.f1686c;
                                        m.b bVar = recyclerView.f1566c0;
                                        if (bVar.f1852c != null) {
                                            int i6 = bVar.f1853d * 2;
                                            for (int i7 = 0; i7 < i6; i7 += 2) {
                                                if (bVar.f1852c[i7] == i5) {
                                                    z8 = true;
                                                    break;
                                                }
                                            }
                                            z8 = false;
                                            if (!z8) {
                                                do {
                                                    size--;
                                                    if (size < 0) {
                                                        break;
                                                    }
                                                    int i8 = arrayList.get(size).f1686c;
                                                    if (bVar.f1852c != null) {
                                                        int i9 = bVar.f1853d * 2;
                                                        for (int i10 = 0; i10 < i9; i10 += 2) {
                                                            if (bVar.f1852c[i10] == i8) {
                                                                z9 = true;
                                                                break;
                                                            }
                                                        }
                                                        z9 = false;
                                                    } else {
                                                        z9 = false;
                                                    }
                                                } while (z9);
                                                size++;
                                            }
                                        } else {
                                            z8 = false;
                                            if (!z8) {
                                            }
                                        }
                                    }
                                    arrayList.add(size, zVar);
                                    z6 = true;
                                }
                                if (!z6) {
                                }
                            } else {
                                z6 = false;
                                if (!z6) {
                                    a(zVar, true);
                                    z10 = true;
                                }
                            }
                        } else {
                            z6 = false;
                        }
                        recyclerView.f1572g.c(zVar);
                        if (!z6 && !z10 && z5) {
                            zVar.f1699r = null;
                            return;
                        }
                        return;
                    }
                    throw new IllegalArgumentException("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle." + recyclerView.y());
                }
                throw new IllegalArgumentException("Tmp detached view should be removed from RecyclerView before it can be recycled: " + zVar + recyclerView.y());
            }
            StringBuilder sb = new StringBuilder("Scrapped or attached views may not be recycled. isScrap:");
            sb.append(zVar.j());
            sb.append(" isAttached:");
            if (view.getParent() != null) {
                z10 = true;
            }
            sb.append(z10);
            sb.append(recyclerView.y());
            throw new IllegalArgumentException(sb.toString());
        }

        /* JADX WARN: Removed duplicated region for block: B:27:0x003f  */
        /* JADX WARN: Removed duplicated region for block: B:30:0x0043  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x0045  */
        /* JADX WARN: Removed duplicated region for block: B:34:0x0049  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x005b  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void h(View view) {
            boolean z5;
            ArrayList<z> arrayList;
            boolean z6;
            boolean z7;
            boolean z8;
            boolean z9;
            z zVarI = RecyclerView.I(view);
            int i5 = zVarI.f1692j;
            if ((i5 & 12) != 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            RecyclerView recyclerView = RecyclerView.this;
            if (!z5) {
                if ((i5 & 2) != 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (z6) {
                    i iVar = recyclerView.I;
                    if (iVar != null) {
                        androidx.recyclerview.widget.k kVar = (androidx.recyclerview.widget.k) iVar;
                        if (zVarI.d().isEmpty()) {
                            if (kVar.f1887g && !zVarI.g()) {
                                z9 = false;
                            } else {
                                z9 = true;
                            }
                            if (!z9) {
                                z8 = false;
                            }
                            if (z8) {
                            }
                            if (z7) {
                            }
                        } else {
                            z8 = true;
                            if (z8) {
                                z7 = false;
                            } else {
                                z7 = true;
                            }
                            if (z7) {
                                if (this.f1643b == null) {
                                    this.f1643b = new ArrayList<>();
                                }
                                zVarI.f1696n = this;
                                zVarI.o = true;
                                arrayList = this.f1643b;
                            }
                        }
                    }
                }
            } else {
                if (zVarI.g() && !zVarI.i() && !recyclerView.f1582l.f1604b) {
                    throw new IllegalArgumentException("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool." + recyclerView.y());
                }
                zVarI.f1696n = this;
                zVarI.o = false;
                arrayList = this.f1642a;
            }
            arrayList.add(zVarI);
        }
    }

    public interface s {
    }

    public class t extends f {
        public t() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.f
        public final void a() {
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.i(null);
            recyclerView.f1568d0.f = true;
            recyclerView.T(true);
            if (recyclerView.f1569e.g()) {
                return;
            }
            recyclerView.requestLayout();
        }
    }

    public static class u extends l0.a {
        public static final Parcelable.Creator<u> CREATOR = new a();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Parcelable f1650d;

        public static class a implements Parcelable.ClassLoaderCreator<u> {
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new u(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i5) {
                return new u[i5];
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final u createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new u(parcel, classLoader);
            }
        }

        public u(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f1650d = parcel.readParcelable(classLoader == null ? l.class.getClassLoader() : classLoader);
        }

        public u(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // l0.a, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i5) {
            parcel.writeParcelable(this.f3800a, i5);
            parcel.writeParcelable(this.f1650d, 0);
        }
    }

    public static abstract class v {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public RecyclerView f1652b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public l f1653c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f1654d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f1655e;
        public View f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f1657h;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1651a = -1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final a f1656g = new a();

        public static class a {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public int f1661d = -1;
            public boolean f = false;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public int f1663g = 0;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f1658a = 0;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f1659b = 0;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f1660c = Integer.MIN_VALUE;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public Interpolator f1662e = null;

            public final void a(RecyclerView recyclerView) {
                int i5 = this.f1661d;
                if (i5 >= 0) {
                    this.f1661d = -1;
                    recyclerView.L(i5);
                    this.f = false;
                    return;
                }
                if (!this.f) {
                    this.f1663g = 0;
                    return;
                }
                Interpolator interpolator = this.f1662e;
                if (interpolator != null && this.f1660c < 1) {
                    throw new IllegalStateException("If you provide an interpolator, you must set a positive duration");
                }
                int i6 = this.f1660c;
                if (i6 < 1) {
                    throw new IllegalStateException("Scroll duration must be a positive number");
                }
                recyclerView.f1563a0.b(this.f1658a, this.f1659b, i6, interpolator);
                int i7 = this.f1663g + 1;
                this.f1663g = i7;
                if (i7 > 10) {
                    Log.e("RecyclerView", "Smooth Scroll action is being updated too frequently. Make sure you are not changing it unless necessary");
                }
                this.f = false;
            }
        }

        public interface b {
            PointF a(int i5);
        }

        public abstract void c(View view, a aVar);

        public final PointF a(int i5) {
            Object obj = this.f1653c;
            if (obj instanceof b) {
                return ((b) obj).a(i5);
            }
            Log.w("RecyclerView", "You should override computeScrollVectorForPosition when the LayoutManager does not implement " + b.class.getCanonicalName());
            return null;
        }

        /* JADX WARN: Removed duplicated region for block: B:50:0x0104  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void b(int i5, int i6) {
            PointF pointFA;
            RecyclerView recyclerView = this.f1652b;
            if (this.f1651a == -1 || recyclerView == null) {
                d();
            }
            if (this.f1654d && this.f == null && this.f1653c != null && (pointFA = a(this.f1651a)) != null) {
                float f = pointFA.x;
                if (f != 0.0f || pointFA.y != 0.0f) {
                    recyclerView.Y((int) Math.signum(f), (int) Math.signum(pointFA.y), null);
                }
            }
            this.f1654d = false;
            View view = this.f;
            a aVar = this.f1656g;
            if (view != null) {
                this.f1652b.getClass();
                z zVarI = RecyclerView.I(view);
                if ((zVarI != null ? zVarI.c() : -1) == this.f1651a) {
                    View view2 = this.f;
                    w wVar = recyclerView.f1568d0;
                    c(view2, aVar);
                    aVar.a(recyclerView);
                    d();
                } else {
                    Log.e("RecyclerView", "Passed over target position while smooth scrolling.");
                    this.f = null;
                }
            }
            if (this.f1655e) {
                w wVar2 = recyclerView.f1568d0;
                androidx.recyclerview.widget.o oVar = (androidx.recyclerview.widget.o) this;
                if (oVar.f1652b.f1584m.v() == 0) {
                    oVar.d();
                } else {
                    int i7 = oVar.o;
                    int i8 = i7 - i5;
                    if (i7 * i8 <= 0) {
                        i8 = 0;
                    }
                    oVar.o = i8;
                    int i9 = oVar.f1873p;
                    int i10 = i9 - i6;
                    if (i9 * i10 <= 0) {
                        i10 = 0;
                    }
                    oVar.f1873p = i10;
                    if (i8 == 0 && i10 == 0) {
                        PointF pointFA2 = oVar.a(oVar.f1651a);
                        if (pointFA2 != null) {
                            if (pointFA2.x == 0.0f && pointFA2.y == 0.0f) {
                                aVar.f1661d = oVar.f1651a;
                                oVar.d();
                            } else {
                                float f5 = pointFA2.y;
                                float fSqrt = (float) Math.sqrt((f5 * f5) + (r10 * r10));
                                float f6 = pointFA2.x / fSqrt;
                                pointFA2.x = f6;
                                float f7 = pointFA2.y / fSqrt;
                                pointFA2.y = f7;
                                oVar.f1869k = pointFA2;
                                oVar.o = (int) (f6 * 10000.0f);
                                oVar.f1873p = (int) (f7 * 10000.0f);
                                int iG = oVar.g(10000);
                                int i11 = (int) (oVar.o * 1.2f);
                                int i12 = (int) (oVar.f1873p * 1.2f);
                                LinearInterpolator linearInterpolator = oVar.f1867i;
                                aVar.f1658a = i11;
                                aVar.f1659b = i12;
                                aVar.f1660c = (int) (iG * 1.2f);
                                aVar.f1662e = linearInterpolator;
                                aVar.f = true;
                            }
                        }
                    }
                }
                boolean z5 = aVar.f1661d >= 0;
                aVar.a(recyclerView);
                if (z5 && this.f1655e) {
                    this.f1654d = true;
                    recyclerView.f1563a0.a();
                }
            }
        }

        public final void d() {
            if (this.f1655e) {
                this.f1655e = false;
                androidx.recyclerview.widget.o oVar = (androidx.recyclerview.widget.o) this;
                oVar.f1873p = 0;
                oVar.o = 0;
                oVar.f1869k = null;
                this.f1652b.f1568d0.f1664a = -1;
                this.f = null;
                this.f1651a = -1;
                this.f1654d = false;
                l lVar = this.f1653c;
                if (lVar.f1617e == this) {
                    lVar.f1617e = null;
                }
                this.f1653c = null;
                this.f1652b = null;
            }
        }
    }

    public static class w {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1664a = -1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1665b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1666c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f1667d = 1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f1668e = 0;
        public boolean f = false;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f1669g = false;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f1670h = false;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f1671i = false;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f1672j = false;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f1673k = false;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f1674l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public long f1675m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f1676n;

        public final void a(int i5) {
            if ((this.f1667d & i5) != 0) {
                return;
            }
            throw new IllegalStateException("Layout state should be one of " + Integer.toBinaryString(i5) + " but it is " + Integer.toBinaryString(this.f1667d));
        }

        public final int b() {
            return this.f1669g ? this.f1665b - this.f1666c : this.f1668e;
        }

        public final String toString() {
            return "State{mTargetPosition=" + this.f1664a + ", mData=null, mItemCount=" + this.f1668e + ", mIsMeasuring=" + this.f1671i + ", mPreviousLayoutItemCount=" + this.f1665b + ", mDeletedInvisibleItemCountSincePreviousLayout=" + this.f1666c + ", mStructureChanged=" + this.f + ", mInPreLayout=" + this.f1669g + ", mRunSimpleAnimations=" + this.f1672j + ", mRunPredictiveAnimations=" + this.f1673k + '}';
        }
    }

    public static abstract class x {
    }

    public class y implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1677a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1678c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public OverScroller f1679d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Interpolator f1680e;
        public boolean f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f1681g;

        public y() {
            b bVar = RecyclerView.x0;
            this.f1680e = bVar;
            this.f = false;
            this.f1681g = false;
            this.f1679d = new OverScroller(RecyclerView.this.getContext(), bVar);
        }

        public final void a() {
            if (this.f) {
                this.f1681g = true;
                return;
            }
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.removeCallbacks(this);
            WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
            recyclerView.postOnAnimation(this);
        }

        public final void b(int i5, int i6, int i7, Interpolator interpolator) {
            int iRound;
            RecyclerView recyclerView = RecyclerView.this;
            if (i7 == Integer.MIN_VALUE) {
                int iAbs = Math.abs(i5);
                int iAbs2 = Math.abs(i6);
                boolean z5 = iAbs > iAbs2;
                int iSqrt = (int) Math.sqrt(0);
                int iSqrt2 = (int) Math.sqrt((i6 * i6) + (i5 * i5));
                int width = z5 ? recyclerView.getWidth() : recyclerView.getHeight();
                int i8 = width / 2;
                float f = width;
                float f5 = i8;
                float fSin = (((float) Math.sin((Math.min(1.0f, (iSqrt2 * 1.0f) / f) - 0.5f) * 0.47123894f)) * f5) + f5;
                if (iSqrt > 0) {
                    iRound = Math.round(Math.abs(fSin / iSqrt) * 1000.0f) * 4;
                } else {
                    if (!z5) {
                        iAbs = iAbs2;
                    }
                    iRound = (int) (((iAbs / f) + 1.0f) * 300.0f);
                }
                i7 = Math.min(iRound, 2000);
            }
            int i9 = i7;
            if (interpolator == null) {
                interpolator = RecyclerView.x0;
            }
            if (this.f1680e != interpolator) {
                this.f1680e = interpolator;
                this.f1679d = new OverScroller(recyclerView.getContext(), interpolator);
            }
            this.f1678c = 0;
            this.f1677a = 0;
            recyclerView.setScrollState(2);
            this.f1679d.startScroll(0, 0, i5, i6, i9);
            if (Build.VERSION.SDK_INT < 23) {
                this.f1679d.computeScrollOffset();
            }
            a();
        }

        @Override // java.lang.Runnable
        public final void run() {
            int i5;
            int i6;
            int i7;
            int i8;
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.f1584m == null) {
                recyclerView.removeCallbacks(this);
                this.f1679d.abortAnimation();
                return;
            }
            this.f1681g = false;
            this.f = true;
            recyclerView.m();
            OverScroller overScroller = this.f1679d;
            if (overScroller.computeScrollOffset()) {
                int currX = overScroller.getCurrX();
                int currY = overScroller.getCurrY();
                int i9 = currX - this.f1677a;
                int i10 = currY - this.f1678c;
                this.f1677a = currX;
                this.f1678c = currY;
                int[] iArr = recyclerView.f1589p0;
                iArr[0] = 0;
                iArr[1] = 0;
                boolean zR = recyclerView.r(i9, i10, iArr, null, 1);
                int[] iArr2 = recyclerView.f1589p0;
                if (zR) {
                    i9 -= iArr2[0];
                    i10 -= iArr2[1];
                }
                if (recyclerView.getOverScrollMode() != 2) {
                    recyclerView.l(i9, i10);
                }
                if (recyclerView.f1582l != null) {
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    recyclerView.Y(i9, i10, iArr2);
                    int i11 = iArr2[0];
                    int i12 = iArr2[1];
                    int i13 = i9 - i11;
                    int i14 = i10 - i12;
                    v vVar = recyclerView.f1584m.f1617e;
                    if (vVar != null && !vVar.f1654d && vVar.f1655e) {
                        int iB = recyclerView.f1568d0.b();
                        if (iB == 0) {
                            vVar.d();
                        } else {
                            if (vVar.f1651a >= iB) {
                                vVar.f1651a = iB - 1;
                            }
                            vVar.b(i11, i12);
                        }
                    }
                    i8 = i11;
                    i5 = i13;
                    i6 = i14;
                    i7 = i12;
                } else {
                    i5 = i9;
                    i6 = i10;
                    i7 = 0;
                    i8 = 0;
                }
                if (!recyclerView.f1586n.isEmpty()) {
                    recyclerView.invalidate();
                }
                int[] iArr3 = recyclerView.f1589p0;
                iArr3[0] = 0;
                iArr3[1] = 0;
                int i15 = i7;
                recyclerView.s(i8, i7, i5, i6, null, 1, iArr3);
                int i16 = i5 - iArr2[0];
                int i17 = i6 - iArr2[1];
                if (i8 != 0 || i15 != 0) {
                    recyclerView.t(i8, i15);
                }
                if (!recyclerView.awakenScrollBars()) {
                    recyclerView.invalidate();
                }
                boolean z5 = overScroller.isFinished() || (((overScroller.getCurrX() == overScroller.getFinalX()) || i16 != 0) && ((overScroller.getCurrY() == overScroller.getFinalY()) || i17 != 0));
                v vVar2 = recyclerView.f1584m.f1617e;
                if ((vVar2 != null && vVar2.f1654d) || !z5) {
                    a();
                    androidx.recyclerview.widget.m mVar = recyclerView.f1564b0;
                    if (mVar != null) {
                        mVar.a(recyclerView, i8, i15);
                    }
                } else {
                    if (recyclerView.getOverScrollMode() != 2) {
                        int currVelocity = (int) overScroller.getCurrVelocity();
                        int i18 = i16 < 0 ? -currVelocity : i16 > 0 ? currVelocity : 0;
                        if (i17 < 0) {
                            currVelocity = -currVelocity;
                        } else if (i17 <= 0) {
                            currVelocity = 0;
                        }
                        if (i18 < 0) {
                            recyclerView.v();
                            if (recyclerView.E.isFinished()) {
                                recyclerView.E.onAbsorb(-i18);
                            }
                        } else if (i18 > 0) {
                            recyclerView.w();
                            if (recyclerView.G.isFinished()) {
                                recyclerView.G.onAbsorb(i18);
                            }
                        }
                        if (currVelocity < 0) {
                            recyclerView.x();
                            if (recyclerView.F.isFinished()) {
                                recyclerView.F.onAbsorb(-currVelocity);
                            }
                        } else if (currVelocity > 0) {
                            recyclerView.u();
                            if (recyclerView.H.isFinished()) {
                                recyclerView.H.onAbsorb(currVelocity);
                            }
                        }
                        if (i18 != 0 || currVelocity != 0) {
                            WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
                            recyclerView.postInvalidateOnAnimation();
                        }
                    }
                    if (RecyclerView.f1560v0) {
                        m.b bVar = recyclerView.f1566c0;
                        int[] iArr4 = bVar.f1852c;
                        if (iArr4 != null) {
                            Arrays.fill(iArr4, -1);
                        }
                        bVar.f1853d = 0;
                    }
                }
            }
            v vVar3 = recyclerView.f1584m.f1617e;
            if (vVar3 != null && vVar3.f1654d) {
                vVar3.b(0, 0);
            }
            this.f = false;
            if (!this.f1681g) {
                recyclerView.setScrollState(0);
                recyclerView.d0(1);
            } else {
                recyclerView.removeCallbacks(this);
                WeakHashMap<View, g0.v> weakHashMap2 = g0.p.f3208a;
                recyclerView.postOnAnimation(this);
            }
        }
    }

    public static abstract class z {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public static final List<Object> f1683s = Collections.emptyList();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final View f1684a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public WeakReference<RecyclerView> f1685b;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f1692j;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public RecyclerView f1699r;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1686c = -1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f1687d = -1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f1688e = -1;
        public int f = -1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f1689g = -1;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public z f1690h = null;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public z f1691i = null;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public ArrayList f1693k = null;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public List<Object> f1694l = null;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f1695m = 0;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public r f1696n = null;
        public boolean o = false;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f1697p = 0;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f1698q = -1;

        public z(View view) {
            if (view == null) {
                throw new IllegalArgumentException("itemView may not be null");
            }
            this.f1684a = view;
        }

        public final void b(int i5) {
            this.f1692j = i5 | this.f1692j;
        }

        public final int c() {
            int i5 = this.f1689g;
            return i5 == -1 ? this.f1686c : i5;
        }

        public final List<Object> d() {
            ArrayList arrayList;
            return ((this.f1692j & 1024) != 0 || (arrayList = this.f1693k) == null || arrayList.size() == 0) ? f1683s : this.f1694l;
        }

        public final boolean e() {
            View view = this.f1684a;
            return (view.getParent() == null || view.getParent() == this.f1699r) ? false : true;
        }

        public final boolean f() {
            return (this.f1692j & 1) != 0;
        }

        public final boolean g() {
            return (this.f1692j & 4) != 0;
        }

        public final boolean i() {
            return (this.f1692j & 8) != 0;
        }

        public final boolean j() {
            return this.f1696n != null;
        }

        public final boolean k() {
            return (this.f1692j & 256) != 0;
        }

        public final void l(int i5, boolean z5) {
            if (this.f1687d == -1) {
                this.f1687d = this.f1686c;
            }
            if (this.f1689g == -1) {
                this.f1689g = this.f1686c;
            }
            if (z5) {
                this.f1689g += i5;
            }
            this.f1686c += i5;
            View view = this.f1684a;
            if (view.getLayoutParams() != null) {
                ((m) view.getLayoutParams()).f1634c = true;
            }
        }

        public final void m() {
            this.f1692j = 0;
            this.f1686c = -1;
            this.f1687d = -1;
            this.f1688e = -1L;
            this.f1689g = -1;
            this.f1695m = 0;
            this.f1690h = null;
            this.f1691i = null;
            ArrayList arrayList = this.f1693k;
            if (arrayList != null) {
                arrayList.clear();
            }
            this.f1692j &= -1025;
            this.f1697p = 0;
            this.f1698q = -1;
            RecyclerView.j(this);
        }

        public final void n(boolean z5) {
            int i5;
            int i6 = this.f1695m;
            int i7 = z5 ? i6 - 1 : i6 + 1;
            this.f1695m = i7;
            if (i7 < 0) {
                this.f1695m = 0;
                Log.e("View", "isRecyclable decremented below 0: unmatched pair of setIsRecyable() calls for " + this);
                return;
            }
            if (!z5 && i7 == 1) {
                i5 = this.f1692j | 16;
            } else if (!z5 || i7 != 0) {
                return;
            } else {
                i5 = this.f1692j & (-17);
            }
            this.f1692j = i5;
        }

        public final boolean o() {
            return (this.f1692j & 128) != 0;
        }

        public final boolean p() {
            return (this.f1692j & 32) != 0;
        }

        public final void a(Object obj) {
            if (obj == null) {
                b(1024);
                return;
            }
            if ((1024 & this.f1692j) == 0) {
                if (this.f1693k == null) {
                    ArrayList arrayList = new ArrayList();
                    this.f1693k = arrayList;
                    this.f1694l = Collections.unmodifiableList(arrayList);
                }
                this.f1693k.add(obj);
            }
        }

        public final boolean h() {
            if ((this.f1692j & 16) == 0) {
                WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
                if (!this.f1684a.hasTransientState()) {
                    return true;
                }
            }
            return false;
        }

        public final String toString() {
            String simpleName;
            boolean z5;
            String str;
            if (getClass().isAnonymousClass()) {
                simpleName = "ViewHolder";
            } else {
                simpleName = getClass().getSimpleName();
            }
            StringBuilder sb = new StringBuilder(simpleName + "{" + Integer.toHexString(hashCode()) + " position=" + this.f1686c + " id=" + this.f1688e + ", oldPos=" + this.f1687d + ", pLpos:" + this.f1689g);
            if (j()) {
                sb.append(" scrap ");
                if (this.o) {
                    str = "[changeScrap]";
                } else {
                    str = "[attachedScrap]";
                }
                sb.append(str);
            }
            if (g()) {
                sb.append(" invalid");
            }
            if (!f()) {
                sb.append(" unbound");
            }
            boolean z6 = true;
            if ((this.f1692j & 2) != 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (z5) {
                sb.append(" update");
            }
            if (i()) {
                sb.append(" removed");
            }
            if (o()) {
                sb.append(" ignored");
            }
            if (k()) {
                sb.append(" tmpDetached");
            }
            if (!h()) {
                sb.append(" not recyclable(" + this.f1695m + ")");
            }
            if ((this.f1692j & 512) == 0 && !g()) {
                z6 = false;
            }
            if (z6) {
                sb.append(" undefined adapter position");
            }
            if (this.f1684a.getParent() == null) {
                sb.append(" no parent");
            }
            sb.append("}");
            return sb.toString();
        }
    }

    static {
        f1559u0 = Build.VERSION.SDK_INT >= 23;
        f1560v0 = true;
        Class<?> cls = Integer.TYPE;
        f1561w0 = new Class[]{Context.class, AttributeSet.class, cls, cls};
        x0 = new b();
    }

    public RecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.kvenjoy.kdraw.R.attr.recyclerViewStyle);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:(1:53)(11:54|(1:57)|56|98|59|(1:61)(1:62)|63|94|64|65|70)|98|59|(0)(0)|63|94|64|65|70) */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x027b, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x027e, code lost:
    
        r0 = r4.getConstructor(new java.lang.Class[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0284, code lost:
    
        r15 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0293, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0294, code lost:
    
        r0.initCause(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x02b4, code lost:
    
        throw new java.lang.IllegalStateException(r20.getPositionDescription() + ": Error creating LayoutManager " + r3, r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0247 A[Catch: ClassCastException -> 0x02b5, IllegalAccessException -> 0x02d4, InstantiationException -> 0x02f3, InvocationTargetException -> 0x0310, ClassNotFoundException -> 0x032d, TryCatch #4 {ClassCastException -> 0x02b5, ClassNotFoundException -> 0x032d, IllegalAccessException -> 0x02d4, InstantiationException -> 0x02f3, InvocationTargetException -> 0x0310, blocks: (B:59:0x0241, B:61:0x0247, B:63:0x0254, B:64:0x025f, B:70:0x0285, B:68:0x027e, B:72:0x0294, B:73:0x02b4, B:62:0x0250), top: B:98:0x0241 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0250 A[Catch: ClassCastException -> 0x02b5, IllegalAccessException -> 0x02d4, InstantiationException -> 0x02f3, InvocationTargetException -> 0x0310, ClassNotFoundException -> 0x032d, TryCatch #4 {ClassCastException -> 0x02b5, ClassNotFoundException -> 0x032d, IllegalAccessException -> 0x02d4, InstantiationException -> 0x02f3, InvocationTargetException -> 0x0310, blocks: (B:59:0x0241, B:61:0x0247, B:63:0x0254, B:64:0x025f, B:70:0x0285, B:68:0x027e, B:72:0x0294, B:73:0x02b4, B:62:0x0250), top: B:98:0x0241 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public RecyclerView(Context context, AttributeSet attributeSet, int i5) {
        float fA;
        int i6;
        char c6;
        StringBuilder sb;
        String str;
        super(context, attributeSet, i5);
        this.f1562a = new t();
        this.f1565c = new r();
        this.f1572g = new c0();
        this.f1576i = new Rect();
        this.f1578j = new Rect();
        this.f1580k = new RectF();
        this.f1586n = new ArrayList<>();
        this.o = new ArrayList<>();
        this.t = 0;
        this.f1600z = false;
        this.A = false;
        this.B = 0;
        this.C = 0;
        this.D = new h();
        this.I = new androidx.recyclerview.widget.k();
        this.J = 0;
        this.K = -1;
        this.U = Float.MIN_VALUE;
        this.V = Float.MIN_VALUE;
        this.W = true;
        this.f1563a0 = new y();
        this.f1566c0 = f1560v0 ? new m.b() : null;
        this.f1568d0 = new w();
        this.f1573g0 = false;
        this.f1575h0 = false;
        j jVar = new j();
        this.f1577i0 = jVar;
        this.f1579j0 = false;
        this.f1583l0 = new int[2];
        this.n0 = new int[2];
        this.f1587o0 = new int[2];
        this.f1589p0 = new int[2];
        this.f1591q0 = new ArrayList();
        this.r0 = new a();
        this.f1594s0 = new c();
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.Q = viewConfiguration.getScaledTouchSlop();
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 26) {
            Method method = g0.s.f3224a;
            fA = viewConfiguration.getScaledHorizontalScrollFactor();
        } else {
            fA = g0.s.a(viewConfiguration, context);
        }
        this.U = fA;
        this.V = i7 >= 26 ? viewConfiguration.getScaledVerticalScrollFactor() : g0.s.a(viewConfiguration, context);
        this.S = viewConfiguration.getScaledMinimumFlingVelocity();
        this.T = viewConfiguration.getScaledMaximumFlingVelocity();
        setWillNotDraw(getOverScrollMode() == 2);
        this.I.f1605a = jVar;
        this.f1569e = new androidx.recyclerview.widget.a(new androidx.recyclerview.widget.w(this));
        this.f = new androidx.recyclerview.widget.b(new androidx.recyclerview.widget.v(this));
        WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
        if ((i7 >= 26 ? getImportantForAutofill() : 0) == 0 && i7 >= 26) {
            setImportantForAutofill(8);
        }
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        this.f1599y = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new androidx.recyclerview.widget.x(this));
        int[] iArr = c.a.Q;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i5, 0);
        if (i7 >= 29) {
            i6 = 8;
            saveAttributeDataForStyleable(context, iArr, attributeSet, typedArrayObtainStyledAttributes, i5, 0);
        } else {
            i6 = 8;
        }
        String string = typedArrayObtainStyledAttributes.getString(i6);
        if (typedArrayObtainStyledAttributes.getInt(2, -1) == -1) {
            setDescendantFocusability(262144);
        }
        this.f1574h = typedArrayObtainStyledAttributes.getBoolean(1, true);
        if (typedArrayObtainStyledAttributes.getBoolean(3, false)) {
            StateListDrawable stateListDrawable = (StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(6);
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(7);
            StateListDrawable stateListDrawable2 = (StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(4);
            Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(5);
            if (stateListDrawable == null || drawable == null || stateListDrawable2 == null || drawable2 == null) {
                throw new IllegalArgumentException("Trying to set fast scroller without both required drawables." + y());
            }
            Resources resources = getContext().getResources();
            c6 = 2;
            new androidx.recyclerview.widget.l(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(com.kvenjoy.kdraw.R.dimen.fastscroll_default_thickness), resources.getDimensionPixelSize(com.kvenjoy.kdraw.R.dimen.fastscroll_minimum_range), resources.getDimensionPixelOffset(com.kvenjoy.kdraw.R.dimen.fastscroll_margin));
        } else {
            c6 = 2;
        }
        typedArrayObtainStyledAttributes.recycle();
        if (string != null) {
            String strTrim = string.trim();
            if (!strTrim.isEmpty()) {
                try {
                    if (strTrim.charAt(0) == '.') {
                        sb = new StringBuilder();
                        sb.append(context.getPackageName());
                    } else {
                        if (!strTrim.contains(".")) {
                            sb = new StringBuilder();
                            sb.append(RecyclerView.class.getPackage().getName());
                            sb.append('.');
                        }
                        str = strTrim;
                        Class<? extends U> clsAsSubclass = Class.forName(str, false, !isInEditMode() ? getClass().getClassLoader() : context.getClassLoader()).asSubclass(l.class);
                        Constructor constructor = clsAsSubclass.getConstructor(f1561w0);
                        Object[] objArr = new Object[4];
                        objArr[0] = context;
                        objArr[1] = attributeSet;
                        objArr[c6] = Integer.valueOf(i5);
                        objArr[3] = 0;
                        Object[] objArr2 = objArr;
                        constructor.setAccessible(true);
                        setLayoutManager((l) constructor.newInstance(objArr2));
                    }
                    Class<? extends U> clsAsSubclass2 = Class.forName(str, false, !isInEditMode() ? getClass().getClassLoader() : context.getClassLoader()).asSubclass(l.class);
                    Constructor constructor2 = clsAsSubclass2.getConstructor(f1561w0);
                    Object[] objArr3 = new Object[4];
                    objArr3[0] = context;
                    objArr3[1] = attributeSet;
                    objArr3[c6] = Integer.valueOf(i5);
                    objArr3[3] = 0;
                    Object[] objArr22 = objArr3;
                    constructor2.setAccessible(true);
                    setLayoutManager((l) constructor2.newInstance(objArr22));
                } catch (ClassCastException e5) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Class is not a LayoutManager " + str, e5);
                } catch (ClassNotFoundException e6) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Unable to find LayoutManager " + str, e6);
                } catch (IllegalAccessException e7) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Cannot access non-public constructor " + str, e7);
                } catch (InstantiationException e8) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + str, e8);
                } catch (InvocationTargetException e9) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + str, e9);
                }
                sb.append(strTrim);
                strTrim = sb.toString();
                str = strTrim;
            }
        }
        int i8 = Build.VERSION.SDK_INT;
        int[] iArr2 = f1558t0;
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr2, i5, 0);
        if (i8 >= 29) {
            saveAttributeDataForStyleable(context, iArr2, attributeSet, typedArrayObtainStyledAttributes2, i5, 0);
        }
        boolean z5 = typedArrayObtainStyledAttributes2.getBoolean(0, true);
        typedArrayObtainStyledAttributes2.recycle();
        setNestedScrollingEnabled(z5);
    }

    public static RecyclerView D(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            RecyclerView recyclerViewD = D(viewGroup.getChildAt(i5));
            if (recyclerViewD != null) {
                return recyclerViewD;
            }
        }
        return null;
    }

    public static z I(View view) {
        if (view == null) {
            return null;
        }
        return ((m) view.getLayoutParams()).f1632a;
    }

    private g0.g getScrollingChildHelper() {
        if (this.f1585m0 == null) {
            this.f1585m0 = new g0.g(this);
        }
        return this.f1585m0;
    }

    public static void j(z zVar) {
        WeakReference<RecyclerView> weakReference = zVar.f1685b;
        if (weakReference != null) {
            Object parent = weakReference.get();
            while (true) {
                for (View view = (View) parent; view != null; view = null) {
                    if (view == zVar.f1684a) {
                        return;
                    }
                    parent = view.getParent();
                    if (parent instanceof View) {
                        break;
                    }
                }
                zVar.f1685b = null;
                return;
            }
        }
    }

    public final View A(View view) {
        Object parent;
        while (true) {
            parent = view.getParent();
            if (parent == null || parent == this || !(parent instanceof View)) {
                break;
            }
            view = (View) parent;
        }
        if (parent == this) {
            return view;
        }
        return null;
    }

    public final boolean B(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        ArrayList<o> arrayList = this.o;
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            o oVar = arrayList.get(i5);
            if (oVar.b(motionEvent) && action != 3) {
                this.f1588p = oVar;
                return true;
            }
        }
        return false;
    }

    public final void C(int[] iArr) {
        int iE = this.f.e();
        if (iE == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i5 = Integer.MAX_VALUE;
        int i6 = Integer.MIN_VALUE;
        for (int i7 = 0; i7 < iE; i7++) {
            z zVarI = I(this.f.d(i7));
            if (!zVarI.o()) {
                int iC = zVarI.c();
                if (iC < i5) {
                    i5 = iC;
                }
                if (iC > i6) {
                    i6 = iC;
                }
            }
        }
        iArr[0] = i5;
        iArr[1] = i6;
    }

    public final z E(int i5) {
        z zVar = null;
        if (this.f1600z) {
            return null;
        }
        int iH = this.f.h();
        for (int i6 = 0; i6 < iH; i6++) {
            z zVarI = I(this.f.g(i6));
            if (zVarI != null && !zVarI.i() && F(zVarI) == i5) {
                if (!this.f.j(zVarI.f1684a)) {
                    return zVarI;
                }
                zVar = zVarI;
            }
        }
        return zVar;
    }

    public final z H(View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return I(view);
        }
        throw new IllegalArgumentException("View " + view + " is not a direct child of " + this);
    }

    public final boolean K() {
        return this.B > 0;
    }

    public final void L(int i5) {
        if (this.f1584m == null) {
            return;
        }
        setScrollState(2);
        this.f1584m.i0(i5);
        awakenScrollBars();
    }

    public final void O() {
        this.B++;
    }

    public final void Q(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.K) {
            int i5 = actionIndex == 0 ? 1 : 0;
            this.K = motionEvent.getPointerId(i5);
            int x5 = (int) (motionEvent.getX(i5) + 0.5f);
            this.O = x5;
            this.M = x5;
            int y5 = (int) (motionEvent.getY(i5) + 0.5f);
            this.P = y5;
            this.N = y5;
        }
    }

    public final void V(View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        int width = view3.getWidth();
        int height = view3.getHeight();
        Rect rect = this.f1576i;
        rect.set(0, 0, width, height);
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof m) {
            m mVar = (m) layoutParams;
            if (!mVar.f1634c) {
                int i5 = rect.left;
                Rect rect2 = mVar.f1633b;
                rect.left = i5 - rect2.left;
                rect.right += rect2.right;
                rect.top -= rect2.top;
                rect.bottom += rect2.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, rect);
            offsetRectIntoDescendantCoords(view, rect);
        }
        this.f1584m.f0(this, view, this.f1576i, !this.f1593s, view2 == null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList<View> arrayList, int i5, int i6) {
        l lVar = this.f1584m;
        if (lVar != null) {
            lVar.getClass();
        }
        super.addFocusables(arrayList, i5, i6);
    }

    public final void b0() {
        int i5 = this.t + 1;
        this.t = i5;
        if (i5 != 1 || this.f1596v) {
            return;
        }
        this.f1595u = false;
    }

    public final void c0(boolean z5) {
        if (this.t < 1) {
            this.t = 1;
        }
        if (!z5 && !this.f1596v) {
            this.f1595u = false;
        }
        if (this.t == 1) {
            if (z5 && this.f1595u && !this.f1596v && this.f1584m != null && this.f1582l != null) {
                o();
            }
            if (!this.f1596v) {
                this.f1595u = false;
            }
        }
        this.t--;
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof m) && this.f1584m.f((m) layoutParams);
    }

    @Override // android.view.View
    public final int computeHorizontalScrollExtent() {
        l lVar = this.f1584m;
        if (lVar != null && lVar.d()) {
            return this.f1584m.j(this.f1568d0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeHorizontalScrollOffset() {
        l lVar = this.f1584m;
        if (lVar != null && lVar.d()) {
            return this.f1584m.k(this.f1568d0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeHorizontalScrollRange() {
        l lVar = this.f1584m;
        if (lVar != null && lVar.d()) {
            return this.f1584m.l(this.f1568d0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollExtent() {
        l lVar = this.f1584m;
        if (lVar != null && lVar.e()) {
            return this.f1584m.m(this.f1568d0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollOffset() {
        l lVar = this.f1584m;
        if (lVar != null && lVar.e()) {
            return this.f1584m.n(this.f1568d0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollRange() {
        l lVar = this.f1584m;
        if (lVar != null && lVar.e()) {
            return this.f1584m.o(this.f1568d0);
        }
        return 0;
    }

    public final void d0(int i5) {
        getScrollingChildHelper().h(i5);
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f5, float f6, boolean z5) {
        return getScrollingChildHelper().a(f5, f6, z5);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f5, float f6) {
        return getScrollingChildHelper().b(f5, f6);
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchSaveInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j5) {
        return super.drawChild(canvas, view, j5);
    }

    public final void g(k kVar) {
        l lVar = this.f1584m;
        if (lVar != null) {
            lVar.c("Cannot add item decoration during a scroll  or layout");
        }
        ArrayList<k> arrayList = this.f1586n;
        if (arrayList.isEmpty()) {
            setWillNotDraw(false);
        }
        arrayList.add(kVar);
        M();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        l lVar = this.f1584m;
        if (lVar != null) {
            return lVar.r();
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + y());
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        l lVar = this.f1584m;
        if (lVar != null) {
            return lVar.s(getContext(), attributeSet);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + y());
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        l lVar = this.f1584m;
        if (lVar != null) {
            return lVar.t(layoutParams);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + y());
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public d getAdapter() {
        return this.f1582l;
    }

    @Override // android.view.View
    public int getBaseline() {
        l lVar = this.f1584m;
        if (lVar == null) {
            return super.getBaseline();
        }
        lVar.getClass();
        return -1;
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i5, int i6) {
        return super.getChildDrawingOrder(i5, i6);
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.f1574h;
    }

    public androidx.recyclerview.widget.x getCompatAccessibilityDelegate() {
        return this.f1581k0;
    }

    public h getEdgeEffectFactory() {
        return this.D;
    }

    public i getItemAnimator() {
        return this.I;
    }

    public int getItemDecorationCount() {
        return this.f1586n.size();
    }

    public l getLayoutManager() {
        return this.f1584m;
    }

    public int getMaxFlingVelocity() {
        return this.T;
    }

    public int getMinFlingVelocity() {
        return this.S;
    }

    public long getNanoTime() {
        if (f1560v0) {
            return System.nanoTime();
        }
        return 0L;
    }

    public n getOnFlingListener() {
        return this.R;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.W;
    }

    public q getRecycledViewPool() {
        return this.f1565c.c();
    }

    public int getScrollState() {
        return this.J;
    }

    public final void h(p pVar) {
        if (this.f1571f0 == null) {
            this.f1571f0 = new ArrayList();
        }
        this.f1571f0.add(pVar);
    }

    public final void i(String str) {
        if (K()) {
            if (str != null) {
                throw new IllegalStateException(str);
            }
            throw new IllegalStateException("Cannot call this method while RecyclerView is computing a layout or scrolling" + y());
        }
        if (this.C > 0) {
            Log.w("RecyclerView", "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException(GcodePreprocessorUtils.EMPTY + y()));
        }
    }

    @Override // android.view.View
    public final boolean isAttachedToWindow() {
        return this.f1590q;
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.f1596v;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        ArrayList<k> arrayList = this.f1586n;
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            arrayList.get(i5).d(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006a  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float f5;
        float axisValue;
        if (this.f1584m != null && !this.f1596v && motionEvent.getAction() == 8) {
            if ((motionEvent.getSource() & 2) != 0) {
                f5 = this.f1584m.e() ? -motionEvent.getAxisValue(9) : 0.0f;
                axisValue = this.f1584m.d() ? motionEvent.getAxisValue(10) : 0.0f;
                if (f5 != 0.0f || axisValue != 0.0f) {
                    X((int) (axisValue * this.U), (int) (f5 * this.V), motionEvent);
                }
            } else if ((motionEvent.getSource() & 4194304) != 0) {
                float axisValue2 = motionEvent.getAxisValue(26);
                if (this.f1584m.e()) {
                    f5 = -axisValue2;
                    if (f5 != 0.0f) {
                        X((int) (axisValue * this.U), (int) (f5 * this.V), motionEvent);
                    }
                } else {
                    if (this.f1584m.d()) {
                        axisValue = axisValue2;
                        f5 = 0.0f;
                        if (f5 != 0.0f) {
                        }
                    }
                    f5 = 0.0f;
                    if (f5 != 0.0f) {
                    }
                }
            } else {
                f5 = 0.0f;
                if (f5 != 0.0f) {
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i5, Rect rect) {
        if (K()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i5, rect);
    }

    public final boolean r(int i5, int i6, int[] iArr, int[] iArr2, int i7) {
        return getScrollingChildHelper().c(i5, i6, iArr, iArr2, i7);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z5) {
        ArrayList<o> arrayList = this.o;
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            arrayList.get(i5).c();
        }
        super.requestDisallowInterceptTouchEvent(z5);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.t != 0 || this.f1596v) {
            this.f1595u = true;
        } else {
            super.requestLayout();
        }
    }

    public final void s(int i5, int i6, int i7, int i8, int[] iArr, int i9, int[] iArr2) {
        getScrollingChildHelper().e(i5, i6, i7, i8, iArr, i9, iArr2);
    }

    @Override // android.view.View
    public final void scrollBy(int i5, int i6) {
        l lVar = this.f1584m;
        if (lVar == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.f1596v) {
            return;
        }
        boolean zD = lVar.d();
        boolean zE = this.f1584m.e();
        if (zD || zE) {
            if (!zD) {
                i5 = 0;
            }
            if (!zE) {
                i6 = 0;
            }
            X(i5, i6, null);
        }
    }

    @Override // android.view.View
    public final void scrollTo(int i5, int i6) {
        Log.w("RecyclerView", "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    public void setAccessibilityDelegateCompat(androidx.recyclerview.widget.x xVar) {
        this.f1581k0 = xVar;
        g0.p.n(this, xVar);
    }

    public void setAdapter(d dVar) {
        setLayoutFrozen(false);
        d dVar2 = this.f1582l;
        t tVar = this.f1562a;
        if (dVar2 != null) {
            dVar2.f1603a.unregisterObserver(tVar);
            this.f1582l.getClass();
        }
        i iVar = this.I;
        if (iVar != null) {
            iVar.e();
        }
        l lVar = this.f1584m;
        r rVar = this.f1565c;
        if (lVar != null) {
            lVar.b0(rVar);
            this.f1584m.c0(rVar);
        }
        rVar.f1642a.clear();
        rVar.d();
        androidx.recyclerview.widget.a aVar = this.f1569e;
        aVar.l(aVar.f1739b);
        aVar.l(aVar.f1740c);
        d dVar3 = this.f1582l;
        this.f1582l = dVar;
        if (dVar != null) {
            dVar.f1603a.registerObserver(tVar);
        }
        d dVar4 = this.f1582l;
        rVar.f1642a.clear();
        rVar.d();
        q qVarC = rVar.c();
        if (dVar3 != null) {
            qVarC.f1637b--;
        }
        if (qVarC.f1637b == 0) {
            int i5 = 0;
            while (true) {
                SparseArray<q.a> sparseArray = qVarC.f1636a;
                if (i5 >= sparseArray.size()) {
                    break;
                }
                sparseArray.valueAt(i5).f1638a.clear();
                i5++;
            }
        }
        if (dVar4 != null) {
            qVarC.f1637b++;
        }
        this.f1568d0.f = true;
        T(false);
        requestLayout();
    }

    public void setChildDrawingOrderCallback(g gVar) {
        if (gVar == null) {
            return;
        }
        setChildrenDrawingOrderEnabled(false);
    }

    public void setHasFixedSize(boolean z5) {
        this.f1592r = z5;
    }

    @Deprecated
    public void setLayoutFrozen(boolean z5) {
        suppressLayout(z5);
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (layoutTransition != null) {
            throw new IllegalArgumentException("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
        }
        super.setLayoutTransition(null);
    }

    public void setOnFlingListener(n nVar) {
        this.R = nVar;
    }

    @Deprecated
    public void setOnScrollListener(p pVar) {
        this.f1570e0 = pVar;
    }

    public void setPreserveFocusAfterLayout(boolean z5) {
        this.W = z5;
    }

    public void setRecyclerListener(s sVar) {
    }

    public void setScrollingTouchSlop(int i5) {
        int scaledTouchSlop;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i5 == 0) {
            scaledTouchSlop = viewConfiguration.getScaledTouchSlop();
        } else if (i5 != 1) {
            Log.w("RecyclerView", "setScrollingTouchSlop(): bad argument constant " + i5 + "; using default value");
            scaledTouchSlop = viewConfiguration.getScaledTouchSlop();
        } else {
            scaledTouchSlop = viewConfiguration.getScaledPagingTouchSlop();
        }
        this.Q = scaledTouchSlop;
    }

    public void setViewCacheExtension(x xVar) {
        this.f1565c.getClass();
    }

    public final void t(int i5, int i6) {
        this.C++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i5, scrollY - i6);
        p pVar = this.f1570e0;
        if (pVar != null) {
            pVar.b(this, i5, i6);
        }
        ArrayList arrayList = this.f1571f0;
        if (arrayList != null) {
            int size = arrayList.size();
            while (true) {
                size--;
                if (size < 0) {
                    break;
                } else {
                    ((p) this.f1571f0.get(size)).b(this, i5, i6);
                }
            }
        }
        this.C--;
    }

    public final String y() {
        return " " + super.toString() + ", adapter:" + this.f1582l + ", layout:" + this.f1584m + ", context:" + getContext();
    }

    public final void z(w wVar) {
        if (getScrollState() != 2) {
            wVar.getClass();
            return;
        }
        OverScroller overScroller = this.f1563a0.f1679d;
        overScroller.getFinalX();
        overScroller.getCurrX();
        wVar.getClass();
        overScroller.getFinalY();
        overScroller.getCurrY();
    }

    public final int F(z zVar) {
        if (!((zVar.f1692j & 524) != 0) && zVar.f()) {
            androidx.recyclerview.widget.a aVar = this.f1569e;
            int i5 = zVar.f1686c;
            ArrayList<a.b> arrayList = aVar.f1739b;
            int size = arrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                a.b bVar = arrayList.get(i6);
                int i7 = bVar.f1743a;
                if (i7 != 1) {
                    if (i7 == 2) {
                        int i8 = bVar.f1744b;
                        if (i8 <= i5) {
                            int i9 = bVar.f1746d;
                            if (i8 + i9 <= i5) {
                                i5 -= i9;
                            }
                        } else {
                            continue;
                        }
                    } else if (i7 == 8) {
                        int i10 = bVar.f1744b;
                        if (i10 == i5) {
                            i5 = bVar.f1746d;
                        } else {
                            if (i10 < i5) {
                                i5--;
                            }
                            if (bVar.f1746d <= i5) {
                                i5++;
                            }
                        }
                    }
                } else if (bVar.f1744b <= i5) {
                    i5 += bVar.f1746d;
                }
            }
            return i5;
        }
        return -1;
    }

    public final long G(z zVar) {
        return this.f1582l.f1604b ? zVar.f1688e : zVar.f1686c;
    }

    public final void M() {
        int iH = this.f.h();
        for (int i5 = 0; i5 < iH; i5++) {
            ((m) this.f.g(i5).getLayoutParams()).f1634c = true;
        }
        ArrayList<z> arrayList = this.f1565c.f1644c;
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            m mVar = (m) arrayList.get(i6).f1684a.getLayoutParams();
            if (mVar != null) {
                mVar.f1634c = true;
            }
        }
    }

    public final void N(int i5, boolean z5, int i6) {
        int i7 = i5 + i6;
        int iH = this.f.h();
        for (int i8 = 0; i8 < iH; i8++) {
            z zVarI = I(this.f.g(i8));
            if (zVarI != null && !zVarI.o()) {
                int i9 = zVarI.f1686c;
                if (i9 >= i7) {
                    zVarI.l(-i6, z5);
                } else if (i9 >= i5) {
                    zVarI.b(8);
                    zVarI.l(-i6, z5);
                    zVarI.f1686c = i5 - 1;
                }
                this.f1568d0.f = true;
            }
        }
        r rVar = this.f1565c;
        ArrayList<z> arrayList = rVar.f1644c;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                requestLayout();
                return;
            }
            z zVar = arrayList.get(size);
            if (zVar != null) {
                int i10 = zVar.f1686c;
                if (i10 >= i7) {
                    zVar.l(-i6, z5);
                } else if (i10 >= i5) {
                    zVar.b(8);
                    rVar.e(size);
                }
            }
        }
    }

    public final void P(boolean z5) {
        int i5;
        int i6 = this.B - 1;
        this.B = i6;
        if (i6 < 1) {
            this.B = 0;
            if (z5) {
                int i7 = this.f1598x;
                this.f1598x = 0;
                if (i7 != 0) {
                    AccessibilityManager accessibilityManager = this.f1599y;
                    if (accessibilityManager != null && accessibilityManager.isEnabled()) {
                        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                        accessibilityEventObtain.setEventType(2048);
                        accessibilityEventObtain.setContentChangeTypes(i7);
                        sendAccessibilityEventUnchecked(accessibilityEventObtain);
                    }
                }
                ArrayList arrayList = this.f1591q0;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    z zVar = (z) arrayList.get(size);
                    if (zVar.f1684a.getParent() == this && !zVar.o() && (i5 = zVar.f1698q) != -1) {
                        WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
                        zVar.f1684a.setImportantForAccessibility(i5);
                        zVar.f1698q = -1;
                    }
                }
                arrayList.clear();
            }
        }
    }

    public final void R() {
        if (this.f1579j0 || !this.f1590q) {
            return;
        }
        WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
        postOnAnimation(this.r0);
        this.f1579j0 = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void S() {
        boolean z5;
        if (this.f1600z) {
            androidx.recyclerview.widget.a aVar = this.f1569e;
            aVar.l(aVar.f1739b);
            aVar.l(aVar.f1740c);
            if (this.A) {
                this.f1584m.S();
            }
        }
        boolean z6 = true;
        if (this.I != null && this.f1584m.u0()) {
            this.f1569e.j();
        } else {
            this.f1569e.c();
        }
        boolean z7 = this.f1573g0 || this.f1575h0;
        boolean z8 = this.f1593s && this.I != null && ((z5 = this.f1600z) || z7 || this.f1584m.f) && (!z5 || this.f1582l.f1604b);
        w wVar = this.f1568d0;
        wVar.f1672j = z8;
        if (z8 && z7 && !this.f1600z) {
            if (!(this.I != null && this.f1584m.u0())) {
            }
        } else {
            z6 = false;
        }
        wVar.f1673k = z6;
    }

    public final void T(boolean z5) {
        this.A = z5 | this.A;
        this.f1600z = true;
        int iH = this.f.h();
        for (int i5 = 0; i5 < iH; i5++) {
            z zVarI = I(this.f.g(i5));
            if (zVarI != null && !zVarI.o()) {
                zVarI.b(6);
            }
        }
        M();
        r rVar = this.f1565c;
        ArrayList<z> arrayList = rVar.f1644c;
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            z zVar = arrayList.get(i6);
            if (zVar != null) {
                zVar.b(6);
                zVar.a(null);
            }
        }
        d dVar = RecyclerView.this.f1582l;
        if (dVar == null || !dVar.f1604b) {
            rVar.d();
        }
    }

    public final void U(z zVar, i.c cVar) {
        int i5 = (zVar.f1692j & (-8193)) | 0;
        zVar.f1692j = i5;
        boolean z5 = this.f1568d0.f1670h;
        c0 c0Var = this.f1572g;
        if (z5) {
            if (((i5 & 2) != 0) && !zVar.i() && !zVar.o()) {
                c0Var.f1766b.f(G(zVar), zVar);
            }
        }
        n.h<z, c0.a> hVar = c0Var.f1765a;
        c0.a orDefault = hVar.getOrDefault(zVar, null);
        if (orDefault == null) {
            orDefault = c0.a.a();
            hVar.put(zVar, orDefault);
        }
        orDefault.f1769b = cVar;
        orDefault.f1768a |= 4;
    }

    public final void W() {
        VelocityTracker velocityTracker = this.L;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        boolean zIsFinished = false;
        d0(0);
        EdgeEffect edgeEffect = this.E;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            zIsFinished = this.E.isFinished();
        }
        EdgeEffect edgeEffect2 = this.F;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            zIsFinished |= this.F.isFinished();
        }
        EdgeEffect edgeEffect3 = this.G;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            zIsFinished |= this.G.isFinished();
        }
        EdgeEffect edgeEffect4 = this.H;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            zIsFinished |= this.H.isFinished();
        }
        if (zIsFinished) {
            WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
            postInvalidateOnAnimation();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0110  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean X(int i5, int i6, MotionEvent motionEvent) {
        int i7;
        int i8;
        int i9;
        int i10;
        boolean z5;
        EdgeEffect edgeEffect;
        float width;
        float height;
        m();
        d dVar = this.f1582l;
        int[] iArr = this.f1589p0;
        if (dVar != null) {
            iArr[0] = 0;
            iArr[1] = 0;
            Y(i5, i6, iArr);
            int i11 = iArr[0];
            int i12 = iArr[1];
            i7 = i11;
            i8 = i12;
            i9 = i5 - i11;
            i10 = i6 - i12;
        } else {
            i7 = 0;
            i8 = 0;
            i9 = 0;
            i10 = 0;
        }
        if (!this.f1586n.isEmpty()) {
            invalidate();
        }
        int[] iArr2 = this.f1589p0;
        iArr2[0] = 0;
        iArr2[1] = 0;
        s(i7, i8, i9, i10, this.n0, 0, iArr2);
        int i13 = iArr[0];
        int i14 = i9 - i13;
        int i15 = iArr[1];
        int i16 = i10 - i15;
        boolean z6 = (i13 == 0 && i15 == 0) ? false : true;
        int i17 = this.O;
        int[] iArr3 = this.n0;
        int i18 = iArr3[0];
        this.O = i17 - i18;
        int i19 = this.P;
        int i20 = iArr3[1];
        this.P = i19 - i20;
        int[] iArr4 = this.f1587o0;
        iArr4[0] = iArr4[0] + i18;
        iArr4[1] = iArr4[1] + i20;
        if (getOverScrollMode() != 2) {
            if (motionEvent != null) {
                if (!((motionEvent.getSource() & 8194) == 8194)) {
                    float x5 = motionEvent.getX();
                    float f5 = i14;
                    float y5 = motionEvent.getY();
                    float f6 = i16;
                    if (f5 < 0.0f) {
                        v();
                        edgeEffect = this.E;
                        width = (-f5) / getWidth();
                        height = 1.0f - (y5 / getHeight());
                    } else if (f5 > 0.0f) {
                        w();
                        edgeEffect = this.G;
                        width = f5 / getWidth();
                        height = y5 / getHeight();
                    } else {
                        z5 = false;
                        if (f6 >= 0.0f) {
                            x();
                            this.F.onPull((-f6) / getHeight(), x5 / getWidth());
                        } else {
                            if (f6 > 0.0f) {
                                u();
                                this.H.onPull(f6 / getHeight(), 1.0f - (x5 / getWidth()));
                            }
                            if (z5 || f5 != 0.0f || f6 != 0.0f) {
                                WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
                                postInvalidateOnAnimation();
                            }
                        }
                        z5 = true;
                        if (z5) {
                            WeakHashMap<View, g0.v> weakHashMap2 = g0.p.f3208a;
                            postInvalidateOnAnimation();
                        }
                    }
                    edgeEffect.onPull(width, height);
                    z5 = true;
                    if (f6 >= 0.0f) {
                    }
                    z5 = true;
                    if (z5) {
                    }
                }
            }
            l(i5, i6);
        }
        if (i7 != 0 || i8 != 0) {
            t(i7, i8);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
        return (!z6 && i7 == 0 && i8 == 0) ? false : true;
    }

    public final void Z(int i5) {
        v vVar;
        if (this.f1596v) {
            return;
        }
        setScrollState(0);
        y yVar = this.f1563a0;
        RecyclerView.this.removeCallbacks(yVar);
        yVar.f1679d.abortAnimation();
        l lVar = this.f1584m;
        if (lVar != null && (vVar = lVar.f1617e) != null) {
            vVar.d();
        }
        l lVar2 = this.f1584m;
        if (lVar2 == null) {
            Log.e("RecyclerView", "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            lVar2.i0(i5);
            awakenScrollBars();
        }
    }

    public final void a0(int i5, int i6, boolean z5) {
        l lVar = this.f1584m;
        if (lVar == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.f1596v) {
            return;
        }
        if (!lVar.d()) {
            i5 = 0;
        }
        if (!this.f1584m.e()) {
            i6 = 0;
        }
        if (i5 == 0 && i6 == 0) {
            return;
        }
        if (z5) {
            int i7 = i5 != 0 ? 1 : 0;
            if (i6 != 0) {
                i7 |= 2;
            }
            getScrollingChildHelper().g(i7, 1);
        }
        this.f1563a0.b(i5, i6, Integer.MIN_VALUE, null);
    }

    public final void f(z zVar) {
        View view = zVar.f1684a;
        boolean z5 = view.getParent() == this;
        this.f1565c.j(H(view));
        if (zVar.k()) {
            this.f.b(view, -1, view.getLayoutParams(), true);
            return;
        }
        androidx.recyclerview.widget.b bVar = this.f;
        if (!z5) {
            bVar.a(view, -1, true);
            return;
        }
        int iIndexOfChild = ((androidx.recyclerview.widget.v) bVar.f1751a).f1881a.indexOfChild(view);
        if (iIndexOfChild >= 0) {
            bVar.f1752b.h(iIndexOfChild);
            bVar.i(view);
        } else {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:135:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0079  */
    @Override // android.view.ViewGroup, android.view.ViewParent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View focusSearch(View view, int i5) {
        View viewN;
        int i6;
        byte b6;
        boolean z5;
        this.f1584m.getClass();
        boolean z6 = false;
        boolean z7 = (this.f1582l == null || this.f1584m == null || K() || this.f1596v) ? false : true;
        FocusFinder focusFinder = FocusFinder.getInstance();
        w wVar = this.f1568d0;
        r rVar = this.f1565c;
        if (!z7 || (i5 != 2 && i5 != 1)) {
            View viewFindNextFocus = focusFinder.findNextFocus(this, view, i5);
            if (viewFindNextFocus == null && z7) {
                m();
                if (A(view) == null) {
                    return null;
                }
                b0();
                viewN = this.f1584m.N(view, i5, rVar, wVar);
                c0(false);
            } else {
                viewN = viewFindNextFocus;
            }
        } else if (this.f1584m.e()) {
            if (focusFinder.findNextFocus(this, view, i5 == 2 ? 130 : 33) == null) {
                z5 = true;
            }
            if (!z5) {
                RecyclerView recyclerView = this.f1584m.f1614b;
                WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
                if (focusFinder.findNextFocus(this, view, !((recyclerView.getLayoutDirection() != 1) ^ (i5 != 2)) ? 66 : 17) != null) {
                }
            }
            if (z5) {
            }
            viewN = focusFinder.findNextFocus(this, view, i5);
        } else {
            z5 = false;
            if (!z5 && this.f1584m.d()) {
                RecyclerView recyclerView2 = this.f1584m.f1614b;
                WeakHashMap<View, g0.v> weakHashMap2 = g0.p.f3208a;
                z5 = focusFinder.findNextFocus(this, view, !((recyclerView2.getLayoutDirection() != 1) ^ (i5 != 2)) ? 66 : 17) != null;
            }
            if (z5) {
                m();
                if (A(view) == null) {
                    return null;
                }
                b0();
                this.f1584m.N(view, i5, rVar, wVar);
                c0(false);
            }
            viewN = focusFinder.findNextFocus(this, view, i5);
        }
        if (viewN != null && !viewN.hasFocusable()) {
            if (getFocusedChild() == null) {
                return super.focusSearch(view, i5);
            }
            V(viewN, null);
            return view;
        }
        if (viewN == null || viewN == this) {
            z6 = false;
        } else if (A(viewN) != null) {
            if (view != null && A(view) != null) {
                int width = view.getWidth();
                int height = view.getHeight();
                Rect rect = this.f1576i;
                rect.set(0, 0, width, height);
                int width2 = viewN.getWidth();
                int height2 = viewN.getHeight();
                Rect rect2 = this.f1578j;
                rect2.set(0, 0, width2, height2);
                offsetDescendantRectToMyCoords(view, rect);
                offsetDescendantRectToMyCoords(viewN, rect2);
                RecyclerView recyclerView3 = this.f1584m.f1614b;
                WeakHashMap<View, g0.v> weakHashMap3 = g0.p.f3208a;
                int i7 = recyclerView3.getLayoutDirection() == 1 ? -1 : 1;
                int i8 = rect.left;
                int i9 = rect2.left;
                if ((i8 < i9 || rect.right <= i9) && rect.right < rect2.right) {
                    i6 = 1;
                } else {
                    int i10 = rect.right;
                    int i11 = rect2.right;
                    i6 = ((i10 > i11 || i8 >= i11) && i8 > i9) ? -1 : 0;
                }
                int i12 = rect.top;
                int i13 = rect2.top;
                if ((i12 < i13 || rect.bottom <= i13) && rect.bottom < rect2.bottom) {
                    b6 = 1;
                } else {
                    int i14 = rect.bottom;
                    int i15 = rect2.bottom;
                    b6 = ((i14 > i15 || i12 >= i15) && i12 > i13) ? (byte) -1 : (byte) 0;
                }
                if (i5 != 1) {
                    if (i5 != 2) {
                        if (i5 != 17) {
                            if (i5 != 33) {
                                if (i5 != 66) {
                                    if (i5 != 130) {
                                        throw new IllegalArgumentException("Invalid direction: " + i5 + y());
                                    }
                                    if (b6 > 0) {
                                    }
                                } else if (i6 > 0) {
                                }
                            } else if (b6 < 0) {
                            }
                        } else if (i6 < 0) {
                        }
                    } else if (b6 > 0 || (b6 == 0 && i6 * i7 >= 0)) {
                    }
                } else if (b6 < 0 || (b6 == 0 && i6 * i7 <= 0)) {
                }
            }
            z6 = true;
        }
        return z6 ? viewN : super.focusSearch(view, i5);
    }

    public final void k() {
        int iH = this.f.h();
        for (int i5 = 0; i5 < iH; i5++) {
            z zVarI = I(this.f.g(i5));
            if (!zVarI.o()) {
                zVarI.f1687d = -1;
                zVarI.f1689g = -1;
            }
        }
        r rVar = this.f1565c;
        ArrayList<z> arrayList = rVar.f1644c;
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            z zVar = arrayList.get(i6);
            zVar.f1687d = -1;
            zVar.f1689g = -1;
        }
        ArrayList<z> arrayList2 = rVar.f1642a;
        int size2 = arrayList2.size();
        for (int i7 = 0; i7 < size2; i7++) {
            z zVar2 = arrayList2.get(i7);
            zVar2.f1687d = -1;
            zVar2.f1689g = -1;
        }
        ArrayList<z> arrayList3 = rVar.f1643b;
        if (arrayList3 != null) {
            int size3 = arrayList3.size();
            for (int i8 = 0; i8 < size3; i8++) {
                z zVar3 = rVar.f1643b.get(i8);
                zVar3.f1687d = -1;
                zVar3.f1689g = -1;
            }
        }
    }

    public final void l(int i5, int i6) {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.E;
        if (edgeEffect == null || edgeEffect.isFinished() || i5 <= 0) {
            zIsFinished = false;
        } else {
            this.E.onRelease();
            zIsFinished = this.E.isFinished();
        }
        EdgeEffect edgeEffect2 = this.G;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i5 < 0) {
            this.G.onRelease();
            zIsFinished |= this.G.isFinished();
        }
        EdgeEffect edgeEffect3 = this.F;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i6 > 0) {
            this.F.onRelease();
            zIsFinished |= this.F.isFinished();
        }
        EdgeEffect edgeEffect4 = this.H;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i6 < 0) {
            this.H.onRelease();
            zIsFinished |= this.H.isFinished();
        }
        if (zIsFinished) {
            WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
            postInvalidateOnAnimation();
        }
    }

    public final void m() {
        if (!this.f1593s || this.f1600z) {
            int i5 = c0.b.f1960a;
            Trace.beginSection("RV FullInvalidate");
            o();
            Trace.endSection();
            return;
        }
        if (this.f1569e.g()) {
            this.f1569e.getClass();
            if (this.f1569e.g()) {
                int i6 = c0.b.f1960a;
                Trace.beginSection("RV FullInvalidate");
                o();
                Trace.endSection();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x03a4  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x040a  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x044e  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01b1  */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [androidx.recyclerview.widget.RecyclerView$z] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v31 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o() {
        boolean z5;
        ArrayList<z> arrayList;
        l lVar;
        int[] iArr;
        int i5;
        int i6;
        ?? r9;
        z zVarE;
        View viewFindViewById;
        boolean z6;
        n.h<z, c0.a> hVar;
        i.c cVar;
        boolean zG;
        boolean zG2;
        int i7;
        int i8;
        i.c cVar2;
        boolean zG3;
        String str;
        if (this.f1582l == null) {
            str = "No adapter attached; skipping layout";
        } else {
            if (this.f1584m != null) {
                w wVar = this.f1568d0;
                wVar.f1671i = false;
                int i9 = 1;
                if (wVar.f1667d != 1) {
                    androidx.recyclerview.widget.a aVar = this.f1569e;
                    if (!((aVar.f1740c.isEmpty() || aVar.f1739b.isEmpty()) ? false : true) && this.f1584m.f1625n == getWidth() && this.f1584m.o == getHeight()) {
                        this.f1584m.k0(this);
                    }
                    int i10 = 4;
                    wVar.a(4);
                    b0();
                    O();
                    wVar.f1667d = 1;
                    z5 = wVar.f1672j;
                    View view = null;
                    Long l5 = null;
                    r rVar = this.f1565c;
                    c0 c0Var = this.f1572g;
                    if (z5) {
                        int iE = this.f.e() - 1;
                        while (iE >= 0) {
                            z zVarI = I(this.f.d(iE));
                            if (!zVarI.o()) {
                                long jG = G(zVarI);
                                this.I.getClass();
                                i.c cVar3 = new i.c();
                                cVar3.a(zVarI);
                                z zVar = (z) c0Var.f1766b.e(jG, l5);
                                n.h<z, c0.a> hVar2 = c0Var.f1765a;
                                if (zVar == null || zVar.o()) {
                                    c0.a orDefault = hVar2.getOrDefault(zVarI, null);
                                    if (orDefault == null) {
                                        orDefault = c0.a.a();
                                        hVar2.put(zVarI, orDefault);
                                    }
                                    orDefault.f1770c = cVar3;
                                    orDefault.f1768a |= 8;
                                } else {
                                    c0.a orDefault2 = hVar2.getOrDefault(zVar, l5);
                                    boolean z7 = (orDefault2 == null || (orDefault2.f1768a & i9) == 0) ? false : true;
                                    c0.a orDefault3 = hVar2.getOrDefault(zVarI, l5);
                                    boolean z8 = (orDefault3 == null || (i9 & orDefault3.f1768a) == 0) ? false : true;
                                    if (!z7 || zVar != zVarI) {
                                        i.c cVarA = c0Var.a(zVar, i10);
                                        c0.a orDefault4 = hVar2.getOrDefault(zVarI, null);
                                        if (orDefault4 == null) {
                                            orDefault4 = c0.a.a();
                                            hVar2.put(zVarI, orDefault4);
                                        }
                                        orDefault4.f1770c = cVar3;
                                        orDefault4.f1768a |= 8;
                                        i.c cVarA2 = c0Var.a(zVarI, 8);
                                        if (cVarA == null) {
                                            int iE2 = this.f.e();
                                            for (int i11 = 0; i11 < iE2; i11++) {
                                                z zVarI2 = I(this.f.d(i11));
                                                if (zVarI2 != zVarI && G(zVarI2) == jG) {
                                                    d dVar = this.f1582l;
                                                    if (dVar == null || !dVar.f1604b) {
                                                        throw new IllegalStateException("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:" + zVarI2 + " \n View Holder 2:" + zVarI + y());
                                                    }
                                                    throw new IllegalStateException("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:" + zVarI2 + " \n View Holder 2:" + zVarI + y());
                                                }
                                            }
                                            Log.e("RecyclerView", "Problem while matching changed view holders with the newones. The pre-layout information for the change holder " + zVar + " cannot be found but it is necessary for " + zVarI + y());
                                        } else {
                                            zVar.n(false);
                                            if (z7) {
                                                f(zVar);
                                            }
                                            if (zVar != zVarI) {
                                                if (z8) {
                                                    f(zVarI);
                                                }
                                                zVar.f1690h = zVarI;
                                                f(zVar);
                                                rVar.j(zVar);
                                                zVarI.n(false);
                                                zVarI.f1691i = zVar;
                                            }
                                            if (this.I.a(zVar, zVarI, cVarA, cVarA2)) {
                                                R();
                                            }
                                        }
                                    }
                                }
                            }
                            iE--;
                            i10 = 4;
                            i9 = 1;
                            l5 = null;
                        }
                        n.h<z, c0.a> hVar3 = c0Var.f1765a;
                        int i12 = hVar3.f3928d - 1;
                        while (i12 >= 0) {
                            z zVarH = hVar3.h(i12);
                            c0.a aVarI = hVar3.i(i12);
                            int i13 = aVarI.f1768a;
                            int i14 = i13 & 3;
                            c cVar4 = this.f1594s0;
                            if (i14 != 3) {
                                if ((i13 & 1) != 0) {
                                    cVar = aVarI.f1769b;
                                    cVar2 = cVar != null ? aVarI.f1770c : null;
                                    RecyclerView recyclerView = RecyclerView.this;
                                    recyclerView.f1584m.d0(zVarH.f1684a, recyclerView.f1565c);
                                    hVar = hVar3;
                                } else {
                                    if ((i13 & 14) == 14) {
                                        hVar = hVar3;
                                    } else if ((i13 & 12) == 12) {
                                        i.c cVar5 = aVarI.f1769b;
                                        i.c cVar6 = aVarI.f1770c;
                                        cVar4.getClass();
                                        zVarH.n(false);
                                        RecyclerView recyclerView2 = RecyclerView.this;
                                        if (recyclerView2.f1600z) {
                                            if (recyclerView2.I.a(zVarH, zVarH, cVar5, cVar6)) {
                                                recyclerView2.R();
                                            }
                                            hVar = hVar3;
                                        } else {
                                            androidx.recyclerview.widget.z zVar2 = (androidx.recyclerview.widget.z) recyclerView2.I;
                                            zVar2.getClass();
                                            int i15 = cVar5.f1610a;
                                            int i16 = cVar6.f1610a;
                                            if (i15 == i16 && cVar5.f1611b == cVar6.f1611b) {
                                                zVar2.c(zVarH);
                                                zG = false;
                                            } else {
                                                zG = zVar2.g(zVarH, i15, cVar5.f1611b, i16, cVar6.f1611b);
                                            }
                                            if (zG) {
                                            }
                                            hVar = hVar3;
                                        }
                                    } else if ((i13 & 4) != 0) {
                                        cVar = aVarI.f1769b;
                                    } else {
                                        hVar = hVar3;
                                        if ((i13 & 8) != 0) {
                                        }
                                    }
                                    i.c cVar7 = aVarI.f1769b;
                                    i.c cVar8 = aVarI.f1770c;
                                    RecyclerView recyclerView3 = RecyclerView.this;
                                    recyclerView3.getClass();
                                    zVarH.n(false);
                                    androidx.recyclerview.widget.z zVar3 = (androidx.recyclerview.widget.z) recyclerView3.I;
                                    zVar3.getClass();
                                    if (cVar7 == null || ((i7 = cVar7.f1610a) == (i8 = cVar8.f1610a) && cVar7.f1611b == cVar8.f1611b)) {
                                        androidx.recyclerview.widget.k kVar = (androidx.recyclerview.widget.k) zVar3;
                                        kVar.l(zVarH);
                                        zVarH.f1684a.setAlpha(0.0f);
                                        kVar.f1798i.add(zVarH);
                                        zG2 = true;
                                    } else {
                                        zG2 = zVar3.g(zVarH, i7, cVar7.f1611b, i8, cVar8.f1611b);
                                    }
                                    if (zG2) {
                                        recyclerView3.R();
                                    }
                                }
                                RecyclerView recyclerView4 = RecyclerView.this;
                                recyclerView4.f1565c.j(zVarH);
                                recyclerView4.f(zVarH);
                                zVarH.n(false);
                                androidx.recyclerview.widget.z zVar4 = (androidx.recyclerview.widget.z) recyclerView4.I;
                                zVar4.getClass();
                                int i17 = cVar.f1610a;
                                int i18 = cVar.f1611b;
                                View view2 = zVarH.f1684a;
                                int left = cVar2 == null ? view2.getLeft() : cVar2.f1610a;
                                int top = cVar2 == null ? view2.getTop() : cVar2.f1611b;
                                if (zVarH.i() || (i17 == left && i18 == top)) {
                                    hVar = hVar3;
                                    androidx.recyclerview.widget.k kVar2 = (androidx.recyclerview.widget.k) zVar4;
                                    kVar2.l(zVarH);
                                    kVar2.f1797h.add(zVarH);
                                    zG3 = true;
                                } else {
                                    hVar = hVar3;
                                    view2.layout(left, top, view2.getWidth() + left, view2.getHeight() + top);
                                    zG3 = zVar4.g(zVarH, i17, i18, left, top);
                                }
                                if (zG3) {
                                    recyclerView4.R();
                                }
                            } else {
                                RecyclerView recyclerView5 = RecyclerView.this;
                                recyclerView5.f1584m.d0(zVarH.f1684a, recyclerView5.f1565c);
                                hVar = hVar3;
                            }
                            aVarI.f1768a = 0;
                            aVarI.f1769b = null;
                            aVarI.f1770c = null;
                            c0.a.f1767d.a(aVarI);
                            i12--;
                            hVar3 = hVar;
                        }
                        view = null;
                    }
                    this.f1584m.c0(rVar);
                    wVar.f1665b = wVar.f1668e;
                    this.f1600z = false;
                    this.A = false;
                    wVar.f1672j = false;
                    wVar.f1673k = false;
                    this.f1584m.f = false;
                    arrayList = rVar.f1643b;
                    if (arrayList != null) {
                        arrayList.clear();
                    }
                    lVar = this.f1584m;
                    if (lVar.f1622k) {
                        lVar.f1621j = 0;
                        lVar.f1622k = false;
                        rVar.k();
                    }
                    this.f1584m.X(wVar);
                    P(true);
                    c0(false);
                    c0Var.f1765a.clear();
                    c0Var.f1766b.b();
                    iArr = this.f1583l0;
                    i5 = iArr[0];
                    i6 = iArr[1];
                    C(iArr);
                    if (iArr[0] == i5 || iArr[1] != i6) {
                        t(0, 0);
                    }
                    if (this.W && this.f1582l != null && hasFocus() && getDescendantFocusability() != 393216 && (getDescendantFocusability() != 131072 || !isFocused())) {
                        if (isFocused()) {
                            if (this.f.j(getFocusedChild())) {
                                long j5 = wVar.f1675m;
                                if (j5 != -1 && (z6 = this.f1582l.f1604b) && z6) {
                                    int iH = this.f.h();
                                    int i19 = 0;
                                    r9 = view;
                                    while (true) {
                                        if (i19 >= iH) {
                                            break;
                                        }
                                        z zVarI3 = I(this.f.g(i19));
                                        if (zVarI3 != null && !zVarI3.i() && zVarI3.f1688e == j5) {
                                            if (!this.f.j(zVarI3.f1684a)) {
                                                r9 = zVarI3;
                                                break;
                                            }
                                            r9 = zVarI3;
                                        }
                                        i19++;
                                        r9 = r9;
                                    }
                                } else {
                                    r9 = view;
                                }
                                if (r9 != 0) {
                                    androidx.recyclerview.widget.b bVar = this.f;
                                    View view3 = r9.f1684a;
                                    if (bVar.j(view3) || !view3.hasFocusable()) {
                                        if (this.f.e() > 0) {
                                            int i20 = wVar.f1674l;
                                            if (i20 == -1) {
                                                i20 = 0;
                                            }
                                            int iB = wVar.b();
                                            for (int i21 = i20; i21 < iB; i21++) {
                                                z zVarE2 = E(i21);
                                                if (zVarE2 == null) {
                                                    break;
                                                }
                                                View view4 = zVarE2.f1684a;
                                                if (view4.hasFocusable()) {
                                                    view = view4;
                                                    break;
                                                }
                                            }
                                            int iMin = Math.min(iB, i20);
                                            do {
                                                iMin--;
                                                if (iMin < 0 || (zVarE = E(iMin)) == null) {
                                                    break;
                                                } else {
                                                    view3 = zVarE.f1684a;
                                                }
                                            } while (!view3.hasFocusable());
                                            view = view3;
                                        }
                                        if (view != null) {
                                            int i22 = wVar.f1676n;
                                            if (i22 != -1 && (viewFindViewById = view.findViewById(i22)) != null && viewFindViewById.isFocusable()) {
                                                view = viewFindViewById;
                                            }
                                            view.requestFocus();
                                        }
                                    } else {
                                        view = view3;
                                        if (view != null) {
                                        }
                                    }
                                }
                            }
                        }
                    }
                    wVar.f1675m = -1L;
                    wVar.f1674l = -1;
                    wVar.f1676n = -1;
                    return;
                }
                p();
                this.f1584m.k0(this);
                q();
                int i102 = 4;
                wVar.a(4);
                b0();
                O();
                wVar.f1667d = 1;
                z5 = wVar.f1672j;
                View view5 = null;
                Long l52 = null;
                r rVar2 = this.f1565c;
                c0 c0Var2 = this.f1572g;
                if (z5) {
                }
                this.f1584m.c0(rVar2);
                wVar.f1665b = wVar.f1668e;
                this.f1600z = false;
                this.A = false;
                wVar.f1672j = false;
                wVar.f1673k = false;
                this.f1584m.f = false;
                arrayList = rVar2.f1643b;
                if (arrayList != null) {
                }
                lVar = this.f1584m;
                if (lVar.f1622k) {
                }
                this.f1584m.X(wVar);
                P(true);
                c0(false);
                c0Var2.f1765a.clear();
                c0Var2.f1766b.b();
                iArr = this.f1583l0;
                i5 = iArr[0];
                i6 = iArr[1];
                C(iArr);
                if (iArr[0] == i5 || iArr[1] != i6) {
                }
                if (this.W) {
                    if (isFocused()) {
                    }
                }
                wVar.f1675m = -1L;
                wVar.f1674l = -1;
                wVar.f1676n = -1;
                return;
            }
            str = "No layout manager attached; skipping layout";
        }
        Log.e("RecyclerView", str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z5;
        if (this.f1596v) {
            return false;
        }
        this.f1588p = null;
        if (B(motionEvent)) {
            W();
            setScrollState(0);
            return true;
        }
        l lVar = this.f1584m;
        if (lVar == null) {
            return false;
        }
        boolean zD = lVar.d();
        boolean zE = this.f1584m.e();
        if (this.L == null) {
            this.L = VelocityTracker.obtain();
        }
        this.L.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            if (this.f1597w) {
                this.f1597w = false;
            }
            this.K = motionEvent.getPointerId(0);
            int x5 = (int) (motionEvent.getX() + 0.5f);
            this.O = x5;
            this.M = x5;
            int y5 = (int) (motionEvent.getY() + 0.5f);
            this.P = y5;
            this.N = y5;
            if (this.J == 2) {
                getParent().requestDisallowInterceptTouchEvent(true);
                setScrollState(1);
                d0(1);
            }
            int[] iArr = this.f1587o0;
            iArr[1] = 0;
            iArr[0] = 0;
            int i5 = zD;
            if (zE) {
                i5 = (zD ? 1 : 0) | 2;
            }
            getScrollingChildHelper().g(i5, 0);
        } else if (actionMasked == 1) {
            this.L.clear();
            d0(0);
        } else if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.K);
            if (iFindPointerIndex < 0) {
                Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.K + " not found. Did any MotionEvents get skipped?");
                return false;
            }
            int x6 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
            int y6 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
            if (this.J != 1) {
                int i6 = x6 - this.M;
                int i7 = y6 - this.N;
                if (!zD || Math.abs(i6) <= this.Q) {
                    z5 = false;
                } else {
                    this.O = x6;
                    z5 = true;
                }
                if (zE && Math.abs(i7) > this.Q) {
                    this.P = y6;
                    z5 = true;
                }
                if (z5) {
                    setScrollState(1);
                }
            }
        } else if (actionMasked == 3) {
            W();
            setScrollState(0);
        } else if (actionMasked == 5) {
            this.K = motionEvent.getPointerId(actionIndex);
            int x7 = (int) (motionEvent.getX(actionIndex) + 0.5f);
            this.O = x7;
            this.M = x7;
            int y7 = (int) (motionEvent.getY(actionIndex) + 0.5f);
            this.P = y7;
            this.N = y7;
        } else if (actionMasked == 6) {
            Q(motionEvent);
        }
        return this.J == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z5, int i5, int i6, int i7, int i8) {
        int i9 = c0.b.f1960a;
        Trace.beginSection("RV OnLayout");
        o();
        Trace.endSection();
        this.f1593s = true;
    }

    @Override // android.view.View
    public final void onMeasure(int i5, int i6) {
        l lVar = this.f1584m;
        if (lVar == null) {
            n(i5, i6);
            return;
        }
        boolean zH = lVar.H();
        boolean z5 = false;
        w wVar = this.f1568d0;
        if (!zH) {
            if (this.f1592r) {
                this.f1584m.f1614b.n(i5, i6);
                return;
            }
            if (wVar.f1673k) {
                setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
                return;
            }
            d dVar = this.f1582l;
            if (dVar != null) {
                wVar.f1668e = dVar.a();
            } else {
                wVar.f1668e = 0;
            }
            b0();
            this.f1584m.f1614b.n(i5, i6);
            c0(false);
            wVar.f1669g = false;
            return;
        }
        int mode = View.MeasureSpec.getMode(i5);
        int mode2 = View.MeasureSpec.getMode(i6);
        this.f1584m.f1614b.n(i5, i6);
        if (mode == 1073741824 && mode2 == 1073741824) {
            z5 = true;
        }
        if (z5 || this.f1582l == null) {
            return;
        }
        if (wVar.f1667d == 1) {
            p();
        }
        this.f1584m.l0(i5, i6);
        wVar.f1671i = true;
        q();
        this.f1584m.n0(i5, i6);
        if (this.f1584m.q0()) {
            this.f1584m.l0(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
            wVar.f1671i = true;
            q();
            this.f1584m.n0(i5, i6);
        }
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof u)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        u uVar = (u) parcelable;
        this.f1567d = uVar;
        super.onRestoreInstanceState(uVar.f3800a);
        l lVar = this.f1584m;
        if (lVar == null || (parcelable2 = this.f1567d.f1650d) == null) {
            return;
        }
        lVar.Y(parcelable2);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        u uVar = new u(super.onSaveInstanceState());
        u uVar2 = this.f1567d;
        if (uVar2 != null) {
            uVar.f1650d = uVar2.f1650d;
        } else {
            l lVar = this.f1584m;
            uVar.f1650d = lVar != null ? lVar.Z() : null;
        }
        return uVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:156:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x03e4  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x03ec  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00fa A[PHI: r0
  0x00fa: PHI (r0v69 int) = (r0v56 int), (r0v73 int) binds: [B:50:0x00e5, B:55:0x00f6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r7v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v6 */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zB;
        RecyclerView recyclerView;
        MotionEvent motionEvent2;
        boolean z5;
        MotionEvent motionEvent3;
        boolean z6;
        int minFlingVelocity;
        boolean z7;
        int iD;
        PointF pointFA;
        boolean z8 = false;
        if (this.f1596v || this.f1597w) {
            return false;
        }
        o oVar = this.f1588p;
        if (oVar == null) {
            zB = motionEvent.getAction() == 0 ? false : B(motionEvent);
        } else {
            oVar.a(motionEvent);
            int action = motionEvent.getAction();
            if (action == 3 || action == 1) {
                this.f1588p = null;
            }
            zB = true;
        }
        if (zB) {
            W();
            setScrollState(0);
            return true;
        }
        l lVar = this.f1584m;
        if (lVar == null) {
            return false;
        }
        boolean zD = lVar.d();
        boolean zE = this.f1584m.e();
        if (this.L == null) {
            this.L = VelocityTracker.obtain();
        }
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        int[] iArr = this.f1587o0;
        if (actionMasked == 0) {
            iArr[1] = 0;
            iArr[0] = 0;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.offsetLocation(iArr[0], iArr[1]);
        if (actionMasked == 0) {
            recyclerView = this;
            motionEvent2 = motionEventObtain;
            recyclerView.K = motionEvent.getPointerId(0);
            int x5 = (int) (motionEvent.getX() + 0.5f);
            recyclerView.O = x5;
            recyclerView.M = x5;
            int y5 = (int) (motionEvent.getY() + 0.5f);
            recyclerView.P = y5;
            recyclerView.N = y5;
            int i5 = zD;
            if (zE) {
                i5 = (zD ? 1 : 0) | 2;
            }
            getScrollingChildHelper().g(i5, 0);
        } else {
            if (actionMasked == 1) {
                this.L.addMovement(motionEventObtain);
                VelocityTracker velocityTracker = this.L;
                int i6 = this.T;
                velocityTracker.computeCurrentVelocity(1000, i6);
                float f5 = zD ? -this.L.getXVelocity(this.K) : 0.0f;
                float f6 = zE ? -this.L.getYVelocity(this.K) : 0.0f;
                if (f5 != 0.0f || f6 != 0.0f) {
                    int i7 = (int) f5;
                    int i8 = (int) f6;
                    l lVar2 = this.f1584m;
                    if (lVar2 != null) {
                        if (!this.f1596v) {
                            int iD2 = lVar2.d();
                            boolean zE2 = this.f1584m.e();
                            int i9 = this.S;
                            if (iD2 == 0 || Math.abs(i7) < i9) {
                                i7 = 0;
                            }
                            if (!zE2 || Math.abs(i8) < i9) {
                                i8 = 0;
                            }
                            if (i7 != 0 || i8 != 0) {
                                float f7 = i7;
                                float f8 = i8;
                                if (dispatchNestedPreFling(f7, f8)) {
                                    recyclerView = this;
                                    motionEvent2 = motionEventObtain;
                                } else {
                                    boolean z9 = iD2 != 0 || zE2;
                                    dispatchNestedFling(f7, f8, z9);
                                    n nVar = this.R;
                                    if (nVar != null) {
                                        a0 a0Var = (a0) nVar;
                                        l layoutManager = a0Var.f1747a.getLayoutManager();
                                        if (layoutManager == 0 || a0Var.f1747a.getAdapter() == null || (Math.abs(i8) <= (minFlingVelocity = a0Var.f1747a.getMinFlingVelocity()) && Math.abs(i7) <= minFlingVelocity)) {
                                            motionEvent2 = motionEventObtain;
                                        } else {
                                            boolean z10 = layoutManager instanceof v.b;
                                            if (z10) {
                                                androidx.recyclerview.widget.u uVar = (androidx.recyclerview.widget.u) a0Var;
                                                androidx.recyclerview.widget.t tVar = !z10 ? null : new androidx.recyclerview.widget.t(uVar, uVar.f1747a.getContext());
                                                if (tVar != null) {
                                                    RecyclerView recyclerView2 = layoutManager.f1614b;
                                                    d adapter = recyclerView2 != null ? recyclerView2.getAdapter() : null;
                                                    int iA = adapter != null ? adapter.a() : 0;
                                                    if (iA != 0) {
                                                        androidx.recyclerview.widget.s sVarE = layoutManager.e() ? uVar.e(layoutManager) : layoutManager.d() ? uVar.d(layoutManager) : null;
                                                        if (sVarE == null) {
                                                            motionEvent2 = motionEventObtain;
                                                        } else {
                                                            int iV = layoutManager.v();
                                                            motionEvent2 = motionEventObtain;
                                                            int i10 = 0;
                                                            int i11 = Integer.MIN_VALUE;
                                                            int i12 = Integer.MAX_VALUE;
                                                            View view = null;
                                                            View view2 = null;
                                                            while (i10 < iV) {
                                                                int i13 = iV;
                                                                View viewU = layoutManager.u(i10);
                                                                if (viewU != null) {
                                                                    int iC = androidx.recyclerview.widget.u.c(viewU, sVarE);
                                                                    if (iC <= 0 && iC > i11) {
                                                                        view2 = viewU;
                                                                        i11 = iC;
                                                                    }
                                                                    if (iC >= 0 && iC < i12) {
                                                                        view = viewU;
                                                                        i12 = iC;
                                                                    }
                                                                }
                                                                i10++;
                                                                iV = i13;
                                                            }
                                                            boolean z11 = !layoutManager.d() ? i8 <= 0 : i7 <= 0;
                                                            if (z11 && view != null) {
                                                                iD = l.D(view);
                                                            } else if (z11 || view2 == null) {
                                                                if (z11) {
                                                                    view = view2;
                                                                }
                                                                if (view != null) {
                                                                    int iD3 = l.D(view);
                                                                    RecyclerView recyclerView3 = layoutManager.f1614b;
                                                                    d adapter2 = recyclerView3 != null ? recyclerView3.getAdapter() : null;
                                                                    iD = ((z10 && (pointFA = ((v.b) layoutManager).a((adapter2 != null ? adapter2.a() : 0) - 1)) != null && ((pointFA.x > 0.0f ? 1 : (pointFA.x == 0.0f ? 0 : -1)) < 0 || (pointFA.y > 0.0f ? 1 : (pointFA.y == 0.0f ? 0 : -1)) < 0)) == z11 ? -1 : 1) + iD3;
                                                                    if (iD < 0 || iD >= iA) {
                                                                    }
                                                                }
                                                            } else {
                                                                iD = l.D(view2);
                                                            }
                                                            if (iD == -1) {
                                                                tVar.f1651a = iD;
                                                                layoutManager.t0(tVar);
                                                                z7 = true;
                                                            }
                                                            if (z7) {
                                                            }
                                                            if (z6) {
                                                            }
                                                        }
                                                        iD = -1;
                                                        if (iD == -1) {
                                                        }
                                                        if (z7) {
                                                        }
                                                        if (z6) {
                                                        }
                                                    }
                                                }
                                                z7 = false;
                                                if (z7) {
                                                }
                                                if (z6) {
                                                }
                                            } else {
                                                motionEvent2 = motionEventObtain;
                                                z7 = false;
                                                z6 = z7 ? false : true;
                                                if (z6) {
                                                    z8 = true;
                                                    recyclerView = this;
                                                }
                                            }
                                        }
                                        if (z6) {
                                        }
                                    } else {
                                        motionEvent2 = motionEventObtain;
                                    }
                                    if (z9) {
                                        if (zE2) {
                                            iD2 = (iD2 == true ? 1 : 0) | 2;
                                        }
                                        getScrollingChildHelper().g(iD2, 1);
                                        int i14 = -i6;
                                        int iMax = Math.max(i14, Math.min(i7, i6));
                                        int iMax2 = Math.max(i14, Math.min(i8, i6));
                                        recyclerView = this;
                                        y yVar = recyclerView.f1563a0;
                                        RecyclerView recyclerView4 = RecyclerView.this;
                                        recyclerView4.setScrollState(2);
                                        yVar.f1678c = 0;
                                        yVar.f1677a = 0;
                                        Interpolator interpolator = yVar.f1680e;
                                        b bVar = x0;
                                        if (interpolator != bVar) {
                                            yVar.f1680e = bVar;
                                            yVar.f1679d = new OverScroller(recyclerView4.getContext(), bVar);
                                        }
                                        yVar.f1679d.fling(0, 0, iMax, iMax2, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
                                        yVar.a();
                                        z8 = true;
                                    } else {
                                        recyclerView = this;
                                    }
                                }
                                z8 = false;
                            }
                            if (!z8) {
                            }
                            W();
                            z5 = true;
                        }
                        if (z5) {
                        }
                        motionEvent3.recycle();
                        return true;
                    }
                    Log.e("RecyclerView", "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
                    recyclerView = this;
                    motionEvent2 = motionEventObtain;
                    if (!z8) {
                    }
                    W();
                    z5 = true;
                    if (z5) {
                    }
                    motionEvent3.recycle();
                    return true;
                }
                recyclerView = this;
                motionEvent2 = motionEventObtain;
                recyclerView.setScrollState(0);
                W();
                z5 = true;
                if (z5) {
                }
                motionEvent3.recycle();
                return true;
            }
            if (actionMasked == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.K);
                if (iFindPointerIndex < 0) {
                    Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.K + " not found. Did any MotionEvents get skipped?");
                    return false;
                }
                int x6 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
                int y6 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
                int iMax3 = this.O - x6;
                int iMax4 = this.P - y6;
                if (this.J != 1) {
                    if (zD) {
                        int i15 = this.Q;
                        iMax3 = iMax3 > 0 ? Math.max(0, iMax3 - i15) : Math.min(0, iMax3 + i15);
                        boolean z12 = iMax3 != 0;
                        if (zE) {
                            int i16 = this.Q;
                            iMax4 = iMax4 > 0 ? Math.max(0, iMax4 - i16) : Math.min(0, iMax4 + i16);
                            if (iMax4 != 0) {
                                z12 = true;
                            }
                        }
                        if (z12) {
                            setScrollState(1);
                        }
                    }
                    if (z5) {
                        motionEvent3 = motionEvent2;
                    } else {
                        motionEvent3 = motionEvent2;
                        recyclerView.L.addMovement(motionEvent3);
                    }
                    motionEvent3.recycle();
                    return true;
                }
                int i17 = iMax3;
                int i18 = iMax4;
                if (this.J == 1) {
                    int[] iArr2 = this.f1589p0;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    boolean zR = r(zD ? i17 : 0, zE ? i18 : 0, iArr2, this.n0, 0);
                    int[] iArr3 = this.n0;
                    if (zR) {
                        i17 -= iArr2[0];
                        i18 -= iArr2[1];
                        iArr[0] = iArr[0] + iArr3[0];
                        iArr[1] = iArr[1] + iArr3[1];
                        getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    int i19 = i17;
                    int i20 = i18;
                    this.O = x6 - iArr3[0];
                    this.P = y6 - iArr3[1];
                    if (X(zD ? i19 : 0, zE ? i20 : 0, motionEvent)) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    androidx.recyclerview.widget.m mVar = this.f1564b0;
                    if (mVar != null && (i19 != 0 || i20 != 0)) {
                        mVar.a(this, i19, i20);
                    }
                }
            } else if (actionMasked == 3) {
                W();
                setScrollState(0);
            } else if (actionMasked == 5) {
                this.K = motionEvent.getPointerId(actionIndex);
                int x7 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                this.O = x7;
                this.M = x7;
                int y7 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                this.P = y7;
                this.N = y7;
            } else if (actionMasked == 6) {
                Q(motionEvent);
            }
            recyclerView = this;
            motionEvent2 = motionEventObtain;
        }
        z5 = false;
        if (z5) {
        }
        motionEvent3.recycle();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void p() {
        int iF;
        int id;
        View viewA;
        w wVar = this.f1568d0;
        wVar.a(1);
        z(wVar);
        wVar.f1671i = false;
        b0();
        c0 c0Var = this.f1572g;
        c0Var.f1765a.clear();
        c0Var.f1766b.b();
        O();
        S();
        View focusedChild = (this.W && hasFocus() && this.f1582l != null) ? getFocusedChild() : null;
        z zVarH = (focusedChild == null || (viewA = A(focusedChild)) == null) ? null : H(viewA);
        if (zVarH == null) {
            wVar.f1675m = -1L;
            wVar.f1674l = -1;
            wVar.f1676n = -1;
        } else {
            wVar.f1675m = this.f1582l.f1604b ? zVarH.f1688e : -1L;
            if (!this.f1600z) {
                if (zVarH.i()) {
                    iF = zVarH.f1687d;
                } else {
                    RecyclerView recyclerView = zVarH.f1699r;
                    iF = recyclerView == null ? -1 : recyclerView.F(zVarH);
                }
                wVar.f1674l = iF;
                View focusedChild2 = zVarH.f1684a;
                loop3: while (true) {
                    id = focusedChild2.getId();
                    while (!focusedChild2.isFocused() && (focusedChild2 instanceof ViewGroup) && focusedChild2.hasFocus()) {
                        focusedChild2 = ((ViewGroup) focusedChild2).getFocusedChild();
                        if (focusedChild2.getId() != -1) {
                            break;
                        }
                    }
                }
                wVar.f1676n = id;
            }
        }
        wVar.f1670h = wVar.f1672j && this.f1575h0;
        this.f1575h0 = false;
        this.f1573g0 = false;
        wVar.f1669g = wVar.f1673k;
        wVar.f1668e = this.f1582l.a();
        C(this.f1583l0);
        boolean z5 = wVar.f1672j;
        n.h<z, c0.a> hVar = c0Var.f1765a;
        if (z5) {
            int iE = this.f.e();
            for (int i5 = 0; i5 < iE; i5++) {
                z zVarI = I(this.f.d(i5));
                if (!zVarI.o() && (!zVarI.g() || this.f1582l.f1604b)) {
                    i iVar = this.I;
                    i.b(zVarI);
                    zVarI.d();
                    iVar.getClass();
                    i.c cVar = new i.c();
                    cVar.a(zVarI);
                    c0.a orDefault = hVar.getOrDefault(zVarI, null);
                    if (orDefault == null) {
                        orDefault = c0.a.a();
                        hVar.put(zVarI, orDefault);
                    }
                    orDefault.f1769b = cVar;
                    orDefault.f1768a |= 4;
                    if (wVar.f1670h) {
                        if (((zVarI.f1692j & 2) != 0) && !zVarI.i() && !zVarI.o() && !zVarI.g()) {
                            c0Var.f1766b.f(G(zVarI), zVarI);
                        }
                    }
                }
            }
        }
        if (wVar.f1673k) {
            int iH = this.f.h();
            for (int i6 = 0; i6 < iH; i6++) {
                z zVarI2 = I(this.f.g(i6));
                if (!zVarI2.o() && zVarI2.f1687d == -1) {
                    zVarI2.f1687d = zVarI2.f1686c;
                }
            }
            boolean z6 = wVar.f;
            wVar.f = false;
            this.f1584m.W(this.f1565c, wVar);
            wVar.f = z6;
            for (int i7 = 0; i7 < this.f.e(); i7++) {
                z zVarI3 = I(this.f.d(i7));
                if (!zVarI3.o()) {
                    c0.a orDefault2 = hVar.getOrDefault(zVarI3, null);
                    if (!((orDefault2 == null || (orDefault2.f1768a & 4) == 0) ? false : true)) {
                        i.b(zVarI3);
                        boolean z7 = (zVarI3.f1692j & OSSConstants.DEFAULT_BUFFER_SIZE) != 0;
                        i iVar2 = this.I;
                        zVarI3.d();
                        iVar2.getClass();
                        i.c cVar2 = new i.c();
                        cVar2.a(zVarI3);
                        if (z7) {
                            U(zVarI3, cVar2);
                        } else {
                            c0.a orDefault3 = hVar.getOrDefault(zVarI3, null);
                            if (orDefault3 == null) {
                                orDefault3 = c0.a.a();
                                hVar.put(zVarI3, orDefault3);
                            }
                            orDefault3.f1768a |= 2;
                            orDefault3.f1769b = cVar2;
                        }
                    }
                }
            }
        }
        k();
        P(true);
        c0(false);
        wVar.f1667d = 2;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        v vVar = this.f1584m.f1617e;
        boolean z5 = true;
        if (!(vVar != null && vVar.f1655e) && !K()) {
            z5 = false;
        }
        if (!z5 && view2 != null) {
            V(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z5) {
        return this.f1584m.f0(this, view, rect, z5, false);
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z5) {
        if (z5 != this.f1574h) {
            this.H = null;
            this.F = null;
            this.G = null;
            this.E = null;
        }
        this.f1574h = z5;
        super.setClipToPadding(z5);
        if (this.f1593s) {
            requestLayout();
        }
    }

    public void setItemAnimator(i iVar) {
        i iVar2 = this.I;
        if (iVar2 != null) {
            iVar2.e();
            this.I.f1605a = null;
        }
        this.I = iVar;
        if (iVar != null) {
            iVar.f1605a = this.f1577i0;
        }
    }

    public void setItemViewCacheSize(int i5) {
        r rVar = this.f1565c;
        rVar.f1646e = i5;
        rVar.k();
    }

    public void setLayoutManager(l lVar) {
        b.InterfaceC0014b interfaceC0014b;
        RecyclerView recyclerView;
        v vVar;
        if (lVar == this.f1584m) {
            return;
        }
        int i5 = 0;
        setScrollState(0);
        y yVar = this.f1563a0;
        RecyclerView.this.removeCallbacks(yVar);
        yVar.f1679d.abortAnimation();
        l lVar2 = this.f1584m;
        if (lVar2 != null && (vVar = lVar2.f1617e) != null) {
            vVar.d();
        }
        l lVar3 = this.f1584m;
        r rVar = this.f1565c;
        if (lVar3 != null) {
            i iVar = this.I;
            if (iVar != null) {
                iVar.e();
            }
            this.f1584m.b0(rVar);
            this.f1584m.c0(rVar);
            rVar.f1642a.clear();
            rVar.d();
            if (this.f1590q) {
                l lVar4 = this.f1584m;
                lVar4.f1618g = false;
                lVar4.M(this);
            }
            this.f1584m.o0(null);
            this.f1584m = null;
        } else {
            rVar.f1642a.clear();
            rVar.d();
        }
        androidx.recyclerview.widget.b bVar = this.f;
        bVar.f1752b.g();
        ArrayList arrayList = bVar.f1753c;
        int size = arrayList.size();
        while (true) {
            size--;
            interfaceC0014b = bVar.f1751a;
            if (size < 0) {
                break;
            }
            View view = (View) arrayList.get(size);
            androidx.recyclerview.widget.v vVar2 = (androidx.recyclerview.widget.v) interfaceC0014b;
            vVar2.getClass();
            z zVarI = I(view);
            if (zVarI != null) {
                int i6 = zVarI.f1697p;
                RecyclerView recyclerView2 = vVar2.f1881a;
                if (recyclerView2.K()) {
                    zVarI.f1698q = i6;
                    recyclerView2.f1591q0.add(zVarI);
                } else {
                    WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
                    zVarI.f1684a.setImportantForAccessibility(i6);
                }
                zVarI.f1697p = 0;
            }
            arrayList.remove(size);
        }
        androidx.recyclerview.widget.v vVar3 = (androidx.recyclerview.widget.v) interfaceC0014b;
        int iA = vVar3.a();
        while (true) {
            recyclerView = vVar3.f1881a;
            if (i5 >= iA) {
                break;
            }
            View childAt = recyclerView.getChildAt(i5);
            recyclerView.getClass();
            I(childAt);
            d dVar = recyclerView.f1582l;
            childAt.clearAnimation();
            i5++;
        }
        recyclerView.removeAllViews();
        this.f1584m = lVar;
        if (lVar != null) {
            if (lVar.f1614b != null) {
                throw new IllegalArgumentException("LayoutManager " + lVar + " is already attached to a RecyclerView:" + lVar.f1614b.y());
            }
            lVar.o0(this);
            if (this.f1590q) {
                this.f1584m.f1618g = true;
            }
        }
        rVar.k();
        requestLayout();
    }

    public void setRecycledViewPool(q qVar) {
        r rVar = this.f1565c;
        if (rVar.f1647g != null) {
            r1.f1637b--;
        }
        rVar.f1647g = qVar;
        if (qVar == null || RecyclerView.this.getAdapter() == null) {
            return;
        }
        rVar.f1647g.f1637b++;
    }

    public void setScrollState(int i5) {
        v vVar;
        if (i5 == this.J) {
            return;
        }
        this.J = i5;
        if (i5 != 2) {
            y yVar = this.f1563a0;
            RecyclerView.this.removeCallbacks(yVar);
            yVar.f1679d.abortAnimation();
            l lVar = this.f1584m;
            if (lVar != null && (vVar = lVar.f1617e) != null) {
                vVar.d();
            }
        }
        l lVar2 = this.f1584m;
        if (lVar2 != null) {
            lVar2.a0(i5);
        }
        p pVar = this.f1570e0;
        if (pVar != null) {
            pVar.a(this, i5);
        }
        ArrayList arrayList = this.f1571f0;
        if (arrayList == null) {
            return;
        }
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                return;
            } else {
                ((p) this.f1571f0.get(size)).a(this, i5);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean z5) {
        v vVar;
        if (z5 != this.f1596v) {
            i("Do not suppressLayout in layout or scroll");
            if (!z5) {
                this.f1596v = false;
                if (this.f1595u && this.f1584m != null && this.f1582l != null) {
                    requestLayout();
                }
                this.f1595u = false;
                return;
            }
            long jUptimeMillis = SystemClock.uptimeMillis();
            onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0));
            this.f1596v = true;
            this.f1597w = true;
            setScrollState(0);
            y yVar = this.f1563a0;
            RecyclerView.this.removeCallbacks(yVar);
            yVar.f1679d.abortAnimation();
            l lVar = this.f1584m;
            if (lVar == null || (vVar = lVar.f1617e) == null) {
                return;
            }
            vVar.d();
        }
    }

    public final void u() {
        int measuredWidth;
        int measuredHeight;
        if (this.H != null) {
            return;
        }
        this.D.getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.H = edgeEffect;
        if (this.f1574h) {
            measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
            measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        } else {
            measuredWidth = getMeasuredWidth();
            measuredHeight = getMeasuredHeight();
        }
        edgeEffect.setSize(measuredWidth, measuredHeight);
    }

    public final void v() {
        int measuredHeight;
        int measuredWidth;
        if (this.E != null) {
            return;
        }
        this.D.getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.E = edgeEffect;
        if (this.f1574h) {
            measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
            measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        } else {
            measuredHeight = getMeasuredHeight();
            measuredWidth = getMeasuredWidth();
        }
        edgeEffect.setSize(measuredHeight, measuredWidth);
    }

    public final void w() {
        int measuredHeight;
        int measuredWidth;
        if (this.G != null) {
            return;
        }
        this.D.getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.G = edgeEffect;
        if (this.f1574h) {
            measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
            measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        } else {
            measuredHeight = getMeasuredHeight();
            measuredWidth = getMeasuredWidth();
        }
        edgeEffect.setSize(measuredHeight, measuredWidth);
    }

    public final void x() {
        int measuredWidth;
        int measuredHeight;
        if (this.F != null) {
            return;
        }
        this.D.getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.F = edgeEffect;
        if (this.f1574h) {
            measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
            measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        } else {
            measuredWidth = getMeasuredWidth();
            measuredHeight = getMeasuredHeight();
        }
        edgeEffect.setSize(measuredWidth, measuredHeight);
    }

    public final Rect J(View view) {
        m mVar = (m) view.getLayoutParams();
        boolean z5 = mVar.f1634c;
        Rect rect = mVar.f1633b;
        if (!z5) {
            return rect;
        }
        if (this.f1568d0.f1669g && (mVar.b() || mVar.f1632a.g())) {
            return rect;
        }
        rect.set(0, 0, 0, 0);
        ArrayList<k> arrayList = this.f1586n;
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            Rect rect2 = this.f1576i;
            rect2.set(0, 0, 0, 0);
            arrayList.get(i5).getClass();
            ((m) view.getLayoutParams()).a();
            rect2.set(0, 0, 0, 0);
            rect.left += rect2.left;
            rect.top += rect2.top;
            rect.right += rect2.right;
            rect.bottom += rect2.bottom;
        }
        mVar.f1634c = false;
        return rect;
    }

    public final void Y(int i5, int i6, int[] iArr) {
        int iH0;
        int iJ0;
        z zVar;
        b0();
        O();
        int i7 = c0.b.f1960a;
        Trace.beginSection("RV Scroll");
        w wVar = this.f1568d0;
        z(wVar);
        r rVar = this.f1565c;
        if (i5 != 0) {
            iH0 = this.f1584m.h0(i5, rVar, wVar);
        } else {
            iH0 = 0;
        }
        if (i6 != 0) {
            iJ0 = this.f1584m.j0(i6, rVar, wVar);
        } else {
            iJ0 = 0;
        }
        Trace.endSection();
        int iE = this.f.e();
        for (int i8 = 0; i8 < iE; i8++) {
            View viewD = this.f.d(i8);
            z zVarH = H(viewD);
            if (zVarH != null && (zVar = zVarH.f1691i) != null) {
                int left = viewD.getLeft();
                int top = viewD.getTop();
                View view = zVar.f1684a;
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
        P(true);
        c0(false);
        if (iArr != null) {
            iArr[0] = iH0;
            iArr[1] = iJ0;
        }
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i5, int i6, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(i5, i6, iArr, iArr2, 0);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i5, int i6, int i7, int i8, int[] iArr) {
        return getScrollingChildHelper().e(i5, i6, i7, i8, iArr, 0, null);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        boolean z5;
        float paddingRight;
        float paddingBottom;
        int paddingTop;
        boolean z6;
        boolean z7;
        int paddingBottom2;
        super.draw(canvas);
        ArrayList<k> arrayList = this.f1586n;
        int size = arrayList.size();
        boolean z8 = false;
        for (int i5 = 0; i5 < size; i5++) {
            arrayList.get(i5).e(canvas);
        }
        EdgeEffect edgeEffect = this.E;
        boolean z9 = true;
        if (edgeEffect != null && !edgeEffect.isFinished()) {
            int iSave = canvas.save();
            if (this.f1574h) {
                paddingBottom2 = getPaddingBottom();
            } else {
                paddingBottom2 = 0;
            }
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom2, 0.0f);
            EdgeEffect edgeEffect2 = this.E;
            if (edgeEffect2 != null && edgeEffect2.draw(canvas)) {
                z5 = true;
            } else {
                z5 = false;
            }
            canvas.restoreToCount(iSave);
        } else {
            z5 = false;
        }
        EdgeEffect edgeEffect3 = this.F;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int iSave2 = canvas.save();
            if (this.f1574h) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.F;
            if (edgeEffect4 != null && edgeEffect4.draw(canvas)) {
                z7 = true;
            } else {
                z7 = false;
            }
            z5 |= z7;
            canvas.restoreToCount(iSave2);
        }
        EdgeEffect edgeEffect5 = this.G;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int iSave3 = canvas.save();
            int width = getWidth();
            if (this.f1574h) {
                paddingTop = getPaddingTop();
            } else {
                paddingTop = 0;
            }
            canvas.rotate(90.0f);
            canvas.translate(-paddingTop, -width);
            EdgeEffect edgeEffect6 = this.G;
            if (edgeEffect6 != null && edgeEffect6.draw(canvas)) {
                z6 = true;
            } else {
                z6 = false;
            }
            z5 |= z6;
            canvas.restoreToCount(iSave3);
        }
        EdgeEffect edgeEffect7 = this.H;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int iSave4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.f1574h) {
                paddingRight = getPaddingRight() + (-getWidth());
                paddingBottom = getPaddingBottom() + (-getHeight());
            } else {
                paddingRight = -getWidth();
                paddingBottom = -getHeight();
            }
            canvas.translate(paddingRight, paddingBottom);
            EdgeEffect edgeEffect8 = this.H;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z8 = true;
            }
            z5 |= z8;
            canvas.restoreToCount(iSave4);
        }
        if (z5 || this.I == null || arrayList.size() <= 0 || !this.I.f()) {
            z9 = z5;
        }
        if (z9) {
            WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        if (getScrollingChildHelper().f(0) == null) {
            return false;
        }
        return true;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().f3200d;
    }

    public final void n(int i5, int i6) {
        int paddingRight = getPaddingRight() + getPaddingLeft();
        WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
        setMeasuredDimension(l.g(i5, paddingRight, getMinimumWidth()), l.g(i6, getPaddingBottom() + getPaddingTop(), getMinimumHeight()));
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0050  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onAttachedToWindow() {
        boolean z5;
        float refreshRate;
        super.onAttachedToWindow();
        this.B = 0;
        this.f1590q = true;
        if (this.f1593s && !isLayoutRequested()) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.f1593s = z5;
        l lVar = this.f1584m;
        if (lVar != null) {
            lVar.f1618g = true;
        }
        this.f1579j0 = false;
        if (f1560v0) {
            ThreadLocal<androidx.recyclerview.widget.m> threadLocal = androidx.recyclerview.widget.m.f;
            androidx.recyclerview.widget.m mVar = threadLocal.get();
            this.f1564b0 = mVar;
            if (mVar == null) {
                this.f1564b0 = new androidx.recyclerview.widget.m();
                WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
                Display display = getDisplay();
                if (!isInEditMode() && display != null) {
                    refreshRate = display.getRefreshRate();
                    if (refreshRate < 30.0f) {
                    }
                    androidx.recyclerview.widget.m mVar2 = this.f1564b0;
                    mVar2.f1848d = (long) (1.0E9f / refreshRate);
                    threadLocal.set(mVar2);
                } else {
                    refreshRate = 60.0f;
                    androidx.recyclerview.widget.m mVar22 = this.f1564b0;
                    mVar22.f1848d = (long) (1.0E9f / refreshRate);
                    threadLocal.set(mVar22);
                }
            }
            this.f1564b0.f1846a.add(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        androidx.recyclerview.widget.m mVar;
        v vVar;
        super.onDetachedFromWindow();
        i iVar = this.I;
        if (iVar != null) {
            iVar.e();
        }
        setScrollState(0);
        y yVar = this.f1563a0;
        RecyclerView.this.removeCallbacks(yVar);
        yVar.f1679d.abortAnimation();
        l lVar = this.f1584m;
        if (lVar != null && (vVar = lVar.f1617e) != null) {
            vVar.d();
        }
        this.f1590q = false;
        l lVar2 = this.f1584m;
        if (lVar2 != null) {
            lVar2.f1618g = false;
            lVar2.M(this);
        }
        this.f1591q0.clear();
        removeCallbacks(this.r0);
        this.f1572g.getClass();
        while (c0.a.f1767d.b() != null) {
        }
        if (f1560v0 && (mVar = this.f1564b0) != null) {
            mVar.f1846a.remove(this);
            this.f1564b0 = null;
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i5, int i6, int i7, int i8) {
        super.onSizeChanged(i5, i6, i7, i8);
        if (i5 != i7 || i6 != i8) {
            this.H = null;
            this.F = null;
            this.G = null;
            this.E = null;
        }
    }

    public final void q() {
        boolean z5;
        b0();
        O();
        w wVar = this.f1568d0;
        wVar.a(6);
        this.f1569e.c();
        wVar.f1668e = this.f1582l.a();
        wVar.f1666c = 0;
        wVar.f1669g = false;
        this.f1584m.W(this.f1565c, wVar);
        wVar.f = false;
        this.f1567d = null;
        if (wVar.f1672j && this.I != null) {
            z5 = true;
        } else {
            z5 = false;
        }
        wVar.f1672j = z5;
        wVar.f1667d = 4;
        P(true);
        c0(false);
    }

    @Override // android.view.ViewGroup
    public final void removeDetachedView(View view, boolean z5) {
        z zVarI = I(view);
        if (zVarI != null) {
            if (zVarI.k()) {
                zVarI.f1692j &= -257;
            } else if (!zVarI.o()) {
                throw new IllegalArgumentException("Called removeDetachedView with a view which is not flagged as tmp detached." + zVarI + y());
            }
        }
        view.clearAnimation();
        I(view);
        super.removeDetachedView(view, z5);
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public final void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        int contentChangeTypes;
        int i5 = 0;
        if (K()) {
            if (accessibilityEvent != null) {
                contentChangeTypes = accessibilityEvent.getContentChangeTypes();
            } else {
                contentChangeTypes = 0;
            }
            if (contentChangeTypes != 0) {
                i5 = contentChangeTypes;
            }
            this.f1598x |= i5;
            i5 = 1;
        }
        if (i5 != 0) {
            return;
        }
        super.sendAccessibilityEventUnchecked(accessibilityEvent);
    }

    public void setEdgeEffectFactory(h hVar) {
        hVar.getClass();
        this.D = hVar;
        this.H = null;
        this.F = null;
        this.G = null;
        this.E = null;
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z5) {
        g0.g scrollingChildHelper = getScrollingChildHelper();
        if (scrollingChildHelper.f3200d) {
            WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
            scrollingChildHelper.f3199c.stopNestedScroll();
        }
        scrollingChildHelper.f3200d = z5;
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i5) {
        return getScrollingChildHelper().g(i5, 0);
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        getScrollingChildHelper().h(0);
    }
}
