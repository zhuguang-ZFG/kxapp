package e;

import android.annotation.SuppressLint;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.StateSet;
import e.b;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
@SuppressLint({"RestrictedAPI"})
public class d extends b {
    public a o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f3012p;

    public static class a extends b.c {
        public int[][] H;

        @Override // e.b.c
        public void e() {
            int[][] iArr = this.H;
            int[][] iArr2 = new int[iArr.length][];
            for (int length = iArr.length - 1; length >= 0; length--) {
                int[] iArr3 = this.H[length];
                iArr2[length] = iArr3 != null ? (int[]) iArr3.clone() : null;
            }
            this.H = iArr2;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new d(this, null);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return new d(this, resources);
        }

        public final int f(int[] iArr) {
            int[][] iArr2 = this.H;
            int i5 = this.f2994h;
            for (int i6 = 0; i6 < i5; i6++) {
                if (StateSet.stateSetMatches(iArr2[i6], iArr)) {
                    return i6;
                }
            }
            return -1;
        }

        public a(a aVar, d dVar, Resources resources) {
            super(aVar, dVar, resources);
            if (aVar != null) {
                this.H = aVar.H;
            } else {
                this.H = new int[this.f2993g.length][];
            }
        }
    }

    public d() {
    }

    public d(a aVar, Resources resources) {
        e(new a(aVar, this, resources));
        onStateChange(getState());
    }

    @Override // e.b, android.graphics.drawable.Drawable
    public final void applyTheme(Resources.Theme theme) {
        super.applyTheme(theme);
        onStateChange(getState());
    }

    @Override // e.b
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public a b() {
        return new a(this.o, this, null);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    @Override // e.b, android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.f3012p) {
            super.mutate();
            this.o.e();
            this.f3012p = true;
        }
        return this;
    }

    @Override // e.b, android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        boolean zOnStateChange = super.onStateChange(iArr);
        int iF = this.o.f(iArr);
        if (iF < 0) {
            iF = this.o.f(StateSet.WILD_CARD);
        }
        return d(iF) || zOnStateChange;
    }

    @Override // e.b
    public void e(b.c cVar) {
        this.f2975a = cVar;
        int i5 = this.f2980h;
        if (i5 >= 0) {
            Drawable drawableD = cVar.d(i5);
            this.f2977d = drawableD;
            if (drawableD != null) {
                c(drawableD);
            }
        }
        this.f2978e = null;
        if (cVar instanceof a) {
            this.o = (a) cVar;
        }
    }
}
