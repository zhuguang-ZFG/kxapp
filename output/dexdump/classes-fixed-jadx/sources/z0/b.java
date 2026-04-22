package z0;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import g0.p;
import g0.v;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public abstract class b<V extends View> extends d<V> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f6195c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public OverScroller f6196d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f6197e;
    public int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f6198g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f6199h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public VelocityTracker f6200i;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final CoordinatorLayout f6201a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final V f6202c;

        public a(CoordinatorLayout coordinatorLayout, V v5) {
            this.f6201a = coordinatorLayout;
            this.f6202c = v5;
        }

        @Override // java.lang.Runnable
        public final void run() {
            b bVar;
            OverScroller overScroller;
            V v5 = this.f6202c;
            if (v5 == null || (overScroller = (bVar = b.this).f6196d) == null) {
                return;
            }
            boolean zComputeScrollOffset = overScroller.computeScrollOffset();
            CoordinatorLayout coordinatorLayout = this.f6201a;
            if (!zComputeScrollOffset) {
                bVar.y(v5, coordinatorLayout);
                return;
            }
            bVar.A(coordinatorLayout, v5, bVar.f6196d.getCurrY());
            WeakHashMap<View, v> weakHashMap = p.f3208a;
            v5.postOnAnimation(this);
        }
    }

    public b() {
        this.f = -1;
        this.f6199h = -1;
    }

    public b(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f = -1;
        this.f6199h = -1;
    }

    public final void A(CoordinatorLayout coordinatorLayout, View view, int i5) {
        z(coordinatorLayout, view, i5, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    public boolean u(V v5) {
        return false;
    }

    public int v(V v5) {
        return -v5.getHeight();
    }

    public int w(V v5) {
        return v5.getHeight();
    }

    public int x() {
        return s();
    }

    public void y(View view, CoordinatorLayout coordinatorLayout) {
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean g(CoordinatorLayout coordinatorLayout, V v5, MotionEvent motionEvent) {
        int iFindPointerIndex;
        if (this.f6199h < 0) {
            this.f6199h = ViewConfiguration.get(coordinatorLayout.getContext()).getScaledTouchSlop();
        }
        if (motionEvent.getActionMasked() == 2 && this.f6197e) {
            int i5 = this.f;
            if (i5 == -1 || (iFindPointerIndex = motionEvent.findPointerIndex(i5)) == -1) {
                return false;
            }
            int y5 = (int) motionEvent.getY(iFindPointerIndex);
            if (Math.abs(y5 - this.f6198g) > this.f6199h) {
                this.f6198g = y5;
                return true;
            }
        }
        if (motionEvent.getActionMasked() == 0) {
            this.f = -1;
            int x5 = (int) motionEvent.getX();
            int y6 = (int) motionEvent.getY();
            boolean z5 = u(v5) && coordinatorLayout.p(v5, x5, y6);
            this.f6197e = z5;
            if (z5) {
                this.f6198g = y6;
                this.f = motionEvent.getPointerId(0);
                if (this.f6200i == null) {
                    this.f6200i = VelocityTracker.obtain();
                }
                OverScroller overScroller = this.f6196d;
                if (overScroller != null && !overScroller.isFinished()) {
                    this.f6196d.abortAnimation();
                    return true;
                }
            }
        }
        VelocityTracker velocityTracker = this.f6200i;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00db A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:47:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean r(CoordinatorLayout coordinatorLayout, V v5, MotionEvent motionEvent) {
        boolean z5;
        VelocityTracker velocityTracker;
        VelocityTracker velocityTracker2;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f);
                if (iFindPointerIndex == -1) {
                    return false;
                }
                int y5 = (int) motionEvent.getY(iFindPointerIndex);
                int i5 = this.f6198g - y5;
                this.f6198g = y5;
                z(coordinatorLayout, v5, x() - i5, v(v5), 0);
            } else if (actionMasked != 3) {
                if (actionMasked == 6) {
                    int i6 = motionEvent.getActionIndex() == 0 ? 1 : 0;
                    this.f = motionEvent.getPointerId(i6);
                    this.f6198g = (int) (motionEvent.getY(i6) + 0.5f);
                }
            }
            z5 = false;
            velocityTracker2 = this.f6200i;
            if (velocityTracker2 != null) {
                velocityTracker2.addMovement(motionEvent);
            }
            return !this.f6197e || z5;
        }
        VelocityTracker velocityTracker3 = this.f6200i;
        if (velocityTracker3 != null) {
            velocityTracker3.addMovement(motionEvent);
            this.f6200i.computeCurrentVelocity(1000);
            float yVelocity = this.f6200i.getYVelocity(this.f);
            int i7 = -w(v5);
            Runnable runnable = this.f6195c;
            if (runnable != null) {
                v5.removeCallbacks(runnable);
                this.f6195c = null;
            }
            if (this.f6196d == null) {
                this.f6196d = new OverScroller(v5.getContext());
            }
            this.f6196d.fling(0, s(), 0, Math.round(yVelocity), 0, 0, i7, 0);
            if (this.f6196d.computeScrollOffset()) {
                a aVar = new a(coordinatorLayout, v5);
                this.f6195c = aVar;
                WeakHashMap<View, v> weakHashMap = p.f3208a;
                v5.postOnAnimation(aVar);
            } else {
                y(v5, coordinatorLayout);
            }
            z5 = true;
        }
        this.f6197e = false;
        this.f = -1;
        velocityTracker = this.f6200i;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f6200i = null;
        }
        velocityTracker2 = this.f6200i;
        if (velocityTracker2 != null) {
        }
        if (this.f6197e) {
            return true;
        }
        z5 = false;
        this.f6197e = false;
        this.f = -1;
        velocityTracker = this.f6200i;
        if (velocityTracker != null) {
        }
        velocityTracker2 = this.f6200i;
        if (velocityTracker2 != null) {
        }
        if (this.f6197e) {
        }
    }

    public int z(CoordinatorLayout coordinatorLayout, V v5, int i5, int i6, int i7) {
        int iT;
        int iS = s();
        if (i6 != 0 && iS >= i6 && iS <= i7 && iS != (iT = c.a.t(i5, i6, i7))) {
            e eVar = this.f6207a;
            if (eVar != null) {
                if (eVar.f6212d != iT) {
                    eVar.f6212d = iT;
                    eVar.a();
                }
            } else {
                this.f6208b = iT;
            }
            return iS - iT;
        }
        return 0;
    }
}
