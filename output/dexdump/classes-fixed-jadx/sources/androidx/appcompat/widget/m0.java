package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class m0 implements i.f {
    public static final Method A;
    public static final Method B;
    public static final Method C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f853a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ListAdapter f854c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public h0 f855d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f857g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f858h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f860j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f861k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f862l;
    public b o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public View f865p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public AdapterView.OnItemClickListener f866q;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final Handler f870v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Rect f872x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f873y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final p f874z;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f856e = -2;
    public int f = -2;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f859i = 1002;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f863m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f864n = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final e f867r = new e();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final d f868s = new d();
    public final c t = new c();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final a f869u = new a();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final Rect f871w = new Rect();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            h0 h0Var = m0.this.f855d;
            if (h0Var != null) {
                h0Var.setListSelectionHidden(true);
                h0Var.requestLayout();
            }
        }
    }

    public class b extends DataSetObserver {
        public b() {
        }

        @Override // android.database.DataSetObserver
        public final void onChanged() {
            m0 m0Var = m0.this;
            if (m0Var.b()) {
                m0Var.d();
            }
        }

        @Override // android.database.DataSetObserver
        public final void onInvalidated() {
            m0.this.dismiss();
        }
    }

    public class c implements AbsListView.OnScrollListener {
        public c() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public final void onScroll(AbsListView absListView, int i5, int i6, int i7) {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public final void onScrollStateChanged(AbsListView absListView, int i5) {
            if (i5 == 1) {
                m0 m0Var = m0.this;
                if ((m0Var.f874z.getInputMethodMode() == 2) || m0Var.f874z.getContentView() == null) {
                    return;
                }
                Handler handler = m0Var.f870v;
                e eVar = m0Var.f867r;
                handler.removeCallbacks(eVar);
                eVar.run();
            }
        }
    }

    public class d implements View.OnTouchListener {
        public d() {
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            p pVar;
            int action = motionEvent.getAction();
            int x5 = (int) motionEvent.getX();
            int y5 = (int) motionEvent.getY();
            m0 m0Var = m0.this;
            if (action == 0 && (pVar = m0Var.f874z) != null && pVar.isShowing() && x5 >= 0) {
                p pVar2 = m0Var.f874z;
                if (x5 < pVar2.getWidth() && y5 >= 0 && y5 < pVar2.getHeight()) {
                    m0Var.f870v.postDelayed(m0Var.f867r, 250L);
                    return false;
                }
            }
            if (action != 1) {
                return false;
            }
            m0Var.f870v.removeCallbacks(m0Var.f867r);
            return false;
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            m0 m0Var = m0.this;
            h0 h0Var = m0Var.f855d;
            if (h0Var != null) {
                WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
                if (!h0Var.isAttachedToWindow() || m0Var.f855d.getCount() <= m0Var.f855d.getChildCount() || m0Var.f855d.getChildCount() > m0Var.f864n) {
                    return;
                }
                m0Var.f874z.setInputMethodMode(2);
                m0Var.d();
            }
        }
    }

    static {
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                A = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
                Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                C = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
                Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
        if (Build.VERSION.SDK_INT <= 23) {
            try {
                B = PopupWindow.class.getDeclaredMethod("getMaxAvailableHeight", View.class, Integer.TYPE, Boolean.TYPE);
            } catch (NoSuchMethodException unused3) {
                Log.i("ListPopupWindow", "Could not find method getMaxAvailableHeight(View, int, boolean) on PopupWindow. Oh well.");
            }
        }
    }

    public m0(Context context, AttributeSet attributeSet, int i5, int i6) {
        this.f853a = context;
        this.f870v = new Handler(context.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, c.a.f1946n, i5, i6);
        this.f857g = typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0);
        this.f858h = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.f860j = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        p pVar = new p(context, attributeSet, i5, i6);
        this.f874z = pVar;
        pVar.setInputMethodMode(1);
    }

    @Override // i.f
    public final boolean b() {
        return this.f874z.isShowing();
    }

    public final int c() {
        return this.f857g;
    }

    @Override // i.f
    public final void dismiss() {
        p pVar = this.f874z;
        pVar.dismiss();
        pVar.setContentView(null);
        this.f855d = null;
        this.f870v.removeCallbacks(this.f867r);
    }

    public final Drawable f() {
        return this.f874z.getBackground();
    }

    @Override // i.f
    public final h0 g() {
        return this.f855d;
    }

    public final void i(Drawable drawable) {
        this.f874z.setBackgroundDrawable(drawable);
    }

    public final void j(int i5) {
        this.f858h = i5;
        this.f860j = true;
    }

    public final void l(int i5) {
        this.f857g = i5;
    }

    public final int n() {
        if (this.f860j) {
            return this.f858h;
        }
        return 0;
    }

    public void p(ListAdapter listAdapter) {
        b bVar = this.o;
        if (bVar == null) {
            this.o = new b();
        } else {
            ListAdapter listAdapter2 = this.f854c;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(bVar);
            }
        }
        this.f854c = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.o);
        }
        h0 h0Var = this.f855d;
        if (h0Var != null) {
            h0Var.setAdapter(this.f854c);
        }
    }

    public h0 q(Context context, boolean z5) {
        return new h0(context, z5);
    }

    @Override // i.f
    public final void d() {
        int i5;
        int maxAvailableHeight;
        int paddingBottom;
        h0 h0Var;
        h0 h0Var2 = this.f855d;
        p pVar = this.f874z;
        Context context = this.f853a;
        if (h0Var2 == null) {
            h0 h0VarQ = q(context, !this.f873y);
            this.f855d = h0VarQ;
            h0VarQ.setAdapter(this.f854c);
            this.f855d.setOnItemClickListener(this.f866q);
            this.f855d.setFocusable(true);
            this.f855d.setFocusableInTouchMode(true);
            this.f855d.setOnItemSelectedListener(new l0(this));
            this.f855d.setOnScrollListener(this.t);
            pVar.setContentView(this.f855d);
        }
        Drawable background = pVar.getBackground();
        Rect rect = this.f871w;
        if (background != null) {
            background.getPadding(rect);
            int i6 = rect.top;
            i5 = rect.bottom + i6;
            if (!this.f860j) {
                this.f858h = -i6;
            }
        } else {
            rect.setEmpty();
            i5 = 0;
        }
        boolean z5 = pVar.getInputMethodMode() == 2;
        View view = this.f865p;
        int i7 = this.f858h;
        if (Build.VERSION.SDK_INT <= 23) {
            Method method = B;
            if (method != null) {
                try {
                    maxAvailableHeight = ((Integer) method.invoke(pVar, view, Integer.valueOf(i7), Boolean.valueOf(z5))).intValue();
                } catch (Exception unused) {
                    Log.i("ListPopupWindow", "Could not call getMaxAvailableHeightMethod(View, int, boolean) on PopupWindow. Using the public version.");
                    maxAvailableHeight = pVar.getMaxAvailableHeight(view, i7);
                }
            } else {
                maxAvailableHeight = pVar.getMaxAvailableHeight(view, i7);
            }
        } else {
            maxAvailableHeight = pVar.getMaxAvailableHeight(view, i7, z5);
        }
        int i8 = this.f856e;
        if (i8 == -1) {
            paddingBottom = maxAvailableHeight + i5;
        } else {
            int i9 = this.f;
            int iA = this.f855d.a(i9 != -2 ? i9 != -1 ? View.MeasureSpec.makeMeasureSpec(i9, 1073741824) : View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), 1073741824) : View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), Integer.MIN_VALUE), maxAvailableHeight + 0);
            paddingBottom = iA + (iA > 0 ? this.f855d.getPaddingBottom() + this.f855d.getPaddingTop() + i5 + 0 : 0);
        }
        boolean z6 = pVar.getInputMethodMode() == 2;
        j0.e.b(pVar, this.f859i);
        if (pVar.isShowing()) {
            View view2 = this.f865p;
            WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
            if (view2.isAttachedToWindow()) {
                int width = this.f;
                if (width == -1) {
                    width = -1;
                } else if (width == -2) {
                    width = this.f865p.getWidth();
                }
                if (i8 == -1) {
                    i8 = z6 ? paddingBottom : -1;
                    int i10 = this.f;
                    if (z6) {
                        pVar.setWidth(i10 == -1 ? -1 : 0);
                        pVar.setHeight(0);
                    } else {
                        pVar.setWidth(i10 == -1 ? -1 : 0);
                        pVar.setHeight(-1);
                    }
                } else if (i8 == -2) {
                    i8 = paddingBottom;
                }
                pVar.setOutsideTouchable(true);
                View view3 = this.f865p;
                int i11 = this.f857g;
                int i12 = this.f858h;
                if (width < 0) {
                    width = -1;
                }
                pVar.update(view3, i11, i12, width, i8 < 0 ? -1 : i8);
                return;
            }
            return;
        }
        int width2 = this.f;
        if (width2 == -1) {
            width2 = -1;
        } else if (width2 == -2) {
            width2 = this.f865p.getWidth();
        }
        if (i8 == -1) {
            i8 = -1;
        } else if (i8 == -2) {
            i8 = paddingBottom;
        }
        pVar.setWidth(width2);
        pVar.setHeight(i8);
        if (Build.VERSION.SDK_INT <= 28) {
            Method method2 = A;
            if (method2 != null) {
                try {
                    method2.invoke(pVar, Boolean.TRUE);
                } catch (Exception unused2) {
                    Log.i("ListPopupWindow", "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
                }
            }
        } else {
            pVar.setIsClippedToScreen(true);
        }
        pVar.setOutsideTouchable(true);
        pVar.setTouchInterceptor(this.f868s);
        if (this.f862l) {
            j0.e.a(pVar, this.f861k);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Method method3 = C;
            if (method3 != null) {
                try {
                    method3.invoke(pVar, this.f872x);
                } catch (Exception e5) {
                    Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e5);
                }
            }
        } else {
            pVar.setEpicenterBounds(this.f872x);
        }
        pVar.showAsDropDown(this.f865p, this.f857g, this.f858h, this.f863m);
        this.f855d.setSelection(-1);
        if ((!this.f873y || this.f855d.isInTouchMode()) && (h0Var = this.f855d) != null) {
            h0Var.setListSelectionHidden(true);
            h0Var.requestLayout();
        }
        if (this.f873y) {
            return;
        }
        this.f870v.post(this.f869u);
    }

    public final void r(int i5) {
        Drawable background = this.f874z.getBackground();
        if (background == null) {
            this.f = i5;
            return;
        }
        Rect rect = this.f871w;
        background.getPadding(rect);
        this.f = rect.left + rect.right + i5;
    }
}
