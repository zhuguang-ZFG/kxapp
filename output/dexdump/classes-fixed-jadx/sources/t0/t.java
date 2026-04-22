package t0;

import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.view.View;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class t extends s {

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static boolean f4924k0 = true;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public static boolean f4925l0 = true;

    @SuppressLint({"NewApi"})
    public void u0(View view, Matrix matrix) {
        if (f4924k0) {
            try {
                view.transformMatrixToGlobal(matrix);
            } catch (NoSuchMethodError unused) {
                f4924k0 = false;
            }
        }
    }

    @SuppressLint({"NewApi"})
    public void v0(View view, Matrix matrix) {
        if (f4925l0) {
            try {
                view.transformMatrixToLocal(matrix);
            } catch (NoSuchMethodError unused) {
                f4925l0 = false;
            }
        }
    }
}
