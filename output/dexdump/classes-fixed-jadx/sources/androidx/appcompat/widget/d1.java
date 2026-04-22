package androidx.appcompat.widget;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import com.kvenjoy.kdraw.R;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class d1 implements View.OnLongClickListener, View.OnHoverListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static d1 f757k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static d1 f758l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f759a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CharSequence f760c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f761d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f762e = new a();
    public final b f = new b();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f763g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f764h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public e1 f765i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f766j;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            d1.this.c(false);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            d1.this.a();
        }
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        this.f763g = view.getWidth() / 2;
        this.f764h = view.getHeight() / 2;
        c(true);
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        a();
    }

    public static void b(d1 d1Var) {
        d1 d1Var2 = f757k;
        if (d1Var2 != null) {
            d1Var2.f759a.removeCallbacks(d1Var2.f762e);
        }
        f757k = d1Var;
        if (d1Var != null) {
            d1Var.f759a.postDelayed(d1Var.f762e, ViewConfiguration.getLongPressTimeout());
        }
    }

    public final void a() {
        d1 d1Var = f758l;
        View view = this.f759a;
        if (d1Var == this) {
            f758l = null;
            e1 e1Var = this.f765i;
            if (e1Var != null) {
                View view2 = e1Var.f775b;
                if (view2.getParent() != null) {
                    ((WindowManager) e1Var.f774a.getSystemService("window")).removeView(view2);
                }
                this.f765i = null;
                this.f763g = Integer.MAX_VALUE;
                this.f764h = Integer.MAX_VALUE;
                view.removeOnAttachStateChangeListener(this);
            } else {
                Log.e("TooltipCompatHandler", "sActiveHandler.mPopup == null");
            }
        }
        if (f757k == this) {
            b(null);
        }
        view.removeCallbacks(this.f);
    }

    public final void c(boolean z5) {
        int height;
        int i5;
        String str;
        int i6;
        String str2;
        long longPressTimeout;
        long j5;
        long j6;
        WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
        View view = this.f759a;
        if (view.isAttachedToWindow()) {
            b(null);
            d1 d1Var = f758l;
            if (d1Var != null) {
                d1Var.a();
            }
            f758l = this;
            this.f766j = z5;
            e1 e1Var = new e1(view.getContext());
            this.f765i = e1Var;
            int width = this.f763g;
            int i7 = this.f764h;
            boolean z6 = this.f766j;
            View view2 = e1Var.f775b;
            boolean z7 = view2.getParent() != null;
            Context context = e1Var.f774a;
            if (z7) {
                if (view2.getParent() != null) {
                    ((WindowManager) context.getSystemService("window")).removeView(view2);
                }
            }
            e1Var.f776c.setText(this.f760c);
            WindowManager.LayoutParams layoutParams = e1Var.f777d;
            layoutParams.token = view.getApplicationWindowToken();
            int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(R.dimen.tooltip_precise_anchor_threshold);
            if (view.getWidth() < dimensionPixelOffset) {
                width = view.getWidth() / 2;
            }
            if (view.getHeight() >= dimensionPixelOffset) {
                int dimensionPixelOffset2 = context.getResources().getDimensionPixelOffset(R.dimen.tooltip_precise_anchor_extra_offset);
                height = i7 + dimensionPixelOffset2;
                i5 = i7 - dimensionPixelOffset2;
            } else {
                height = view.getHeight();
                i5 = 0;
            }
            layoutParams.gravity = 49;
            int dimensionPixelOffset3 = context.getResources().getDimensionPixelOffset(z6 ? R.dimen.tooltip_y_offset_touch : R.dimen.tooltip_y_offset_non_touch);
            View rootView = view.getRootView();
            ViewGroup.LayoutParams layoutParams2 = rootView.getLayoutParams();
            if (!(layoutParams2 instanceof WindowManager.LayoutParams) || ((WindowManager.LayoutParams) layoutParams2).type != 2) {
                Context context2 = view.getContext();
                while (true) {
                    if (!(context2 instanceof ContextWrapper)) {
                        break;
                    }
                    if (context2 instanceof Activity) {
                        rootView = ((Activity) context2).getWindow().getDecorView();
                        break;
                    }
                    context2 = ((ContextWrapper) context2).getBaseContext();
                }
            }
            if (rootView == null) {
                Log.e("TooltipPopup", "Cannot find app view");
                str2 = "window";
            } else {
                Rect rect = e1Var.f778e;
                rootView.getWindowVisibleDisplayFrame(rect);
                if (rect.left >= 0 || rect.top >= 0) {
                    str = "window";
                    i6 = 0;
                } else {
                    Resources resources = context.getResources();
                    str = "window";
                    int identifier = resources.getIdentifier("status_bar_height", "dimen", "android");
                    int dimensionPixelSize = identifier != 0 ? resources.getDimensionPixelSize(identifier) : 0;
                    DisplayMetrics displayMetrics = resources.getDisplayMetrics();
                    i6 = 0;
                    rect.set(0, dimensionPixelSize, displayMetrics.widthPixels, displayMetrics.heightPixels);
                }
                int[] iArr = e1Var.f779g;
                rootView.getLocationOnScreen(iArr);
                int[] iArr2 = e1Var.f;
                view.getLocationOnScreen(iArr2);
                int i8 = iArr2[i6] - iArr[i6];
                iArr2[i6] = i8;
                iArr2[1] = iArr2[1] - iArr[1];
                layoutParams.x = (i8 + width) - (rootView.getWidth() / 2);
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i6, i6);
                view2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                int measuredHeight = view2.getMeasuredHeight();
                int i9 = iArr2[1];
                int i10 = ((i5 + i9) - dimensionPixelOffset3) - measuredHeight;
                int i11 = i9 + height + dimensionPixelOffset3;
                if (!z6 ? measuredHeight + i11 <= rect.height() : i10 < 0) {
                    layoutParams.y = i10;
                } else {
                    layoutParams.y = i11;
                }
                str2 = str;
            }
            ((WindowManager) context.getSystemService(str2)).addView(view2, layoutParams);
            view.addOnAttachStateChangeListener(this);
            if (this.f766j) {
                j6 = 2500;
            } else {
                if ((view.getWindowSystemUiVisibility() & 1) == 1) {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j5 = 3000;
                } else {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j5 = 15000;
                }
                j6 = j5 - longPressTimeout;
            }
            b bVar = this.f;
            view.removeCallbacks(bVar);
            view.postDelayed(bVar, j6);
        }
    }

    @Override // android.view.View.OnHoverListener
    public final boolean onHover(View view, MotionEvent motionEvent) {
        boolean z5;
        if (this.f765i != null && this.f766j) {
            return false;
        }
        View view2 = this.f759a;
        AccessibilityManager accessibilityManager = (AccessibilityManager) view2.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 7) {
            if (action == 10) {
                this.f763g = Integer.MAX_VALUE;
                this.f764h = Integer.MAX_VALUE;
                a();
            }
        } else if (view2.isEnabled() && this.f765i == null) {
            int x5 = (int) motionEvent.getX();
            int y5 = (int) motionEvent.getY();
            int iAbs = Math.abs(x5 - this.f763g);
            int i5 = this.f761d;
            if (iAbs > i5 || Math.abs(y5 - this.f764h) > i5) {
                this.f763g = x5;
                this.f764h = y5;
                z5 = true;
            } else {
                z5 = false;
            }
            if (z5) {
                b(this);
            }
        }
        return false;
    }

    public d1(CharSequence charSequence, View view) {
        int scaledTouchSlop;
        this.f759a = view;
        this.f760c = charSequence;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(view.getContext());
        Method method = g0.s.f3224a;
        if (Build.VERSION.SDK_INT >= 28) {
            scaledTouchSlop = viewConfiguration.getScaledHoverSlop();
        } else {
            scaledTouchSlop = viewConfiguration.getScaledTouchSlop() / 2;
        }
        this.f761d = scaledTouchSlop;
        this.f763g = Integer.MAX_VALUE;
        this.f764h = Integer.MAX_VALUE;
        view.setOnLongClickListener(this);
        view.setOnHoverListener(this);
    }
}
