package g0;

import android.annotation.SuppressLint;
import android.graphics.Insets;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.DisplayCutout;
import android.view.View;
import android.view.WindowInsets;
import g0.p;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class y {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final y f3229b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f3230a;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Field f3231a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Field f3232b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Field f3233c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final boolean f3234d;

        static {
            try {
                Field declaredField = View.class.getDeclaredField("mAttachInfo");
                f3231a = declaredField;
                declaredField.setAccessible(true);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                Field declaredField2 = cls.getDeclaredField("mStableInsets");
                f3232b = declaredField2;
                declaredField2.setAccessible(true);
                Field declaredField3 = cls.getDeclaredField("mContentInsets");
                f3233c = declaredField3;
                declaredField3.setAccessible(true);
                f3234d = true;
            } catch (ReflectiveOperationException e5) {
                Log.w("WindowInsetsCompat", "Failed to get visible insets from AttachInfo " + e5.getMessage(), e5);
            }
        }
    }

    public static class d extends c {
        public d() {
        }

        public d(y yVar) {
            super(yVar);
        }
    }

    public static class e {
        public e() {
            this(new y());
        }

        public e(y yVar) {
        }

        public final void a() {
        }

        public y b() {
            throw null;
        }

        public void c(z.b bVar) {
            throw null;
        }

        public void d(z.b bVar) {
            throw null;
        }
    }

    public static class f extends k {
        public static boolean f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static Method f3241g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static Class<?> f3242h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static Class<?> f3243i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static Field f3244j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static Field f3245k;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final WindowInsets f3246c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public z.b f3247d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public z.b f3248e;

        public f(y yVar, WindowInsets windowInsets) {
            super(yVar);
            this.f3247d = null;
            this.f3246c = windowInsets;
        }

        @SuppressLint({"PrivateApi"})
        private static void p() {
            try {
                f3241g = View.class.getDeclaredMethod("getViewRootImpl", new Class[0]);
                f3242h = Class.forName("android.view.ViewRootImpl");
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                f3243i = cls;
                f3244j = cls.getDeclaredField("mVisibleInsets");
                f3245k = f3242h.getDeclaredField("mAttachInfo");
                f3244j.setAccessible(true);
                f3245k.setAccessible(true);
            } catch (ReflectiveOperationException e5) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e5.getMessage(), e5);
            }
            f = true;
        }

        @Override // g0.y.k
        public void d(View view) {
            z.b bVarO = o(view);
            if (bVarO == null) {
                bVarO = z.b.f6169e;
            }
            q(bVarO);
        }

        @Override // g0.y.k
        public boolean equals(Object obj) {
            if (super.equals(obj)) {
                return Objects.equals(this.f3248e, ((f) obj).f3248e);
            }
            return false;
        }

        @Override // g0.y.k
        public final z.b h() {
            if (this.f3247d == null) {
                WindowInsets windowInsets = this.f3246c;
                this.f3247d = z.b.a(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
            }
            return this.f3247d;
        }

        @Override // g0.y.k
        public y i(int i5, int i6, int i7, int i8) {
            y yVarG = y.g(this.f3246c, null);
            int i9 = Build.VERSION.SDK_INT;
            e dVar = i9 >= 30 ? new d(yVarG) : i9 >= 29 ? new c(yVarG) : new b(yVarG);
            dVar.d(y.e(h(), i5, i6, i7, i8));
            dVar.c(y.e(g(), i5, i6, i7, i8));
            return dVar.b();
        }

        @Override // g0.y.k
        public boolean k() {
            return this.f3246c.isRound();
        }

        @Override // g0.y.k
        public void l(z.b[] bVarArr) {
        }

        @Override // g0.y.k
        public void m(y yVar) {
        }

        public void q(z.b bVar) {
            this.f3248e = bVar;
        }

        private z.b o(View view) {
            if (Build.VERSION.SDK_INT >= 30) {
                throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
            }
            if (!f) {
                p();
            }
            Method method = f3241g;
            if (method != null && f3243i != null && f3244j != null) {
                try {
                    Object objInvoke = method.invoke(view, new Object[0]);
                    if (objInvoke == null) {
                        Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                        return null;
                    }
                    Rect rect = (Rect) f3244j.get(f3245k.get(objInvoke));
                    if (rect != null) {
                        return z.b.a(rect.left, rect.top, rect.right, rect.bottom);
                    }
                    return null;
                } catch (ReflectiveOperationException e5) {
                    Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e5.getMessage(), e5);
                }
            }
            return null;
        }
    }

    public static class g extends f {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public z.b f3249l;

        public g(y yVar, WindowInsets windowInsets) {
            super(yVar, windowInsets);
            this.f3249l = null;
        }

        @Override // g0.y.k
        public final z.b g() {
            if (this.f3249l == null) {
                WindowInsets windowInsets = this.f3246c;
                this.f3249l = z.b.a(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
            }
            return this.f3249l;
        }

        @Override // g0.y.k
        public boolean j() {
            return this.f3246c.isConsumed();
        }

        @Override // g0.y.k
        public void n(z.b bVar) {
            this.f3249l = bVar;
        }

        @Override // g0.y.k
        public y b() {
            return y.g(this.f3246c.consumeStableInsets(), null);
        }

        @Override // g0.y.k
        public y c() {
            return y.g(this.f3246c.consumeSystemWindowInsets(), null);
        }
    }

    public static class h extends g {
        public h(y yVar, WindowInsets windowInsets) {
            super(yVar, windowInsets);
        }

        @Override // g0.y.f, g0.y.k
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof h)) {
                return false;
            }
            h hVar = (h) obj;
            return Objects.equals(this.f3246c, hVar.f3246c) && Objects.equals(this.f3248e, hVar.f3248e);
        }

        @Override // g0.y.k
        public int hashCode() {
            return this.f3246c.hashCode();
        }

        @Override // g0.y.k
        public y a() {
            return y.g(this.f3246c.consumeDisplayCutout(), null);
        }

        @Override // g0.y.k
        public g0.d e() {
            DisplayCutout displayCutout = this.f3246c.getDisplayCutout();
            if (displayCutout == null) {
                return null;
            }
            return new g0.d(displayCutout);
        }
    }

    public static class i extends h {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public z.b f3250m;

        public i(y yVar, WindowInsets windowInsets) {
            super(yVar, windowInsets);
            this.f3250m = null;
        }

        @Override // g0.y.g, g0.y.k
        public void n(z.b bVar) {
        }

        @Override // g0.y.k
        public z.b f() {
            if (this.f3250m == null) {
                Insets mandatorySystemGestureInsets = this.f3246c.getMandatorySystemGestureInsets();
                this.f3250m = z.b.a(mandatorySystemGestureInsets.left, mandatorySystemGestureInsets.top, mandatorySystemGestureInsets.right, mandatorySystemGestureInsets.bottom);
            }
            return this.f3250m;
        }

        @Override // g0.y.f, g0.y.k
        public y i(int i5, int i6, int i7, int i8) {
            return y.g(this.f3246c.inset(i5, i6, i7, i8), null);
        }
    }

    public static class j extends i {

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static final y f3251n = y.g(WindowInsets.CONSUMED, null);

        public j(y yVar, WindowInsets windowInsets) {
            super(yVar, windowInsets);
        }

        @Override // g0.y.f, g0.y.k
        public final void d(View view) {
        }
    }

    public static class k {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final y f3252b;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final y f3253a;

        public k(y yVar) {
            this.f3253a = yVar;
        }

        public y a() {
            return this.f3253a;
        }

        public y b() {
            return this.f3253a;
        }

        public y c() {
            return this.f3253a;
        }

        public void d(View view) {
        }

        public g0.d e() {
            return null;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof k)) {
                return false;
            }
            k kVar = (k) obj;
            return k() == kVar.k() && j() == kVar.j() && Objects.equals(h(), kVar.h()) && Objects.equals(g(), kVar.g()) && Objects.equals(e(), kVar.e());
        }

        public z.b f() {
            return h();
        }

        public z.b g() {
            return z.b.f6169e;
        }

        public z.b h() {
            return z.b.f6169e;
        }

        public int hashCode() {
            return Objects.hash(Boolean.valueOf(k()), Boolean.valueOf(j()), h(), g(), e());
        }

        public y i(int i5, int i6, int i7, int i8) {
            return f3252b;
        }

        public boolean j() {
            return false;
        }

        public boolean k() {
            return false;
        }

        public void l(z.b[] bVarArr) {
        }

        public void m(y yVar) {
        }

        public void n(z.b bVar) {
        }

        static {
            int i5 = Build.VERSION.SDK_INT;
            f3252b = (i5 >= 30 ? new d() : i5 >= 29 ? new c() : new b()).b().f3230a.a().f3230a.b().f3230a.c();
        }
    }

    static {
        f3229b = Build.VERSION.SDK_INT >= 30 ? j.f3251n : k.f3252b;
    }

    public y() {
        this.f3230a = new k(this);
    }

    public y(WindowInsets windowInsets) {
        int i5 = Build.VERSION.SDK_INT;
        this.f3230a = i5 >= 30 ? new j(this, windowInsets) : i5 >= 29 ? new i(this, windowInsets) : i5 >= 28 ? new h(this, windowInsets) : new g(this, windowInsets);
    }

    public static z.b e(z.b bVar, int i5, int i6, int i7, int i8) {
        int iMax = Math.max(0, bVar.f6170a - i5);
        int iMax2 = Math.max(0, bVar.f6171b - i6);
        int iMax3 = Math.max(0, bVar.f6172c - i7);
        int iMax4 = Math.max(0, bVar.f6173d - i8);
        return (iMax == i5 && iMax2 == i6 && iMax3 == i7 && iMax4 == i8) ? bVar : z.b.a(iMax, iMax2, iMax3, iMax4);
    }

    @Deprecated
    public final int a() {
        return this.f3230a.h().f6173d;
    }

    @Deprecated
    public final int b() {
        return this.f3230a.h().f6170a;
    }

    @Deprecated
    public final int c() {
        return this.f3230a.h().f6172c;
    }

    @Deprecated
    public final int d() {
        return this.f3230a.h().f6171b;
    }

    public final WindowInsets f() {
        k kVar = this.f3230a;
        if (kVar instanceof f) {
            return ((f) kVar).f3246c;
        }
        return null;
    }

    public final int hashCode() {
        k kVar = this.f3230a;
        if (kVar == null) {
            return 0;
        }
        return kVar.hashCode();
    }

    public static class b extends e {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static Field f3235c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static boolean f3236d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static Constructor<WindowInsets> f3237e;
        public static boolean f;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public WindowInsets f3238a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public z.b f3239b;

        public b() {
            this.f3238a = e();
        }

        public b(y yVar) {
            this.f3238a = yVar.f();
        }

        private static WindowInsets e() {
            if (!f3236d) {
                try {
                    f3235c = WindowInsets.class.getDeclaredField("CONSUMED");
                } catch (ReflectiveOperationException e5) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets.CONSUMED field", e5);
                }
                f3236d = true;
            }
            Field field = f3235c;
            if (field != null) {
                try {
                    WindowInsets windowInsets = (WindowInsets) field.get(null);
                    if (windowInsets != null) {
                        return new WindowInsets(windowInsets);
                    }
                } catch (ReflectiveOperationException e6) {
                    Log.i("WindowInsetsCompat", "Could not get value from WindowInsets.CONSUMED field", e6);
                }
            }
            if (!f) {
                try {
                    f3237e = WindowInsets.class.getConstructor(Rect.class);
                } catch (ReflectiveOperationException e7) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets(Rect) constructor", e7);
                }
                f = true;
            }
            Constructor<WindowInsets> constructor = f3237e;
            if (constructor != null) {
                try {
                    return constructor.newInstance(new Rect());
                } catch (ReflectiveOperationException e8) {
                    Log.i("WindowInsetsCompat", "Could not invoke WindowInsets(Rect) constructor", e8);
                }
            }
            return null;
        }

        @Override // g0.y.e
        public void c(z.b bVar) {
            this.f3239b = bVar;
        }

        @Override // g0.y.e
        public void d(z.b bVar) {
            WindowInsets windowInsets = this.f3238a;
            if (windowInsets != null) {
                this.f3238a = windowInsets.replaceSystemWindowInsets(bVar.f6170a, bVar.f6171b, bVar.f6172c, bVar.f6173d);
            }
        }

        @Override // g0.y.e
        public y b() {
            a();
            y yVarG = y.g(this.f3238a, null);
            k kVar = yVarG.f3230a;
            kVar.l(null);
            kVar.n(this.f3239b);
            return yVarG;
        }
    }

    public static class c extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WindowInsets.Builder f3240a;

        public c() {
            this.f3240a = new WindowInsets.Builder();
        }

        public c(y yVar) {
            WindowInsets windowInsetsF = yVar.f();
            this.f3240a = windowInsetsF != null ? new WindowInsets.Builder(windowInsetsF) : new WindowInsets.Builder();
        }

        @Override // g0.y.e
        public void c(z.b bVar) {
            this.f3240a.setStableInsets(bVar.b());
        }

        @Override // g0.y.e
        public void d(z.b bVar) {
            this.f3240a.setSystemWindowInsets(bVar.b());
        }

        @Override // g0.y.e
        public y b() {
            a();
            y yVarG = y.g(this.f3240a.build(), null);
            yVarG.f3230a.l(null);
            return yVarG;
        }
    }

    public static y g(WindowInsets windowInsets, View view) {
        windowInsets.getClass();
        y yVar = new y(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            WeakHashMap<View, v> weakHashMap = p.f3208a;
            y yVarA = Build.VERSION.SDK_INT >= 23 ? p.d.a(view) : p.c.c(view);
            k kVar = yVar.f3230a;
            kVar.m(yVarA);
            kVar.d(view.getRootView());
        }
        return yVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        return Objects.equals(this.f3230a, ((y) obj).f3230a);
    }
}
