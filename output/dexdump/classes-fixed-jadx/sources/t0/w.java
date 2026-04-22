package t0;

import android.graphics.Matrix;
import android.view.View;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class w extends v {
    @Override // t0.u, c.a
    public final void l0(View view, int i5, int i6, int i7, int i8) {
        view.setLeftTopRightBottom(i5, i6, i7, i8);
    }

    @Override // t0.v, c.a
    public final void n0(View view, int i5) {
        view.setTransitionVisibility(i5);
    }

    @Override // t0.s
    public final float s0(View view) {
        return view.getTransitionAlpha();
    }

    @Override // t0.s
    public final void t0(View view, float f) {
        view.setTransitionAlpha(f);
    }

    @Override // t0.t
    public final void u0(View view, Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    @Override // t0.t
    public final void v0(View view, Matrix matrix) {
        view.transformMatrixToLocal(matrix);
    }
}
