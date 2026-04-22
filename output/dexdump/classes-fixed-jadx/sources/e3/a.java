package e3;

import e3.b;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import t2.m;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class a implements b, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f3130a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InetAddress f3131c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f3132d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b.EnumC0040b f3133e;
    public final b.a f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f3134g;

    @Override // e3.b
    public final boolean a() {
        return this.f3134g;
    }

    @Override // e3.b
    public final int b() {
        ArrayList arrayList = this.f3132d;
        if (arrayList != null) {
            return 1 + arrayList.size();
        }
        return 1;
    }

    @Override // e3.b
    public final boolean c() {
        return this.f3133e == b.EnumC0040b.TUNNELLED;
    }

    public final Object clone() {
        return super.clone();
    }

    @Override // e3.b
    public final m d() {
        return this.f3130a;
    }

    @Override // e3.b
    public final m e() {
        ArrayList arrayList = this.f3132d;
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        return (m) arrayList.get(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f3134g == aVar.f3134g && this.f3133e == aVar.f3133e && this.f == aVar.f && c.a.z(this.f3130a, aVar.f3130a) && c.a.z(this.f3131c, aVar.f3131c) && c.a.z(this.f3132d, aVar.f3132d);
    }

    public final m f(int i5) {
        c.a.X(i5, "Hop index");
        int iB = b();
        c.a.n("Hop index exceeds tracked route length", i5 < iB);
        return i5 < iB - 1 ? (m) this.f3132d.get(i5) : this.f3130a;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder((b() * 30) + 50);
        InetAddress inetAddress = this.f3131c;
        if (inetAddress != null) {
            sb.append(inetAddress);
            sb.append("->");
        }
        sb.append('{');
        if (this.f3133e == b.EnumC0040b.TUNNELLED) {
            sb.append('t');
        }
        if (this.f == b.a.LAYERED) {
            sb.append('l');
        }
        if (this.f3134g) {
            sb.append('s');
        }
        sb.append("}->");
        ArrayList arrayList = this.f3132d;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                sb.append((m) it.next());
                sb.append("->");
            }
        }
        sb.append(this.f3130a);
        return sb.toString();
    }

    public final int hashCode() {
        int iO = c.a.O(c.a.O(17, this.f3130a), this.f3131c);
        ArrayList arrayList = this.f3132d;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                iO = c.a.O(iO, (m) it.next());
            }
        }
        return c.a.O(c.a.O((iO * 37) + (this.f3134g ? 1 : 0), this.f3133e), this.f);
    }

    public a(m mVar, InetAddress inetAddress, List<m> list, boolean z5, b.EnumC0040b enumC0040b, b.a aVar) {
        ArrayList arrayList;
        boolean z6;
        c.a.Z(mVar, "Target host");
        if (mVar.f4957d < 0) {
            int i5 = 443;
            InetAddress inetAddress2 = mVar.f;
            String str = mVar.f4958e;
            if (inetAddress2 != null) {
                if ("http".equalsIgnoreCase(str)) {
                    i5 = 80;
                } else if (!"https".equalsIgnoreCase(str)) {
                    i5 = -1;
                }
                mVar = new m(inetAddress2, i5, str);
            } else {
                if ("http".equalsIgnoreCase(str)) {
                    i5 = 80;
                } else if (!"https".equalsIgnoreCase(str)) {
                    i5 = -1;
                }
                mVar = new m(mVar.f4955a, i5, str);
            }
        }
        this.f3130a = mVar;
        this.f3131c = inetAddress;
        if (list != null && !list.isEmpty()) {
            arrayList = new ArrayList(list);
        } else {
            arrayList = null;
        }
        this.f3132d = arrayList;
        if (enumC0040b == b.EnumC0040b.TUNNELLED) {
            if (arrayList != null) {
                z6 = true;
            } else {
                z6 = false;
            }
            c.a.n("Proxy required if tunnelled", z6);
        }
        this.f3134g = z5;
        this.f3133e = enumC0040b == null ? b.EnumC0040b.PLAIN : enumC0040b;
        this.f = aVar == null ? b.a.PLAIN : aVar;
    }
}
