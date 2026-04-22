package c5;

import c5.e;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public abstract class a extends b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f1997c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f1998d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1999e = -1;

    @Override // c5.b
    public final a b() {
        ((e.a) this).f.clear();
        this.f1999e = -1;
        return this;
    }

    @Override // c5.b
    public final a c() {
        ((e.a) this).f.flip();
        this.f1999e = -1;
        return this;
    }

    @Override // c5.b
    public final byte d() {
        return ((e.a) this).f.get();
    }

    @Override // c5.b
    public final byte e(int i5) {
        return ((e.a) this).f.get(i5);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (v() != bVar.v()) {
            return false;
        }
        int iM = m();
        int iK = k() - 1;
        int iK2 = bVar.k() - 1;
        while (iK >= iM) {
            if (e(iK) != bVar.e(iK2)) {
                return false;
            }
            iK--;
            iK2--;
        }
        return true;
    }

    @Override // c5.b
    public final a f(int i5, byte[] bArr) {
        ((e.a) this).f.get(bArr, 0, i5);
        return this;
    }

    @Override // c5.b
    public final float g() {
        return ((e.a) this).f.getFloat();
    }

    @Override // c5.b
    public final int h() {
        return ((e.a) this).f.getInt();
    }

    public final int hashCode() {
        int iM = m();
        int iE = 1;
        for (int iK = k() - 1; iK >= iM; iK--) {
            iE = (iE * 31) + e(iK);
        }
        return iE;
    }

    @Override // c5.b
    public final short i() {
        return ((e.a) this).f.getShort();
    }

    @Override // c5.b
    public final short j() {
        return (short) (d() & 255);
    }

    @Override // c5.b
    public final int k() {
        return ((e.a) this).f.limit();
    }

    @Override // c5.b
    public final int m() {
        return ((e.a) this).f.position();
    }

    @Override // c5.b
    public final a o(byte b6) {
        w(1);
        ((e.a) this).f.put(b6);
        return this;
    }

    @Override // c5.b
    public final a r(byte[] bArr) {
        p(bArr.length, bArr);
        return this;
    }

    @Override // c5.b
    public final a s(float f) {
        w(4);
        ((e.a) this).f.putFloat(f);
        return this;
    }

    @Override // c5.b
    public final a t(int i5) {
        w(4);
        ((e.a) this).f.putInt(i5);
        return this;
    }

    @Override // c5.b
    public final a u(short s5) {
        w(2);
        ((e.a) this).f.putShort(s5);
        return this;
    }

    @Override // c5.b
    public final int v() {
        ByteBuffer byteBuffer = ((e.a) this).f;
        return byteBuffer.limit() - byteBuffer.position();
    }

    @Override // java.lang.Comparable
    public final int compareTo(b bVar) {
        b bVar2 = bVar;
        int iMin = Math.min(v(), bVar2.v()) + m();
        int iM = m();
        int iM2 = bVar2.m();
        while (iM < iMin) {
            byte bE = e(iM);
            byte bE2 = bVar2.e(iM2);
            if (bE != bE2) {
                return bE < bE2 ? -1 : 1;
            }
            iM++;
            iM2++;
        }
        return v() - bVar2.v();
    }

    @Override // c5.b
    public final a l(int i5) {
        if (this.f1997c && this.f1998d) {
            x(i5, 0);
        }
        ((e.a) this).f.limit(i5);
        if (this.f1999e > i5) {
            this.f1999e = -1;
        }
        return this;
    }

    @Override // c5.b
    public final a n(int i5) {
        if (this.f1997c && this.f1998d) {
            x(i5, 0);
        }
        ((e.a) this).f.position(i5);
        if (this.f1999e > i5) {
            this.f1999e = -1;
        }
        return this;
    }

    public final String toString() {
        String string;
        StringBuilder sb = new StringBuilder();
        e.a aVar = (e.a) this;
        sb.append(aVar.f.isDirect() ? "DirectBuffer" : "HeapBuffer");
        sb.append("[pos=");
        sb.append(m());
        sb.append(" lim=");
        sb.append(k());
        sb.append(" cap=");
        sb.append(aVar.f.capacity());
        sb.append(": ");
        byte[] bArr = d.f2001a;
        boolean z5 = v() > 16;
        int iV = z5 ? 16 : v();
        if (iV == 0) {
            string = "empty";
        } else {
            StringBuilder sb2 = new StringBuilder((iV * 3) + 3);
            int iM = m();
            int iD = d() & 255;
            byte[] bArr2 = d.f2001a;
            sb2.append((char) bArr2[iD]);
            byte[] bArr3 = d.f2002b;
            byte b6 = bArr3[iD];
            while (true) {
                sb2.append((char) b6);
                iV--;
                if (iV <= 0) {
                    break;
                }
                sb2.append(' ');
                int iD2 = d() & 255;
                sb2.append((char) bArr2[iD2]);
                b6 = bArr3[iD2];
            }
            n(iM);
            if (z5) {
                sb2.append("...");
            }
            string = sb2.toString();
        }
        sb.append(string);
        sb.append(']');
        return sb.toString();
    }

    public final void w(int i5) {
        if (this.f1997c && this.f1998d) {
            x(m(), i5);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void x(int i5, int i6) {
        int i7;
        boolean z5 = this.f1998d;
        if (!z5) {
            throw new IllegalStateException("Derived buffers and their parent can't be expanded.");
        }
        int i8 = i5 + i6;
        if (i8 >= 0) {
            int iHighestOneBit = Integer.highestOneBit(i8);
            i7 = iHighestOneBit << (iHighestOneBit < i8 ? 1 : 0);
            if (i7 < 0) {
                i7 = Integer.MAX_VALUE;
            }
        }
        e.a aVar = (e.a) this;
        if (i7 > aVar.f.capacity()) {
            if (!z5) {
                throw new IllegalStateException("Derived buffers and their parent can't be expanded.");
            }
            if (i7 > aVar.f.capacity()) {
                int iM = m();
                int iK = k();
                ByteOrder byteOrderOrder = aVar.f.order();
                ByteBuffer byteBuffer = aVar.f;
                c cVar = b.f2000a;
                boolean zIsDirect = byteBuffer.isDirect();
                ((e) cVar).getClass();
                ByteBuffer byteBufferAllocateDirect = zIsDirect ? ByteBuffer.allocateDirect(i7) : ByteBuffer.allocate(i7);
                byteBuffer.clear();
                byteBufferAllocateDirect.put(byteBuffer);
                aVar.f = byteBufferAllocateDirect;
                byteBufferAllocateDirect.limit(iK);
                int i9 = this.f1999e;
                if (i9 >= 0) {
                    aVar.f.position(i9);
                    aVar.f.mark();
                }
                aVar.f.position(iM);
                aVar.f.order(byteOrderOrder);
            }
        }
        if (i8 > k()) {
            aVar.f.limit(i8);
        }
    }

    public a(c cVar) {
        this.f1998d = true;
        b.f2000a = cVar;
        this.f1998d = true;
    }

    @Override // c5.b
    public final a p(int i5, byte[] bArr) {
        w(i5);
        ((e.a) this).f.put(bArr, 0, i5);
        return this;
    }

    @Override // c5.b
    public final a q(ByteBuffer byteBuffer) {
        w(byteBuffer.remaining());
        ((e.a) this).f.put(byteBuffer);
        return this;
    }
}
