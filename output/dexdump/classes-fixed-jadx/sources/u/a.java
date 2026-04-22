package u;

import android.util.SparseArray;
import androidx.lifecycle.n;
import f0.d;
import java.io.IOException;
import java.net.URI;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import n.e;
import n.h;
import o3.f;
import p.g;
import s3.c;
import t2.a0;
import t2.j;
import t2.k;
import t2.l;
import t2.m;
import y2.i;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class a implements s3.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f5016a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f5017b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f5018c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f5019d;

    public /* synthetic */ a() {
        this.f5016a = new d(10);
        this.f5017b = new h();
        this.f5018c = new ArrayList();
        this.f5019d = new HashSet();
    }

    public /* synthetic */ a(int i5) {
        if (i5 != 1) {
            this.f5016a = new p.d();
            this.f5017b = new p.d();
            this.f5018c = new p.d();
            this.f5019d = new g[32];
            return;
        }
        this.f5016a = new n.b();
        this.f5017b = new SparseArray();
        this.f5018c = new e();
        this.f5019d = new n.b();
    }

    public /* synthetic */ a(s3.h hVar, n nVar, f fVar) {
        this.f5016a = new c.a(a.class);
        c.a.Z(fVar, "HTTP redirect strategy");
        this.f5017b = hVar;
        this.f5019d = nVar;
        this.f5018c = fVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x0124, code lost:
    
        return r7;
     */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v11, types: [androidx.lifecycle.n] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [y2.i] */
    /* JADX WARN: Type inference failed for: r6v2, types: [v3.a, y2.h] */
    /* JADX WARN: Type inference failed for: r6v3, types: [y2.i] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r7v1, types: [s3.a] */
    /* JADX WARN: Type inference failed for: r8v3, types: [o3.f] */
    /* JADX WARN: Type inference failed for: r8v7, types: [o3.f] */
    @Override // s3.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public c a(e3.a aVar, i iVar, z2.a aVar2, y2.d dVar) throws l, IOException {
        u2.b bVar;
        k kVar;
        j jVarE;
        Object obj = this.f5018c;
        Object obj2 = this.f5016a;
        List list = (List) aVar2.b(List.class, "http.protocol.redirect-locations");
        if (list != null) {
            list.clear();
        }
        w2.a aVarE = aVar2.e();
        int i5 = aVarE.f5822j;
        if (i5 <= 0) {
            i5 = 50;
        }
        int i6 = 0;
        ?? r6 = iVar;
        while (true) {
            c cVarA = ((s3.a) this.f5017b).a(aVar, r6, aVar2, dVar);
            try {
                if (!aVarE.f5819g || !((f) ((v2.i) obj)).b(r6, cVarA)) {
                    break;
                }
                if (i6 >= i5) {
                    throw new v2.h("Maximum redirects (" + i5 + ") exceeded");
                }
                i6++;
                ?? A = ((f) ((v2.i) obj)).a(r6, cVarA, aVar2);
                if (!((v3.i) A.L()).hasNext()) {
                    A.B(iVar.f6121d.K());
                }
                ?? aVar3 = A instanceof k ? new i.a((k) A, null) : new i(A, null);
                if ((aVar3 instanceof k) && (jVarE = (kVar = (k) aVar3).e()) != null && !jVarE.isRepeatable() && !(jVarE instanceof s3.f)) {
                    kVar.b(new s3.f(jVarE));
                }
                URI uri = aVar3.f6124h;
                m mVarB = c.a.B(uri);
                if (mVarB == null) {
                    throw new a0("Redirect URI does not specify a valid host name: " + uri);
                }
                if (!aVar.f3130a.equals(mVarB)) {
                    u2.e eVar = (u2.e) aVar2.b(u2.e.class, "http.auth.target-scope");
                    if (eVar != null) {
                        ((c.a) obj2).getClass();
                        eVar.a();
                    }
                    u2.e eVar2 = (u2.e) aVar2.b(u2.e.class, "http.auth.proxy-scope");
                    if (eVar2 != null && (bVar = eVar2.f5120b) != null && bVar.d()) {
                        ((c.a) obj2).getClass();
                        eVar2.a();
                    }
                }
                aVar = ((n) this.f5019d).d(mVarB, aVar3, aVar2);
                ((c.a) obj2).getClass();
                c.a.w(cVarA.e());
                cVarA.close();
                r6 = aVar3;
            } catch (IOException e5) {
                cVarA.close();
                throw e5;
            } catch (RuntimeException e6) {
                cVarA.close();
                throw e6;
            } catch (l e7) {
                try {
                    try {
                        c.a.w(cVarA.e());
                    } catch (IOException unused) {
                        ((c.a) obj2).getClass();
                    }
                    cVarA.close();
                    throw e7;
                } catch (Throwable th) {
                    cVarA.close();
                    throw th;
                }
            }
        }
    }

    public void b(Object obj, ArrayList arrayList, HashSet hashSet) {
        if (arrayList.contains(obj)) {
            return;
        }
        if (!hashSet.contains(obj)) {
            hashSet.add(obj);
            ArrayList arrayList2 = (ArrayList) ((h) this.f5017b).getOrDefault(obj, null);
            if (arrayList2 != null) {
                int size = arrayList2.size();
                for (int i5 = 0; i5 < size; i5++) {
                    b(arrayList2.get(i5), arrayList, hashSet);
                }
            }
            hashSet.remove(obj);
            arrayList.add(obj);
            return;
        }
        throw new RuntimeException("This graph contains cyclic dependencies");
    }
}
