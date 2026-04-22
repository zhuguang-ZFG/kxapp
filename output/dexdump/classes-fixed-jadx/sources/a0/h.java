package a0;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class h extends Drawable.ConstantState {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Drawable.ConstantState f14b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ColorStateList f15c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public PorterDuff.Mode f16d;

    public h(h hVar) {
        this.f15c = null;
        this.f16d = f.f6h;
        if (hVar != null) {
            this.f13a = hVar.f13a;
            this.f14b = hVar.f14b;
            this.f15c = hVar.f15c;
            this.f16d = hVar.f16d;
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        int i5 = this.f13a;
        Drawable.ConstantState constantState = this.f14b;
        return i5 | (constantState != null ? constantState.getChangingConfigurations() : 0);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        return new g(this, null);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        return new g(this, resources);
    }
}
