package q3;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class g extends a implements i3.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4516a;

    public /* synthetic */ g(int i5) {
        this.f4516a = i5;
    }

    @Override // i3.b
    public final String c() {
        switch (this.f4516a) {
            case 0:
                return "secure";
            default:
                return "version";
        }
    }

    @Override // q3.a, i3.d
    public final void a(i3.c cVar, i3.f fVar) throws i3.i {
        switch (this.f4516a) {
            case 1:
                c.a.Z(cVar, "Cookie");
                if (cVar.c() < 0) {
                    throw new i3.i("Cookie version may not be negative");
                }
                return;
            default:
                return;
        }
    }

    @Override // q3.a, i3.d
    public final boolean b(i3.c cVar, i3.f fVar) {
        switch (this.f4516a) {
            case 0:
                c.a.Z(cVar, "Cookie");
                if (!cVar.a() || fVar.f3443d) {
                }
                break;
        }
        return true;
    }

    @Override // i3.d
    public final void d(c cVar, String str) throws i3.l {
        switch (this.f4516a) {
            case 0:
                cVar.f4510h = true;
                return;
            default:
                if (str == null) {
                    throw new i3.l("Missing value for version attribute");
                }
                if (str.trim().isEmpty()) {
                    throw new i3.l("Blank value for version attribute");
                }
                try {
                    cVar.f4511i = Integer.parseInt(str);
                    return;
                } catch (NumberFormatException e5) {
                    throw new i3.l("Invalid version: " + e5.getMessage());
                }
        }
    }
}
