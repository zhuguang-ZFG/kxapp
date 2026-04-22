package t0;

import android.view.View;
import android.view.WindowId;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class z implements a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WindowId f4943a;

    public z(View view) {
        this.f4943a = view.getWindowId();
    }

    public final boolean equals(Object obj) {
        return (obj instanceof z) && ((z) obj).f4943a.equals(this.f4943a);
    }

    public final int hashCode() {
        return this.f4943a.hashCode();
    }
}
