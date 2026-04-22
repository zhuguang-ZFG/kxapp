package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import com.kvenjoy.kdraw.R;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class v extends q {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SeekBar f934d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Drawable f935e;
    public ColorStateList f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public PorterDuff.Mode f936g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f937h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f938i;

    public v(SeekBar seekBar) {
        super(seekBar);
        this.f = null;
        this.f936g = null;
        this.f937h = false;
        this.f938i = false;
        this.f934d = seekBar;
    }

    public final void d(Canvas canvas) {
        if (this.f935e != null) {
            int max = this.f934d.getMax();
            if (max > 1) {
                int intrinsicWidth = this.f935e.getIntrinsicWidth();
                int intrinsicHeight = this.f935e.getIntrinsicHeight();
                int i5 = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i6 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.f935e.setBounds(-i5, -i6, i5, i6);
                float width = ((r0.getWidth() - r0.getPaddingLeft()) - r0.getPaddingRight()) / max;
                int iSave = canvas.save();
                canvas.translate(r0.getPaddingLeft(), r0.getHeight() / 2);
                for (int i7 = 0; i7 <= max; i7++) {
                    this.f935e.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(iSave);
            }
        }
    }

    public final void c() {
        Drawable drawable = this.f935e;
        if (drawable != null) {
            if (this.f937h || this.f938i) {
                Drawable drawableG = a0.b.g(drawable.mutate());
                this.f935e = drawableG;
                if (this.f937h) {
                    drawableG.setTintList(this.f);
                }
                if (this.f938i) {
                    this.f935e.setTintMode(this.f936g);
                }
                if (this.f935e.isStateful()) {
                    this.f935e.setState(this.f934d.getDrawableState());
                }
            }
        }
    }

    @Override // androidx.appcompat.widget.q
    public final void a(AttributeSet attributeSet, int i5) {
        super.a(attributeSet, R.attr.seekBarStyle);
        SeekBar seekBar = this.f934d;
        Context context = seekBar.getContext();
        int[] iArr = c.a.f1936g;
        z0 z0VarM = z0.m(context, attributeSet, iArr, R.attr.seekBarStyle);
        g0.p.m(seekBar, seekBar.getContext(), iArr, attributeSet, z0VarM.f968b, R.attr.seekBarStyle);
        Drawable drawableF = z0VarM.f(0);
        if (drawableF != null) {
            seekBar.setThumb(drawableF);
        }
        Drawable drawableE = z0VarM.e(1);
        Drawable drawable = this.f935e;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        this.f935e = drawableE;
        if (drawableE != null) {
            drawableE.setCallback(seekBar);
            a0.b.c(drawableE, seekBar.getLayoutDirection());
            if (drawableE.isStateful()) {
                drawableE.setState(seekBar.getDrawableState());
            }
            c();
        }
        seekBar.invalidate();
        if (z0VarM.l(3)) {
            this.f936g = g0.d(z0VarM.h(3, -1), this.f936g);
            this.f938i = true;
        }
        if (z0VarM.l(2)) {
            this.f = z0VarM.b(2);
            this.f937h = true;
        }
        z0VarM.n();
        c();
    }
}
