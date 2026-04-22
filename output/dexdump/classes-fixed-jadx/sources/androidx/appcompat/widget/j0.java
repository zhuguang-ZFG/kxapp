package androidx.appcompat.widget;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public abstract class j0 implements View.OnTouchListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f820a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f821c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f822d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final View f823e;
    public a f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public b f824g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f825h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f826i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int[] f827j = new int[2];

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ViewParent parent = j0.this.f823e.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            j0 j0Var = j0.this;
            j0Var.a();
            View view = j0Var.f823e;
            if (view.isEnabled() && !view.isLongClickable() && j0Var.c()) {
                view.getParent().requestDisallowInterceptTouchEvent(true);
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                view.onTouchEvent(motionEventObtain);
                motionEventObtain.recycle();
                j0Var.f825h = true;
            }
        }
    }

    public j0(View view) {
        this.f823e = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.f820a = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.f821c = tapTimeout;
        this.f822d = (ViewConfiguration.getLongPressTimeout() + tapTimeout) / 2;
    }

    public final void a() {
        b bVar = this.f824g;
        View view = this.f823e;
        if (bVar != null) {
            view.removeCallbacks(bVar);
        }
        a aVar = this.f;
        if (aVar != null) {
            view.removeCallbacks(aVar);
        }
    }

    public abstract i.f b();

    public abstract boolean c();

    public boolean d() {
        i.f fVarB = b();
        if (fVarB == null || !fVarB.b()) {
            return true;
        }
        fVarB.dismiss();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.f825h = false;
        this.f826i = -1;
        a aVar = this.f;
        if (aVar != null) {
            this.f823e.removeCallbacks(aVar);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x010c  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z5;
        boolean z6;
        boolean z7;
        h0 h0VarG;
        boolean z8 = this.f825h;
        View view2 = this.f823e;
        if (z8) {
            i.f fVarB = b();
            if (fVarB == null || !fVarB.b() || (h0VarG = fVarB.g()) == null || !h0VarG.isShown()) {
                z7 = false;
                z6 = (z7 && d()) ? false : true;
            } else {
                MotionEvent motionEventObtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
                int[] iArr = this.f827j;
                view2.getLocationOnScreen(iArr);
                motionEventObtainNoHistory.offsetLocation(iArr[0], iArr[1]);
                h0VarG.getLocationOnScreen(iArr);
                motionEventObtainNoHistory.offsetLocation(-iArr[0], -iArr[1]);
                boolean zB = h0VarG.b(motionEventObtainNoHistory, this.f826i);
                motionEventObtainNoHistory.recycle();
                int actionMasked = motionEvent.getActionMasked();
                boolean z9 = (actionMasked == 1 || actionMasked == 3) ? false : true;
                if (zB && z9) {
                    z7 = true;
                }
                if (z7) {
                }
            }
        } else if (view2.isEnabled()) {
            int actionMasked2 = motionEvent.getActionMasked();
            if (actionMasked2 == 0) {
                this.f826i = motionEvent.getPointerId(0);
                if (this.f == null) {
                    this.f = new a();
                }
                view2.postDelayed(this.f, this.f821c);
                if (this.f824g == null) {
                    this.f824g = new b();
                }
                view2.postDelayed(this.f824g, this.f822d);
            } else if (actionMasked2 == 1) {
                a();
            } else if (actionMasked2 == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f826i);
                if (iFindPointerIndex >= 0) {
                    float x5 = motionEvent.getX(iFindPointerIndex);
                    float y5 = motionEvent.getY(iFindPointerIndex);
                    float f = this.f820a;
                    float f5 = -f;
                    if (!(x5 >= f5 && y5 >= f5 && x5 < ((float) (view2.getRight() - view2.getLeft())) + f && y5 < ((float) (view2.getBottom() - view2.getTop())) + f)) {
                        a();
                        view2.getParent().requestDisallowInterceptTouchEvent(true);
                        z5 = true;
                    }
                    z6 = z5 && c();
                    if (z6) {
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                        view2.onTouchEvent(motionEventObtain);
                        motionEventObtain.recycle();
                    }
                }
            } else if (actionMasked2 == 3) {
            }
            z5 = false;
            if (z5) {
                if (z6) {
                }
            }
        } else {
            z5 = false;
            if (z5) {
            }
        }
        this.f825h = z6;
        return z6 || z8;
    }
}
