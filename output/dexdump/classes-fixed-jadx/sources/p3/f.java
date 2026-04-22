package p3;

import java.util.Locale;
import t2.a0;
import t2.r;
import t2.s;
import t2.y;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class f extends t3.a<r> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c.a f4307g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final s f4308h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a4.b f4309i;

    public f(t3.m mVar, v3.r rVar, s sVar, c3.c cVar) {
        super(mVar, rVar, cVar);
        this.f4307g = new c.a(f.class);
        this.f4308h = sVar == null ? m3.b.f3882b : sVar;
        this.f4309i = new a4.b(128);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005d  */
    @Override // t3.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final v3.g a(u3.d dVar) throws a0, y {
        boolean z5;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            a4.b bVar = this.f4309i;
            bVar.f69c = i5;
            int iA = dVar.a(bVar);
            if (iA == -1 && i6 == 0) {
                throw new y("The target server failed to respond");
            }
            l2.a aVar = new l2.a(i5, bVar.f69c);
            v3.h hVar = (v3.h) this.f4965d;
            hVar.getClass();
            int i7 = aVar.f3808d;
            String str = hVar.f5340a.f4949a;
            int length = str.length();
            int i8 = bVar.f69c;
            if (i8 >= length + 4) {
                if (i7 < 0) {
                    i7 = (i8 - 4) - length;
                } else if (i7 == 0) {
                    while (i7 < bVar.f69c && y3.b.a(bVar.f68a[i7])) {
                        i7++;
                    }
                }
                int i9 = i7 + length;
                if (i9 + 4 > bVar.f69c) {
                    z5 = false;
                } else {
                    z5 = true;
                    for (int i10 = 0; z5 && i10 < length; i10++) {
                        z5 = bVar.f68a[i7 + i10] == str.charAt(i10);
                    }
                    if (z5) {
                        z5 = bVar.f68a[i9] == '/';
                    }
                }
            }
            if (z5) {
                v3.l lVarB = hVar.b(bVar, aVar);
                m3.b bVar2 = (m3.b) this.f4308h;
                bVar2.getClass();
                return new v3.g(lVarB, bVar2.f3883a, Locale.getDefault());
            }
            if (iA == -1) {
                throw new a0("The server failed to respond with a valid HTTP response");
            }
            this.f4307g.getClass();
            i6++;
            i5 = 0;
        }
    }
}
