package androidx.appcompat.app;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.appcompat.app.a;
import androidx.appcompat.app.l;
import androidx.appcompat.view.menu.f;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.f0;
import h.a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class z extends androidx.appcompat.app.a implements ActionBarOverlayLayout.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f307a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f308b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ActionBarOverlayLayout f309c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ActionBarContainer f310d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public f0 f311e;
    public ActionBarContextView f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final View f312g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f313h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public d f314i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public d f315j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public a.InterfaceC0044a f316k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f317l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArrayList<a.b> f318m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f319n;
    public int o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f320p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f321q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f322r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f323s;
    public h.g t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f324u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f325v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final a f326w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final b f327x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final c f328y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final AccelerateInterpolator f306z = new AccelerateInterpolator();
    public static final DecelerateInterpolator A = new DecelerateInterpolator();

    public class a extends c.a {
        public a() {
        }

        @Override // g0.w
        public final void a() {
            View view;
            z zVar = z.this;
            if (zVar.f320p && (view = zVar.f312g) != null) {
                view.setTranslationY(0.0f);
                zVar.f310d.setTranslationY(0.0f);
            }
            zVar.f310d.setVisibility(8);
            zVar.f310d.setTransitioning(false);
            zVar.t = null;
            a.InterfaceC0044a interfaceC0044a = zVar.f316k;
            if (interfaceC0044a != null) {
                interfaceC0044a.c(zVar.f315j);
                zVar.f315j = null;
                zVar.f316k = null;
            }
            ActionBarOverlayLayout actionBarOverlayLayout = zVar.f309c;
            if (actionBarOverlayLayout != null) {
                WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
                actionBarOverlayLayout.requestApplyInsets();
            }
        }
    }

    public class b extends c.a {
        public b() {
        }

        @Override // g0.w
        public final void a() {
            z zVar = z.this;
            zVar.t = null;
            zVar.f310d.requestLayout();
        }
    }

    public class c implements g0.x {
        public c() {
        }
    }

    public class d extends h.a implements f.a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Context f332d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final androidx.appcompat.view.menu.f f333e;
        public a.InterfaceC0044a f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public WeakReference<View> f334g;

        @Override // androidx.appcompat.view.menu.f.a
        public final boolean a(androidx.appcompat.view.menu.f fVar, MenuItem menuItem) {
            a.InterfaceC0044a interfaceC0044a = this.f;
            if (interfaceC0044a != null) {
                return interfaceC0044a.a(this, menuItem);
            }
            return false;
        }

        @Override // h.a
        public final View d() {
            WeakReference<View> weakReference = this.f334g;
            if (weakReference != null) {
                return weakReference.get();
            }
            return null;
        }

        @Override // h.a
        public final androidx.appcompat.view.menu.f e() {
            return this.f333e;
        }

        @Override // h.a
        public final MenuInflater f() {
            return new h.f(this.f332d);
        }

        @Override // h.a
        public final CharSequence g() {
            return z.this.f.getSubtitle();
        }

        @Override // h.a
        public final CharSequence h() {
            return z.this.f.getTitle();
        }

        @Override // h.a
        public final void i() {
            if (z.this.f314i != this) {
                return;
            }
            androidx.appcompat.view.menu.f fVar = this.f333e;
            fVar.w();
            try {
                this.f.b(this, fVar);
            } finally {
                fVar.v();
            }
        }

        @Override // h.a
        public final void k(View view) {
            z.this.f.setCustomView(view);
            this.f334g = new WeakReference<>(view);
        }

        @Override // h.a
        public final void l(int i5) {
            m(z.this.f307a.getResources().getString(i5));
        }

        @Override // h.a
        public final void m(CharSequence charSequence) {
            z.this.f.setSubtitle(charSequence);
        }

        @Override // h.a
        public final void n(int i5) {
            o(z.this.f307a.getResources().getString(i5));
        }

        @Override // h.a
        public final void o(CharSequence charSequence) {
            z.this.f.setTitle(charSequence);
        }

        public d(Context context, l.d dVar) {
            this.f332d = context;
            this.f = dVar;
            androidx.appcompat.view.menu.f fVar = new androidx.appcompat.view.menu.f(context);
            fVar.f426l = 1;
            this.f333e = fVar;
            fVar.f420e = this;
        }

        @Override // androidx.appcompat.view.menu.f.a
        public final void b(androidx.appcompat.view.menu.f fVar) {
            if (this.f == null) {
                return;
            }
            i();
            androidx.appcompat.widget.c cVar = z.this.f.f686e;
            if (cVar != null) {
                cVar.n();
            }
        }

        @Override // h.a
        public final void c() {
            z zVar = z.this;
            if (zVar.f314i != this) {
                return;
            }
            if (!zVar.f321q) {
                this.f.c(this);
            } else {
                zVar.f315j = this;
                zVar.f316k = this.f;
            }
            this.f = null;
            zVar.p(false);
            ActionBarContextView actionBarContextView = zVar.f;
            if (actionBarContextView.f507l == null) {
                actionBarContextView.h();
            }
            zVar.f311e.k().sendAccessibilityEvent(32);
            zVar.f309c.setHideOnContentScrollEnabled(zVar.f325v);
            zVar.f314i = null;
        }

        @Override // h.a
        public final boolean j() {
            return z.this.f.t;
        }

        @Override // h.a
        public final void p(boolean z5) {
            this.f3284c = z5;
            z.this.f.setTitleOptional(z5);
        }
    }

    public z(Activity activity, boolean z5) {
        new ArrayList();
        this.f318m = new ArrayList<>();
        this.o = 0;
        this.f320p = true;
        this.f323s = true;
        this.f326w = new a();
        this.f327x = new b();
        this.f328y = new c();
        View decorView = activity.getWindow().getDecorView();
        q(decorView);
        if (z5) {
            return;
        }
        this.f312g = decorView.findViewById(R.id.content);
    }

    public z(Dialog dialog) {
        new ArrayList();
        this.f318m = new ArrayList<>();
        this.o = 0;
        this.f320p = true;
        this.f323s = true;
        this.f326w = new a();
        this.f327x = new b();
        this.f328y = new c();
        q(dialog.getWindow().getDecorView());
    }

    @Override // androidx.appcompat.app.a
    public final boolean b() {
        f0 f0Var = this.f311e;
        if (f0Var == null || !f0Var.m()) {
            return false;
        }
        this.f311e.collapseActionView();
        return true;
    }

    @Override // androidx.appcompat.app.a
    public final void c(boolean z5) {
        if (z5 == this.f317l) {
            return;
        }
        this.f317l = z5;
        ArrayList<a.b> arrayList = this.f318m;
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            arrayList.get(i5).a();
        }
    }

    @Override // androidx.appcompat.app.a
    public final int d() {
        return this.f311e.p();
    }

    @Override // androidx.appcompat.app.a
    public final Context e() {
        if (this.f308b == null) {
            TypedValue typedValue = new TypedValue();
            this.f307a.getTheme().resolveAttribute(com.kvenjoy.kdraw.R.attr.actionBarWidgetTheme, typedValue, true);
            int i5 = typedValue.resourceId;
            if (i5 != 0) {
                this.f308b = new ContextThemeWrapper(this.f307a, i5);
            } else {
                this.f308b = this.f307a;
            }
        }
        return this.f308b;
    }

    @Override // androidx.appcompat.app.a
    public final void m(boolean z5) {
        h.g gVar;
        this.f324u = z5;
        if (z5 || (gVar = this.t) == null) {
            return;
        }
        gVar.a();
    }

    @Override // androidx.appcompat.app.a
    public final void n(CharSequence charSequence) {
        this.f311e.setWindowTitle(charSequence);
    }

    public final void p(boolean z5) {
        g0.v vVarS;
        g0.v vVarE;
        if (z5) {
            if (!this.f322r) {
                this.f322r = true;
                ActionBarOverlayLayout actionBarOverlayLayout = this.f309c;
                if (actionBarOverlayLayout != null) {
                    actionBarOverlayLayout.setShowingForActionMode(true);
                }
                s(false);
            }
        } else if (this.f322r) {
            this.f322r = false;
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.f309c;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setShowingForActionMode(false);
            }
            s(false);
        }
        ActionBarContainer actionBarContainer = this.f310d;
        WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
        if (!actionBarContainer.isLaidOut()) {
            if (z5) {
                this.f311e.i(4);
                this.f.setVisibility(0);
                return;
            } else {
                this.f311e.i(0);
                this.f.setVisibility(8);
                return;
            }
        }
        if (z5) {
            vVarE = this.f311e.s(4, 100L);
            vVarS = this.f.e(0, 200L);
        } else {
            vVarS = this.f311e.s(0, 200L);
            vVarE = this.f.e(8, 100L);
        }
        h.g gVar = new h.g();
        ArrayList<g0.v> arrayList = gVar.f3332a;
        arrayList.add(vVarE);
        View view = vVarE.f3228a.get();
        long duration = view != null ? view.animate().getDuration() : 0L;
        View view2 = vVarS.f3228a.get();
        if (view2 != null) {
            view2.animate().setStartDelay(duration);
        }
        arrayList.add(vVarS);
        gVar.b();
    }

    @Override // androidx.appcompat.app.a
    public final void g() {
        r(this.f307a.getResources().getBoolean(com.kvenjoy.kdraw.R.bool.abc_action_bar_embed_tabs));
    }

    @Override // androidx.appcompat.app.a
    public final boolean i(int i5, KeyEvent keyEvent) {
        androidx.appcompat.view.menu.f fVar;
        d dVar = this.f314i;
        if (dVar == null || (fVar = dVar.f333e) == null) {
            return false;
        }
        fVar.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return fVar.performShortcut(i5, keyEvent, 0);
    }

    @Override // androidx.appcompat.app.a
    public final void l(boolean z5) {
        if (this.f313h) {
            return;
        }
        int i5 = z5 ? 4 : 0;
        int iP = this.f311e.p();
        this.f313h = true;
        this.f311e.n((i5 & 4) | (iP & (-5)));
    }

    @Override // androidx.appcompat.app.a
    public final h.a o(l.d dVar) {
        d dVar2 = this.f314i;
        if (dVar2 != null) {
            dVar2.c();
        }
        this.f309c.setHideOnContentScrollEnabled(false);
        this.f.h();
        d dVar3 = new d(this.f.getContext(), dVar);
        androidx.appcompat.view.menu.f fVar = dVar3.f333e;
        fVar.w();
        try {
            if (!dVar3.f.d(dVar3, fVar)) {
                return null;
            }
            this.f314i = dVar3;
            dVar3.i();
            this.f.f(dVar3);
            p(true);
            this.f.sendAccessibilityEvent(32);
            return dVar3;
        } finally {
            fVar.v();
        }
    }

    public final void r(boolean z5) {
        this.f319n = z5;
        if (z5) {
            this.f310d.setTabContainer(null);
            this.f311e.o();
        } else {
            this.f311e.o();
            this.f310d.setTabContainer(null);
        }
        this.f311e.r();
        f0 f0Var = this.f311e;
        boolean z6 = this.f319n;
        f0Var.v(false);
        ActionBarOverlayLayout actionBarOverlayLayout = this.f309c;
        boolean z7 = this.f319n;
        actionBarOverlayLayout.setHasNonEmbeddedTabs(false);
    }

    public final void s(boolean z5) {
        boolean z6 = this.f322r || !this.f321q;
        View view = this.f312g;
        c cVar = this.f328y;
        if (!z6) {
            if (this.f323s) {
                this.f323s = false;
                h.g gVar = this.t;
                if (gVar != null) {
                    gVar.a();
                }
                int i5 = this.o;
                a aVar = this.f326w;
                if (i5 != 0 || (!this.f324u && !z5)) {
                    aVar.a();
                    return;
                }
                this.f310d.setAlpha(1.0f);
                this.f310d.setTransitioning(true);
                h.g gVar2 = new h.g();
                float f = -this.f310d.getHeight();
                if (z5) {
                    this.f310d.getLocationInWindow(new int[]{0, 0});
                    f -= r12[1];
                }
                g0.v vVarA = g0.p.a(this.f310d);
                vVarA.e(f);
                View view2 = vVarA.f3228a.get();
                if (view2 != null) {
                    view2.animate().setUpdateListener(cVar != null ? new g0.u(cVar, view2) : null);
                }
                boolean z7 = gVar2.f3336e;
                ArrayList<g0.v> arrayList = gVar2.f3332a;
                if (!z7) {
                    arrayList.add(vVarA);
                }
                if (this.f320p && view != null) {
                    g0.v vVarA2 = g0.p.a(view);
                    vVarA2.e(f);
                    if (!gVar2.f3336e) {
                        arrayList.add(vVarA2);
                    }
                }
                AccelerateInterpolator accelerateInterpolator = f306z;
                boolean z8 = gVar2.f3336e;
                if (!z8) {
                    gVar2.f3334c = accelerateInterpolator;
                }
                if (!z8) {
                    gVar2.f3333b = 250L;
                }
                if (!z8) {
                    gVar2.f3335d = aVar;
                }
                this.t = gVar2;
                gVar2.b();
                return;
            }
            return;
        }
        if (this.f323s) {
            return;
        }
        this.f323s = true;
        h.g gVar3 = this.t;
        if (gVar3 != null) {
            gVar3.a();
        }
        this.f310d.setVisibility(0);
        int i6 = this.o;
        b bVar = this.f327x;
        if (i6 == 0 && (this.f324u || z5)) {
            this.f310d.setTranslationY(0.0f);
            float f5 = -this.f310d.getHeight();
            if (z5) {
                this.f310d.getLocationInWindow(new int[]{0, 0});
                f5 -= r12[1];
            }
            this.f310d.setTranslationY(f5);
            h.g gVar4 = new h.g();
            g0.v vVarA3 = g0.p.a(this.f310d);
            vVarA3.e(0.0f);
            View view3 = vVarA3.f3228a.get();
            if (view3 != null) {
                view3.animate().setUpdateListener(cVar != null ? new g0.u(cVar, view3) : null);
            }
            boolean z9 = gVar4.f3336e;
            ArrayList<g0.v> arrayList2 = gVar4.f3332a;
            if (!z9) {
                arrayList2.add(vVarA3);
            }
            if (this.f320p && view != null) {
                view.setTranslationY(f5);
                g0.v vVarA4 = g0.p.a(view);
                vVarA4.e(0.0f);
                if (!gVar4.f3336e) {
                    arrayList2.add(vVarA4);
                }
            }
            DecelerateInterpolator decelerateInterpolator = A;
            boolean z10 = gVar4.f3336e;
            if (!z10) {
                gVar4.f3334c = decelerateInterpolator;
            }
            if (!z10) {
                gVar4.f3333b = 250L;
            }
            if (!z10) {
                gVar4.f3335d = bVar;
            }
            this.t = gVar4;
            gVar4.b();
        } else {
            this.f310d.setAlpha(1.0f);
            this.f310d.setTranslationY(0.0f);
            if (this.f320p && view != null) {
                view.setTranslationY(0.0f);
            }
            bVar.a();
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.f309c;
        if (actionBarOverlayLayout != null) {
            WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
            actionBarOverlayLayout.requestApplyInsets();
        }
    }

    public final void q(View view) {
        String simpleName;
        f0 wrapper;
        boolean z5;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(com.kvenjoy.kdraw.R.id.decor_content_parent);
        this.f309c = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        KeyEvent.Callback callbackFindViewById = view.findViewById(com.kvenjoy.kdraw.R.id.action_bar);
        if (callbackFindViewById instanceof f0) {
            wrapper = (f0) callbackFindViewById;
        } else if (callbackFindViewById instanceof Toolbar) {
            wrapper = ((Toolbar) callbackFindViewById).getWrapper();
        } else {
            if (callbackFindViewById != null) {
                simpleName = callbackFindViewById.getClass().getSimpleName();
            } else {
                simpleName = "null";
            }
            throw new IllegalStateException("Can't make a decor toolbar out of ".concat(simpleName));
        }
        this.f311e = wrapper;
        this.f = (ActionBarContextView) view.findViewById(com.kvenjoy.kdraw.R.id.action_context_bar);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(com.kvenjoy.kdraw.R.id.action_bar_container);
        this.f310d = actionBarContainer;
        f0 f0Var = this.f311e;
        if (f0Var != null && this.f != null && actionBarContainer != null) {
            this.f307a = f0Var.l();
            if ((this.f311e.p() & 4) != 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (z5) {
                this.f313h = true;
            }
            Context context = this.f307a;
            if (context.getApplicationInfo().targetSdkVersion < 14) {
            }
            this.f311e.j();
            r(context.getResources().getBoolean(com.kvenjoy.kdraw.R.bool.abc_action_bar_embed_tabs));
            TypedArray typedArrayObtainStyledAttributes = this.f307a.obtainStyledAttributes(null, c.a.f1925a, com.kvenjoy.kdraw.R.attr.actionBarStyle, 0);
            if (typedArrayObtainStyledAttributes.getBoolean(14, false)) {
                ActionBarOverlayLayout actionBarOverlayLayout2 = this.f309c;
                if (actionBarOverlayLayout2.f522i) {
                    this.f325v = true;
                    actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
                } else {
                    throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
                }
            }
            int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, 0);
            if (dimensionPixelSize != 0) {
                ActionBarContainer actionBarContainer2 = this.f310d;
                WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
                actionBarContainer2.setElevation(dimensionPixelSize);
            }
            typedArrayObtainStyledAttributes.recycle();
            return;
        }
        throw new IllegalStateException(z.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
    }
}
