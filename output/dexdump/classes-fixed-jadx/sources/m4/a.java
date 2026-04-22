package m4;

import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import java.util.ArrayList;
import java.util.Collections;
import k4.c;
import k4.p;
import k4.r;
import k4.u;
import k4.v;
import k4.x;
import k4.z;
import l4.e;
import o4.f;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class a implements r {
    public static boolean a(String str) {
        return HttpHeaders.CONTENT_LENGTH.equalsIgnoreCase(str) || HttpHeaders.CONTENT_ENCODING.equalsIgnoreCase(str) || HttpHeaders.CONTENT_TYPE.equalsIgnoreCase(str);
    }

    public static boolean b(String str) {
        return ("Connection".equalsIgnoreCase(str) || "Keep-Alive".equalsIgnoreCase(str) || "Proxy-Authenticate".equalsIgnoreCase(str) || "Proxy-Authorization".equalsIgnoreCase(str) || "TE".equalsIgnoreCase(str) || "Trailers".equalsIgnoreCase(str) || "Transfer-Encoding".equalsIgnoreCase(str) || "Upgrade".equalsIgnoreCase(str)) ? false : true;
    }

    public static z c(z zVar) {
        if (zVar == null || zVar.f3780h == null) {
            return zVar;
        }
        z.a aVar = new z.a(zVar);
        aVar.f3792g = null;
        return aVar.a();
    }

    @Override // k4.r
    public final z intercept(r.a aVar) {
        p pVar;
        System.currentTimeMillis();
        f fVar = (f) aVar;
        x xVar = fVar.f4156e;
        b bVar = new b(xVar, null);
        if (xVar != null) {
            c cVarA = xVar.f;
            if (cVarA == null) {
                cVarA = c.a(xVar.f3759c);
                xVar.f = cVarA;
            }
            if (cVarA.f3592j) {
                bVar = new b(null, null);
            }
        }
        x xVar2 = bVar.f3886a;
        z zVar = bVar.f3887b;
        if (xVar2 == null && zVar == null) {
            z.a aVar2 = new z.a();
            aVar2.f3787a = fVar.f4156e;
            aVar2.f3788b = v.HTTP_1_1;
            aVar2.f3789c = 504;
            aVar2.f3790d = "Unsatisfiable Request (only-if-cached)";
            aVar2.f3792g = e.f3824d;
            aVar2.f3796k = -1L;
            aVar2.f3797l = System.currentTimeMillis();
            return aVar2.a();
        }
        if (xVar2 == null) {
            zVar.getClass();
            z.a aVar3 = new z.a(zVar);
            z zVarC = c(zVar);
            if (zVarC != null) {
                z.a.b("cacheResponse", zVarC);
            }
            aVar3.f3794i = zVarC;
            return aVar3.a();
        }
        z zVarA = ((f) aVar).a(xVar2);
        if (zVar != null) {
            if (zVarA.f3777d == 304) {
                z.a aVar4 = new z.a(zVar);
                ArrayList arrayList = new ArrayList(20);
                p pVar2 = zVar.f3779g;
                int length = pVar2.f3666a.length / 2;
                int i5 = 0;
                while (true) {
                    pVar = zVarA.f3779g;
                    if (i5 >= length) {
                        break;
                    }
                    String strD = pVar2.d(i5);
                    String strG = pVar2.g(i5);
                    if ((!"Warning".equalsIgnoreCase(strD) || !strG.startsWith("1")) && (a(strD) || !b(strD) || pVar.c(strD) == null)) {
                        l4.a.f3817a.getClass();
                        arrayList.add(strD);
                        arrayList.add(strG.trim());
                    }
                    i5++;
                }
                int length2 = pVar.f3666a.length / 2;
                for (int i6 = 0; i6 < length2; i6++) {
                    String strD2 = pVar.d(i6);
                    if (!a(strD2) && b(strD2)) {
                        u.a aVar5 = l4.a.f3817a;
                        String strG2 = pVar.g(i6);
                        aVar5.getClass();
                        arrayList.add(strD2);
                        arrayList.add(strG2.trim());
                    }
                }
                String[] strArr = (String[]) arrayList.toArray(new String[arrayList.size()]);
                p.a aVar6 = new p.a();
                Collections.addAll(aVar6.f3667a, strArr);
                aVar4.f = aVar6;
                aVar4.f3796k = zVarA.f3784l;
                aVar4.f3797l = zVarA.f3785m;
                z zVarC2 = c(zVar);
                if (zVarC2 != null) {
                    z.a.b("cacheResponse", zVarC2);
                }
                aVar4.f3794i = zVarC2;
                z zVarC3 = c(zVarA);
                if (zVarC3 != null) {
                    z.a.b("networkResponse", zVarC3);
                }
                aVar4.f3793h = zVarC3;
                aVar4.a();
                zVarA.f3780h.close();
                throw null;
            }
            e.d(zVar.f3780h);
        }
        z.a aVar7 = new z.a(zVarA);
        z zVarC4 = c(zVar);
        if (zVarC4 != null) {
            z.a.b("cacheResponse", zVarC4);
        }
        aVar7.f3794i = zVarC4;
        z zVarC5 = c(zVarA);
        if (zVarC5 != null) {
            z.a.b("networkResponse", zVarC5);
        }
        aVar7.f3793h = zVarC5;
        return aVar7.a();
    }
}
