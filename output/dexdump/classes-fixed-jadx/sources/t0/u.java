package t0;

import android.annotation.SuppressLint;
import android.view.View;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class u extends t {

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static boolean f4926m0 = true;

    @Override // c.a
    @SuppressLint({"NewApi"})
    public void l0(View view, int i5, int i6, int i7, int i8) {
        if (f4926m0) {
            try {
                view.setLeftTopRightBottom(i5, i6, i7, i8);
            } catch (NoSuchMethodError unused) {
                f4926m0 = false;
            }
        }
    }
}
