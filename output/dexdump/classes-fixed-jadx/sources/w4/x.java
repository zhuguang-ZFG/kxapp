package w4;

import java.io.Serializable;
import java.util.Date;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class x implements g0, Cloneable, Serializable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final k0 f5979i = new k0(21589);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte f5980a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f5981c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f5982d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f5983e;
    public i0 f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public i0 f5984g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public i0 f5985h;

    @Override // w4.g0
    public final k0 a() {
        return f5979i;
    }

    @Override // w4.g0
    public final k0 b() {
        return new k0((this.f5981c ? 4 : 0) + 1 + ((!this.f5982d || this.f5984g == null) ? 0 : 4) + ((!this.f5983e || this.f5985h == null) ? 0 : 4));
    }

    @Override // w4.g0
    public final void c(int i5, int i6, byte[] bArr) {
        h((byte) 0);
        this.f = null;
        this.f5984g = null;
        this.f5985h = null;
        d(i5, i6, bArr);
    }

    public final Object clone() {
        return super.clone();
    }

    @Override // w4.g0
    public final void d(int i5, int i6, byte[] bArr) {
        int i7;
        h((byte) 0);
        this.f = null;
        this.f5984g = null;
        this.f5985h = null;
        int i8 = i6 + i5;
        int i9 = i5 + 1;
        h(bArr[i5]);
        if (this.f5981c) {
            this.f = new i0(bArr, i9);
            i9 += 4;
        }
        if (this.f5982d && (i7 = i9 + 4) <= i8) {
            this.f5984g = new i0(bArr, i9);
            i9 = i7;
        }
        if (!this.f5983e || i9 + 4 > i8) {
            return;
        }
        this.f5985h = new i0(bArr, i9);
    }

    @Override // w4.g0
    public final byte[] e() {
        int i5 = f().f5947a;
        byte[] bArr = new byte[i5];
        System.arraycopy(g(), 0, bArr, 0, i5);
        return bArr;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        if ((this.f5980a & 7) != (xVar.f5980a & 7)) {
            return false;
        }
        i0 i0Var = this.f;
        i0 i0Var2 = xVar.f;
        if (i0Var != i0Var2 && (i0Var == null || !i0Var.equals(i0Var2))) {
            return false;
        }
        i0 i0Var3 = this.f5984g;
        i0 i0Var4 = xVar.f5984g;
        if (i0Var3 != i0Var4 && (i0Var3 == null || !i0Var3.equals(i0Var4))) {
            return false;
        }
        i0 i0Var5 = this.f5985h;
        i0 i0Var6 = xVar.f5985h;
        return i0Var5 == i0Var6 || (i0Var5 != null && i0Var5.equals(i0Var6));
    }

    @Override // w4.g0
    public final k0 f() {
        return new k0((this.f5981c ? 4 : 0) + 1);
    }

    public final void h(byte b6) {
        this.f5980a = b6;
        this.f5981c = (b6 & 1) == 1;
        this.f5982d = (b6 & 2) == 2;
        this.f5983e = (b6 & 4) == 4;
    }

    public final int hashCode() {
        int iRotateLeft = (this.f5980a & 7) * (-123);
        i0 i0Var = this.f;
        if (i0Var != null) {
            iRotateLeft ^= (int) i0Var.f5933a;
        }
        i0 i0Var2 = this.f5984g;
        if (i0Var2 != null) {
            iRotateLeft ^= Integer.rotateLeft((int) i0Var2.f5933a, 11);
        }
        i0 i0Var3 = this.f5985h;
        return i0Var3 != null ? iRotateLeft ^ Integer.rotateLeft((int) i0Var3.f5933a, 22) : iRotateLeft;
    }

    public final String toString() {
        i0 i0Var;
        i0 i0Var2;
        i0 i0Var3;
        StringBuilder sb = new StringBuilder("0x5455 Zip Extra Field: Flags=");
        sb.append(Integer.toBinaryString(l0.f(this.f5980a)));
        sb.append(" ");
        if (this.f5981c && (i0Var3 = this.f) != null) {
            Date date = i0Var3 != null ? new Date(this.f.f5933a * 1000) : null;
            sb.append(" Modify:[");
            sb.append(date);
            sb.append("] ");
        }
        if (this.f5982d && (i0Var2 = this.f5984g) != null) {
            Date date2 = i0Var2 != null ? new Date(this.f5984g.f5933a * 1000) : null;
            sb.append(" Access:[");
            sb.append(date2);
            sb.append("] ");
        }
        if (this.f5983e && (i0Var = this.f5985h) != null) {
            Date date3 = i0Var != null ? new Date(this.f5985h.f5933a * 1000) : null;
            sb.append(" Create:[");
            sb.append(date3);
            sb.append("] ");
        }
        return sb.toString();
    }

    @Override // w4.g0
    public final byte[] g() {
        i0 i0Var;
        i0 i0Var2;
        byte[] bArr = new byte[b().f5947a];
        bArr[0] = 0;
        int i5 = 1;
        if (this.f5981c) {
            bArr[0] = (byte) 1;
            System.arraycopy(i0.a(this.f.f5933a), 0, bArr, 1, 4);
            i5 = 5;
        }
        if (this.f5982d && (i0Var2 = this.f5984g) != null) {
            bArr[0] = (byte) (bArr[0] | 2);
            System.arraycopy(i0.a(i0Var2.f5933a), 0, bArr, i5, 4);
            i5 += 4;
        }
        if (this.f5983e && (i0Var = this.f5985h) != null) {
            bArr[0] = (byte) (bArr[0] | 4);
            System.arraycopy(i0.a(i0Var.f5933a), 0, bArr, i5, 4);
        }
        return bArr;
    }
}
