package androidx.appcompat.app;

import android.content.Context;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.app.a;
import androidx.appcompat.app.l;
import androidx.appcompat.view.menu.f;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.b1;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class w extends androidx.appcompat.app.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b1 f284a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f285b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f286c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f287d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f288e;
    public final ArrayList<a.b> f = new ArrayList<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f289g = new a();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            w wVar = w.this;
            Menu menuP = wVar.p();
            androidx.appcompat.view.menu.f fVar = menuP instanceof androidx.appcompat.view.menu.f ? (androidx.appcompat.view.menu.f) menuP : null;
            if (fVar != null) {
                fVar.w();
            }
            try {
                menuP.clear();
                e eVar = wVar.f286c;
                if (!eVar.onCreatePanelMenu(0, menuP) || !eVar.onPreparePanel(0, null, menuP)) {
                    menuP.clear();
                }
            } finally {
                if (fVar != null) {
                    fVar.v();
                }
            }
        }
    }

    public class b implements Toolbar.f {
        public b() {
        }
    }

    public final class c implements j.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f292a;

        public c() {
        }

        @Override // androidx.appcompat.view.menu.j.a
        public final void a(androidx.appcompat.view.menu.f fVar, boolean z5) {
            if (this.f292a) {
                return;
            }
            this.f292a = true;
            w wVar = w.this;
            wVar.f284a.h();
            e eVar = wVar.f286c;
            if (eVar != null) {
                eVar.onPanelClosed(108, fVar);
            }
            this.f292a = false;
        }

        @Override // androidx.appcompat.view.menu.j.a
        public final boolean b(androidx.appcompat.view.menu.f fVar) {
            e eVar = w.this.f286c;
            if (eVar == null) {
                return false;
            }
            eVar.onMenuOpened(108, fVar);
            return true;
        }
    }

    public final class d implements f.a {
        public d() {
        }

        @Override // androidx.appcompat.view.menu.f.a
        public final boolean a(androidx.appcompat.view.menu.f fVar, MenuItem menuItem) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.f.a
        public final void b(androidx.appcompat.view.menu.f fVar) {
            w wVar = w.this;
            if (wVar.f286c != null) {
                boolean zA = wVar.f284a.a();
                e eVar = wVar.f286c;
                if (zA) {
                    eVar.onPanelClosed(108, fVar);
                } else if (eVar.onPreparePanel(0, null, fVar)) {
                    eVar.onMenuOpened(108, fVar);
                }
            }
        }
    }

    @Override // androidx.appcompat.app.a
    public final boolean a() {
        return this.f284a.e();
    }

    @Override // androidx.appcompat.app.a
    public final boolean b() {
        b1 b1Var = this.f284a;
        if (!b1Var.m()) {
            return false;
        }
        b1Var.collapseActionView();
        return true;
    }

    @Override // androidx.appcompat.app.a
    public final void c(boolean z5) {
        if (z5 == this.f288e) {
            return;
        }
        this.f288e = z5;
        ArrayList<a.b> arrayList = this.f;
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            arrayList.get(i5).a();
        }
    }

    @Override // androidx.appcompat.app.a
    public final Context e() {
        return this.f284a.l();
    }

    @Override // androidx.appcompat.app.a
    public final void g() {
    }

    @Override // androidx.appcompat.app.a
    public final boolean i(int i5, KeyEvent keyEvent) {
        Menu menuP = p();
        if (menuP == null) {
            return false;
        }
        menuP.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return menuP.performShortcut(i5, keyEvent, 0);
    }

    @Override // androidx.appcompat.app.a
    public final boolean j(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1) {
            k();
        }
        return true;
    }

    @Override // androidx.appcompat.app.a
    public final boolean k() {
        return this.f284a.f();
    }

    @Override // androidx.appcompat.app.a
    public final void l(boolean z5) {
    }

    @Override // androidx.appcompat.app.a
    public final void m(boolean z5) {
    }

    @Override // androidx.appcompat.app.a
    public final void n(CharSequence charSequence) {
        this.f284a.setWindowTitle(charSequence);
    }

    public class e extends h.h {
        public e(l.e eVar) {
            super(eVar);
        }

        @Override // h.h, android.view.Window.Callback
        public final View onCreatePanelView(int i5) {
            return i5 == 0 ? new View(w.this.f284a.l()) : super.onCreatePanelView(i5);
        }

        @Override // h.h, android.view.Window.Callback
        public final boolean onPreparePanel(int i5, View view, Menu menu) {
            boolean zOnPreparePanel = super.onPreparePanel(i5, view, menu);
            if (zOnPreparePanel) {
                w wVar = w.this;
                if (!wVar.f285b) {
                    wVar.f284a.f723m = true;
                    wVar.f285b = true;
                }
            }
            return zOnPreparePanel;
        }
    }

    @Override // androidx.appcompat.app.a
    public final int d() {
        return this.f284a.f713b;
    }

    @Override // androidx.appcompat.app.a
    public final boolean f() {
        b1 b1Var = this.f284a;
        Toolbar toolbar = b1Var.f712a;
        a aVar = this.f289g;
        toolbar.removeCallbacks(aVar);
        Toolbar toolbar2 = b1Var.f712a;
        WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
        toolbar2.postOnAnimation(aVar);
        return true;
    }

    @Override // androidx.appcompat.app.a
    public final void h() {
        this.f284a.f712a.removeCallbacks(this.f289g);
    }

    public final Menu p() {
        boolean z5 = this.f287d;
        b1 b1Var = this.f284a;
        if (!z5) {
            c cVar = new c();
            d dVar = new d();
            Toolbar toolbar = b1Var.f712a;
            toolbar.M = cVar;
            toolbar.N = dVar;
            ActionMenuView actionMenuView = toolbar.f648a;
            if (actionMenuView != null) {
                actionMenuView.f545v = cVar;
                actionMenuView.f546w = dVar;
            }
            this.f287d = true;
        }
        return b1Var.f712a.getMenu();
    }

    public w(Toolbar toolbar, CharSequence charSequence, l.e eVar) {
        b bVar = new b();
        b1 b1Var = new b1(toolbar, false);
        this.f284a = b1Var;
        e eVar2 = new e(eVar);
        this.f286c = eVar2;
        b1Var.f722l = eVar2;
        toolbar.setOnMenuItemClickListener(bVar);
        b1Var.setWindowTitle(charSequence);
    }
}
