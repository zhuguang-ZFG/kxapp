package o3;

import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import t2.r;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public abstract class a implements v2.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final List<String> f4119d = Collections.unmodifiableList(Arrays.asList("Negotiate", "Kerberos", "NTLM", "Digest", "Basic"));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c.a f4120a = new c.a(getClass());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4121b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f4122c;

    public a(int i5, String str) {
        this.f4121b = i5;
        this.f4122c = str;
    }

    public abstract Collection<String> c(w2.a aVar);

    public final void a(t2.m mVar, y3.c cVar) {
        c.a.Z(mVar, HttpHeaders.HOST);
        v2.a aVar = (v2.a) z2.a.d(cVar).b(v2.a.class, "http.auth.auth-cache");
        if (aVar != null) {
            this.f4120a.getClass();
            aVar.c(mVar);
        }
    }

    public final HashMap b(r rVar) throws u2.k {
        a4.b bVar;
        int iC;
        t2.e[] eVarArrP = rVar.P(this.f4122c);
        HashMap map = new HashMap(eVarArrP.length);
        for (t2.e eVar : eVarArrP) {
            if (eVar instanceof t2.d) {
                t2.d dVar = (t2.d) eVar;
                bVar = dVar.a();
                iC = dVar.c();
            } else {
                String value = eVar.getValue();
                if (value == null) {
                    throw new u2.k("Header value is null");
                }
                bVar = new a4.b(value.length());
                bVar.c(value);
                iC = 0;
            }
            while (iC < bVar.f69c && y3.b.a(bVar.f68a[iC])) {
                iC++;
            }
            int i5 = iC;
            while (i5 < bVar.f69c && !y3.b.a(bVar.f68a[i5])) {
                i5++;
            }
            map.put(bVar.h(iC, i5).toLowerCase(Locale.ROOT), eVar);
        }
        return map;
    }

    public final LinkedList d(HashMap map, t2.m mVar, r rVar, y3.c cVar) {
        u2.c cVar2;
        c.a.Z(mVar, HttpHeaders.HOST);
        z2.a aVarD = z2.a.d(cVar);
        LinkedList linkedList = new LinkedList();
        c3.b bVar = (c3.b) aVarD.b(c3.b.class, "http.authscheme-registry");
        c.a aVar = this.f4120a;
        if (bVar == null) {
            aVar.getClass();
            return linkedList;
        }
        v2.e eVar = (v2.e) aVarD.b(v2.e.class, "http.auth.credentials-provider");
        if (eVar == null) {
            aVar.getClass();
            return linkedList;
        }
        Collection<String> collectionC = c(aVarD.e());
        if (collectionC == null) {
            collectionC = f4119d;
        }
        aVar.getClass();
        for (String str : collectionC) {
            t2.e eVar2 = (t2.e) map.get(str.toLowerCase(Locale.ROOT));
            if (eVar2 != null && (cVar2 = (u2.c) bVar.a(str)) != null) {
                u2.b bVarA = cVar2.a();
                bVarA.b(eVar2);
                u2.i iVarB = eVar.b(new u2.d(mVar.f4955a, bVarA.c(), bVarA.f(), mVar.f4957d));
                if (iVarB != null) {
                    linkedList.add(new u2.a(bVarA, iVarB));
                }
            }
        }
        return linkedList;
    }
}
