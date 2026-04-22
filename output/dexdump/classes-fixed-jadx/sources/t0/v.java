package t0;

import android.annotation.SuppressLint;
import android.os.Build;
import android.view.View;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class v extends u {
    public static boolean n0 = true;

    @Override // c.a
    @SuppressLint({"NewApi"})
    public void n0(View view, int i5) {
        if (Build.VERSION.SDK_INT == 28) {
            super.n0(view, i5);
        } else if (n0) {
            try {
                view.setTransitionVisibility(i5);
            } catch (NoSuchMethodError unused) {
                n0 = false;
            }
        }
    }
}
