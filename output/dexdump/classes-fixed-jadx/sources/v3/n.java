package v3;

import java.io.Serializable;
import t2.z;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class n implements t2.d, Cloneable, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5357a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a4.b f5358c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f5359d;

    @Override // t2.d
    public final a4.b a() {
        return this.f5358c;
    }

    @Override // t2.d
    public final int c() {
        return this.f5359d;
    }

    public final Object clone() {
        return super.clone();
    }

    @Override // t2.e
    public final String getName() {
        return this.f5357a;
    }

    public final String toString() {
        return this.f5358c.toString();
    }

    @Override // t2.e
    public final t2.f[] b() {
        a4.b bVar = this.f5358c;
        l2.a aVar = new l2.a(0, bVar.f69c);
        aVar.b(this.f5359d);
        return e.f5328a.b(bVar, aVar);
    }

    @Override // t2.e
    public final String getValue() {
        a4.b bVar = this.f5358c;
        return bVar.i(this.f5359d, bVar.f69c);
    }

    public n(a4.b bVar) {
        c.a.Z(bVar, "Char array buffer");
        int iG = bVar.g(58, 0, bVar.f69c);
        if (iG != -1) {
            String strI = bVar.i(0, iG);
            if (strI.length() != 0) {
                this.f5358c = bVar;
                this.f5357a = strI;
                this.f5359d = iG + 1;
                return;
            }
            throw new z("Invalid header: ".concat(bVar.toString()));
        }
        throw new z("Invalid header: ".concat(bVar.toString()));
    }
}
