package e;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemClock;
import android.util.SparseArray;
import e.d;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class b extends Drawable implements Drawable.Callback {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ int f2974n = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f2975a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Rect f2976c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Drawable f2977d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Drawable f2978e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f2979g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f2981i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public a f2982j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f2983k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f2984l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public C0035b f2985m;
    public int f = 255;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2980h = -1;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b f2986a;

        public a(d dVar) {
            this.f2986a = dVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            b bVar = this.f2986a;
            bVar.a(true);
            bVar.invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: e.b$b, reason: collision with other inner class name */
    public static class C0035b implements Drawable.Callback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Drawable.Callback f2987a;

        @Override // android.graphics.drawable.Drawable.Callback
        public final void invalidateDrawable(Drawable drawable) {
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j5) {
            Drawable.Callback callback = this.f2987a;
            if (callback != null) {
                callback.scheduleDrawable(drawable, runnable, j5);
            }
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
            Drawable.Callback callback = this.f2987a;
            if (callback != null) {
                callback.unscheduleDrawable(drawable, runnable);
            }
        }
    }

    public static abstract class c extends Drawable.ConstantState {
        public boolean A;
        public ColorFilter B;
        public boolean C;
        public ColorStateList D;
        public PorterDuff.Mode E;
        public boolean F;
        public boolean G;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b f2988a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Resources f2989b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f2990c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f2991d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f2992e;
        public SparseArray<Drawable.ConstantState> f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public Drawable[] f2993g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f2994h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f2995i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f2996j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public Rect f2997k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public boolean f2998l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public boolean f2999m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f3000n;
        public int o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f3001p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f3002q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public boolean f3003r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f3004s;
        public boolean t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public boolean f3005u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public boolean f3006v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public boolean f3007w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public int f3008x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public int f3009y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public int f3010z;

        public final void b() {
            this.f2999m = true;
            c();
            int i5 = this.f2994h;
            Drawable[] drawableArr = this.f2993g;
            this.o = -1;
            this.f3000n = -1;
            this.f3002q = 0;
            this.f3001p = 0;
            for (int i6 = 0; i6 < i5; i6++) {
                Drawable drawable = drawableArr[i6];
                int intrinsicWidth = drawable.getIntrinsicWidth();
                if (intrinsicWidth > this.f3000n) {
                    this.f3000n = intrinsicWidth;
                }
                int intrinsicHeight = drawable.getIntrinsicHeight();
                if (intrinsicHeight > this.o) {
                    this.o = intrinsicHeight;
                }
                int minimumWidth = drawable.getMinimumWidth();
                if (minimumWidth > this.f3001p) {
                    this.f3001p = minimumWidth;
                }
                int minimumHeight = drawable.getMinimumHeight();
                if (minimumHeight > this.f3002q) {
                    this.f3002q = minimumHeight;
                }
            }
        }

        public abstract void e();

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final int getChangingConfigurations() {
            return this.f2991d | this.f2992e;
        }

        public final int a(Drawable drawable) {
            int i5 = this.f2994h;
            if (i5 >= this.f2993g.length) {
                int i6 = i5 + 10;
                d.a aVar = (d.a) this;
                Drawable[] drawableArr = new Drawable[i6];
                Drawable[] drawableArr2 = aVar.f2993g;
                if (drawableArr2 != null) {
                    System.arraycopy(drawableArr2, 0, drawableArr, 0, i5);
                }
                aVar.f2993g = drawableArr;
                int[][] iArr = new int[i6][];
                System.arraycopy(aVar.H, 0, iArr, 0, i5);
                aVar.H = iArr;
            }
            drawable.mutate();
            drawable.setVisible(false, true);
            drawable.setCallback(this.f2988a);
            this.f2993g[i5] = drawable;
            this.f2994h++;
            this.f2992e = drawable.getChangingConfigurations() | this.f2992e;
            this.f3003r = false;
            this.t = false;
            this.f2997k = null;
            this.f2996j = false;
            this.f2999m = false;
            this.f3005u = false;
            return i5;
        }

        public final void c() {
            SparseArray<Drawable.ConstantState> sparseArray = this.f;
            if (sparseArray != null) {
                int size = sparseArray.size();
                for (int i5 = 0; i5 < size; i5++) {
                    int iKeyAt = this.f.keyAt(i5);
                    Drawable.ConstantState constantStateValueAt = this.f.valueAt(i5);
                    Drawable[] drawableArr = this.f2993g;
                    Drawable drawableNewDrawable = constantStateValueAt.newDrawable(this.f2989b);
                    if (Build.VERSION.SDK_INT >= 23) {
                        a0.b.c(drawableNewDrawable, this.f3008x);
                    }
                    Drawable drawableMutate = drawableNewDrawable.mutate();
                    drawableMutate.setCallback(this.f2988a);
                    drawableArr[iKeyAt] = drawableMutate;
                }
                this.f = null;
            }
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final boolean canApplyTheme() {
            int i5 = this.f2994h;
            Drawable[] drawableArr = this.f2993g;
            for (int i6 = 0; i6 < i5; i6++) {
                Drawable drawable = drawableArr[i6];
                if (drawable == null) {
                    Drawable.ConstantState constantState = this.f.get(i6);
                    if (constantState != null && constantState.canApplyTheme()) {
                        return true;
                    }
                } else if (drawable.canApplyTheme()) {
                    return true;
                }
            }
            return false;
        }

        public final Drawable d(int i5) {
            int iIndexOfKey;
            Drawable drawable = this.f2993g[i5];
            if (drawable != null) {
                return drawable;
            }
            SparseArray<Drawable.ConstantState> sparseArray = this.f;
            if (sparseArray == null || (iIndexOfKey = sparseArray.indexOfKey(i5)) < 0) {
                return null;
            }
            Drawable drawableNewDrawable = this.f.valueAt(iIndexOfKey).newDrawable(this.f2989b);
            if (Build.VERSION.SDK_INT >= 23) {
                a0.b.c(drawableNewDrawable, this.f3008x);
            }
            Drawable drawableMutate = drawableNewDrawable.mutate();
            drawableMutate.setCallback(this.f2988a);
            this.f2993g[i5] = drawableMutate;
            this.f.removeAt(iIndexOfKey);
            if (this.f.size() == 0) {
                this.f = null;
            }
            return drawableMutate;
        }

        public c(c cVar, b bVar, Resources resources) {
            Resources resources2;
            int i5;
            SparseArray<Drawable.ConstantState> sparseArray;
            this.f2995i = false;
            this.f2998l = false;
            this.f3007w = true;
            this.f3009y = 0;
            this.f3010z = 0;
            this.f2988a = bVar;
            if (resources != null) {
                resources2 = resources;
            } else if (cVar != null) {
                resources2 = cVar.f2989b;
            } else {
                resources2 = null;
            }
            this.f2989b = resources2;
            if (cVar != null) {
                i5 = cVar.f2990c;
            } else {
                i5 = 0;
            }
            int i6 = b.f2974n;
            i5 = resources != null ? resources.getDisplayMetrics().densityDpi : i5;
            i5 = i5 == 0 ? 160 : i5;
            this.f2990c = i5;
            if (cVar != null) {
                this.f2991d = cVar.f2991d;
                this.f2992e = cVar.f2992e;
                this.f3005u = true;
                this.f3006v = true;
                this.f2995i = cVar.f2995i;
                this.f2998l = cVar.f2998l;
                this.f3007w = cVar.f3007w;
                this.f3008x = cVar.f3008x;
                this.f3009y = cVar.f3009y;
                this.f3010z = cVar.f3010z;
                this.A = cVar.A;
                this.B = cVar.B;
                this.C = cVar.C;
                this.D = cVar.D;
                this.E = cVar.E;
                this.F = cVar.F;
                this.G = cVar.G;
                if (cVar.f2990c == i5) {
                    if (cVar.f2996j) {
                        this.f2997k = cVar.f2997k != null ? new Rect(cVar.f2997k) : null;
                        this.f2996j = true;
                    }
                    if (cVar.f2999m) {
                        this.f3000n = cVar.f3000n;
                        this.o = cVar.o;
                        this.f3001p = cVar.f3001p;
                        this.f3002q = cVar.f3002q;
                        this.f2999m = true;
                    }
                }
                if (cVar.f3003r) {
                    this.f3004s = cVar.f3004s;
                    this.f3003r = true;
                }
                if (cVar.t) {
                    this.t = true;
                }
                Drawable[] drawableArr = cVar.f2993g;
                this.f2993g = new Drawable[drawableArr.length];
                this.f2994h = cVar.f2994h;
                SparseArray<Drawable.ConstantState> sparseArray2 = cVar.f;
                if (sparseArray2 != null) {
                    sparseArray = sparseArray2.clone();
                } else {
                    sparseArray = new SparseArray<>(this.f2994h);
                }
                this.f = sparseArray;
                int i7 = this.f2994h;
                for (int i8 = 0; i8 < i7; i8++) {
                    Drawable drawable = drawableArr[i8];
                    if (drawable != null) {
                        Drawable.ConstantState constantState = drawable.getConstantState();
                        if (constantState != null) {
                            this.f.put(i8, constantState);
                        } else {
                            this.f2993g[i8] = drawableArr[i8];
                        }
                    }
                }
                return;
            }
            this.f2993g = new Drawable[10];
            this.f2994h = 0;
        }
    }

    public final void a(boolean z5) {
        boolean z6;
        boolean z7 = true;
        this.f2979g = true;
        long jUptimeMillis = SystemClock.uptimeMillis();
        Drawable drawable = this.f2977d;
        if (drawable != null) {
            long j5 = this.f2983k;
            if (j5 == 0) {
                z6 = false;
            } else if (j5 <= jUptimeMillis) {
                drawable.setAlpha(this.f);
                this.f2983k = 0L;
                z6 = false;
            } else {
                drawable.setAlpha(((255 - (((int) ((j5 - jUptimeMillis) * 255)) / this.f2975a.f3009y)) * this.f) / 255);
                z6 = true;
            }
        } else {
            this.f2983k = 0L;
            z6 = false;
        }
        Drawable drawable2 = this.f2978e;
        if (drawable2 != null) {
            long j6 = this.f2984l;
            if (j6 == 0) {
                z7 = z6;
            } else if (j6 <= jUptimeMillis) {
                drawable2.setVisible(false, false);
                this.f2978e = null;
                this.f2984l = 0L;
                z7 = z6;
            } else {
                drawable2.setAlpha(((((int) ((j6 - jUptimeMillis) * 255)) / this.f2975a.f3010z) * this.f) / 255);
            }
        } else {
            this.f2984l = 0L;
            z7 = z6;
        }
        if (z5 && z7) {
            scheduleSelf(this.f2982j, jUptimeMillis + 16);
        }
    }

    public c b() {
        throw null;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        return this.f2975a.canApplyTheme();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(int i5) {
        if (i5 == this.f2980h) {
            return false;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (this.f2975a.f3010z > 0) {
            Drawable drawable = this.f2978e;
            if (drawable != null) {
                drawable.setVisible(false, false);
            }
            Drawable drawable2 = this.f2977d;
            if (drawable2 != null) {
                this.f2978e = drawable2;
                this.f2984l = ((long) this.f2975a.f3010z) + jUptimeMillis;
            } else {
                this.f2978e = null;
                this.f2984l = 0L;
            }
        } else {
            Drawable drawable3 = this.f2977d;
            if (drawable3 != null) {
                drawable3.setVisible(false, false);
            }
        }
        if (i5 >= 0) {
            c cVar = this.f2975a;
            if (i5 < cVar.f2994h) {
                Drawable drawableD = cVar.d(i5);
                this.f2977d = drawableD;
                this.f2980h = i5;
                if (drawableD != null) {
                    int i6 = this.f2975a.f3009y;
                    if (i6 > 0) {
                        this.f2983k = jUptimeMillis + ((long) i6);
                    }
                    c(drawableD);
                }
            } else {
                this.f2977d = null;
                this.f2980h = -1;
            }
        }
        if (this.f2983k != 0 || this.f2984l != 0) {
            a aVar = this.f2982j;
            if (aVar == null) {
                this.f2982j = new a((d) this);
            } else {
                unscheduleSelf(aVar);
            }
            a(true);
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Drawable drawable = this.f2977d;
        if (drawable != null) {
            drawable.draw(canvas);
        }
        Drawable drawable2 = this.f2978e;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
    }

    public void e(c cVar) {
        throw null;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable getCurrent() {
        return this.f2977d;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getHotspotBounds(Rect rect) {
        Rect rect2 = this.f2976c;
        if (rect2 != null) {
            rect.set(rect2);
        } else {
            super.getHotspotBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        return this.f2975a.A;
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        boolean z5;
        Drawable drawable = this.f2978e;
        boolean z6 = true;
        if (drawable != null) {
            drawable.jumpToCurrentState();
            this.f2978e = null;
            z5 = true;
        } else {
            z5 = false;
        }
        Drawable drawable2 = this.f2977d;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
            if (this.f2979g) {
                this.f2977d.setAlpha(this.f);
            }
        }
        if (this.f2984l != 0) {
            this.f2984l = 0L;
            z5 = true;
        }
        if (this.f2983k != 0) {
            this.f2983k = 0L;
        } else {
            z6 = z5;
        }
        if (z6) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.f2981i && super.mutate() == this) {
            c cVarB = b();
            cVarB.e();
            e(cVarB);
            this.f2981i = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.f2978e;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
        Drawable drawable2 = this.f2977d;
        if (drawable2 != null) {
            drawable2.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i5) {
        Drawable drawable = this.f2978e;
        if (drawable != null) {
            return drawable.setLevel(i5);
        }
        Drawable drawable2 = this.f2977d;
        if (drawable2 != null) {
            return drawable2.setLevel(i5);
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f2978e;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        Drawable drawable2 = this.f2977d;
        if (drawable2 != null) {
            return drawable2.setState(iArr);
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j5) {
        if (drawable != this.f2977d || getCallback() == null) {
            return;
        }
        getCallback().scheduleDrawable(this, runnable, j5);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i5) {
        if (this.f2979g && this.f == i5) {
            return;
        }
        this.f2979g = true;
        this.f = i5;
        Drawable drawable = this.f2977d;
        if (drawable != null) {
            if (this.f2983k == 0) {
                drawable.setAlpha(i5);
            } else {
                a(false);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        c cVar = this.f2975a;
        cVar.C = true;
        if (cVar.B != colorFilter) {
            cVar.B = colorFilter;
            Drawable drawable = this.f2977d;
            if (drawable != null) {
                drawable.setColorFilter(colorFilter);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setDither(boolean z5) {
        c cVar = this.f2975a;
        if (cVar.f3007w != z5) {
            cVar.f3007w = z5;
            Drawable drawable = this.f2977d;
            if (drawable != null) {
                drawable.setDither(z5);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        c cVar = this.f2975a;
        cVar.F = true;
        if (cVar.D != colorStateList) {
            cVar.D = colorStateList;
            a0.b.e(this.f2977d, colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        c cVar = this.f2975a;
        cVar.G = true;
        if (cVar.E != mode) {
            cVar.E = mode;
            a0.b.f(this.f2977d, mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z5, boolean z6) {
        boolean visible = super.setVisible(z5, z6);
        Drawable drawable = this.f2978e;
        if (drawable != null) {
            drawable.setVisible(z5, z6);
        }
        Drawable drawable2 = this.f2977d;
        if (drawable2 != null) {
            drawable2.setVisible(z5, z6);
        }
        return visible;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        if (drawable != this.f2977d || getCallback() == null) {
            return;
        }
        getCallback().unscheduleDrawable(this, runnable);
    }

    @Override // android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        c cVar = this.f2975a;
        if (theme == null) {
            cVar.getClass();
            return;
        }
        cVar.c();
        int i5 = cVar.f2994h;
        Drawable[] drawableArr = cVar.f2993g;
        for (int i6 = 0; i6 < i5; i6++) {
            Drawable drawable = drawableArr[i6];
            if (drawable != null && drawable.canApplyTheme()) {
                drawableArr[i6].applyTheme(theme);
                cVar.f2992e |= drawableArr[i6].getChangingConfigurations();
            }
        }
        Resources resources = theme.getResources();
        if (resources != null) {
            cVar.f2989b = resources;
            int i7 = resources.getDisplayMetrics().densityDpi;
            if (i7 == 0) {
                i7 = 160;
            }
            int i8 = cVar.f2990c;
            cVar.f2990c = i7;
            if (i8 != i7) {
                cVar.f2999m = false;
                cVar.f2996j = false;
            }
        }
    }

    public final void c(Drawable drawable) {
        if (this.f2985m == null) {
            this.f2985m = new C0035b();
        }
        C0035b c0035b = this.f2985m;
        c0035b.f2987a = drawable.getCallback();
        drawable.setCallback(c0035b);
        try {
            if (this.f2975a.f3009y <= 0 && this.f2979g) {
                drawable.setAlpha(this.f);
            }
            c cVar = this.f2975a;
            if (cVar.C) {
                drawable.setColorFilter(cVar.B);
            } else {
                if (cVar.F) {
                    drawable.setTintList(cVar.D);
                }
                c cVar2 = this.f2975a;
                if (cVar2.G) {
                    drawable.setTintMode(cVar2.E);
                }
            }
            drawable.setVisible(isVisible(), true);
            drawable.setDither(this.f2975a.f3007w);
            drawable.setState(getState());
            drawable.setLevel(getLevel());
            drawable.setBounds(getBounds());
            if (Build.VERSION.SDK_INT >= 23) {
                a0.b.c(drawable, a0.b.b(this));
            }
            drawable.setAutoMirrored(this.f2975a.A);
            Rect rect = this.f2976c;
            if (rect != null) {
                drawable.setHotspotBounds(rect.left, rect.top, rect.right, rect.bottom);
            }
        } finally {
            C0035b c0035b2 = this.f2985m;
            Drawable.Callback callback = c0035b2.f2987a;
            c0035b2.f2987a = null;
            drawable.setCallback(callback);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        boolean z5;
        c cVar = this.f2975a;
        if (!cVar.f3005u) {
            cVar.c();
            cVar.f3005u = true;
            int i5 = cVar.f2994h;
            Drawable[] drawableArr = cVar.f2993g;
            int i6 = 0;
            while (true) {
                if (i6 >= i5) {
                    cVar.f3006v = true;
                    z5 = true;
                    break;
                }
                if (drawableArr[i6].getConstantState() == null) {
                    cVar.f3006v = false;
                    z5 = false;
                    break;
                }
                i6++;
            }
        } else {
            z5 = cVar.f3006v;
        }
        if (!z5) {
            return null;
        }
        this.f2975a.f2991d = getChangingConfigurations();
        return this.f2975a;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        c cVar = this.f2975a;
        if (cVar.f2998l) {
            if (!cVar.f2999m) {
                cVar.b();
            }
            return cVar.o;
        }
        Drawable drawable = this.f2977d;
        if (drawable != null) {
            return drawable.getIntrinsicHeight();
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        c cVar = this.f2975a;
        if (cVar.f2998l) {
            if (!cVar.f2999m) {
                cVar.b();
            }
            return cVar.f3000n;
        }
        Drawable drawable = this.f2977d;
        if (drawable != null) {
            return drawable.getIntrinsicWidth();
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getMinimumHeight() {
        c cVar = this.f2975a;
        if (cVar.f2998l) {
            if (!cVar.f2999m) {
                cVar.b();
            }
            return cVar.f3002q;
        }
        Drawable drawable = this.f2977d;
        if (drawable != null) {
            return drawable.getMinimumHeight();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getMinimumWidth() {
        c cVar = this.f2975a;
        if (cVar.f2998l) {
            if (!cVar.f2999m) {
                cVar.b();
            }
            return cVar.f3001p;
        }
        Drawable drawable = this.f2977d;
        if (drawable != null) {
            return drawable.getMinimumWidth();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = this.f2977d;
        if (drawable == null || !drawable.isVisible()) {
            return -2;
        }
        c cVar = this.f2975a;
        if (cVar.f3003r) {
            return cVar.f3004s;
        }
        cVar.c();
        int i5 = cVar.f2994h;
        Drawable[] drawableArr = cVar.f2993g;
        int opacity = i5 > 0 ? drawableArr[0].getOpacity() : -2;
        for (int i6 = 1; i6 < i5; i6++) {
            opacity = Drawable.resolveOpacity(opacity, drawableArr[i6].getOpacity());
        }
        cVar.f3004s = opacity;
        cVar.f3003r = true;
        return opacity;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        Drawable drawable = this.f2977d;
        if (drawable != null) {
            drawable.getOutline(outline);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        boolean padding;
        c cVar = this.f2975a;
        Rect rect2 = null;
        if (!cVar.f2995i) {
            Rect rect3 = cVar.f2997k;
            if (rect3 != null || cVar.f2996j) {
                rect2 = rect3;
            } else {
                cVar.c();
                Rect rect4 = new Rect();
                int i5 = cVar.f2994h;
                Drawable[] drawableArr = cVar.f2993g;
                for (int i6 = 0; i6 < i5; i6++) {
                    if (drawableArr[i6].getPadding(rect4)) {
                        if (rect2 == null) {
                            rect2 = new Rect(0, 0, 0, 0);
                        }
                        int i7 = rect4.left;
                        if (i7 > rect2.left) {
                            rect2.left = i7;
                        }
                        int i8 = rect4.top;
                        if (i8 > rect2.top) {
                            rect2.top = i8;
                        }
                        int i9 = rect4.right;
                        if (i9 > rect2.right) {
                            rect2.right = i9;
                        }
                        int i10 = rect4.bottom;
                        if (i10 > rect2.bottom) {
                            rect2.bottom = i10;
                        }
                    }
                }
                cVar.f2996j = true;
                cVar.f2997k = rect2;
            }
        }
        if (rect2 != null) {
            rect.set(rect2);
            padding = (((rect2.left | rect2.top) | rect2.bottom) | rect2.right) != 0;
        } else {
            Drawable drawable = this.f2977d;
            padding = drawable != null ? drawable.getPadding(rect) : super.getPadding(rect);
        }
        if (this.f2975a.A && a0.b.b(this) == 1) {
            int i11 = rect.left;
            rect.left = rect.right;
            rect.right = i11;
        }
        return padding;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        c cVar = this.f2975a;
        if (cVar != null) {
            cVar.f3003r = false;
            cVar.t = false;
        }
        if (drawable != this.f2977d || getCallback() == null) {
            return;
        }
        getCallback().invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLayoutDirectionChanged(int i5) {
        c cVar = this.f2975a;
        int i6 = this.f2980h;
        int i7 = cVar.f2994h;
        Drawable[] drawableArr = cVar.f2993g;
        boolean z5 = false;
        for (int i8 = 0; i8 < i7; i8++) {
            Drawable drawable = drawableArr[i8];
            if (drawable != null) {
                boolean zC = Build.VERSION.SDK_INT >= 23 ? a0.b.c(drawable, i5) : false;
                if (i8 == i6) {
                    z5 = zC;
                }
            }
        }
        cVar.f3008x = i5;
        return z5;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z5) {
        c cVar = this.f2975a;
        if (cVar.A != z5) {
            cVar.A = z5;
            Drawable drawable = this.f2977d;
            if (drawable != null) {
                drawable.setAutoMirrored(z5);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setHotspot(float f, float f5) {
        Drawable drawable = this.f2977d;
        if (drawable != null) {
            drawable.setHotspot(f, f5);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setHotspotBounds(int i5, int i6, int i7, int i8) {
        Rect rect = this.f2976c;
        if (rect == null) {
            this.f2976c = new Rect(i5, i6, i7, i8);
        } else {
            rect.set(i5, i6, i7, i8);
        }
        Drawable drawable = this.f2977d;
        if (drawable != null) {
            drawable.setHotspotBounds(i5, i6, i7, i8);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        int changingConfigurations = super.getChangingConfigurations();
        c cVar = this.f2975a;
        return changingConfigurations | cVar.f2992e | cVar.f2991d;
    }
}
