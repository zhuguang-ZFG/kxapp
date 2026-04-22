package o3;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class d implements v2.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap<u2.d, u2.i> f4127a = new ConcurrentHashMap<>();

    @Override // v2.e
    public final void a(u2.d dVar, u2.m mVar) {
        this.f4127a.put(dVar, mVar);
    }

    public final String toString() {
        return this.f4127a.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0069 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0015 A[SYNTHETIC] */
    @Override // v2.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final u2.i b(u2.d dVar) {
        int i5;
        ConcurrentHashMap<u2.d, u2.i> concurrentHashMap = this.f4127a;
        u2.i iVar = concurrentHashMap.get(dVar);
        if (iVar != null) {
            return iVar;
        }
        u2.d dVar2 = null;
        int i6 = -1;
        for (u2.d dVar3 : concurrentHashMap.keySet()) {
            String str = dVar3.f5115a;
            String str2 = dVar.f5115a;
            if (!c.a.z(str2, str)) {
                i5 = (str2 == null || dVar3.f5115a == null) ? 0 : 1;
                i5 = -1;
                if (i5 <= i6) {
                    dVar2 = dVar3;
                    i6 = i5;
                }
            }
            String str3 = dVar.f5116b;
            String str4 = dVar3.f5116b;
            if (c.a.z(str3, str4)) {
                i5 += 2;
            } else {
                if (str3 != null && str4 != null) {
                    i5 = -1;
                }
                if (i5 <= i6) {
                }
            }
            int i7 = dVar.f5118d;
            int i8 = dVar3.f5118d;
            if (i7 == i8) {
                i5 += 4;
            } else {
                if (i7 == -1 || i8 == -1) {
                }
                if (i5 <= i6) {
                }
            }
            String str5 = dVar.f5117c;
            String str6 = dVar3.f5117c;
            if (c.a.z(str5, str6)) {
                i5 += 8;
            } else if (str5 != null && str6 != null) {
            }
            if (i5 <= i6) {
            }
        }
        return dVar2 != null ? concurrentHashMap.get(dVar2) : iVar;
    }
}
