package androidx.recyclerview.widget;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class l extends RecyclerView.k implements RecyclerView.o {
    public static final int[] C = {R.attr.state_pressed};
    public static final int[] D = new int[0];
    public int A;
    public final a B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1817a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1818b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final StateListDrawable f1819c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Drawable f1820d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f1821e;
    public final int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final StateListDrawable f1822g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Drawable f1823h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f1824i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f1825j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f1826k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1827l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f1828m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f1829n;
    public int o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f1830p;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public RecyclerView f1833s;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final ValueAnimator f1839z;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f1831q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f1832r = 0;
    public boolean t = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f1834u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f1835v = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f1836w = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int[] f1837x = new int[2];

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int[] f1838y = new int[2];

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            l lVar = l.this;
            int i5 = lVar.A;
            ValueAnimator valueAnimator = lVar.f1839z;
            if (i5 == 1) {
                valueAnimator.cancel();
            } else if (i5 != 2) {
                return;
            }
            lVar.A = 3;
            valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f);
            valueAnimator.setDuration(500);
            valueAnimator.start();
        }
    }

    public class c extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f1842a = false;

        public c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            this.f1842a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            if (this.f1842a) {
                this.f1842a = false;
                return;
            }
            l lVar = l.this;
            if (((Float) lVar.f1839z.getAnimatedValue()).floatValue() == 0.0f) {
                lVar.A = 0;
                lVar.i(0);
            } else {
                lVar.A = 2;
                lVar.f1833s.invalidate();
            }
        }
    }

    public l(RecyclerView recyclerView, StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2, int i5, int i6, int i7) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f1839z = valueAnimatorOfFloat;
        this.A = 0;
        a aVar = new a();
        this.B = aVar;
        b bVar = new b();
        this.f1819c = stateListDrawable;
        this.f1820d = drawable;
        this.f1822g = stateListDrawable2;
        this.f1823h = drawable2;
        this.f1821e = Math.max(i5, stateListDrawable.getIntrinsicWidth());
        this.f = Math.max(i5, drawable.getIntrinsicWidth());
        this.f1824i = Math.max(i5, stateListDrawable2.getIntrinsicWidth());
        this.f1825j = Math.max(i5, drawable2.getIntrinsicWidth());
        this.f1817a = i6;
        this.f1818b = i7;
        stateListDrawable.setAlpha(255);
        drawable.setAlpha(255);
        valueAnimatorOfFloat.addListener(new c());
        valueAnimatorOfFloat.addUpdateListener(new d());
        RecyclerView recyclerView2 = this.f1833s;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            RecyclerView.l lVar = recyclerView2.f1584m;
            if (lVar != null) {
                lVar.c("Cannot remove item decoration during a scroll  or layout");
            }
            ArrayList<RecyclerView.k> arrayList = recyclerView2.f1586n;
            arrayList.remove(this);
            if (arrayList.isEmpty()) {
                recyclerView2.setWillNotDraw(recyclerView2.getOverScrollMode() == 2);
            }
            recyclerView2.M();
            recyclerView2.requestLayout();
            RecyclerView recyclerView3 = this.f1833s;
            recyclerView3.o.remove(this);
            if (recyclerView3.f1588p == this) {
                recyclerView3.f1588p = null;
            }
            ArrayList arrayList2 = this.f1833s.f1571f0;
            if (arrayList2 != null) {
                arrayList2.remove(bVar);
            }
            this.f1833s.removeCallbacks(aVar);
        }
        this.f1833s = recyclerView;
        if (recyclerView != null) {
            recyclerView.g(this);
            this.f1833s.o.add(this);
            this.f1833s.h(bVar);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final boolean b(MotionEvent motionEvent) {
        int i5 = this.f1835v;
        if (i5 == 1) {
            boolean zG = g(motionEvent.getX(), motionEvent.getY());
            boolean zF = f(motionEvent.getX(), motionEvent.getY());
            if (motionEvent.getAction() == 0 && (zG || zF)) {
                if (zF) {
                    this.f1836w = 1;
                    this.f1830p = (int) motionEvent.getX();
                } else if (zG) {
                    this.f1836w = 2;
                    this.f1828m = (int) motionEvent.getY();
                }
                i(2);
                return true;
            }
        } else if (i5 == 2) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final void c() {
    }

    public final boolean f(float f, float f5) {
        if (f5 >= this.f1832r - this.f1824i) {
            int i5 = this.o;
            int i6 = this.f1829n;
            if (f >= i5 - (i6 / 2) && f <= (i6 / 2) + i5) {
                return true;
            }
        }
        return false;
    }

    public final void j() {
        int i5 = this.A;
        ValueAnimator valueAnimator = this.f1839z;
        if (i5 != 0) {
            if (i5 != 3) {
                return;
            } else {
                valueAnimator.cancel();
            }
        }
        this.A = 1;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
        valueAnimator.setDuration(500L);
        valueAnimator.setStartDelay(0L);
        valueAnimator.start();
    }

    public class b extends RecyclerView.p {
        public b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.p
        public final void b(RecyclerView recyclerView, int i5, int i6) {
            boolean z5;
            boolean z6;
            int iComputeHorizontalScrollOffset = recyclerView.computeHorizontalScrollOffset();
            int iComputeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
            l lVar = l.this;
            int iComputeVerticalScrollRange = lVar.f1833s.computeVerticalScrollRange();
            int i7 = lVar.f1832r;
            int i8 = iComputeVerticalScrollRange - i7;
            int i9 = lVar.f1817a;
            if (i8 > 0 && i7 >= i9) {
                z5 = true;
            } else {
                z5 = false;
            }
            lVar.t = z5;
            int iComputeHorizontalScrollRange = lVar.f1833s.computeHorizontalScrollRange();
            int i10 = lVar.f1831q;
            if (iComputeHorizontalScrollRange - i10 > 0 && i10 >= i9) {
                z6 = true;
            } else {
                z6 = false;
            }
            lVar.f1834u = z6;
            boolean z7 = lVar.t;
            if (!z7 && !z6) {
                if (lVar.f1835v != 0) {
                    lVar.i(0);
                    return;
                }
                return;
            }
            if (z7) {
                float f = i7;
                lVar.f1827l = (int) ((((f / 2.0f) + iComputeVerticalScrollOffset) * f) / iComputeVerticalScrollRange);
                lVar.f1826k = Math.min(i7, (i7 * i7) / iComputeVerticalScrollRange);
            }
            if (lVar.f1834u) {
                float f5 = iComputeHorizontalScrollOffset;
                float f6 = i10;
                lVar.o = (int) ((((f6 / 2.0f) + f5) * f6) / iComputeHorizontalScrollRange);
                lVar.f1829n = Math.min(i10, (i10 * i10) / iComputeHorizontalScrollRange);
            }
            int i11 = lVar.f1835v;
            if (i11 == 0 || i11 == 1) {
                lVar.i(1);
            }
        }
    }

    public class d implements ValueAnimator.AnimatorUpdateListener {
        public d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            int iFloatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
            l lVar = l.this;
            lVar.f1819c.setAlpha(iFloatValue);
            lVar.f1820d.setAlpha(iFloatValue);
            lVar.f1833s.invalidate();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0106  */
    @Override // androidx.recyclerview.widget.RecyclerView.o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(MotionEvent motionEvent) {
        int i5;
        int i6;
        if (this.f1835v == 0) {
            return;
        }
        if (motionEvent.getAction() == 0) {
            boolean zG = g(motionEvent.getX(), motionEvent.getY());
            boolean zF = f(motionEvent.getX(), motionEvent.getY());
            if (zG || zF) {
                if (zF) {
                    this.f1836w = 1;
                    this.f1830p = (int) motionEvent.getX();
                } else if (zG) {
                    this.f1836w = 2;
                    this.f1828m = (int) motionEvent.getY();
                }
                i(2);
                return;
            }
            return;
        }
        if (motionEvent.getAction() == 1 && this.f1835v == 2) {
            this.f1828m = 0.0f;
            this.f1830p = 0.0f;
            i(1);
            this.f1836w = 0;
            return;
        }
        if (motionEvent.getAction() == 2 && this.f1835v == 2) {
            j();
            int i7 = this.f1836w;
            int i8 = this.f1818b;
            if (i7 == 1) {
                float x5 = motionEvent.getX();
                int[] iArr = this.f1838y;
                iArr[0] = i8;
                int i9 = this.f1831q - i8;
                iArr[1] = i9;
                float fMax = Math.max(i8, Math.min(i9, x5));
                if (Math.abs(this.o - fMax) >= 2.0f) {
                    float f = this.f1830p;
                    int iComputeHorizontalScrollRange = this.f1833s.computeHorizontalScrollRange();
                    int iComputeHorizontalScrollOffset = this.f1833s.computeHorizontalScrollOffset();
                    int i10 = this.f1831q;
                    int i11 = iArr[1] - iArr[0];
                    if (i11 == 0) {
                        i6 = 0;
                        if (i6 != 0) {
                            this.f1833s.scrollBy(i6, 0);
                        }
                        this.f1830p = fMax;
                    } else {
                        int i12 = iComputeHorizontalScrollRange - i10;
                        i6 = (int) (((fMax - f) / i11) * i12);
                        int i13 = iComputeHorizontalScrollOffset + i6;
                        if (i13 >= i12 || i13 < 0) {
                        }
                        if (i6 != 0) {
                        }
                        this.f1830p = fMax;
                    }
                }
            }
            if (this.f1836w == 2) {
                float y5 = motionEvent.getY();
                int[] iArr2 = this.f1837x;
                iArr2[0] = i8;
                int i14 = this.f1832r - i8;
                iArr2[1] = i14;
                float fMax2 = Math.max(i8, Math.min(i14, y5));
                if (Math.abs(this.f1827l - fMax2) < 2.0f) {
                    return;
                }
                float f5 = this.f1828m;
                int iComputeVerticalScrollRange = this.f1833s.computeVerticalScrollRange();
                int iComputeVerticalScrollOffset = this.f1833s.computeVerticalScrollOffset();
                int i15 = this.f1832r;
                int i16 = iArr2[1] - iArr2[0];
                if (i16 == 0) {
                    i5 = 0;
                } else {
                    int i17 = iComputeVerticalScrollRange - i15;
                    i5 = (int) (((fMax2 - f5) / i16) * i17);
                    int i18 = iComputeVerticalScrollOffset + i5;
                    if (i18 >= i17 || i18 < 0) {
                    }
                }
                if (i5 != 0) {
                    this.f1833s.scrollBy(0, i5);
                }
                this.f1828m = fMax2;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.k
    public final void e(Canvas canvas) {
        int i5;
        if (this.f1831q != this.f1833s.getWidth() || this.f1832r != this.f1833s.getHeight()) {
            this.f1831q = this.f1833s.getWidth();
            this.f1832r = this.f1833s.getHeight();
            i(0);
            return;
        }
        if (this.A != 0) {
            if (this.t) {
                int i6 = this.f1831q;
                int i7 = this.f1821e;
                int i8 = i6 - i7;
                int i9 = this.f1827l;
                int i10 = this.f1826k;
                int i11 = i9 - (i10 / 2);
                StateListDrawable stateListDrawable = this.f1819c;
                stateListDrawable.setBounds(0, 0, i7, i10);
                int i12 = this.f1832r;
                int i13 = this.f;
                Drawable drawable = this.f1820d;
                drawable.setBounds(0, 0, i13, i12);
                RecyclerView recyclerView = this.f1833s;
                WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
                if (recyclerView.getLayoutDirection() == 1) {
                    drawable.draw(canvas);
                    canvas.translate(i7, i11);
                    canvas.scale(-1.0f, 1.0f);
                    stateListDrawable.draw(canvas);
                    canvas.scale(1.0f, 1.0f);
                    i5 = -i7;
                } else {
                    canvas.translate(i8, 0.0f);
                    drawable.draw(canvas);
                    canvas.translate(0.0f, i11);
                    stateListDrawable.draw(canvas);
                    i5 = -i8;
                }
                canvas.translate(i5, -i11);
            }
            if (this.f1834u) {
                int i14 = this.f1832r;
                int i15 = this.f1824i;
                int i16 = i14 - i15;
                int i17 = this.o;
                int i18 = this.f1829n;
                int i19 = i17 - (i18 / 2);
                StateListDrawable stateListDrawable2 = this.f1822g;
                stateListDrawable2.setBounds(0, 0, i18, i15);
                int i20 = this.f1831q;
                int i21 = this.f1825j;
                Drawable drawable2 = this.f1823h;
                drawable2.setBounds(0, 0, i20, i21);
                canvas.translate(0.0f, i16);
                drawable2.draw(canvas);
                canvas.translate(i19, 0.0f);
                stateListDrawable2.draw(canvas);
                canvas.translate(-i19, -i16);
            }
        }
    }

    public final boolean g(float f, float f5) {
        RecyclerView recyclerView = this.f1833s;
        WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
        boolean z5 = recyclerView.getLayoutDirection() == 1;
        int i5 = this.f1821e;
        if (z5) {
            if (f > i5 / 2) {
                return false;
            }
        } else if (f < this.f1831q - i5) {
            return false;
        }
        int i6 = this.f1827l;
        int i7 = this.f1826k / 2;
        return f5 >= ((float) (i6 - i7)) && f5 <= ((float) (i7 + i6));
    }

    public final void h(int i5) {
        RecyclerView recyclerView = this.f1833s;
        a aVar = this.B;
        recyclerView.removeCallbacks(aVar);
        this.f1833s.postDelayed(aVar, i5);
    }

    public final void i(int i5) {
        int i6;
        StateListDrawable stateListDrawable = this.f1819c;
        if (i5 == 2 && this.f1835v != 2) {
            stateListDrawable.setState(C);
            this.f1833s.removeCallbacks(this.B);
        }
        if (i5 == 0) {
            this.f1833s.invalidate();
        } else {
            j();
        }
        if (this.f1835v != 2 || i5 == 2) {
            i6 = i5 == 1 ? 1500 : 1200;
            this.f1835v = i5;
        }
        stateListDrawable.setState(D);
        h(i6);
        this.f1835v = i5;
    }
}
