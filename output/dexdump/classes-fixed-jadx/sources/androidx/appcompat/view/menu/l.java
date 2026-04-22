package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Parcelable;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.widget.h0;
import androidx.appcompat.widget.o0;
import androidx.appcompat.widget.p;
import com.kvenjoy.kdraw.R;
import g0.v;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class l extends i.d implements PopupWindow.OnDismissListener, View.OnKeyListener {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f476c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f477d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e f478e;
    public final boolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f479g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f480h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f481i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final o0 f482j;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public PopupWindow.OnDismissListener f485m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public View f486n;
    public View o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public j.a f487p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ViewTreeObserver f488q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f489r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f490s;
    public int t;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f492v;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final a f483k = new a();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final b f484l = new b();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f491u = 0;

    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            l lVar = l.this;
            if (!lVar.b() || lVar.f482j.f873y) {
                return;
            }
            View view = lVar.o;
            if (view == null || !view.isShown()) {
                lVar.dismiss();
            } else {
                lVar.f482j.d();
            }
        }
    }

    public class b implements View.OnAttachStateChangeListener {
        public b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            l lVar = l.this;
            ViewTreeObserver viewTreeObserver = lVar.f488q;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    lVar.f488q = view.getViewTreeObserver();
                }
                lVar.f488q.removeGlobalOnLayoutListener(lVar.f483k);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    public l(int i5, int i6, Context context, View view, f fVar, boolean z5) {
        this.f476c = context;
        this.f477d = fVar;
        this.f = z5;
        this.f478e = new e(fVar, LayoutInflater.from(context), z5, R.layout.abc_popup_menu_item_layout);
        this.f480h = i5;
        this.f481i = i6;
        Resources resources = context.getResources();
        this.f479g = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f486n = view;
        this.f482j = new o0(context, i5, i6);
        fVar.b(this, context);
    }

    @Override // androidx.appcompat.view.menu.j
    public final void a(f fVar, boolean z5) {
        if (fVar != this.f477d) {
            return;
        }
        dismiss();
        j.a aVar = this.f487p;
        if (aVar != null) {
            aVar.a(fVar, z5);
        }
    }

    @Override // i.f
    public final boolean b() {
        return !this.f489r && this.f482j.b();
    }

    @Override // i.f
    public final void dismiss() {
        if (b()) {
            this.f482j.dismiss();
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public final void f(Parcelable parcelable) {
    }

    @Override // i.f
    public final h0 g() {
        return this.f482j.f855d;
    }

    @Override // androidx.appcompat.view.menu.j
    public final void i(boolean z5) {
        this.f490s = false;
        e eVar = this.f478e;
        if (eVar != null) {
            eVar.notifyDataSetChanged();
        }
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
        this.f487p = aVar;
    }

    @Override // i.d
    public final void n(f fVar) {
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.f489r = true;
        this.f477d.c(true);
        ViewTreeObserver viewTreeObserver = this.f488q;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.f488q = this.o.getViewTreeObserver();
            }
            this.f488q.removeGlobalOnLayoutListener(this.f483k);
            this.f488q = null;
        }
        this.o.removeOnAttachStateChangeListener(this.f484l);
        PopupWindow.OnDismissListener onDismissListener = this.f485m;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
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
    public final void p(View view) {
        this.f486n = view;
    }

    @Override // i.d
    public final void q(boolean z5) {
        this.f478e.f412d = z5;
    }

    @Override // i.d
    public final void r(int i5) {
        this.f491u = i5;
    }

    @Override // i.d
    public final void s(int i5) {
        this.f482j.f857g = i5;
    }

    @Override // i.d
    public final void t(PopupWindow.OnDismissListener onDismissListener) {
        this.f485m = onDismissListener;
    }

    @Override // i.d
    public final void u(boolean z5) {
        this.f492v = z5;
    }

    @Override // i.d
    public final void v(int i5) {
        this.f482j.j(i5);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // i.f
    public final void d() {
        View view;
        boolean z5;
        Rect rect;
        boolean z6 = true;
        if (!b()) {
            if (!this.f489r && (view = this.f486n) != null) {
                this.o = view;
                o0 o0Var = this.f482j;
                o0Var.f874z.setOnDismissListener(this);
                o0Var.f866q = this;
                o0Var.f873y = true;
                p pVar = o0Var.f874z;
                pVar.setFocusable(true);
                View view2 = this.o;
                if (this.f488q == null) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
                this.f488q = viewTreeObserver;
                if (z5) {
                    viewTreeObserver.addOnGlobalLayoutListener(this.f483k);
                }
                view2.addOnAttachStateChangeListener(this.f484l);
                o0Var.f865p = view2;
                o0Var.f863m = this.f491u;
                boolean z7 = this.f490s;
                Context context = this.f476c;
                e eVar = this.f478e;
                if (!z7) {
                    this.t = i.d.o(eVar, context, this.f479g);
                    this.f490s = true;
                }
                o0Var.r(this.t);
                pVar.setInputMethodMode(2);
                Rect rect2 = this.f3405a;
                if (rect2 != null) {
                    rect = new Rect(rect2);
                } else {
                    rect = null;
                }
                o0Var.f872x = rect;
                o0Var.d();
                h0 h0Var = o0Var.f855d;
                h0Var.setOnKeyListener(this);
                if (this.f492v) {
                    f fVar = this.f477d;
                    if (fVar.f427m != null) {
                        FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) h0Var, false);
                        TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
                        if (textView != null) {
                            textView.setText(fVar.f427m);
                        }
                        frameLayout.setEnabled(false);
                        h0Var.addHeaderView(frameLayout, null, false);
                    }
                }
                o0Var.p(eVar);
                o0Var.d();
            } else {
                z6 = false;
            }
        }
        if (z6) {
        } else {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0072  */
    @Override // androidx.appcompat.view.menu.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean h(m mVar) {
        boolean z5;
        if (mVar.hasVisibleItems()) {
            i iVar = new i(this.f480h, this.f481i, this.f476c, this.o, mVar, this.f);
            j.a aVar = this.f487p;
            iVar.f471i = aVar;
            i.d dVar = iVar.f472j;
            if (dVar != null) {
                dVar.l(aVar);
            }
            boolean zW = i.d.w(mVar);
            iVar.f470h = zW;
            i.d dVar2 = iVar.f472j;
            if (dVar2 != null) {
                dVar2.q(zW);
            }
            iVar.f473k = this.f485m;
            this.f485m = null;
            this.f477d.c(false);
            o0 o0Var = this.f482j;
            int width = o0Var.f857g;
            int iN = o0Var.n();
            int i5 = this.f491u;
            View view = this.f486n;
            WeakHashMap<View, v> weakHashMap = g0.p.f3208a;
            if ((Gravity.getAbsoluteGravity(i5, view.getLayoutDirection()) & 7) == 5) {
                width += this.f486n.getWidth();
            }
            if (!iVar.b()) {
                if (iVar.f == null) {
                    z5 = false;
                    if (z5) {
                        j.a aVar2 = this.f487p;
                        if (aVar2 != null) {
                            aVar2.b(mVar);
                        }
                        return true;
                    }
                } else {
                    iVar.d(width, iN, true, true);
                    z5 = true;
                    if (z5) {
                    }
                }
            } else {
                z5 = true;
                if (z5) {
                }
            }
        }
        return false;
    }
}
