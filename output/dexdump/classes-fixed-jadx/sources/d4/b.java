package d4;

import c5.e;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c5.b f2962a;

    public b() {
        e eVar = (e) c5.b.f2000a;
        eVar.getClass();
        e.a aVar = new e.a(eVar, ByteBuffer.allocate(0));
        this.f2962a = aVar;
        if (!aVar.f1998d) {
            throw new IllegalStateException("Derived buffers and their parent can't be expanded.");
        }
        aVar.f1997c = true;
    }

    public final void a() {
        this.f2962a = this.f2962a.c();
    }

    public final int b() {
        return this.f2962a.k();
    }

    public final void c() {
        this.f2962a.n(0);
    }

    public final Object clone() {
        b bVar = new b(g());
        bVar.f2962a.l(this.f2962a.k());
        return bVar;
    }

    public final float d() {
        return this.f2962a.g();
    }

    public final int e() {
        return this.f2962a.h();
    }

    public final byte[] g() {
        int iV = this.f2962a.v();
        byte[] bArr = new byte[iV];
        this.f2962a.f(iV, bArr);
        return bArr;
    }

    public final void h(byte b6) {
        this.f2962a.o(b6);
    }

    public final void i(int i5, byte[] bArr) {
        this.f2962a.p(i5, bArr);
    }

    public final void j(byte[] bArr) {
        this.f2962a.r(bArr);
    }

    public final void k(float f) {
        this.f2962a.s(f);
    }

    public final void l(int i5) {
        this.f2962a.t(i5);
    }

    public final void m(String str) {
        try {
            byte[] bytes = str.getBytes(a.f2961a.name());
            this.f2962a.u((short) bytes.length);
            this.f2962a.r(bytes);
        } catch (UnsupportedEncodingException e5) {
            e5.printStackTrace();
        }
    }

    public final String f() {
        int i5 = this.f2962a.i() & 65535;
        int iK = this.f2962a.k();
        ByteBuffer byteBufferA = this.f2962a.a();
        byteBufferA.limit(byteBufferA.position() + i5);
        String string = a.f2961a.decode(byteBufferA).toString();
        this.f2962a.l(iK);
        return string;
    }

    public final String toString() {
        int iM = this.f2962a.m();
        byte[] bArrG = g();
        StringBuffer stringBuffer = new StringBuffer();
        int length = bArrG.length;
        int i5 = 0;
        while (i5 < length) {
            byte b6 = bArrG[i5];
            char[] cArr = c.a.B;
            stringBuffer.append(cArr[(b6 & 240) >> 4]);
            stringBuffer.append(cArr[b6 & 15]);
            if ((i5 < length + (-1)) & true) {
                stringBuffer.append(' ');
            }
            i5++;
        }
        String string = stringBuffer.toString();
        this.f2962a.n(iM);
        return string;
    }

    public b(byte[] bArr) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        e eVar = (e) c5.b.f2000a;
        eVar.getClass();
        e.a aVar = new e.a(eVar, byteBufferWrap);
        this.f2962a = aVar;
        if (!aVar.f1998d) {
            throw new IllegalStateException("Derived buffers and their parent can't be expanded.");
        }
        aVar.f1997c = true;
    }
}
