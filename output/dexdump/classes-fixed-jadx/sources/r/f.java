package r;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class f implements d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p f4706d;
    public int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4708g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p f4703a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f4704b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f4705c = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4707e = 1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4709h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public g f4710i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f4711j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f4712k = new ArrayList();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f4713l = new ArrayList();

    public f(p pVar) {
        this.f4706d = pVar;
    }

    @Override // r.d
    public final void a(d dVar) {
        ArrayList<f> arrayList = this.f4713l;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (!((f) it.next()).f4711j) {
                return;
            }
        }
        this.f4705c = true;
        p pVar = this.f4703a;
        if (pVar != null) {
            pVar.a(this);
        }
        if (this.f4704b) {
            this.f4706d.a(this);
            return;
        }
        f fVar = null;
        int i5 = 0;
        for (f fVar2 : arrayList) {
            if (!(fVar2 instanceof g)) {
                i5++;
                fVar = fVar2;
            }
        }
        if (fVar != null && i5 == 1 && fVar.f4711j) {
            g gVar = this.f4710i;
            if (gVar != null) {
                if (!gVar.f4711j) {
                    return;
                } else {
                    this.f = this.f4709h * gVar.f4708g;
                }
            }
            d(fVar.f4708g + this.f);
        }
        p pVar2 = this.f4703a;
        if (pVar2 != null) {
            pVar2.a(this);
        }
    }

    public final void b(d dVar) {
        this.f4712k.add(dVar);
        if (this.f4711j) {
            dVar.a(dVar);
        }
    }

    public final void c() {
        this.f4713l.clear();
        this.f4712k.clear();
        this.f4711j = false;
        this.f4708g = 0;
        this.f4705c = false;
        this.f4704b = false;
    }

    public void d(int i5) {
        if (this.f4711j) {
            return;
        }
        this.f4711j = true;
        this.f4708g = i5;
        for (d dVar : this.f4712k) {
            dVar.a(dVar);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f4706d.f4727b.f4399e0);
        sb.append(":");
        sb.append(androidx.activity.b.x(this.f4707e));
        sb.append("(");
        sb.append(this.f4711j ? Integer.valueOf(this.f4708g) : "unresolved");
        sb.append(") <t=");
        sb.append(this.f4713l.size());
        sb.append(":d=");
        sb.append(this.f4712k.size());
        sb.append(">");
        return sb.toString();
    }
}
