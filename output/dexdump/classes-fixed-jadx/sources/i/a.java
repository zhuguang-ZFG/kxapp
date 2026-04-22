package i;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class a implements b0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CharSequence f3378a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public CharSequence f3379b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Intent f3380c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public char f3381d;
    public char f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Drawable f3384h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Context f3385i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public CharSequence f3386j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public CharSequence f3387k;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3382e = 4096;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3383g = 4096;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ColorStateList f3388l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public PorterDuff.Mode f3389m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f3390n = false;
    public boolean o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f3391p = 16;

    public a(Context context, CharSequence charSequence) {
        this.f3385i = context;
        this.f3378a = charSequence;
    }

    @Override // b0.b
    public final b0.b a(g0.b bVar) {
        throw new UnsupportedOperationException();
    }

    @Override // b0.b
    public final g0.b b() {
        return null;
    }

    @Override // b0.b, android.view.MenuItem
    public final boolean collapseActionView() {
        return false;
    }

    @Override // b0.b, android.view.MenuItem
    public final boolean expandActionView() {
        return false;
    }

    @Override // android.view.MenuItem
    public final ActionProvider getActionProvider() {
        throw new UnsupportedOperationException();
    }

    @Override // b0.b, android.view.MenuItem
    public final View getActionView() {
        return null;
    }

    @Override // b0.b, android.view.MenuItem
    public final int getAlphabeticModifiers() {
        return this.f3383g;
    }

    @Override // android.view.MenuItem
    public final char getAlphabeticShortcut() {
        return this.f;
    }

    @Override // b0.b, android.view.MenuItem
    public final CharSequence getContentDescription() {
        return this.f3386j;
    }

    @Override // android.view.MenuItem
    public final int getGroupId() {
        return 0;
    }

    @Override // android.view.MenuItem
    public final Drawable getIcon() {
        return this.f3384h;
    }

    @Override // b0.b, android.view.MenuItem
    public final ColorStateList getIconTintList() {
        return this.f3388l;
    }

    @Override // b0.b, android.view.MenuItem
    public final PorterDuff.Mode getIconTintMode() {
        return this.f3389m;
    }

    @Override // android.view.MenuItem
    public final Intent getIntent() {
        return this.f3380c;
    }

    @Override // android.view.MenuItem
    public final int getItemId() {
        return R.id.home;
    }

    @Override // android.view.MenuItem
    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // b0.b, android.view.MenuItem
    public final int getNumericModifiers() {
        return this.f3382e;
    }

    @Override // android.view.MenuItem
    public final char getNumericShortcut() {
        return this.f3381d;
    }

    @Override // android.view.MenuItem
    public final int getOrder() {
        return 0;
    }

    @Override // android.view.MenuItem
    public final SubMenu getSubMenu() {
        return null;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitle() {
        return this.f3378a;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f3379b;
        return charSequence != null ? charSequence : this.f3378a;
    }

    @Override // b0.b, android.view.MenuItem
    public final CharSequence getTooltipText() {
        return this.f3387k;
    }

    @Override // android.view.MenuItem
    public final boolean hasSubMenu() {
        return false;
    }

    @Override // b0.b, android.view.MenuItem
    public final boolean isActionViewExpanded() {
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isCheckable() {
        return (this.f3391p & 1) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isChecked() {
        return (this.f3391p & 2) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isEnabled() {
        return (this.f3391p & 16) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isVisible() {
        return (this.f3391p & 8) == 0;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    @Override // b0.b, android.view.MenuItem
    public final MenuItem setActionView(int i5) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c6) {
        this.f = Character.toLowerCase(c6);
        return this;
    }

    @Override // b0.b, android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c6, int i5) {
        this.f = Character.toLowerCase(c6);
        this.f3383g = KeyEvent.normalizeMetaState(i5);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setCheckable(boolean z5) {
        this.f3391p = (z5 ? 1 : 0) | (this.f3391p & (-2));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setChecked(boolean z5) {
        this.f3391p = (z5 ? 2 : 0) | (this.f3391p & (-3));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setContentDescription(CharSequence charSequence) {
        this.f3386j = charSequence;
        return this;
    }

    @Override // b0.b, android.view.MenuItem
    public final b0.b setContentDescription(CharSequence charSequence) {
        this.f3386j = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setEnabled(boolean z5) {
        this.f3391p = (z5 ? 16 : 0) | (this.f3391p & (-17));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(int i5) {
        Object obj = x.a.f5997a;
        this.f3384h = this.f3385i.getDrawable(i5);
        c();
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(Drawable drawable) {
        this.f3384h = drawable;
        c();
        return this;
    }

    @Override // b0.b, android.view.MenuItem
    public final MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f3388l = colorStateList;
        this.f3390n = true;
        c();
        return this;
    }

    @Override // b0.b, android.view.MenuItem
    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f3389m = mode;
        this.o = true;
        c();
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIntent(Intent intent) {
        this.f3380c = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c6) {
        this.f3381d = c6;
        return this;
    }

    @Override // b0.b, android.view.MenuItem
    public final MenuItem setNumericShortcut(char c6, int i5) {
        this.f3381d = c6;
        this.f3382e = KeyEvent.normalizeMetaState(i5);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c6, char c7) {
        this.f3381d = c6;
        this.f = Character.toLowerCase(c7);
        return this;
    }

    @Override // b0.b, android.view.MenuItem
    public final MenuItem setShortcut(char c6, char c7, int i5, int i6) {
        this.f3381d = c6;
        this.f3382e = KeyEvent.normalizeMetaState(i5);
        this.f = Character.toLowerCase(c7);
        this.f3383g = KeyEvent.normalizeMetaState(i6);
        return this;
    }

    @Override // b0.b, android.view.MenuItem
    public final void setShowAsAction(int i5) {
    }

    @Override // b0.b, android.view.MenuItem
    public final MenuItem setShowAsActionFlags(int i5) {
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(int i5) {
        this.f3378a = this.f3385i.getResources().getString(i5);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(CharSequence charSequence) {
        this.f3378a = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f3379b = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTooltipText(CharSequence charSequence) {
        this.f3387k = charSequence;
        return this;
    }

    @Override // b0.b, android.view.MenuItem
    public final b0.b setTooltipText(CharSequence charSequence) {
        this.f3387k = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setVisible(boolean z5) {
        this.f3391p = (this.f3391p & 8) | (z5 ? 0 : 8);
        return this;
    }

    public final void c() {
        Drawable drawable = this.f3384h;
        if (drawable != null) {
            if (this.f3390n || this.o) {
                Drawable drawableG = a0.b.g(drawable);
                this.f3384h = drawableG;
                Drawable drawableMutate = drawableG.mutate();
                this.f3384h = drawableMutate;
                if (this.f3390n) {
                    drawableMutate.setTintList(this.f3388l);
                }
                if (this.o) {
                    this.f3384h.setTintMode(this.f3389m);
                }
            }
        }
    }

    @Override // b0.b, android.view.MenuItem
    public final MenuItem setActionView(View view) {
        throw new UnsupportedOperationException();
    }
}
