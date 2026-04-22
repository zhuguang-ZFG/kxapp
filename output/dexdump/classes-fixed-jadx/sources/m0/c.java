package m0;

import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import g0.p;
import java.util.Arrays;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class c {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final a f3850v = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3851a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3852b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float[] f3854d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float[] f3855e;
    public float[] f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float[] f3856g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int[] f3857h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int[] f3858i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int[] f3859j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f3860k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public VelocityTracker f3861l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f3862m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final float f3863n;
    public final int o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final OverScroller f3864p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final AbstractC0056c f3865q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public View f3866r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f3867s;
    public final ViewGroup t;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3853c = -1;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final b f3868u = new b();

    public static class a implements Interpolator {
        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f) {
            float f5 = f - 1.0f;
            return (f5 * f5 * f5 * f5 * f5) + 1.0f;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            c.this.p(0);
        }
    }

    /* JADX INFO: renamed from: m0.c$c, reason: collision with other inner class name */
    public static abstract class AbstractC0056c {
        public abstract int a(View view, int i5);

        public abstract int b(View view, int i5);

        public int c(View view) {
            return 0;
        }

        public int d() {
            return 0;
        }

        public void e(View view, int i5) {
        }

        public abstract void f(int i5);

        public abstract void g(View view, int i5, int i6);

        public abstract void h(View view, float f, float f5);

        public abstract boolean i(View view, int i5);
    }

    public c(Context context, ViewGroup viewGroup, AbstractC0056c abstractC0056c) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Parent view may not be null");
        }
        if (abstractC0056c == null) {
            throw new IllegalArgumentException("Callback may not be null");
        }
        this.t = viewGroup;
        this.f3865q = abstractC0056c;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.o = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
        this.f3852b = viewConfiguration.getScaledTouchSlop();
        this.f3862m = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f3863n = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f3864p = new OverScroller(context, f3850v);
    }

    public final void a() {
        this.f3853c = -1;
        float[] fArr = this.f3854d;
        if (fArr != null) {
            Arrays.fill(fArr, 0.0f);
            Arrays.fill(this.f3855e, 0.0f);
            Arrays.fill(this.f, 0.0f);
            Arrays.fill(this.f3856g, 0.0f);
            Arrays.fill(this.f3857h, 0);
            Arrays.fill(this.f3858i, 0);
            Arrays.fill(this.f3859j, 0);
            this.f3860k = 0;
        }
        VelocityTracker velocityTracker = this.f3861l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f3861l = null;
        }
    }

    public final void b(View view, int i5) {
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = this.t;
        if (parent != viewGroup) {
            throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + viewGroup + ")");
        }
        this.f3866r = view;
        this.f3853c = i5;
        this.f3865q.e(view, i5);
        p(1);
    }

    public final boolean c(float f, float f5, int i5, int i6) {
        float fAbs = Math.abs(f);
        float fAbs2 = Math.abs(f5);
        if ((this.f3857h[i5] & i6) != i6 || (0 & i6) == 0 || (this.f3859j[i5] & i6) == i6 || (this.f3858i[i5] & i6) == i6) {
            return false;
        }
        int i7 = this.f3852b;
        if (fAbs <= i7 && fAbs2 <= i7) {
            return false;
        }
        if (fAbs < fAbs2 * 0.5f) {
            this.f3865q.getClass();
        }
        return (this.f3858i[i5] & i6) == 0 && fAbs > ((float) this.f3852b);
    }

    public final boolean d(View view, float f, float f5) {
        if (view == null) {
            return false;
        }
        AbstractC0056c abstractC0056c = this.f3865q;
        boolean z5 = abstractC0056c.c(view) > 0;
        boolean z6 = abstractC0056c.d() > 0;
        if (!z5 || !z6) {
            return z5 ? Math.abs(f) > ((float) this.f3852b) : z6 && Math.abs(f5) > ((float) this.f3852b);
        }
        float f6 = (f5 * f5) + (f * f);
        int i5 = this.f3852b;
        return f6 > ((float) (i5 * i5));
    }

    public final boolean g() {
        if (this.f3851a == 2) {
            OverScroller overScroller = this.f3864p;
            boolean zComputeScrollOffset = overScroller.computeScrollOffset();
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            int left = currX - this.f3866r.getLeft();
            int top = currY - this.f3866r.getTop();
            if (left != 0) {
                p.h(this.f3866r, left);
            }
            if (top != 0) {
                p.i(this.f3866r, top);
            }
            if (left != 0 || top != 0) {
                this.f3865q.g(this.f3866r, currX, currY);
            }
            if (zComputeScrollOffset && currX == overScroller.getFinalX() && currY == overScroller.getFinalY()) {
                overScroller.abortAnimation();
                zComputeScrollOffset = false;
            }
            if (!zComputeScrollOffset) {
                this.t.post(this.f3868u);
            }
        }
        return this.f3851a == 2;
    }

    public final View h(int i5, int i6) {
        ViewGroup viewGroup = this.t;
        for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
            this.f3865q.getClass();
            View childAt = viewGroup.getChildAt(childCount);
            if (i5 >= childAt.getLeft() && i5 < childAt.getRight() && i6 >= childAt.getTop() && i6 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    public final void m(float f, float f5, int i5) {
        boolean zC = c(f, f5, i5, 1);
        ?? r0 = zC;
        if (c(f5, f, i5, 4)) {
            r0 = (zC ? 1 : 0) | 4;
        }
        ?? r02 = r0;
        if (c(f, f5, i5, 2)) {
            r02 = (r0 == true ? 1 : 0) | 2;
        }
        ?? r03 = r02;
        if (c(f5, f, i5, 8)) {
            r03 = (r02 == true ? 1 : 0) | 8;
        }
        if (r03 != 0) {
            int[] iArr = this.f3858i;
            iArr[i5] = iArr[i5] | r03;
            this.f3865q.getClass();
        }
    }

    public final void o(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i5 = 0; i5 < pointerCount; i5++) {
            int pointerId = motionEvent.getPointerId(i5);
            if (j(pointerId)) {
                float x5 = motionEvent.getX(i5);
                float y5 = motionEvent.getY(i5);
                this.f[pointerId] = x5;
                this.f3856g[pointerId] = y5;
            }
        }
    }

    public final void p(int i5) {
        this.t.removeCallbacks(this.f3868u);
        if (this.f3851a != i5) {
            this.f3851a = i5;
            this.f3865q.f(i5);
            if (this.f3851a == 0) {
                this.f3866r = null;
            }
        }
    }

    public final boolean q(int i5, int i6) {
        if (this.f3867s) {
            return i(i5, i6, (int) this.f3861l.getXVelocity(this.f3853c), (int) this.f3861l.getYVelocity(this.f3853c));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x011b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean r(MotionEvent motionEvent) {
        View viewH;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            a();
        }
        if (this.f3861l == null) {
            this.f3861l = VelocityTracker.obtain();
        }
        this.f3861l.addMovement(motionEvent);
        AbstractC0056c abstractC0056c = this.f3865q;
        if (actionMasked == 0) {
            float x5 = motionEvent.getX();
            float y5 = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            n(x5, y5, pointerId);
            View viewH2 = h((int) x5, (int) y5);
            if (viewH2 == this.f3866r && this.f3851a == 2) {
                s(viewH2, pointerId);
            }
            if ((this.f3857h[pointerId] & 0) != 0) {
            }
        } else if (actionMasked == 1) {
            a();
        } else if (actionMasked != 2) {
            if (actionMasked != 3) {
                if (actionMasked == 5) {
                    int pointerId2 = motionEvent.getPointerId(actionIndex);
                    float x6 = motionEvent.getX(actionIndex);
                    float y6 = motionEvent.getY(actionIndex);
                    n(x6, y6, pointerId2);
                    int i5 = this.f3851a;
                    if (i5 == 0) {
                        if ((this.f3857h[pointerId2] & 0) != 0) {
                            abstractC0056c.getClass();
                        }
                    } else if (i5 == 2 && (viewH = h((int) x6, (int) y6)) == this.f3866r) {
                        s(viewH, pointerId2);
                    }
                } else if (actionMasked == 6) {
                    e(motionEvent.getPointerId(actionIndex));
                }
            }
        } else if (this.f3854d != null && this.f3855e != null) {
            int pointerCount = motionEvent.getPointerCount();
            for (int i6 = 0; i6 < pointerCount; i6++) {
                int pointerId3 = motionEvent.getPointerId(i6);
                if (j(pointerId3)) {
                    float x7 = motionEvent.getX(i6);
                    float y7 = motionEvent.getY(i6);
                    float f = x7 - this.f3854d[pointerId3];
                    float f5 = y7 - this.f3855e[pointerId3];
                    View viewH3 = h((int) x7, (int) y7);
                    boolean z5 = viewH3 != null && d(viewH3, f, f5);
                    if (z5) {
                        int left = viewH3.getLeft();
                        int iA = abstractC0056c.a(viewH3, ((int) f) + left);
                        int top = viewH3.getTop();
                        int iB = abstractC0056c.b(viewH3, ((int) f5) + top);
                        int iC = abstractC0056c.c(viewH3);
                        int iD = abstractC0056c.d();
                        if ((iC == 0 || (iC > 0 && iA == left)) && (iD == 0 || (iD > 0 && iB == top))) {
                            break;
                        }
                        m(f, f5, pointerId3);
                        if (this.f3851a == 1 || (z5 && s(viewH3, pointerId3))) {
                            break;
                        }
                    }
                }
            }
            o(motionEvent);
        }
        return this.f3851a == 1;
    }

    public final boolean s(View view, int i5) {
        if (view == this.f3866r && this.f3853c == i5) {
            return true;
        }
        if (view == null || !this.f3865q.i(view, i5)) {
            return false;
        }
        this.f3853c = i5;
        b(view, i5);
        return true;
    }

    public final void e(int i5) {
        float[] fArr = this.f3854d;
        if (fArr != null) {
            int i6 = this.f3860k;
            int i7 = 1 << i5;
            if ((i7 & i6) != 0) {
                fArr[i5] = 0.0f;
                this.f3855e[i5] = 0.0f;
                this.f[i5] = 0.0f;
                this.f3856g[i5] = 0.0f;
                this.f3857h[i5] = 0;
                this.f3858i[i5] = 0;
                this.f3859j[i5] = 0;
                this.f3860k = (~i7) & i6;
            }
        }
    }

    public final int f(int i5, int i6, int i7) {
        if (i5 == 0) {
            return 0;
        }
        float width = this.t.getWidth() / 2;
        float fSin = (((float) Math.sin((Math.min(1.0f, Math.abs(i5) / r0) - 0.5f) * 0.47123894f)) * width) + width;
        int iAbs = Math.abs(i6);
        return Math.min(iAbs > 0 ? Math.round(Math.abs(fSin / iAbs) * 1000.0f) * 4 : (int) (((Math.abs(i5) / i7) + 1.0f) * 256.0f), 600);
    }

    public final boolean i(int i5, int i6, int i7, int i8) {
        float f;
        float f5;
        float f6;
        float f7;
        int left = this.f3866r.getLeft();
        int top = this.f3866r.getTop();
        int i9 = i5 - left;
        int i10 = i6 - top;
        OverScroller overScroller = this.f3864p;
        if (i9 == 0 && i10 == 0) {
            overScroller.abortAnimation();
            p(0);
            return false;
        }
        View view = this.f3866r;
        int i11 = (int) this.f3863n;
        int i12 = (int) this.f3862m;
        int iAbs = Math.abs(i7);
        if (iAbs < i11) {
            i7 = 0;
        } else if (iAbs > i12) {
            i7 = i7 > 0 ? i12 : -i12;
        }
        int iAbs2 = Math.abs(i8);
        if (iAbs2 < i11) {
            i8 = 0;
        } else if (iAbs2 > i12) {
            i8 = i8 > 0 ? i12 : -i12;
        }
        int iAbs3 = Math.abs(i9);
        int iAbs4 = Math.abs(i10);
        int iAbs5 = Math.abs(i7);
        int iAbs6 = Math.abs(i8);
        int i13 = iAbs5 + iAbs6;
        int i14 = iAbs3 + iAbs4;
        if (i7 != 0) {
            f = iAbs5;
            f5 = i13;
        } else {
            f = iAbs3;
            f5 = i14;
        }
        float f8 = f / f5;
        if (i8 != 0) {
            f6 = iAbs6;
            f7 = i13;
        } else {
            f6 = iAbs4;
            f7 = i14;
        }
        float f9 = f6 / f7;
        AbstractC0056c abstractC0056c = this.f3865q;
        overScroller.startScroll(left, top, i9, i10, (int) ((f(i10, i8, abstractC0056c.d()) * f9) + (f(i9, i7, abstractC0056c.c(view)) * f8)));
        p(2);
        return true;
    }

    public final boolean j(int i5) {
        if ((this.f3860k & (1 << i5)) != 0) {
            return true;
        }
        Log.e("ViewDragHelper", "Ignoring pointerId=" + i5 + " because ACTION_DOWN was not received for this pointer before ACTION_MOVE. It likely happened because  ViewDragHelper did not receive all the events in the event stream.");
        return false;
    }

    public final void l() {
        VelocityTracker velocityTracker = this.f3861l;
        float f = this.f3862m;
        velocityTracker.computeCurrentVelocity(1000, f);
        float xVelocity = this.f3861l.getXVelocity(this.f3853c);
        float fAbs = Math.abs(xVelocity);
        float f5 = 0.0f;
        float f6 = this.f3863n;
        if (fAbs < f6) {
            xVelocity = 0.0f;
        } else if (fAbs > f) {
            xVelocity = xVelocity > 0.0f ? f : -f;
        }
        float yVelocity = this.f3861l.getYVelocity(this.f3853c);
        float fAbs2 = Math.abs(yVelocity);
        if (fAbs2 >= f6) {
            if (fAbs2 > f) {
                if (yVelocity <= 0.0f) {
                    f = -f;
                }
                f5 = f;
            } else {
                f5 = yVelocity;
            }
        }
        this.f3867s = true;
        this.f3865q.h(this.f3866r, xVelocity, f5);
        this.f3867s = false;
        if (this.f3851a == 1) {
            p(0);
        }
    }

    public final void n(float f, float f5, int i5) {
        float[] fArr = this.f3854d;
        if (fArr == null || fArr.length <= i5) {
            int i6 = i5 + 1;
            float[] fArr2 = new float[i6];
            float[] fArr3 = new float[i6];
            float[] fArr4 = new float[i6];
            float[] fArr5 = new float[i6];
            int[] iArr = new int[i6];
            int[] iArr2 = new int[i6];
            int[] iArr3 = new int[i6];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.f3855e;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.f;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.f3856g;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.f3857h;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f3858i;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.f3859j;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f3854d = fArr2;
            this.f3855e = fArr3;
            this.f = fArr4;
            this.f3856g = fArr5;
            this.f3857h = iArr;
            this.f3858i = iArr2;
            this.f3859j = iArr3;
        }
        float[] fArr9 = this.f3854d;
        this.f[i5] = f;
        fArr9[i5] = f;
        float[] fArr10 = this.f3855e;
        this.f3856g[i5] = f5;
        fArr10[i5] = f5;
        int[] iArr7 = this.f3857h;
        int i7 = (int) f;
        int i8 = (int) f5;
        ViewGroup viewGroup = this.t;
        int left = viewGroup.getLeft();
        int i9 = this.o;
        int i10 = i7 < left + i9 ? 1 : 0;
        if (i8 < viewGroup.getTop() + i9) {
            i10 |= 4;
        }
        if (i7 > viewGroup.getRight() - i9) {
            i10 |= 2;
        }
        if (i8 > viewGroup.getBottom() - i9) {
            i10 |= 8;
        }
        iArr7[i5] = i10;
        this.f3860k |= 1 << i5;
    }

    public final void k(MotionEvent motionEvent) {
        int i5;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            a();
        }
        if (this.f3861l == null) {
            this.f3861l = VelocityTracker.obtain();
        }
        this.f3861l.addMovement(motionEvent);
        int i6 = 0;
        AbstractC0056c abstractC0056c = this.f3865q;
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        if (actionMasked != 5) {
                            if (actionMasked == 6) {
                                int pointerId = motionEvent.getPointerId(actionIndex);
                                if (this.f3851a == 1 && pointerId == this.f3853c) {
                                    int pointerCount = motionEvent.getPointerCount();
                                    while (true) {
                                        if (i6 < pointerCount) {
                                            int pointerId2 = motionEvent.getPointerId(i6);
                                            if (pointerId2 != this.f3853c) {
                                                View viewH = h((int) motionEvent.getX(i6), (int) motionEvent.getY(i6));
                                                View view = this.f3866r;
                                                if (viewH == view && s(view, pointerId2)) {
                                                    i5 = this.f3853c;
                                                    break;
                                                }
                                            }
                                            i6++;
                                        } else {
                                            i5 = -1;
                                            break;
                                        }
                                    }
                                    if (i5 == -1) {
                                        l();
                                    }
                                }
                                e(pointerId);
                                return;
                            }
                            return;
                        }
                        int pointerId3 = motionEvent.getPointerId(actionIndex);
                        float x5 = motionEvent.getX(actionIndex);
                        float y5 = motionEvent.getY(actionIndex);
                        n(x5, y5, pointerId3);
                        if (this.f3851a == 0) {
                            s(h((int) x5, (int) y5), pointerId3);
                            if ((this.f3857h[pointerId3] & 0) == 0) {
                                return;
                            }
                        } else {
                            int i7 = (int) x5;
                            int i8 = (int) y5;
                            View view2 = this.f3866r;
                            if (view2 != null && i7 >= view2.getLeft() && i7 < view2.getRight() && i8 >= view2.getTop() && i8 < view2.getBottom()) {
                                i6 = 1;
                            }
                            if (i6 != 0) {
                                s(this.f3866r, pointerId3);
                                return;
                            }
                            return;
                        }
                    } else if (this.f3851a == 1) {
                        this.f3867s = true;
                        abstractC0056c.h(this.f3866r, 0.0f, 0.0f);
                        this.f3867s = false;
                        if (this.f3851a == 1) {
                            p(0);
                        }
                    }
                } else {
                    if (this.f3851a == 1) {
                        if (j(this.f3853c)) {
                            int iFindPointerIndex = motionEvent.findPointerIndex(this.f3853c);
                            float x6 = motionEvent.getX(iFindPointerIndex);
                            float y6 = motionEvent.getY(iFindPointerIndex);
                            float[] fArr = this.f;
                            int i9 = this.f3853c;
                            int i10 = (int) (x6 - fArr[i9]);
                            int i11 = (int) (y6 - this.f3856g[i9]);
                            int left = this.f3866r.getLeft() + i10;
                            int top = this.f3866r.getTop() + i11;
                            int left2 = this.f3866r.getLeft();
                            int top2 = this.f3866r.getTop();
                            if (i10 != 0) {
                                left = abstractC0056c.a(this.f3866r, left);
                                p.h(this.f3866r, left - left2);
                            }
                            if (i11 != 0) {
                                top = abstractC0056c.b(this.f3866r, top);
                                p.i(this.f3866r, top - top2);
                            }
                            if (i10 != 0 || i11 != 0) {
                                abstractC0056c.g(this.f3866r, left, top);
                            }
                        } else {
                            return;
                        }
                    } else {
                        int pointerCount2 = motionEvent.getPointerCount();
                        while (i6 < pointerCount2) {
                            int pointerId4 = motionEvent.getPointerId(i6);
                            if (j(pointerId4)) {
                                float x7 = motionEvent.getX(i6);
                                float y7 = motionEvent.getY(i6);
                                float f = x7 - this.f3854d[pointerId4];
                                float f5 = y7 - this.f3855e[pointerId4];
                                m(f, f5, pointerId4);
                                if (this.f3851a != 1) {
                                    View viewH2 = h((int) x7, (int) y7);
                                    if (d(viewH2, f, f5) && s(viewH2, pointerId4)) {
                                        break;
                                    }
                                } else {
                                    break;
                                }
                            }
                            i6++;
                        }
                    }
                    o(motionEvent);
                    return;
                }
            } else if (this.f3851a == 1) {
                l();
            }
            a();
            return;
        }
        float x8 = motionEvent.getX();
        float y8 = motionEvent.getY();
        int pointerId5 = motionEvent.getPointerId(0);
        View viewH3 = h((int) x8, (int) y8);
        n(x8, y8, pointerId5);
        s(viewH3, pointerId5);
        if ((this.f3857h[pointerId5] & 0) == 0) {
            return;
        }
        abstractC0056c.getClass();
    }
}
