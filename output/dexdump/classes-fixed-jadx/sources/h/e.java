package h;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import h.a;
import java.util.ArrayList;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class e extends ActionMode {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f3295a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h.a f3296b;

    public e(Context context, h.a aVar) {
        this.f3295a = context;
        this.f3296b = aVar;
    }

    @Override // android.view.ActionMode
    public final void finish() {
        this.f3296b.c();
    }

    @Override // android.view.ActionMode
    public final View getCustomView() {
        return this.f3296b.d();
    }

    @Override // android.view.ActionMode
    public final Menu getMenu() {
        return new i.e(this.f3295a, this.f3296b.e());
    }

    @Override // android.view.ActionMode
    public final MenuInflater getMenuInflater() {
        return this.f3296b.f();
    }

    @Override // android.view.ActionMode
    public final CharSequence getSubtitle() {
        return this.f3296b.g();
    }

    @Override // android.view.ActionMode
    public final Object getTag() {
        return this.f3296b.f3283a;
    }

    @Override // android.view.ActionMode
    public final CharSequence getTitle() {
        return this.f3296b.h();
    }

    @Override // android.view.ActionMode
    public final boolean getTitleOptionalHint() {
        return this.f3296b.f3284c;
    }

    @Override // android.view.ActionMode
    public final void invalidate() {
        this.f3296b.i();
    }

    @Override // android.view.ActionMode
    public final boolean isTitleOptional() {
        return this.f3296b.j();
    }

    @Override // android.view.ActionMode
    public final void setCustomView(View view) {
        this.f3296b.k(view);
    }

    @Override // android.view.ActionMode
    public final void setSubtitle(int i5) {
        this.f3296b.l(i5);
    }

    @Override // android.view.ActionMode
    public final void setSubtitle(CharSequence charSequence) {
        this.f3296b.m(charSequence);
    }

    @Override // android.view.ActionMode
    public final void setTag(Object obj) {
        this.f3296b.f3283a = obj;
    }

    @Override // android.view.ActionMode
    public final void setTitle(int i5) {
        this.f3296b.n(i5);
    }

    @Override // android.view.ActionMode
    public final void setTitle(CharSequence charSequence) {
        this.f3296b.o(charSequence);
    }

    @Override // android.view.ActionMode
    public final void setTitleOptionalHint(boolean z5) {
        this.f3296b.p(z5);
    }

    public static class a implements a.InterfaceC0044a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ActionMode.Callback f3297a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Context f3298b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ArrayList<e> f3299c = new ArrayList<>();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final n.h<Menu, Menu> f3300d = new n.h<>();

        public a(Context context, ActionMode.Callback callback) {
            this.f3298b = context;
            this.f3297a = callback;
        }

        @Override // h.a.InterfaceC0044a
        public final boolean a(h.a aVar, MenuItem menuItem) {
            return this.f3297a.onActionItemClicked(e(aVar), new i.c(this.f3298b, (b0.b) menuItem));
        }

        @Override // h.a.InterfaceC0044a
        public final void c(h.a aVar) {
            this.f3297a.onDestroyActionMode(e(aVar));
        }

        public final e e(h.a aVar) {
            ArrayList<e> arrayList = this.f3299c;
            int size = arrayList.size();
            for (int i5 = 0; i5 < size; i5++) {
                e eVar = arrayList.get(i5);
                if (eVar != null && eVar.f3296b == aVar) {
                    return eVar;
                }
            }
            e eVar2 = new e(this.f3298b, aVar);
            arrayList.add(eVar2);
            return eVar2;
        }

        @Override // h.a.InterfaceC0044a
        public final boolean b(h.a aVar, androidx.appcompat.view.menu.f fVar) {
            e eVarE = e(aVar);
            n.h<Menu, Menu> hVar = this.f3300d;
            Menu orDefault = hVar.getOrDefault(fVar, null);
            if (orDefault == null) {
                orDefault = new i.e(this.f3298b, fVar);
                hVar.put(fVar, orDefault);
            }
            return this.f3297a.onPrepareActionMode(eVarE, orDefault);
        }

        @Override // h.a.InterfaceC0044a
        public final boolean d(h.a aVar, androidx.appcompat.view.menu.f fVar) {
            e eVarE = e(aVar);
            n.h<Menu, Menu> hVar = this.f3300d;
            Menu orDefault = hVar.getOrDefault(fVar, null);
            if (orDefault == null) {
                orDefault = new i.e(this.f3298b, fVar);
                hVar.put(fVar, orDefault);
            }
            return this.f3297a.onCreateActionMode(eVarE, orDefault);
        }
    }
}
