package q4;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final u4.g f4547d = u4.g.d(":");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final u4.g f4548e = u4.g.d(":status");
    public static final u4.g f = u4.g.d(":method");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final u4.g f4549g = u4.g.d(":path");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final u4.g f4550h = u4.g.d(":scheme");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final u4.g f4551i = u4.g.d(":authority");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u4.g f4552a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u4.g f4553b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4554c;

    public b(String str, String str2) {
        this(u4.g.d(str), u4.g.d(str2));
    }

    public b(u4.g gVar, String str) {
        this(gVar, u4.g.d(str));
    }

    public b(u4.g gVar, u4.g gVar2) {
        this.f4552a = gVar;
        this.f4553b = gVar2;
        this.f4554c = gVar2.j() + gVar.j() + 32;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f4552a.equals(bVar.f4552a) && this.f4553b.equals(bVar.f4553b);
    }

    public final int hashCode() {
        return this.f4553b.hashCode() + ((this.f4552a.hashCode() + 527) * 31);
    }

    public final String toString() {
        return l4.e.k("%s: %s", this.f4552a.m(), this.f4553b.m());
    }
}
