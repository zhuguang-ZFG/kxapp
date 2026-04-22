package u4;

import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class v extends g {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final transient byte[][] f5176g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final transient int[] f5177h;

    public v(d dVar, int i5) {
        super(null);
        z.a(dVar.f5137c, 0L, i5);
        t tVar = dVar.f5136a;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        while (i7 < i5) {
            int i9 = tVar.f5170c;
            int i10 = tVar.f5169b;
            if (i9 == i10) {
                throw new AssertionError("s.limit == s.pos");
            }
            i7 += i9 - i10;
            i8++;
            tVar = tVar.f;
        }
        this.f5176g = new byte[i8][];
        this.f5177h = new int[i8 * 2];
        t tVar2 = dVar.f5136a;
        int i11 = 0;
        while (i6 < i5) {
            byte[][] bArr = this.f5176g;
            bArr[i11] = tVar2.f5168a;
            int i12 = tVar2.f5170c;
            int i13 = tVar2.f5169b;
            int i14 = (i12 - i13) + i6;
            i6 = i14 > i5 ? i5 : i14;
            int[] iArr = this.f5177h;
            iArr[i11] = i6;
            iArr[bArr.length + i11] = i13;
            tVar2.f5171d = true;
            i11++;
            tVar2 = tVar2.f;
        }
    }

    @Override // u4.g
    public final String a() {
        return p().a();
    }

    @Override // u4.g
    public final byte e(int i5) {
        byte[][] bArr = this.f5176g;
        int length = bArr.length - 1;
        int[] iArr = this.f5177h;
        z.a(iArr[length], i5, 1L);
        int iO = o(i5);
        return bArr[iO][(i5 - (iO == 0 ? 0 : iArr[iO - 1])) + iArr[bArr.length + iO]];
    }

    @Override // u4.g
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof g) {
            g gVar = (g) obj;
            if (gVar.j() == j() && i(gVar, j())) {
                return true;
            }
        }
        return false;
    }

    @Override // u4.g
    public final String f() {
        return p().f();
    }

    @Override // u4.g
    public final boolean h(int i5, int i6, int i7, byte[] bArr) {
        if (i5 < 0 || i5 > j() - i7 || i6 < 0 || i6 > bArr.length - i7) {
            return false;
        }
        int iO = o(i5);
        while (true) {
            boolean z5 = true;
            if (i7 <= 0) {
                return true;
            }
            int[] iArr = this.f5177h;
            int i8 = iO == 0 ? 0 : iArr[iO - 1];
            int iMin = Math.min(i7, ((iArr[iO] - i8) + i8) - i5);
            byte[][] bArr2 = this.f5176g;
            int i9 = (i5 - i8) + iArr[bArr2.length + iO];
            byte[] bArr3 = bArr2[iO];
            Charset charset = z.f5182a;
            int i10 = 0;
            while (true) {
                if (i10 >= iMin) {
                    break;
                }
                if (bArr3[i10 + i9] != bArr[i10 + i6]) {
                    z5 = false;
                    break;
                }
                i10++;
            }
            if (!z5) {
                return false;
            }
            i5 += iMin;
            i6 += iMin;
            i7 -= iMin;
            iO++;
        }
    }

    @Override // u4.g
    public final int hashCode() {
        int i5 = this.f5141c;
        if (i5 != 0) {
            return i5;
        }
        byte[][] bArr = this.f5176g;
        int length = bArr.length;
        int i6 = 0;
        int i7 = 0;
        int i8 = 1;
        while (i6 < length) {
            byte[] bArr2 = bArr[i6];
            int[] iArr = this.f5177h;
            int i9 = iArr[length + i6];
            int i10 = iArr[i6];
            int i11 = (i10 - i7) + i9;
            while (i9 < i11) {
                i8 = (i8 * 31) + bArr2[i9];
                i9++;
            }
            i6++;
            i7 = i10;
        }
        this.f5141c = i8;
        return i8;
    }

    @Override // u4.g
    public final boolean i(g gVar, int i5) {
        if (j() - i5 < 0) {
            return false;
        }
        int iO = o(0);
        int i6 = 0;
        int i7 = 0;
        while (i5 > 0) {
            int[] iArr = this.f5177h;
            int i8 = iO == 0 ? 0 : iArr[iO - 1];
            int iMin = Math.min(i5, ((iArr[iO] - i8) + i8) - i6);
            byte[][] bArr = this.f5176g;
            if (!gVar.h(i7, (i6 - i8) + iArr[bArr.length + iO], iMin, bArr[iO])) {
                return false;
            }
            i6 += iMin;
            i7 += iMin;
            i5 -= iMin;
            iO++;
        }
        return true;
    }

    @Override // u4.g
    public final int j() {
        return this.f5177h[this.f5176g.length - 1];
    }

    @Override // u4.g
    public final g k() {
        return p().k();
    }

    @Override // u4.g
    public final g l() {
        return p().l();
    }

    @Override // u4.g
    public final String m() {
        return p().m();
    }

    @Override // u4.g
    public final void n(d dVar) {
        byte[][] bArr = this.f5176g;
        int length = bArr.length;
        int i5 = 0;
        int i6 = 0;
        while (i5 < length) {
            int[] iArr = this.f5177h;
            int i7 = iArr[length + i5];
            int i8 = iArr[i5];
            t tVar = new t(bArr[i5], i7, (i7 + i8) - i6);
            t tVar2 = dVar.f5136a;
            if (tVar2 == null) {
                tVar.f5173g = tVar;
                tVar.f = tVar;
                dVar.f5136a = tVar;
            } else {
                tVar2.f5173g.b(tVar);
            }
            i5++;
            i6 = i8;
        }
        dVar.f5137c += (long) i6;
    }

    public final int o(int i5) {
        int iBinarySearch = Arrays.binarySearch(this.f5177h, 0, this.f5176g.length, i5 + 1);
        return iBinarySearch >= 0 ? iBinarySearch : ~iBinarySearch;
    }

    @Override // u4.g
    public final String toString() {
        return p().toString();
    }

    public final g p() {
        byte[][] bArr = this.f5176g;
        int length = bArr.length - 1;
        int[] iArr = this.f5177h;
        byte[] bArr2 = new byte[iArr[length]];
        int length2 = bArr.length;
        int i5 = 0;
        int i6 = 0;
        while (i5 < length2) {
            int i7 = iArr[length2 + i5];
            int i8 = iArr[i5];
            System.arraycopy(bArr[i5], i7, bArr2, i6, i8 - i6);
            i5++;
            i6 = i8;
        }
        return new g(bArr2);
    }
}
