package j3;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Locale;
import t2.a0;
import t2.l;
import t2.m;
import t2.p;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class c implements s3.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f3502a = new c.a(c.class);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f3503b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f3504c;

    public /* synthetic */ c(s3.d dVar, y3.f fVar) {
        this.f3503b = dVar;
        this.f3504c = fVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004d A[Catch: URISyntaxException -> 0x0097, TryCatch #1 {URISyntaxException -> 0x0097, blocks: (B:11:0x002a, B:13:0x0031, B:15:0x0037, B:17:0x003d, B:34:0x0094, B:21:0x004d, B:24:0x0055, B:26:0x005e, B:27:0x0066, B:29:0x006e, B:30:0x0076, B:32:0x007a, B:33:0x0086, B:18:0x0042, B:20:0x0048), top: B:80:0x002a }] */
    @Override // s3.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final s3.c a(e3.a aVar, y2.i iVar, z2.a aVar2, y2.d dVar) throws l, IOException {
        URI uriCreate;
        URI uriI0;
        String userInfo;
        p pVar = iVar.f6121d;
        boolean z5 = pVar instanceof y2.j;
        Object obj = this.f3502a;
        if (z5) {
            uriCreate = ((y2.j) pVar).E();
        } else {
            try {
                uriCreate = URI.create(pVar.u().b());
            } catch (IllegalArgumentException unused) {
                ((c.a) obj).getClass();
                uriCreate = null;
            }
        }
        iVar.f6124h = uriCreate;
        m mVar = aVar.f3130a;
        if (uriCreate != null) {
            try {
                if (aVar.e() == null || aVar.c()) {
                    if (uriCreate.isAbsolute()) {
                        uriI0 = c.a.i0(uriCreate, null, true);
                    } else if (uriCreate.isOpaque()) {
                        uriI0 = uriCreate;
                    } else {
                        a3.b bVar = new a3.b(uriCreate);
                        if (bVar.f50d != null) {
                            bVar.f50d = null;
                            bVar.f48b = null;
                            bVar.f49c = null;
                            bVar.f51e = null;
                        }
                        if (c.a.Q(bVar.f53h)) {
                            bVar.f53h = "/";
                            bVar.f48b = null;
                            bVar.f54i = null;
                        }
                        String str = bVar.f;
                        if (str != null) {
                            bVar.f = str.toLowerCase(Locale.ROOT);
                            bVar.f48b = null;
                            bVar.f49c = null;
                        }
                        bVar.f58m = null;
                        bVar.f59n = null;
                        uriI0 = new URI(bVar.a());
                    }
                    iVar.f6124h = uriI0;
                } else {
                    if (!uriCreate.isAbsolute()) {
                        uriI0 = c.a.i0(uriCreate, mVar, true);
                    }
                    iVar.f6124h = uriI0;
                }
            } catch (URISyntaxException e5) {
                throw new a0("Invalid URI: " + uriCreate, e5);
            }
        }
        m mVar2 = (m) iVar.k().getParameter("http.virtual-host");
        if (mVar2 != null && mVar2.f4957d == -1) {
            int i5 = mVar.f4957d;
            if (i5 != -1) {
                mVar2 = new m(mVar2.f4955a, i5, mVar2.f4958e);
            }
            ((c.a) obj).getClass();
        }
        if (mVar2 == null) {
            mVar2 = (uriCreate == null || !uriCreate.isAbsolute() || uriCreate.getHost() == null) ? null : new m(uriCreate.getHost(), uriCreate.getPort(), uriCreate.getScheme());
        }
        if (mVar2 == null) {
            mVar2 = iVar.f6122e;
        }
        if (mVar2 != null) {
            mVar = mVar2;
        }
        if (uriCreate != null && (userInfo = uriCreate.getUserInfo()) != null) {
            v2.e dVar2 = (v2.e) aVar2.b(v2.e.class, "http.auth.credentials-provider");
            if (dVar2 == null) {
                dVar2 = new o3.d();
                aVar2.a(dVar2, "http.auth.credentials-provider");
            }
            dVar2.a(new u2.d(mVar, null), new u2.m(userInfo));
        }
        aVar2.a(mVar, "http.target_host");
        aVar2.a(aVar, "http.route");
        aVar2.a(iVar, "http.request");
        Object obj2 = this.f3504c;
        ((y3.f) obj2).a(iVar, aVar2);
        s3.c cVarA = ((s3.a) this.f3503b).a(aVar, iVar, aVar2, dVar);
        try {
            aVar2.a(cVarA, "http.response");
            ((y3.f) obj2).b(cVarA, aVar2);
            return cVarA;
        } catch (IOException e6) {
            cVarA.close();
            throw e6;
        } catch (RuntimeException e7) {
            cVarA.close();
            throw e7;
        } catch (l e8) {
            cVarA.close();
            throw e8;
        }
    }
}
