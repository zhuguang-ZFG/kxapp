package androidx.fragment.app;

import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<Fragment> f1274a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap<String, c0> f1275b = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public z f1276c;

    public final void a(Fragment fragment) {
        if (this.f1274a.contains(fragment)) {
            throw new IllegalStateException("Fragment already added: " + fragment);
        }
        synchronized (this.f1274a) {
            this.f1274a.add(fragment);
        }
        fragment.mAdded = true;
    }

    public final Fragment b(String str) {
        c0 c0Var = this.f1275b.get(str);
        if (c0Var != null) {
            return c0Var.f1265c;
        }
        return null;
    }

    public final Fragment c(String str) {
        Fragment fragmentFindFragmentByWho;
        for (c0 c0Var : this.f1275b.values()) {
            if (c0Var != null && (fragmentFindFragmentByWho = c0Var.f1265c.findFragmentByWho(str)) != null) {
                return fragmentFindFragmentByWho;
            }
        }
        return null;
    }

    public final ArrayList d() {
        ArrayList arrayList = new ArrayList();
        for (c0 c0Var : this.f1275b.values()) {
            if (c0Var != null) {
                arrayList.add(c0Var);
            }
        }
        return arrayList;
    }

    public final ArrayList e() {
        ArrayList arrayList = new ArrayList();
        Iterator<c0> it = this.f1275b.values().iterator();
        while (it.hasNext()) {
            c0 next = it.next();
            arrayList.add(next != null ? next.f1265c : null);
        }
        return arrayList;
    }

    public final List<Fragment> f() {
        ArrayList arrayList;
        if (this.f1274a.isEmpty()) {
            return Collections.emptyList();
        }
        synchronized (this.f1274a) {
            arrayList = new ArrayList(this.f1274a);
        }
        return arrayList;
    }

    public final void g(c0 c0Var) {
        Fragment fragment = c0Var.f1265c;
        String str = fragment.mWho;
        HashMap<String, c0> map = this.f1275b;
        if (map.get(str) != null) {
            return;
        }
        map.put(fragment.mWho, c0Var);
        if (fragment.mRetainInstanceChangedWhileDetached) {
            if (fragment.mRetainInstance) {
                this.f1276c.c(fragment);
            } else {
                this.f1276c.d(fragment);
            }
            fragment.mRetainInstanceChangedWhileDetached = false;
        }
        if (w.G(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + fragment);
        }
    }

    public final void h(c0 c0Var) {
        Fragment fragment = c0Var.f1265c;
        if (fragment.mRetainInstance) {
            this.f1276c.d(fragment);
        }
        if (this.f1275b.put(fragment.mWho, null) != null && w.G(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + fragment);
        }
    }
}
