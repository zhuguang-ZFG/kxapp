package o3;

import com.alibaba.sdk.android.oss.common.RequestParameters;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import t2.a0;
import t2.x;
import v3.o;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class f implements v2.i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f f4131b = new f();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String[] f4132c = {"GET", "HEAD"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c.a f4133a = new c.a(f.class);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0157  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final y2.h a(y2.i iVar, s3.c cVar, y3.c cVar2) {
        List<x> arrayList;
        t2.j eVar;
        y2.h lVar;
        z2.a aVarD = z2.a.d(cVar2);
        t2.e eVarJ = cVar.J(RequestParameters.SUBRESOURCE_LOCATION);
        if (eVarJ == null) {
            throw new a0("Received redirect response " + cVar.S() + " but no location header");
        }
        String value = eVarJ.getValue();
        this.f4133a.getClass();
        w2.a aVarE = aVarD.e();
        try {
            a3.b bVar = new a3.b(new URI(value).normalize());
            String str = bVar.f;
            if (str != null) {
                bVar.f = str.toLowerCase(Locale.ROOT);
                bVar.f48b = null;
                bVar.f49c = null;
            }
            if (c.a.Q(bVar.f53h)) {
                bVar.f53h = "/";
                bVar.f48b = null;
                bVar.f54i = null;
            }
            URI uri = new URI(bVar.a());
            try {
                if (!uri.isAbsolute()) {
                    if (!aVarE.f5820h) {
                        throw new a0("Relative redirect location '" + uri + "' not allowed");
                    }
                    t2.m mVarC = aVarD.c();
                    c.a.a0(mVarC, "Target host");
                    uri = c.a.h0(c.a.i0(new URI(((v3.k) iVar.u()).f5349d), mVarC, false), uri);
                }
                k kVar = (k) aVarD.getAttribute("http.protocol.redirect-locations");
                if (kVar == null) {
                    kVar = new k();
                    cVar2.a(kVar, "http.protocol.redirect-locations");
                }
                HashSet hashSet = kVar.f4145a;
                if (!aVarE.f5821i && hashSet.contains(uri)) {
                    throw new v2.c("Circular redirect to '" + uri + "'");
                }
                hashSet.add(uri);
                kVar.f4146c.add(uri);
                String str2 = ((v3.k) iVar.u()).f5348c;
                if (str2.equalsIgnoreCase("HEAD")) {
                    return new y2.f(uri);
                }
                if (str2.equalsIgnoreCase("GET")) {
                    return new y2.e(uri);
                }
                if (cVar.S().b() != 307) {
                    return new y2.e(uri);
                }
                Charset charset = t2.c.f4952a;
                v3.k kVar2 = (v3.k) iVar.u();
                v3.k kVar3 = (v3.k) iVar.u();
                ArrayList arrayList2 = new o().f5360a;
                arrayList2.clear();
                t2.e[] eVarArrK = iVar.K();
                arrayList2.clear();
                if (eVarArrK != null) {
                    Collections.addAll(arrayList2, eVarArrK);
                }
                if (iVar instanceof t2.k) {
                    t2.j jVarE = ((t2.k) iVar).e();
                    cz.msebera.android.httpclient.entity.e eVarC = cz.msebera.android.httpclient.entity.e.c(jVarE);
                    if (eVarC != null) {
                        if (eVarC.f2848a.equals(cz.msebera.android.httpclient.entity.e.f2847e.f2848a)) {
                            try {
                                arrayList = a3.c.d(jVarE);
                                if (!arrayList.isEmpty()) {
                                    eVar = null;
                                }
                            } catch (IOException unused) {
                            }
                        } else {
                            eVar = jVarE;
                            arrayList = null;
                        }
                    }
                } else {
                    arrayList = null;
                    eVar = null;
                }
                a3.b bVar2 = new a3.b(iVar.E());
                if (arrayList == null) {
                    arrayList = bVar2.f56k != null ? new ArrayList<>(bVar2.f56k) : new ArrayList<>();
                    if (arrayList.isEmpty()) {
                        arrayList = null;
                    } else {
                        bVar2.f56k = null;
                        bVar2.f55j = null;
                        bVar2.f48b = null;
                    }
                }
                try {
                    new URI(bVar2.a());
                } catch (URISyntaxException unused2) {
                }
                w2.a aVarV = iVar instanceof y2.b ? ((y2.b) iVar).v() : null;
                if (uri == null) {
                    uri = URI.create("/");
                }
                String str3 = kVar2.f5348c;
                if (arrayList != null && !arrayList.isEmpty()) {
                    if (eVar == null && ("POST".equalsIgnoreCase(str3) || "PUT".equalsIgnoreCase(str3))) {
                        eVar = new x2.e(arrayList, y3.b.f6129a);
                    } else {
                        try {
                            a3.b bVar3 = new a3.b(uri);
                            bVar3.f57l = charset;
                            if (bVar3.f56k == null) {
                                bVar3.f56k = new ArrayList();
                            }
                            bVar3.f56k.addAll(arrayList);
                            bVar3.f55j = null;
                            bVar3.f48b = null;
                            uri = new URI(bVar3.a());
                        } catch (URISyntaxException unused3) {
                        }
                    }
                }
                if (eVar == null) {
                    lVar = new y2.l(str3);
                } else {
                    y2.k kVar4 = new y2.k(str3);
                    kVar4.f6118i = eVar;
                    lVar = kVar4;
                }
                lVar.f = kVar3.f5347a;
                lVar.f6119g = uri;
                lVar.B((t2.e[]) arrayList2.toArray(new t2.e[arrayList2.size()]));
                lVar.f6120h = aVarV;
                return lVar;
            } catch (URISyntaxException e5) {
                throw new a0(e5.getMessage(), e5);
            }
        } catch (URISyntaxException e6) {
            throw new a0(androidx.activity.b.k("Invalid redirect URI: ", value), e6);
        }
    }

    public final boolean b(y2.i iVar, s3.c cVar) {
        boolean z5;
        c.a.Z(cVar, "HTTP response");
        int iB = cVar.S().b();
        v3.k kVar = (v3.k) iVar.u();
        t2.e eVarJ = cVar.J(RequestParameters.SUBRESOURCE_LOCATION);
        String[] strArr = f4132c;
        String str = kVar.f5348c;
        if (iB != 307) {
            switch (iB) {
                case 301:
                    break;
                case 302:
                    int length = strArr.length;
                    int i5 = 0;
                    while (true) {
                        if (i5 >= length) {
                            z5 = false;
                        } else if (strArr[i5].equalsIgnoreCase(str)) {
                            z5 = true;
                        } else {
                            i5++;
                        }
                    }
                    return z5 && eVarJ != null;
                case 303:
                    return true;
                default:
                    return false;
            }
        }
        for (String str2 : strArr) {
            if (str2.equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }
}
