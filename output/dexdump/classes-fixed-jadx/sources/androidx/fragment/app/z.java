package androidx.fragment.app;

import android.util.Log;
import androidx.lifecycle.x;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class z extends androidx.lifecycle.w {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f1432i = new a();
    public final boolean f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap<String, Fragment> f1433c = new HashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap<String, z> f1434d = new HashMap<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap<String, androidx.lifecycle.y> f1435e = new HashMap<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f1436g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1437h = false;

    public class a implements x.b {
        @Override // androidx.lifecycle.x.b
        public final <T extends androidx.lifecycle.w> T a(Class<T> cls) {
            return new z(true);
        }
    }

    public z(boolean z5) {
        this.f = z5;
    }

    @Override // androidx.lifecycle.w
    public final void a() {
        if (w.G(3)) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.f1436g = true;
    }

    public final void c(Fragment fragment) {
        if (this.f1437h) {
            if (w.G(2)) {
                Log.v("FragmentManager", "Ignoring addRetainedFragment as the state is already saved");
                return;
            }
            return;
        }
        HashMap<String, Fragment> map = this.f1433c;
        if (map.containsKey(fragment.mWho)) {
            return;
        }
        map.put(fragment.mWho, fragment);
        if (w.G(2)) {
            Log.v("FragmentManager", "Updating retained Fragments: Added " + fragment);
        }
    }

    public final void d(Fragment fragment) {
        if (this.f1437h) {
            if (w.G(2)) {
                Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
            }
        } else {
            if ((this.f1433c.remove(fragment.mWho) != null) && w.G(2)) {
                Log.v("FragmentManager", "Updating retained Fragments: Removed " + fragment);
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || z.class != obj.getClass()) {
            return false;
        }
        z zVar = (z) obj;
        return this.f1433c.equals(zVar.f1433c) && this.f1434d.equals(zVar.f1434d) && this.f1435e.equals(zVar.f1435e);
    }

    public final int hashCode() {
        return this.f1435e.hashCode() + ((this.f1434d.hashCode() + (this.f1433c.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FragmentManagerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} Fragments (");
        Iterator<Fragment> it = this.f1433c.values().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") Child Non Config (");
        Iterator<String> it2 = this.f1434d.keySet().iterator();
        while (it2.hasNext()) {
            sb.append(it2.next());
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") ViewModelStores (");
        Iterator<String> it3 = this.f1435e.keySet().iterator();
        while (it3.hasNext()) {
            sb.append(it3.next());
            if (it3.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        return sb.toString();
    }
}
