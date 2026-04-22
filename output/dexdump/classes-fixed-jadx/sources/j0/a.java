package j0;

import android.content.res.Resources;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.widget.ListView;
import g0.p;
import g0.v;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public abstract class a implements View.OnTouchListener {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f3450r = ViewConfiguration.getTapTimeout();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0048a f3451a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AccelerateInterpolator f3452c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final View f3453d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public b f3454e;
    public final float[] f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float[] f3455g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3456h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3457i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float[] f3458j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float[] f3459k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float[] f3460l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f3461m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f3462n;
    public boolean o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f3463p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f3464q;

    /* JADX INFO: renamed from: j0.a$a, reason: collision with other inner class name */
    public static class C0048a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f3465a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f3466b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f3467c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f3468d;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f3471h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f3472i;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f3469e = Long.MIN_VALUE;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public long f3470g = -1;
        public long f = 0;

        public final float a(long j5) {
            if (j5 < this.f3469e) {
                return 0.0f;
            }
            long j6 = this.f3470g;
            if (j6 < 0 || j5 < j6) {
                return a.b((j5 - r0) / this.f3465a, 0.0f, 1.0f) * 0.5f;
            }
            float f = this.f3471h;
            return (a.b((j5 - j6) / this.f3472i, 0.0f, 1.0f) * f) + (1.0f - f);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            a aVar = a.this;
            if (aVar.f3463p) {
                boolean z5 = aVar.f3462n;
                C0048a c0048a = aVar.f3451a;
                if (z5) {
                    aVar.f3462n = false;
                    c0048a.getClass();
                    long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                    c0048a.f3469e = jCurrentAnimationTimeMillis;
                    c0048a.f3470g = -1L;
                    c0048a.f = jCurrentAnimationTimeMillis;
                    c0048a.f3471h = 0.5f;
                }
                if ((c0048a.f3470g > 0 && AnimationUtils.currentAnimationTimeMillis() > c0048a.f3470g + ((long) c0048a.f3472i)) || !aVar.e()) {
                    aVar.f3463p = false;
                    return;
                }
                boolean z6 = aVar.o;
                View view = aVar.f3453d;
                if (z6) {
                    aVar.o = false;
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(motionEventObtain);
                    motionEventObtain.recycle();
                }
                if (c0048a.f == 0) {
                    throw new RuntimeException("Cannot compute scroll delta before calling start()");
                }
                long jCurrentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                float fA = c0048a.a(jCurrentAnimationTimeMillis2);
                long j5 = jCurrentAnimationTimeMillis2 - c0048a.f;
                c0048a.f = jCurrentAnimationTimeMillis2;
                ((d) aVar).f3477s.scrollListBy((int) (j5 * ((fA * 4.0f) + ((-4.0f) * fA * fA)) * c0048a.f3468d));
                WeakHashMap<View, v> weakHashMap = p.f3208a;
                view.postOnAnimation(this);
            }
        }
    }

    public static float b(float f, float f5, float f6) {
        return f > f6 ? f6 : f < f5 ? f5 : f;
    }

    public final float c(float f, float f5) {
        if (f5 == 0.0f) {
            return 0.0f;
        }
        int i5 = this.f3456h;
        if (i5 == 0 || i5 == 1) {
            if (f < f5) {
                if (f >= 0.0f) {
                    return 1.0f - (f / f5);
                }
                if (this.f3463p && i5 == 1) {
                    return 1.0f;
                }
            }
        } else if (i5 == 2 && f < 0.0f) {
            return f / (-f5);
        }
        return 0.0f;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final float a(float f, float f5, float f6, int i5) {
        float fB;
        float interpolation;
        float fB2 = b(this.f[i5] * f5, 0.0f, this.f3455g[i5]);
        float fC = c(f5 - f, fB2) - c(f, fB2);
        AccelerateInterpolator accelerateInterpolator = this.f3452c;
        if (fC < 0.0f) {
            interpolation = -accelerateInterpolator.getInterpolation(-fC);
        } else {
            if (fC <= 0.0f) {
                fB = 0.0f;
                if (fB != 0.0f) {
                    return 0.0f;
                }
                float f7 = this.f3458j[i5];
                float f8 = this.f3459k[i5];
                float f9 = this.f3460l[i5];
                float f10 = f7 * f6;
                return fB > 0.0f ? b(fB * f10, f8, f9) : -b((-fB) * f10, f8, f9);
            }
            interpolation = accelerateInterpolator.getInterpolation(fC);
        }
        fB = b(interpolation, -1.0f, 1.0f);
        if (fB != 0.0f) {
        }
    }

    public final void d() {
        int i5 = 0;
        if (this.f3462n) {
            this.f3463p = false;
            return;
        }
        C0048a c0048a = this.f3451a;
        c0048a.getClass();
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        int i6 = (int) (jCurrentAnimationTimeMillis - c0048a.f3469e);
        int i7 = c0048a.f3466b;
        if (i6 > i7) {
            i5 = i7;
        } else if (i6 >= 0) {
            i5 = i6;
        }
        c0048a.f3472i = i5;
        c0048a.f3471h = c0048a.a(jCurrentAnimationTimeMillis);
        c0048a.f3470g = jCurrentAnimationTimeMillis;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean e() {
        boolean z5;
        C0048a c0048a = this.f3451a;
        float f = c0048a.f3468d;
        int iAbs = (int) (f / Math.abs(f));
        float f5 = c0048a.f3467c;
        if (iAbs == 0) {
            return false;
        }
        ListView listView = ((d) this).f3477s;
        int count = listView.getCount();
        if (count == 0) {
            z5 = false;
        } else {
            int childCount = listView.getChildCount();
            int firstVisiblePosition = listView.getFirstVisiblePosition();
            int i5 = firstVisiblePosition + childCount;
            if (iAbs <= 0 ? !(iAbs >= 0 || (firstVisiblePosition <= 0 && listView.getChildAt(0).getTop() >= 0)) : !(i5 >= count && listView.getChildAt(childCount - 1).getBottom() <= listView.getHeight())) {
                z5 = true;
            }
        }
        return z5;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0016  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int i5;
        if (!this.f3464q) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                d();
            } else if (actionMasked != 2) {
                if (actionMasked == 3) {
                }
            }
            return false;
        }
        this.o = true;
        this.f3461m = false;
        float x5 = motionEvent.getX();
        float width = view.getWidth();
        View view2 = this.f3453d;
        float fA = a(x5, width, view2.getWidth(), 0);
        float fA2 = a(motionEvent.getY(), view.getHeight(), view2.getHeight(), 1);
        C0048a c0048a = this.f3451a;
        c0048a.f3467c = fA;
        c0048a.f3468d = fA2;
        if (!this.f3463p && e()) {
            if (this.f3454e == null) {
                this.f3454e = new b();
            }
            this.f3463p = true;
            this.f3462n = true;
            if (this.f3461m || (i5 = this.f3457i) <= 0) {
                this.f3454e.run();
            } else {
                b bVar = this.f3454e;
                long j5 = i5;
                WeakHashMap<View, v> weakHashMap = p.f3208a;
                view2.postOnAnimationDelayed(bVar, j5);
            }
            this.f3461m = true;
        }
        return false;
    }

    public a(View view) {
        C0048a c0048a = new C0048a();
        this.f3451a = c0048a;
        this.f3452c = new AccelerateInterpolator();
        float[] fArr = {0.0f, 0.0f};
        this.f = fArr;
        float[] fArr2 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.f3455g = fArr2;
        float[] fArr3 = {0.0f, 0.0f};
        this.f3458j = fArr3;
        float[] fArr4 = {0.0f, 0.0f};
        this.f3459k = fArr4;
        float[] fArr5 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.f3460l = fArr5;
        this.f3453d = view;
        float f = Resources.getSystem().getDisplayMetrics().density;
        float f5 = ((int) ((1575.0f * f) + 0.5f)) / 1000.0f;
        fArr5[0] = f5;
        fArr5[1] = f5;
        float f6 = ((int) ((f * 315.0f) + 0.5f)) / 1000.0f;
        fArr4[0] = f6;
        fArr4[1] = f6;
        this.f3456h = 1;
        fArr2[0] = Float.MAX_VALUE;
        fArr2[1] = Float.MAX_VALUE;
        fArr[0] = 0.2f;
        fArr[1] = 0.2f;
        fArr3[0] = 0.001f;
        fArr3[1] = 0.001f;
        this.f3457i = f3450r;
        c0048a.f3465a = 500;
        c0048a.f3466b = 500;
    }
}
