package n3;

import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Queue;
import t2.p;
import t2.r;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c.a f3948a = new c.a(f.class);

    public final void a(p pVar, u2.e eVar, y3.c cVar) {
        u2.b bVar = eVar.f5120b;
        u2.i iVar = eVar.f5121c;
        int iD = p.f.d(eVar.f5119a);
        c.a aVar = this.f3948a;
        if (iD == 1) {
            Queue<u2.a> queue = eVar.f5122d;
            if (queue != null) {
                while (!queue.isEmpty()) {
                    u2.a aVarRemove = queue.remove();
                    u2.b bVar2 = aVarRemove.f5113a;
                    c.a.Z(bVar2, "Auth scheme");
                    u2.i iVar2 = aVarRemove.f5114b;
                    c.a.Z(iVar2, "Credentials");
                    eVar.f5120b = bVar2;
                    eVar.f5121c = iVar2;
                    eVar.f5122d = null;
                    aVar.getClass();
                    try {
                        pVar.z(bVar2 instanceof u2.h ? ((u2.h) bVar2).a(iVar2, pVar) : bVar2.a(iVar2, pVar));
                        return;
                    } catch (u2.f unused) {
                    }
                }
                return;
            }
            c.a.a0(bVar, "Auth scheme");
        } else {
            if (iD == 3) {
                return;
            }
            if (iD == 4) {
                c.a.a0(bVar, "Auth scheme");
                if (bVar.d()) {
                    return;
                }
            }
        }
        if (bVar != null) {
            try {
                pVar.z(bVar instanceof u2.h ? ((u2.h) bVar).a(iVar, pVar) : bVar.a(iVar, pVar));
            } catch (u2.f unused2) {
                aVar.getClass();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003d A[Catch: k -> 0x0081, TryCatch #0 {k -> 0x0081, blocks: (B:3:0x0003, B:6:0x0013, B:27:0x0066, B:29:0x0070, B:13:0x002a, B:16:0x0031, B:19:0x003d, B:21:0x004f, B:23:0x0058, B:25:0x0062), top: B:34:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(t2.m mVar, r rVar, v2.b bVar, u2.e eVar, y3.c cVar) {
        c.a aVar = this.f3948a;
        try {
            aVar.getClass();
            o3.a aVar2 = (o3.a) bVar;
            HashMap mapB = aVar2.b(rVar);
            if (mapB.isEmpty()) {
                return false;
            }
            u2.b bVar2 = eVar.f5120b;
            int iD = p.f.d(eVar.f5119a);
            if (iD == 0) {
                if (bVar2 != null) {
                    t2.e eVar2 = (t2.e) mapB.get(bVar2.f().toLowerCase(Locale.ROOT));
                    if (eVar2 != null) {
                        bVar2.b(eVar2);
                        if (!bVar2.e()) {
                            eVar.b(3);
                            return true;
                        }
                        aVar2.a(mVar, cVar);
                        eVar.a();
                        eVar.b(4);
                        return false;
                    }
                    eVar.a();
                }
            } else if (iD == 1 || iD == 2) {
                if (bVar2 == null) {
                    aVar2.a(mVar, cVar);
                    eVar.a();
                    eVar.b(4);
                    return false;
                }
                if (bVar2 != null) {
                }
            } else {
                if (iD == 3) {
                    return false;
                }
                if (iD == 4) {
                    eVar.a();
                }
            }
            LinkedList linkedListD = aVar2.d(mapB, mVar, rVar, cVar);
            if (linkedListD.isEmpty()) {
                return false;
            }
            eVar.b(2);
            c.a.W(linkedListD, "Queue of auth options");
            eVar.f5122d = linkedListD;
            eVar.f5120b = null;
            eVar.f5121c = null;
            return true;
        } catch (u2.k unused) {
            aVar.getClass();
            eVar.a();
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(t2.m mVar, r rVar, v2.b bVar, u2.e eVar, y3.c cVar) {
        o3.a aVar = (o3.a) bVar;
        aVar.getClass();
        boolean z5 = true;
        boolean z6 = rVar.S().b() == aVar.f4121b;
        c.a aVar2 = this.f3948a;
        if (z6) {
            aVar2.getClass();
            if (eVar.f5119a == 5) {
                aVar.a(mVar, cVar);
            }
            return true;
        }
        int iD = p.f.d(eVar.f5119a);
        if (iD == 1 || iD == 2) {
            aVar2.getClass();
            eVar.b(5);
            u2.b bVar2 = eVar.f5120b;
            c.a.Z(mVar, HttpHeaders.HOST);
            c.a.Z(bVar2, "Auth scheme");
            z2.a aVarD = z2.a.d(cVar);
            if (bVar2.e()) {
                String strF = bVar2.f();
                if (!strF.equalsIgnoreCase("Basic") && !strF.equalsIgnoreCase("Digest")) {
                }
                if (z5) {
                }
            } else {
                z5 = false;
                if (z5) {
                    v2.a bVar3 = (v2.a) aVarD.b(v2.a.class, "http.auth.auth-cache");
                    if (bVar3 == null) {
                        bVar3 = new o3.b();
                        aVarD.a(bVar3, "http.auth.auth-cache");
                    }
                    aVar.f4120a.getClass();
                    bVar3.b(mVar, bVar2);
                }
            }
        } else if (iD != 4) {
            eVar.b(1);
        }
        return false;
    }
}
