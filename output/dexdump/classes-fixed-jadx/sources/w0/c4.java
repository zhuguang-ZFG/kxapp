package w0;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class c4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public v f5423a;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final x f5430i;
    public int f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5428g = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5427e = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5426d = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5429h = a(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public v f5424b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final s3 f5425c = new s3();

    public c4(x xVar) {
        this.f5430i = xVar;
    }

    public final int a(int i5) {
        x xVar = this.f5430i;
        if (xVar.J()) {
            return 0;
        }
        return xVar.b0(i5) - (!xVar.d0(i5) ? 1 : 0);
    }

    public final boolean e() {
        return this.f5428g < this.f5429h;
    }

    public final boolean f() {
        int i5 = this.f5427e;
        this.f5426d = i5;
        x xVar = this.f5430i;
        if (i5 >= xVar.Y()) {
            return false;
        }
        this.f = -1;
        this.f5428g = 0;
        this.f5429h = a(this.f5426d);
        xVar.c0(this.f5426d);
        this.f5427e++;
        return true;
    }

    public final v g() {
        if (this.f != this.f5428g) {
            b();
        }
        int i5 = this.f5428g;
        if (i5 == this.f5429h) {
            throw new IndexOutOfBoundsException();
        }
        this.f5428g = i5 + 1;
        return this.f5424b;
    }

    public final void b() {
        int i5 = this.f5428g;
        if (i5 < 0 || i5 >= this.f5429h) {
            throw new IndexOutOfBoundsException();
        }
        this.f = i5;
        int iD = d();
        x xVar = this.f5430i;
        xVar.C();
        xVar.R();
        g gVar = xVar.f5756p;
        int i6 = gVar != null ? gVar.f5493a[iD] & 7 : 1;
        o4 o4Var = xVar.f5687a;
        if (i6 != 1) {
            if (i6 == 2) {
                throw r.a();
            }
            if (i6 == 4) {
                throw r.a();
            }
            throw r.a();
        }
        if (this.f5423a == null) {
            this.f5423a = new v();
        }
        v vVar = this.f5423a;
        this.f5424b = vVar;
        vVar.f(o4Var);
        int iC = c();
        s3 s3Var = this.f5425c;
        xVar.I(iD, s3Var);
        this.f5424b.D(0, s3Var);
        xVar.I(iC, s3Var);
        this.f5424b.D(1, s3Var);
        int i7 = o4Var.f5674a;
        for (int i8 = 1; i8 < i7; i8++) {
            int i9 = o4Var.f[i8];
            int i10 = o4.f5673l[i9];
            int i11 = 0;
            while (i11 < i10) {
                int i12 = i11;
                this.f5424b.C(xVar.E(i9, iD, i11), 0, i9, i11);
                this.f5424b.C(xVar.E(i9, iC, i12), 1, i9, i12);
                i11 = i12 + 1;
            }
        }
    }

    public final int c() {
        int i5 = this.f;
        int i6 = this.f5429h - 1;
        x xVar = this.f5430i;
        return i5 == i6 && xVar.d0(this.f5426d) ? xVar.c0(this.f5426d) : d() + 1;
    }

    public final int d() {
        return this.f5430i.c0(this.f5426d) + this.f;
    }
}
