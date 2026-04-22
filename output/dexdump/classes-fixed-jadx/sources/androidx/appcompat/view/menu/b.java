package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.Log;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.widget.h0;
import androidx.appcompat.widget.n0;
import androidx.appcompat.widget.o0;
import com.kvenjoy.kdraw.R;
import g0.p;
import g0.v;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class b extends i.d implements View.OnKeyListener, PopupWindow.OnDismissListener {
    public PopupWindow.OnDismissListener A;
    public boolean B;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f372c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f373d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f374e;
    public final int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f375g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Handler f376h;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public View f383p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public View f384q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f385r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f386s;
    public boolean t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f387u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f388v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f390x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public j.a f391y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public ViewTreeObserver f392z;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f377i = new ArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f378j = new ArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final a f379k = new a();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ViewOnAttachStateChangeListenerC0006b f380l = new ViewOnAttachStateChangeListenerC0006b();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final c f381m = new c();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f382n = 0;
    public int o = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f389w = false;

    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            b bVar = b.this;
            if (bVar.b()) {
                ArrayList arrayList = bVar.f378j;
                if (arrayList.size() <= 0 || ((d) arrayList.get(0)).f396a.f873y) {
                    return;
                }
                View view = bVar.f384q;
                if (view == null || !view.isShown()) {
                    bVar.dismiss();
                    return;
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((d) it.next()).f396a.d();
                }
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.b$b, reason: collision with other inner class name */
    public class ViewOnAttachStateChangeListenerC0006b implements View.OnAttachStateChangeListener {
        public ViewOnAttachStateChangeListenerC0006b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            b bVar = b.this;
            ViewTreeObserver viewTreeObserver = bVar.f392z;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    bVar.f392z = view.getViewTreeObserver();
                }
                bVar.f392z.removeGlobalOnLayoutListener(bVar.f379k);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    public class c implements n0 {
        public c() {
        }

        @Override // androidx.appcompat.widget.n0
        public final void a(f fVar, MenuItem menuItem) {
            b.this.f376h.removeCallbacksAndMessages(fVar);
        }

        @Override // androidx.appcompat.widget.n0
        public final void e(f fVar, h hVar) {
            b bVar = b.this;
            bVar.f376h.removeCallbacksAndMessages(null);
            ArrayList arrayList = bVar.f378j;
            int size = arrayList.size();
            int i5 = 0;
            while (true) {
                if (i5 >= size) {
                    i5 = -1;
                    break;
                } else if (fVar == ((d) arrayList.get(i5)).f397b) {
                    break;
                } else {
                    i5++;
                }
            }
            if (i5 == -1) {
                return;
            }
            int i6 = i5 + 1;
            bVar.f376h.postAtTime(new androidx.appcompat.view.menu.c(this, i6 < arrayList.size() ? (d) arrayList.get(i6) : null, hVar, fVar), fVar, SystemClock.uptimeMillis() + 200);
        }
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final o0 f396a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final f f397b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f398c;

        public d(o0 o0Var, f fVar, int i5) {
            this.f396a = o0Var;
            this.f397b = fVar;
            this.f398c = i5;
        }
    }

    @Override // i.f
    public final boolean b() {
        ArrayList arrayList = this.f378j;
        return arrayList.size() > 0 && ((d) arrayList.get(0)).f396a.b();
    }

    @Override // i.f
    public final void d() {
        if (b()) {
            return;
        }
        ArrayList arrayList = this.f377i;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            x((f) it.next());
        }
        arrayList.clear();
        View view = this.f383p;
        this.f384q = view;
        if (view != null) {
            boolean z5 = this.f392z == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.f392z = viewTreeObserver;
            if (z5) {
                viewTreeObserver.addOnGlobalLayoutListener(this.f379k);
            }
            this.f384q.addOnAttachStateChangeListener(this.f380l);
        }
    }

    @Override // i.f
    public final void dismiss() {
        ArrayList arrayList = this.f378j;
        int size = arrayList.size();
        if (size <= 0) {
            return;
        }
        d[] dVarArr = (d[]) arrayList.toArray(new d[size]);
        while (true) {
            size--;
            if (size < 0) {
                return;
            }
            d dVar = dVarArr[size];
            if (dVar.f396a.b()) {
                dVar.f396a.dismiss();
            }
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public final void f(Parcelable parcelable) {
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean j() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.j
    public final Parcelable k() {
        return null;
    }

    @Override // androidx.appcompat.view.menu.j
    public final void l(j.a aVar) {
        this.f391y = aVar;
    }

    @Override // i.d
    public final void n(f fVar) {
        fVar.b(this, this.f372c);
        if (b()) {
            x(fVar);
        } else {
            this.f377i.add(fVar);
        }
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        d dVar;
        ArrayList arrayList = this.f378j;
        int size = arrayList.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size) {
                dVar = null;
                break;
            }
            dVar = (d) arrayList.get(i5);
            if (!dVar.f396a.b()) {
                break;
            } else {
                i5++;
            }
        }
        if (dVar != null) {
            dVar.f397b.c(false);
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i5, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i5 != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // i.d
    public final void q(boolean z5) {
        this.f389w = z5;
    }

    @Override // i.d
    public final void s(int i5) {
        this.f386s = true;
        this.f387u = i5;
    }

    @Override // i.d
    public final void t(PopupWindow.OnDismissListener onDismissListener) {
        this.A = onDismissListener;
    }

    @Override // i.d
    public final void u(boolean z5) {
        this.f390x = z5;
    }

    @Override // i.d
    public final void v(int i5) {
        this.t = true;
        this.f388v = i5;
    }

    @Override // androidx.appcompat.view.menu.j
    public final void a(f fVar, boolean z5) {
        int i5;
        ArrayList arrayList = this.f378j;
        int size = arrayList.size();
        int i6 = 0;
        while (true) {
            if (i6 >= size) {
                i6 = -1;
                break;
            } else if (fVar == ((d) arrayList.get(i6)).f397b) {
                break;
            } else {
                i6++;
            }
        }
        if (i6 < 0) {
            return;
        }
        int i7 = i6 + 1;
        if (i7 < arrayList.size()) {
            ((d) arrayList.get(i7)).f397b.c(false);
        }
        d dVar = (d) arrayList.remove(i6);
        dVar.f397b.r(this);
        boolean z6 = this.B;
        o0 o0Var = dVar.f396a;
        if (z6) {
            if (Build.VERSION.SDK_INT >= 23) {
                o0Var.f874z.setExitTransition(null);
            } else {
                o0Var.getClass();
            }
            o0Var.f874z.setAnimationStyle(0);
        }
        o0Var.dismiss();
        int size2 = arrayList.size();
        if (size2 > 0) {
            i5 = ((d) arrayList.get(size2 - 1)).f398c;
        } else {
            View view = this.f383p;
            WeakHashMap<View, v> weakHashMap = p.f3208a;
            i5 = view.getLayoutDirection() == 1 ? 0 : 1;
        }
        this.f385r = i5;
        if (size2 != 0) {
            if (z5) {
                ((d) arrayList.get(0)).f397b.c(false);
                return;
            }
            return;
        }
        dismiss();
        j.a aVar = this.f391y;
        if (aVar != null) {
            aVar.a(fVar, true);
        }
        ViewTreeObserver viewTreeObserver = this.f392z;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.f392z.removeGlobalOnLayoutListener(this.f379k);
            }
            this.f392z = null;
        }
        this.f384q.removeOnAttachStateChangeListener(this.f380l);
        this.A.onDismiss();
    }

    @Override // i.f
    public final h0 g() {
        ArrayList arrayList = this.f378j;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((d) arrayList.get(arrayList.size() - 1)).f396a.f855d;
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean h(m mVar) {
        for (d dVar : this.f378j) {
            if (mVar == dVar.f397b) {
                dVar.f396a.f855d.requestFocus();
                return true;
            }
        }
        if (!mVar.hasVisibleItems()) {
            return false;
        }
        n(mVar);
        j.a aVar = this.f391y;
        if (aVar != null) {
            aVar.b(mVar);
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.j
    public final void i(boolean z5) {
        Iterator it = this.f378j.iterator();
        while (it.hasNext()) {
            ListAdapter adapter = ((d) it.next()).f396a.f855d.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((e) adapter).notifyDataSetChanged();
        }
    }

    @Override // i.d
    public final void p(View view) {
        if (this.f383p != view) {
            this.f383p = view;
            int i5 = this.f382n;
            WeakHashMap<View, v> weakHashMap = p.f3208a;
            this.o = Gravity.getAbsoluteGravity(i5, view.getLayoutDirection());
        }
    }

    @Override // i.d
    public final void r(int i5) {
        if (this.f382n != i5) {
            this.f382n = i5;
            View view = this.f383p;
            WeakHashMap<View, v> weakHashMap = p.f3208a;
            this.o = Gravity.getAbsoluteGravity(i5, view.getLayoutDirection());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0096  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void x(f fVar) {
        View childAt;
        d dVar;
        char c6;
        int i5;
        int i6;
        int width;
        MenuItem item;
        e eVar;
        int headersCount;
        int firstVisiblePosition;
        Context context = this.f372c;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        e eVar2 = new e(fVar, layoutInflaterFrom, this.f375g, R.layout.abc_cascading_menu_item_layout);
        if (!b() && this.f389w) {
            eVar2.f412d = true;
        } else if (b()) {
            eVar2.f412d = i.d.w(fVar);
        }
        int iO = i.d.o(eVar2, context, this.f373d);
        o0 o0Var = new o0(context, this.f374e, this.f);
        o0Var.D = this.f381m;
        o0Var.f866q = this;
        androidx.appcompat.widget.p pVar = o0Var.f874z;
        pVar.setOnDismissListener(this);
        o0Var.f865p = this.f383p;
        o0Var.f863m = this.o;
        o0Var.f873y = true;
        pVar.setFocusable(true);
        pVar.setInputMethodMode(2);
        o0Var.p(eVar2);
        o0Var.r(iO);
        o0Var.f863m = this.o;
        ArrayList arrayList = this.f378j;
        if (arrayList.size() > 0) {
            dVar = (d) arrayList.get(arrayList.size() - 1);
            f fVar2 = dVar.f397b;
            int size = fVar2.size();
            int i7 = 0;
            while (true) {
                if (i7 >= size) {
                    item = null;
                    break;
                }
                item = fVar2.getItem(i7);
                if (item.hasSubMenu() && fVar == item.getSubMenu()) {
                    break;
                } else {
                    i7++;
                }
            }
            if (item == null) {
                childAt = null;
            } else {
                h0 h0Var = dVar.f396a.f855d;
                ListAdapter adapter = h0Var.getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    headersCount = headerViewListAdapter.getHeadersCount();
                    eVar = (e) headerViewListAdapter.getWrappedAdapter();
                } else {
                    eVar = (e) adapter;
                    headersCount = 0;
                }
                int count = eVar.getCount();
                int i8 = 0;
                while (true) {
                    if (i8 >= count) {
                        i8 = -1;
                        break;
                    } else if (item == eVar.getItem(i8)) {
                        break;
                    } else {
                        i8++;
                    }
                }
                if (i8 != -1 && (firstVisiblePosition = (i8 + headersCount) - h0Var.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < h0Var.getChildCount()) {
                    childAt = h0Var.getChildAt(firstVisiblePosition);
                }
            }
        } else {
            childAt = null;
            dVar = null;
        }
        if (childAt != null) {
            if (Build.VERSION.SDK_INT <= 28) {
                Method method = o0.E;
                if (method != null) {
                    try {
                        method.invoke(pVar, Boolean.FALSE);
                    } catch (Exception unused) {
                        Log.i("MenuPopupWindow", "Could not invoke setTouchModal() on PopupWindow. Oh well.");
                    }
                }
            } else {
                pVar.setTouchModal(false);
            }
            int i9 = Build.VERSION.SDK_INT;
            if (i9 >= 23) {
                pVar.setEnterTransition(null);
            }
            h0 h0Var2 = ((d) arrayList.get(arrayList.size() - 1)).f396a.f855d;
            int[] iArr = new int[2];
            h0Var2.getLocationOnScreen(iArr);
            Rect rect = new Rect();
            this.f384q.getWindowVisibleDisplayFrame(rect);
            int i10 = (this.f385r != 1 ? iArr[0] - iO >= 0 : (h0Var2.getWidth() + iArr[0]) + iO > rect.right) ? 0 : 1;
            boolean z5 = i10 == 1;
            this.f385r = i10;
            if (i9 >= 26) {
                o0Var.f865p = childAt;
                i6 = 0;
                i5 = 0;
            } else {
                int[] iArr2 = new int[2];
                this.f383p.getLocationOnScreen(iArr2);
                int[] iArr3 = new int[2];
                childAt.getLocationOnScreen(iArr3);
                if ((this.o & 7) == 5) {
                    c6 = 0;
                    iArr2[0] = this.f383p.getWidth() + iArr2[0];
                    iArr3[0] = childAt.getWidth() + iArr3[0];
                } else {
                    c6 = 0;
                }
                i5 = iArr3[c6] - iArr2[c6];
                i6 = iArr3[1] - iArr2[1];
            }
            if ((this.o & 5) != 5) {
                width = z5 ? i5 + childAt.getWidth() : i5 - iO;
                o0Var.f857g = width;
                o0Var.f862l = true;
                o0Var.f861k = true;
                o0Var.j(i6);
            } else if (z5) {
                width = i5 + iO;
                o0Var.f857g = width;
                o0Var.f862l = true;
                o0Var.f861k = true;
                o0Var.j(i6);
            } else {
                iO = childAt.getWidth();
                o0Var.f857g = width;
                o0Var.f862l = true;
                o0Var.f861k = true;
                o0Var.j(i6);
            }
        } else {
            if (this.f386s) {
                o0Var.f857g = this.f387u;
            }
            if (this.t) {
                o0Var.j(this.f388v);
            }
            Rect rect2 = this.f3405a;
            o0Var.f872x = rect2 != null ? new Rect(rect2) : null;
        }
        arrayList.add(new d(o0Var, fVar, this.f385r));
        o0Var.d();
        h0 h0Var3 = o0Var.f855d;
        h0Var3.setOnKeyListener(this);
        if (dVar == null && this.f390x && fVar.f427m != null) {
            FrameLayout frameLayout = (FrameLayout) layoutInflaterFrom.inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) h0Var3, false);
            TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(fVar.f427m);
            h0Var3.addHeaderView(frameLayout, null, false);
            o0Var.d();
        }
    }

    public b(Context context, View view, int i5, int i6, boolean z5) {
        this.f372c = context;
        this.f383p = view;
        this.f374e = i5;
        this.f = i6;
        this.f375g = z5;
        WeakHashMap<View, v> weakHashMap = p.f3208a;
        this.f385r = view.getLayoutDirection() != 1 ? 1 : 0;
        Resources resources = context.getResources();
        this.f373d = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f376h = new Handler();
    }
}
