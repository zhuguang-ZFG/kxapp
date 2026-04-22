package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewDebug;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import g0.b;
import java.util.ArrayList;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class h implements b0.b {
    public g0.b A;
    public MenuItem.OnActionExpandListener B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f440a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f441b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f442c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f443d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CharSequence f444e;
    public CharSequence f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Intent f445g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public char f446h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public char f448j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Drawable f450l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final f f452n;
    public m o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public MenuItem.OnMenuItemClickListener f453p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public CharSequence f454q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public CharSequence f455r;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f461y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public View f462z;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f447i = 4096;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f449k = 4096;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f451m = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ColorStateList f456s = null;
    public PorterDuff.Mode t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f457u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f458v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f459w = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f460x = 16;
    public boolean C = false;

    public class a implements b.a {
        public a() {
        }
    }

    public h(f fVar, int i5, int i6, int i7, int i8, CharSequence charSequence, int i9) {
        this.f452n = fVar;
        this.f440a = i6;
        this.f441b = i5;
        this.f442c = i7;
        this.f443d = i8;
        this.f444e = charSequence;
        this.f461y = i9;
    }

    public static void c(StringBuilder sb, int i5, int i6, String str) {
        if ((i5 & i6) == i6) {
            sb.append(str);
        }
    }

    @Override // b0.b
    public final g0.b b() {
        return this.A;
    }

    @Override // b0.b, android.view.MenuItem
    public final boolean collapseActionView() {
        if ((this.f461y & 8) == 0) {
            return false;
        }
        if (this.f462z == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.B;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.f452n.d(this);
        }
        return false;
    }

    public final boolean e() {
        g0.b bVar;
        if ((this.f461y & 8) == 0) {
            return false;
        }
        if (this.f462z == null && (bVar = this.A) != null) {
            this.f462z = bVar.d(this);
        }
        return this.f462z != null;
    }

    @Override // b0.b, android.view.MenuItem
    public final boolean expandActionView() {
        if (!e()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.B;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.f452n.f(this);
        }
        return false;
    }

    public final void f(boolean z5) {
        this.f460x = z5 ? this.f460x | 32 : this.f460x & (-33);
    }

    @Override // android.view.MenuItem
    public final ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // b0.b, android.view.MenuItem
    public final View getActionView() {
        View view = this.f462z;
        if (view != null) {
            return view;
        }
        g0.b bVar = this.A;
        if (bVar == null) {
            return null;
        }
        View viewD = bVar.d(this);
        this.f462z = viewD;
        return viewD;
    }

    @Override // b0.b, android.view.MenuItem
    public final int getAlphabeticModifiers() {
        return this.f449k;
    }

    @Override // android.view.MenuItem
    public final char getAlphabeticShortcut() {
        return this.f448j;
    }

    @Override // b0.b, android.view.MenuItem
    public final CharSequence getContentDescription() {
        return this.f454q;
    }

    @Override // android.view.MenuItem
    public final int getGroupId() {
        return this.f441b;
    }

    @Override // b0.b, android.view.MenuItem
    public final ColorStateList getIconTintList() {
        return this.f456s;
    }

    @Override // b0.b, android.view.MenuItem
    public final PorterDuff.Mode getIconTintMode() {
        return this.t;
    }

    @Override // android.view.MenuItem
    public final Intent getIntent() {
        return this.f445g;
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public final int getItemId() {
        return this.f440a;
    }

    @Override // android.view.MenuItem
    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // b0.b, android.view.MenuItem
    public final int getNumericModifiers() {
        return this.f447i;
    }

    @Override // android.view.MenuItem
    public final char getNumericShortcut() {
        return this.f446h;
    }

    @Override // android.view.MenuItem
    public final int getOrder() {
        return this.f442c;
    }

    @Override // android.view.MenuItem
    public final SubMenu getSubMenu() {
        return this.o;
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public final CharSequence getTitle() {
        return this.f444e;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f;
        return charSequence != null ? charSequence : this.f444e;
    }

    @Override // b0.b, android.view.MenuItem
    public final CharSequence getTooltipText() {
        return this.f455r;
    }

    @Override // android.view.MenuItem
    public final boolean hasSubMenu() {
        return this.o != null;
    }

    @Override // b0.b, android.view.MenuItem
    public final boolean isActionViewExpanded() {
        return this.C;
    }

    @Override // android.view.MenuItem
    public final boolean isCheckable() {
        return (this.f460x & 1) == 1;
    }

    @Override // android.view.MenuItem
    public final boolean isChecked() {
        return (this.f460x & 2) == 2;
    }

    @Override // android.view.MenuItem
    public final boolean isEnabled() {
        return (this.f460x & 16) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isVisible() {
        g0.b bVar = this.A;
        return (bVar == null || !bVar.g()) ? (this.f460x & 8) == 0 : (this.f460x & 8) == 0 && this.A.b();
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // b0.b, android.view.MenuItem
    public final MenuItem setActionView(int i5) {
        int i6;
        f fVar = this.f452n;
        Context context = fVar.f416a;
        View viewInflate = LayoutInflater.from(context).inflate(i5, (ViewGroup) new LinearLayout(context), false);
        this.f462z = viewInflate;
        this.A = null;
        if (viewInflate != null && viewInflate.getId() == -1 && (i6 = this.f440a) > 0) {
            viewInflate.setId(i6);
        }
        fVar.f425k = true;
        fVar.p(true);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c6) {
        if (this.f448j == c6) {
            return this;
        }
        this.f448j = Character.toLowerCase(c6);
        this.f452n.p(false);
        return this;
    }

    @Override // b0.b, android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c6, int i5) {
        if (this.f448j == c6 && this.f449k == i5) {
            return this;
        }
        this.f448j = Character.toLowerCase(c6);
        this.f449k = KeyEvent.normalizeMetaState(i5);
        this.f452n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setCheckable(boolean z5) {
        int i5 = this.f460x;
        int i6 = (z5 ? 1 : 0) | (i5 & (-2));
        this.f460x = i6;
        if (i5 != i6) {
            this.f452n.p(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final /* bridge */ /* synthetic */ MenuItem setContentDescription(CharSequence charSequence) {
        setContentDescription(charSequence);
        return this;
    }

    @Override // b0.b, android.view.MenuItem
    public final b0.b setContentDescription(CharSequence charSequence) {
        this.f454q = charSequence;
        this.f452n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setEnabled(boolean z5) {
        this.f460x = z5 ? this.f460x | 16 : this.f460x & (-17);
        this.f452n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(int i5) {
        this.f450l = null;
        this.f451m = i5;
        this.f459w = true;
        this.f452n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(Drawable drawable) {
        this.f451m = 0;
        this.f450l = drawable;
        this.f459w = true;
        this.f452n.p(false);
        return this;
    }

    @Override // b0.b, android.view.MenuItem
    public final MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f456s = colorStateList;
        this.f457u = true;
        this.f459w = true;
        this.f452n.p(false);
        return this;
    }

    @Override // b0.b, android.view.MenuItem
    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.t = mode;
        this.f458v = true;
        this.f459w = true;
        this.f452n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIntent(Intent intent) {
        this.f445g = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c6) {
        if (this.f446h == c6) {
            return this;
        }
        this.f446h = c6;
        this.f452n.p(false);
        return this;
    }

    @Override // b0.b, android.view.MenuItem
    public final MenuItem setNumericShortcut(char c6, int i5) {
        if (this.f446h == c6 && this.f447i == i5) {
            return this;
        }
        this.f446h = c6;
        this.f447i = KeyEvent.normalizeMetaState(i5);
        this.f452n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.B = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f453p = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c6, char c7) {
        this.f446h = c6;
        this.f448j = Character.toLowerCase(c7);
        this.f452n.p(false);
        return this;
    }

    @Override // b0.b, android.view.MenuItem
    public final MenuItem setShortcut(char c6, char c7, int i5, int i6) {
        this.f446h = c6;
        this.f447i = KeyEvent.normalizeMetaState(i5);
        this.f448j = Character.toLowerCase(c7);
        this.f449k = KeyEvent.normalizeMetaState(i6);
        this.f452n.p(false);
        return this;
    }

    @Override // b0.b, android.view.MenuItem
    public final MenuItem setShowAsActionFlags(int i5) {
        setShowAsAction(i5);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(CharSequence charSequence) {
        this.f444e = charSequence;
        this.f452n.p(false);
        m mVar = this.o;
        if (mVar != null) {
            mVar.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f = charSequence;
        this.f452n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final /* bridge */ /* synthetic */ MenuItem setTooltipText(CharSequence charSequence) {
        setTooltipText(charSequence);
        return this;
    }

    @Override // b0.b, android.view.MenuItem
    public final b0.b setTooltipText(CharSequence charSequence) {
        this.f455r = charSequence;
        this.f452n.p(false);
        return this;
    }

    public final String toString() {
        CharSequence charSequence = this.f444e;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    @Override // b0.b
    public final b0.b a(g0.b bVar) {
        g0.b bVar2 = this.A;
        if (bVar2 != null) {
            bVar2.f3181a = null;
        }
        this.f462z = null;
        this.A = bVar;
        this.f452n.p(true);
        g0.b bVar3 = this.A;
        if (bVar3 != null) {
            bVar3.h(new a());
        }
        return this;
    }

    public final Drawable d(Drawable drawable) {
        if (drawable != null && this.f459w && (this.f457u || this.f458v)) {
            drawable = a0.b.g(drawable).mutate();
            if (this.f457u) {
                drawable.setTintList(this.f456s);
            }
            if (this.f458v) {
                drawable.setTintMode(this.t);
            }
            this.f459w = false;
        }
        return drawable;
    }

    @Override // android.view.MenuItem
    public final Drawable getIcon() {
        Drawable drawable = this.f450l;
        if (drawable != null) {
            return d(drawable);
        }
        int i5 = this.f451m;
        if (i5 == 0) {
            return null;
        }
        Drawable drawableC = d.a.c(this.f452n.f416a, i5);
        this.f451m = 0;
        this.f450l = drawableC;
        return d(drawableC);
    }

    @Override // android.view.MenuItem
    public final MenuItem setChecked(boolean z5) {
        int i5 = this.f460x;
        int i6 = i5 & 4;
        f fVar = this.f452n;
        if (i6 != 0) {
            fVar.getClass();
            ArrayList<h> arrayList = fVar.f;
            int size = arrayList.size();
            fVar.w();
            for (int i7 = 0; i7 < size; i7++) {
                h hVar = arrayList.get(i7);
                if (hVar.f441b == this.f441b) {
                    if (((hVar.f460x & 4) != 0) && hVar.isCheckable()) {
                        boolean z6 = hVar == this;
                        int i8 = hVar.f460x;
                        int i9 = (z6 ? 2 : 0) | (i8 & (-3));
                        hVar.f460x = i9;
                        if (i8 != i9) {
                            hVar.f452n.p(false);
                        }
                    }
                }
            }
            fVar.v();
        } else {
            int i10 = (z5 ? 2 : 0) | (i5 & (-3));
            this.f460x = i10;
            if (i5 != i10) {
                fVar.p(false);
            }
        }
        return this;
    }

    @Override // b0.b, android.view.MenuItem
    public final void setShowAsAction(int i5) {
        int i6 = i5 & 3;
        if (i6 != 0 && i6 != 1 && i6 != 2) {
            throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
        }
        this.f461y = i5;
        f fVar = this.f452n;
        fVar.f425k = true;
        fVar.p(true);
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(int i5) {
        setTitle(this.f452n.f416a.getString(i5));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setVisible(boolean z5) {
        int i5 = this.f460x;
        int i6 = (z5 ? 0 : 8) | (i5 & (-9));
        this.f460x = i6;
        if (i5 != i6) {
            f fVar = this.f452n;
            fVar.f422h = true;
            fVar.p(true);
        }
        return this;
    }

    @Override // b0.b, android.view.MenuItem
    public final MenuItem setActionView(View view) {
        int i5;
        this.f462z = view;
        this.A = null;
        if (view != null && view.getId() == -1 && (i5 = this.f440a) > 0) {
            view.setId(i5);
        }
        f fVar = this.f452n;
        fVar.f425k = true;
        fVar.p(true);
        return this;
    }
}
