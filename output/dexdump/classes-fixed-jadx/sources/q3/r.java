package q3;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class r implements i3.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i3.b f4535a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h3.b f4536b;

    public r(i3.b bVar, h3.b bVar2) {
        this.f4535a = bVar;
        c.a.Z(bVar2, "Public suffix matcher");
        this.f4536b = bVar2;
    }

    public static i3.b e(i3.b bVar, h3.b bVar2) {
        return bVar2 != null ? new r(bVar, bVar2) : bVar;
    }

    @Override // i3.d
    public final void a(i3.c cVar, i3.f fVar) {
        this.f4535a.a(cVar, fVar);
    }

    @Override // i3.b
    public final String c() {
        return this.f4535a.c();
    }

    @Override // i3.d
    public final void d(c cVar, String str) {
        this.f4535a.d(cVar, str);
    }

    @Override // i3.d
    public final boolean b(i3.c cVar, i3.f fVar) {
        String strF = cVar.f();
        if (!strF.equalsIgnoreCase("localhost")) {
            h3.b bVar = this.f4536b;
            bVar.getClass();
            boolean z5 = true;
            if (strF.startsWith(".")) {
                strF = strF.substring(1);
            }
            if (bVar.a(strF) != null) {
                z5 = false;
            }
            if (z5) {
                return false;
            }
        }
        return this.f4535a.b(cVar, fVar);
    }
}
