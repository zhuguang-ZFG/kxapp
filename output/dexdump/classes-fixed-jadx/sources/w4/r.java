package w4;

import java.util.Date;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class r implements g0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final k0 f5971e = new k0(10);
    public static final k0 f = new k0(1);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final k0 f5972g = new k0(24);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d0 f5973a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d0 f5974c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public d0 f5975d;

    public r() {
        d0 d0Var = d0.f5878c;
        this.f5973a = d0Var;
        this.f5974c = d0Var;
        this.f5975d = d0Var;
    }

    @Override // w4.g0
    public final k0 a() {
        return f5971e;
    }

    @Override // w4.g0
    public final k0 b() {
        return new k0(32);
    }

    @Override // w4.g0
    public final void d(int i5, int i6, byte[] bArr) {
        int i7 = i6 + i5;
        int iC = i5 + 4;
        while (iC + 4 <= i7) {
            int iC2 = k0.c(bArr, iC);
            int i8 = iC + 2;
            if (iC2 == f.f5947a) {
                if (i7 - i8 >= 26) {
                    if (f5972g.equals(new k0(bArr, i8))) {
                        int i9 = i8 + 2;
                        this.f5973a = new d0(bArr, i9);
                        int i10 = i9 + 8;
                        this.f5974c = new d0(bArr, i10);
                        this.f5975d = new d0(bArr, i10 + 8);
                        return;
                    }
                    return;
                }
                return;
            }
            iC = i8 + k0.c(bArr, i8) + 2;
        }
    }

    @Override // w4.g0
    public final byte[] e() {
        return g();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        d0 d0Var = this.f5973a;
        d0 d0Var2 = rVar.f5973a;
        if (d0Var != d0Var2 && (d0Var == null || !d0Var.equals(d0Var2))) {
            return false;
        }
        d0 d0Var3 = this.f5974c;
        d0 d0Var4 = rVar.f5974c;
        if (d0Var3 != d0Var4 && (d0Var3 == null || !d0Var3.equals(d0Var4))) {
            return false;
        }
        d0 d0Var5 = this.f5975d;
        d0 d0Var6 = rVar.f5975d;
        return d0Var5 == d0Var6 || (d0Var5 != null && d0Var5.equals(d0Var6));
    }

    @Override // w4.g0
    public final k0 f() {
        return b();
    }

    @Override // w4.g0
    public final byte[] g() {
        byte[] bArr = new byte[32];
        System.arraycopy(f.a(), 0, bArr, 4, 2);
        System.arraycopy(f5972g.a(), 0, bArr, 6, 2);
        System.arraycopy(this.f5973a.a(), 0, bArr, 8, 8);
        System.arraycopy(this.f5974c.a(), 0, bArr, 16, 8);
        System.arraycopy(this.f5975d.a(), 0, bArr, 24, 8);
        return bArr;
    }

    public final int hashCode() {
        d0 d0Var = this.f5973a;
        int iHashCode = d0Var != null ? (-123) ^ d0Var.hashCode() : -123;
        d0 d0Var2 = this.f5974c;
        if (d0Var2 != null) {
            iHashCode ^= Integer.rotateLeft(d0Var2.hashCode(), 11);
        }
        d0 d0Var3 = this.f5975d;
        return d0Var3 != null ? iHashCode ^ Integer.rotateLeft(d0Var3.hashCode(), 22) : iHashCode;
    }

    public static Date h(d0 d0Var) {
        if (d0Var == null || d0.f5878c.equals(d0Var)) {
            return null;
        }
        return new Date((d0Var.f5879a.longValue() - 116444736000000000L) / 10000);
    }

    @Override // w4.g0
    public final void c(int i5, int i6, byte[] bArr) {
        d0 d0Var = d0.f5878c;
        this.f5973a = d0Var;
        this.f5974c = d0Var;
        this.f5975d = d0Var;
        d(i5, i6, bArr);
    }

    public final String toString() {
        return "0x000A Zip Extra Field: Modify:[" + h(this.f5973a) + "]  Access:[" + h(this.f5974c) + "]  Create:[" + h(this.f5975d) + "] ";
    }
}
