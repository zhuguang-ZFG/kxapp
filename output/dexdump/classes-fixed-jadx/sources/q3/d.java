package q3;

import java.util.Date;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class d extends a implements i3.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4513a;

    @Override // i3.b
    public final String c() {
        switch (this.f4513a) {
            case 0:
                return "comment";
            default:
                return "max-age";
        }
    }

    @Override // i3.d
    public final void d(c cVar, String str) throws i3.l {
        switch (this.f4513a) {
            case 0:
                return;
            default:
                if (str == null) {
                    throw new i3.l("Missing value for 'max-age' attribute");
                }
                try {
                    int i5 = Integer.parseInt(str);
                    if (i5 < 0) {
                        throw new i3.l("Negative 'max-age' attribute: ".concat(str));
                    }
                    cVar.f = new Date((((long) i5) * 1000) + System.currentTimeMillis());
                    return;
                } catch (NumberFormatException unused) {
                    throw new i3.l("Invalid 'max-age' attribute: ".concat(str));
                }
        }
    }
}
