package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import androidx.appcompat.app.l;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.Toolbar.d;
import androidx.appcompat.widget.c;
import com.kvenjoy.kdraw.R;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class b1 implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Toolbar f712a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f713b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public s0 f714c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public View f715d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Drawable f716e;
    public Drawable f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Drawable f717g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f718h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public CharSequence f719i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public CharSequence f720j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public CharSequence f721k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Window.Callback f722l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f723m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public c f724n;
    public int o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Drawable f725p;

    public class a extends c.a {

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        public boolean f726j0 = false;

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        public final /* synthetic */ int f727k0;

        public a(int i5) {
            this.f727k0 = i5;
        }

        @Override // g0.w
        public final void a() {
            if (this.f726j0) {
                return;
            }
            b1.this.f712a.setVisibility(this.f727k0);
        }

        @Override // c.a, g0.w
        public final void c(View view) {
            this.f726j0 = true;
        }

        @Override // c.a, g0.w
        public final void g() {
            b1.this.f712a.setVisibility(0);
        }
    }

    @Override // androidx.appcompat.widget.f0
    public final void b() {
        this.f723m = true;
    }

    @Override // androidx.appcompat.widget.f0
    public final CharSequence getTitle() {
        return this.f712a.getTitle();
    }

    @Override // androidx.appcompat.widget.f0
    public final void i(int i5) {
        this.f712a.setVisibility(i5);
    }

    @Override // androidx.appcompat.widget.f0
    public final void j() {
    }

    @Override // androidx.appcompat.widget.f0
    public final Toolbar k() {
        return this.f712a;
    }

    @Override // androidx.appcompat.widget.f0
    public final Context l() {
        return this.f712a.getContext();
    }

    @Override // androidx.appcompat.widget.f0
    public final void o() {
        s0 s0Var = this.f714c;
        if (s0Var != null) {
            ViewParent parent = s0Var.getParent();
            Toolbar toolbar = this.f712a;
            if (parent == toolbar) {
                toolbar.removeView(this.f714c);
            }
        }
        this.f714c = null;
    }

    @Override // androidx.appcompat.widget.f0
    public final int p() {
        return this.f713b;
    }

    @Override // androidx.appcompat.widget.f0
    public final void r() {
    }

    @Override // androidx.appcompat.widget.f0
    public final g0.v s(int i5, long j5) {
        g0.v vVarA = g0.p.a(this.f712a);
        vVarA.a(i5 == 0 ? 1.0f : 0.0f);
        vVarA.c(j5);
        vVarA.d(new a(i5));
        return vVarA;
    }

    @Override // androidx.appcompat.widget.f0
    public final void setIcon(int i5) {
        setIcon(i5 != 0 ? d.a.c(l(), i5) : null);
    }

    @Override // androidx.appcompat.widget.f0
    public final void setIcon(Drawable drawable) {
        this.f716e = drawable;
        w();
    }

    @Override // androidx.appcompat.widget.f0
    public final void setWindowCallback(Window.Callback callback) {
        this.f722l = callback;
    }

    @Override // androidx.appcompat.widget.f0
    public final void t() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // androidx.appcompat.widget.f0
    public final void u() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // androidx.appcompat.widget.f0
    public final void v(boolean z5) {
        this.f712a.setCollapsible(z5);
    }

    public final void w() {
        Drawable drawable;
        int i5 = this.f713b;
        if ((i5 & 2) == 0) {
            drawable = null;
        } else if ((i5 & 1) == 0 || (drawable = this.f) == null) {
            drawable = this.f716e;
        }
        this.f712a.setLogo(drawable);
    }

    @Override // androidx.appcompat.widget.f0
    public final boolean a() {
        ActionMenuView actionMenuView = this.f712a.f648a;
        if (actionMenuView == null) {
            return false;
        }
        c cVar = actionMenuView.f544u;
        return cVar != null && cVar.g();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x001e  */
    @Override // androidx.appcompat.widget.f0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c() {
        boolean z5;
        ActionMenuView actionMenuView = this.f712a.f648a;
        if (actionMenuView == null) {
            return false;
        }
        c cVar = actionMenuView.f544u;
        if (cVar == null) {
            z5 = false;
        } else {
            if (cVar.f739w != null || cVar.g()) {
                z5 = true;
            }
        }
        return z5;
    }

    @Override // androidx.appcompat.widget.f0
    public final void collapseActionView() {
        Toolbar.d dVar = this.f712a.L;
        androidx.appcompat.view.menu.h hVar = dVar == null ? null : dVar.f674c;
        if (hVar != null) {
            hVar.collapseActionView();
        }
    }

    @Override // androidx.appcompat.widget.f0
    public final void d(androidx.appcompat.view.menu.f fVar, l.c cVar) {
        c cVar2 = this.f724n;
        Toolbar toolbar = this.f712a;
        if (cVar2 == null) {
            c cVar3 = new c(toolbar.getContext());
            this.f724n = cVar3;
            cVar3.f371j = R.id.action_menu_presenter;
        }
        c cVar4 = this.f724n;
        cVar4.f = cVar;
        if (fVar == null && toolbar.f648a == null) {
            return;
        }
        toolbar.e();
        androidx.appcompat.view.menu.f fVar2 = toolbar.f648a.f541q;
        if (fVar2 == fVar) {
            return;
        }
        if (fVar2 != null) {
            fVar2.r(toolbar.K);
            fVar2.r(toolbar.L);
        }
        if (toolbar.L == null) {
            toolbar.L = toolbar.new d();
        }
        cVar4.f736s = true;
        if (fVar != null) {
            fVar.b(cVar4, toolbar.f656k);
            fVar.b(toolbar.L, toolbar.f656k);
        } else {
            cVar4.e(toolbar.f656k, null);
            toolbar.L.e(toolbar.f656k, null);
            cVar4.i(true);
            toolbar.L.i(true);
        }
        toolbar.f648a.setPopupTheme(toolbar.f657l);
        toolbar.f648a.setPresenter(cVar4);
        toolbar.K = cVar4;
    }

    @Override // androidx.appcompat.widget.f0
    public final boolean e() {
        ActionMenuView actionMenuView = this.f712a.f648a;
        if (actionMenuView == null) {
            return false;
        }
        c cVar = actionMenuView.f544u;
        return cVar != null && cVar.d();
    }

    @Override // androidx.appcompat.widget.f0
    public final boolean f() {
        ActionMenuView actionMenuView = this.f712a.f648a;
        if (actionMenuView == null) {
            return false;
        }
        c cVar = actionMenuView.f544u;
        return cVar != null && cVar.n();
    }

    @Override // androidx.appcompat.widget.f0
    public final boolean g() {
        ActionMenuView actionMenuView;
        Toolbar toolbar = this.f712a;
        return toolbar.getVisibility() == 0 && (actionMenuView = toolbar.f648a) != null && actionMenuView.t;
    }

    @Override // androidx.appcompat.widget.f0
    public final void h() {
        c cVar;
        ActionMenuView actionMenuView = this.f712a.f648a;
        if (actionMenuView == null || (cVar = actionMenuView.f544u) == null) {
            return;
        }
        cVar.d();
        c.a aVar = cVar.f738v;
        if (aVar == null || !aVar.b()) {
            return;
        }
        aVar.f472j.dismiss();
    }

    @Override // androidx.appcompat.widget.f0
    public final boolean m() {
        Toolbar.d dVar = this.f712a.L;
        return (dVar == null || dVar.f674c == null) ? false : true;
    }

    @Override // androidx.appcompat.widget.f0
    public final void n(int i5) {
        View view;
        Drawable drawable;
        int i6 = this.f713b ^ i5;
        this.f713b = i5;
        if (i6 != 0) {
            int i7 = i6 & 4;
            CharSequence charSequence = null;
            Toolbar toolbar = this.f712a;
            if (i7 != 0) {
                if ((i5 & 4) != 0 && (i5 & 4) != 0) {
                    if (TextUtils.isEmpty(this.f721k)) {
                        toolbar.setNavigationContentDescription(this.o);
                    } else {
                        toolbar.setNavigationContentDescription(this.f721k);
                    }
                }
                if ((this.f713b & 4) != 0) {
                    drawable = this.f717g;
                    if (drawable == null) {
                        drawable = this.f725p;
                    }
                } else {
                    drawable = null;
                }
                toolbar.setNavigationIcon(drawable);
            }
            if ((i6 & 3) != 0) {
                w();
            }
            if ((i6 & 8) != 0) {
                if ((i5 & 8) != 0) {
                    toolbar.setTitle(this.f719i);
                    charSequence = this.f720j;
                } else {
                    toolbar.setTitle((CharSequence) null);
                }
                toolbar.setSubtitle(charSequence);
            }
            if ((i6 & 16) == 0 || (view = this.f715d) == null) {
                return;
            }
            if ((i5 & 16) != 0) {
                toolbar.addView(view);
            } else {
                toolbar.removeView(view);
            }
        }
    }

    @Override // androidx.appcompat.widget.f0
    public final void q(int i5) {
        this.f = i5 != 0 ? d.a.c(l(), i5) : null;
        w();
    }

    @Override // androidx.appcompat.widget.f0
    public final void setWindowTitle(CharSequence charSequence) {
        if (this.f718h) {
            return;
        }
        this.f719i = charSequence;
        if ((this.f713b & 8) != 0) {
            this.f712a.setTitle(charSequence);
        }
    }

    public b1(Toolbar toolbar, boolean z5) {
        boolean z6;
        Drawable drawable;
        this.o = 0;
        this.f712a = toolbar;
        this.f719i = toolbar.getTitle();
        this.f720j = toolbar.getSubtitle();
        if (this.f719i != null) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.f718h = z6;
        this.f717g = toolbar.getNavigationIcon();
        z0 z0VarM = z0.m(toolbar.getContext(), null, c.a.f1925a, R.attr.actionBarStyle);
        int i5 = 15;
        this.f725p = z0VarM.e(15);
        if (z5) {
            CharSequence charSequenceK = z0VarM.k(27);
            if (!TextUtils.isEmpty(charSequenceK)) {
                this.f718h = true;
                this.f719i = charSequenceK;
                if ((this.f713b & 8) != 0) {
                    toolbar.setTitle(charSequenceK);
                }
            }
            CharSequence charSequenceK2 = z0VarM.k(25);
            if (!TextUtils.isEmpty(charSequenceK2)) {
                this.f720j = charSequenceK2;
                if ((this.f713b & 8) != 0) {
                    toolbar.setSubtitle(charSequenceK2);
                }
            }
            Drawable drawableE = z0VarM.e(20);
            if (drawableE != null) {
                this.f = drawableE;
                w();
            }
            Drawable drawableE2 = z0VarM.e(17);
            if (drawableE2 != null) {
                setIcon(drawableE2);
            }
            if (this.f717g == null && (drawable = this.f725p) != null) {
                this.f717g = drawable;
                toolbar.setNavigationIcon((this.f713b & 4) == 0 ? null : drawable);
            }
            n(z0VarM.h(10, 0));
            int i6 = z0VarM.i(9, 0);
            if (i6 != 0) {
                View viewInflate = LayoutInflater.from(toolbar.getContext()).inflate(i6, (ViewGroup) toolbar, false);
                View view = this.f715d;
                if (view != null && (this.f713b & 16) != 0) {
                    toolbar.removeView(view);
                }
                this.f715d = viewInflate;
                if (viewInflate != null && (this.f713b & 16) != 0) {
                    toolbar.addView(viewInflate);
                }
                n(this.f713b | 16);
            }
            int layoutDimension = z0VarM.f968b.getLayoutDimension(13, 0);
            if (layoutDimension > 0) {
                ViewGroup.LayoutParams layoutParams = toolbar.getLayoutParams();
                layoutParams.height = layoutDimension;
                toolbar.setLayoutParams(layoutParams);
            }
            int iC = z0VarM.c(7, -1);
            int iC2 = z0VarM.c(3, -1);
            if (iC >= 0 || iC2 >= 0) {
                int iMax = Math.max(iC, 0);
                int iMax2 = Math.max(iC2, 0);
                if (toolbar.f664u == null) {
                    toolbar.f664u = new r0();
                }
                toolbar.f664u.a(iMax, iMax2);
            }
            int i7 = z0VarM.i(28, 0);
            if (i7 != 0) {
                Context context = toolbar.getContext();
                toolbar.f658m = i7;
                a0 a0Var = toolbar.f649c;
                if (a0Var != null) {
                    a0Var.setTextAppearance(context, i7);
                }
            }
            int i8 = z0VarM.i(26, 0);
            if (i8 != 0) {
                Context context2 = toolbar.getContext();
                toolbar.f659n = i8;
                a0 a0Var2 = toolbar.f650d;
                if (a0Var2 != null) {
                    a0Var2.setTextAppearance(context2, i8);
                }
            }
            int i9 = z0VarM.i(22, 0);
            if (i9 != 0) {
                toolbar.setPopupTheme(i9);
            }
        } else {
            if (toolbar.getNavigationIcon() != null) {
                this.f725p = toolbar.getNavigationIcon();
            } else {
                i5 = 11;
            }
            this.f713b = i5;
        }
        z0VarM.n();
        if (2131689473 != this.o) {
            this.o = R.string.abc_action_bar_up_description;
            if (TextUtils.isEmpty(toolbar.getNavigationContentDescription())) {
                int i10 = this.o;
                String string = i10 != 0 ? l().getString(i10) : null;
                this.f721k = string;
                if ((this.f713b & 4) != 0) {
                    if (TextUtils.isEmpty(string)) {
                        toolbar.setNavigationContentDescription(this.o);
                    } else {
                        toolbar.setNavigationContentDescription(this.f721k);
                    }
                }
            }
        }
        this.f721k = toolbar.getNavigationContentDescription();
        toolbar.setNavigationOnClickListener(new a1(this));
    }
}
