package androidx.recyclerview.widget;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n.h<RecyclerView.z, a> f1765a = new n.h<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n.e<RecyclerView.z> f1766b = new n.e<>();

    public static class a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final f0.d f1767d = new f0.d(20);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1768a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public RecyclerView.i.c f1769b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public RecyclerView.i.c f1770c;

        public static a a() {
            a aVar = (a) f1767d.b();
            return aVar == null ? new a() : aVar;
        }
    }

    public final RecyclerView.i.c a(RecyclerView.z zVar, int i5) {
        a aVarJ;
        RecyclerView.i.c cVar;
        n.h<RecyclerView.z, a> hVar = this.f1765a;
        int iE = hVar.e(zVar);
        if (iE >= 0 && (aVarJ = hVar.j(iE)) != null) {
            int i6 = aVarJ.f1768a;
            if ((i6 & i5) != 0) {
                int i7 = i6 & (~i5);
                aVarJ.f1768a = i7;
                if (i5 == 4) {
                    cVar = aVarJ.f1769b;
                } else {
                    if (i5 != 8) {
                        throw new IllegalArgumentException("Must provide flag PRE or POST");
                    }
                    cVar = aVarJ.f1770c;
                }
                if ((i7 & 12) == 0) {
                    hVar.i(iE);
                    aVarJ.f1768a = 0;
                    aVarJ.f1769b = null;
                    aVarJ.f1770c = null;
                    a.f1767d.a(aVarJ);
                }
                return cVar;
            }
        }
        return null;
    }

    public final void b(RecyclerView.z zVar) {
        a orDefault = this.f1765a.getOrDefault(zVar, null);
        if (orDefault == null) {
            return;
        }
        orDefault.f1768a &= -2;
    }

    public final void c(RecyclerView.z zVar) {
        n.e<RecyclerView.z> eVar = this.f1766b;
        if (eVar.f3900a) {
            eVar.d();
        }
        int i5 = eVar.f3903e - 1;
        while (true) {
            if (i5 < 0) {
                break;
            }
            if (zVar == eVar.g(i5)) {
                Object[] objArr = eVar.f3902d;
                Object obj = objArr[i5];
                Object obj2 = n.e.f;
                if (obj != obj2) {
                    objArr[i5] = obj2;
                    eVar.f3900a = true;
                }
            } else {
                i5--;
            }
        }
        a aVarRemove = this.f1765a.remove(zVar);
        if (aVarRemove != null) {
            aVarRemove.f1768a = 0;
            aVarRemove.f1769b = null;
            aVarRemove.f1770c = null;
            a.f1767d.a(aVarRemove);
        }
    }
}
