package t0;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f4918b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f4917a = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList<h> f4919c = new ArrayList<>();

    @Deprecated
    public o() {
    }

    public o(View view) {
        this.f4918b = view;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return this.f4918b == oVar.f4918b && this.f4917a.equals(oVar.f4917a);
    }

    public final int hashCode() {
        return this.f4917a.hashCode() + (this.f4918b.hashCode() * 31);
    }

    public final String toString() {
        String strC = p.f.c(("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n") + "    view = " + this.f4918b + "\n", "    values:");
        HashMap map = this.f4917a;
        for (String str : map.keySet()) {
            strC = strC + "    " + str + ": " + map.get(str) + "\n";
        }
        return strC;
    }
}
