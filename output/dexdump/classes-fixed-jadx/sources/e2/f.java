package e2;

import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class f extends i2.b {
    public static final a o = new a();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final b2.q f3054p = new b2.q("closed");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f3055l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f3056m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public b2.m f3057n;

    public class a extends Writer {
        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            throw new AssertionError();
        }

        @Override // java.io.Writer, java.io.Flushable
        public final void flush() {
            throw new AssertionError();
        }

        @Override // java.io.Writer
        public final void write(char[] cArr, int i5, int i6) {
            throw new AssertionError();
        }
    }

    public f() {
        super(o);
        this.f3055l = new ArrayList();
        this.f3057n = b2.o.f1914a;
    }

    @Override // i2.b
    public final void F(boolean z5) {
        L(new b2.q(Boolean.valueOf(z5)));
    }

    public final b2.m K() {
        return (b2.m) this.f3055l.get(r0.size() - 1);
    }

    @Override // i2.b
    public final void b() {
        b2.k kVar = new b2.k();
        L(kVar);
        this.f3055l.add(kVar);
    }

    @Override // i2.b, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        ArrayList arrayList = this.f3055l;
        if (!arrayList.isEmpty()) {
            throw new IOException("Incomplete document");
        }
        arrayList.add(f3054p);
    }

    @Override // i2.b
    public final void d() {
        b2.p pVar = new b2.p();
        L(pVar);
        this.f3055l.add(pVar);
    }

    @Override // i2.b, java.io.Flushable
    public final void flush() {
    }

    @Override // i2.b
    public final void h() {
        ArrayList arrayList = this.f3055l;
        if (arrayList.isEmpty() || this.f3056m != null) {
            throw new IllegalStateException();
        }
        if (!(K() instanceof b2.k)) {
            throw new IllegalStateException();
        }
        arrayList.remove(arrayList.size() - 1);
    }

    @Override // i2.b
    public final void k() {
        ArrayList arrayList = this.f3055l;
        if (arrayList.isEmpty() || this.f3056m != null) {
            throw new IllegalStateException();
        }
        if (!(K() instanceof b2.p)) {
            throw new IllegalStateException();
        }
        arrayList.remove(arrayList.size() - 1);
    }

    @Override // i2.b
    public final void o(String str) {
        if (this.f3055l.isEmpty() || this.f3056m != null) {
            throw new IllegalStateException();
        }
        if (!(K() instanceof b2.p)) {
            throw new IllegalStateException();
        }
        this.f3056m = str;
    }

    @Override // i2.b
    public final i2.b u() {
        L(b2.o.f1914a);
        return this;
    }

    @Override // i2.b
    public final void z(long j5) {
        L(new b2.q(Long.valueOf(j5)));
    }

    @Override // i2.b
    public final void A(Boolean bool) {
        if (bool == null) {
            L(b2.o.f1914a);
        } else {
            L(new b2.q(bool));
        }
    }

    @Override // i2.b
    public final void B(Number number) {
        if (number == null) {
            L(b2.o.f1914a);
            return;
        }
        if (!this.f) {
            double dDoubleValue = number.doubleValue();
            if (Double.isNaN(dDoubleValue) || Double.isInfinite(dDoubleValue)) {
                throw new IllegalArgumentException("JSON forbids NaN and infinities: " + number);
            }
        }
        L(new b2.q(number));
    }

    @Override // i2.b
    public final void E(String str) {
        if (str == null) {
            L(b2.o.f1914a);
        } else {
            L(new b2.q(str));
        }
    }

    public final void L(b2.m mVar) {
        if (this.f3056m != null) {
            mVar.getClass();
            if (!(mVar instanceof b2.o) || this.f3439i) {
                b2.p pVar = (b2.p) K();
                pVar.f1915a.put(this.f3056m, mVar);
            }
            this.f3056m = null;
            return;
        }
        if (this.f3055l.isEmpty()) {
            this.f3057n = mVar;
            return;
        }
        b2.m mVarK = K();
        if (!(mVarK instanceof b2.k)) {
            throw new IllegalStateException();
        }
        b2.k kVar = (b2.k) mVarK;
        if (mVar == null) {
            kVar.getClass();
            mVar = b2.o.f1914a;
        }
        kVar.f1913a.add(mVar);
    }
}
