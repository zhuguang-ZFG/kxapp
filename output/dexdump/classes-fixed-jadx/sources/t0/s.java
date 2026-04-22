package t0;

import android.annotation.SuppressLint;
import android.view.View;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class s extends c.a {

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static boolean f4923j0 = true;

    @SuppressLint({"NewApi"})
    public float s0(View view) {
        if (f4923j0) {
            try {
                return view.getTransitionAlpha();
            } catch (NoSuchMethodError unused) {
                f4923j0 = false;
            }
        }
        return view.getAlpha();
    }

    @SuppressLint({"NewApi"})
    public void t0(View view, float f) {
        if (f4923j0) {
            try {
                view.setTransitionAlpha(f);
                return;
            } catch (NoSuchMethodError unused) {
                f4923j0 = false;
            }
        }
        view.setAlpha(f);
    }
}
