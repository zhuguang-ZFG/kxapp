package r;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class o {
    public static int f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4722b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4723c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<q.d> f4721a = new ArrayList<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList<a> f4724d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4725e = -1;

    public class a {
        public a(q.d dVar, p.c cVar) {
            new WeakReference(dVar);
            q.c cVar2 = dVar.E;
            cVar.getClass();
            p.c.o(cVar2);
            p.c.o(dVar.F);
            p.c.o(dVar.G);
            p.c.o(dVar.H);
            p.c.o(dVar.I);
        }
    }

    public o(int i5) {
        this.f4722b = -1;
        int i6 = f;
        f = i6 + 1;
        this.f4722b = i6;
        this.f4723c = i5;
    }

    public final void a(ArrayList<o> arrayList) {
        int size = this.f4721a.size();
        if (this.f4725e != -1 && size > 0) {
            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                o oVar = arrayList.get(i5);
                if (this.f4725e == oVar.f4722b) {
                    c(this.f4723c, oVar);
                }
            }
        }
        if (size == 0) {
            arrayList.remove(this);
        }
    }

    public final int b(p.c cVar, int i5) {
        int iO;
        q.c cVar2;
        ArrayList<q.d> arrayList = this.f4721a;
        if (arrayList.size() == 0) {
            return 0;
        }
        q.e eVar = (q.e) arrayList.get(0).Q;
        cVar.u();
        eVar.b(cVar, false);
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            arrayList.get(i6).b(cVar, false);
        }
        if (i5 == 0 && eVar.f4430u0 > 0) {
            c.a.i(eVar, cVar, arrayList, 0);
        }
        if (i5 == 1 && eVar.f4431v0 > 0) {
            c.a.i(eVar, cVar, arrayList, 1);
        }
        try {
            cVar.q();
        } catch (Exception e5) {
            e5.printStackTrace();
        }
        this.f4724d = new ArrayList<>();
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            this.f4724d.add(new a(arrayList.get(i7), cVar));
        }
        if (i5 == 0) {
            iO = p.c.o(eVar.E);
            cVar2 = eVar.G;
        } else {
            iO = p.c.o(eVar.F);
            cVar2 = eVar.H;
        }
        int iO2 = p.c.o(cVar2);
        cVar.u();
        return iO2 - iO;
    }

    public final void c(int i5, o oVar) {
        Iterator<q.d> it = this.f4721a.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            int i6 = oVar.f4722b;
            if (!zHasNext) {
                this.f4725e = i6;
                return;
            }
            q.d next = it.next();
            ArrayList<q.d> arrayList = oVar.f4721a;
            if (!arrayList.contains(next)) {
                arrayList.add(next);
            }
            if (i5 == 0) {
                next.f4410k0 = i6;
            } else {
                next.f4412l0 = i6;
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int i5 = this.f4723c;
        sb.append(i5 == 0 ? "Horizontal" : i5 == 1 ? "Vertical" : i5 == 2 ? "Both" : "Unknown");
        sb.append(" [");
        sb.append(this.f4722b);
        sb.append("] <");
        String string = sb.toString();
        Iterator<q.d> it = this.f4721a.iterator();
        while (it.hasNext()) {
            string = string + " " + it.next().f4399e0;
        }
        return p.f.c(string, " >");
    }
}
