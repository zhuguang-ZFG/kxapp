package e2;

import d2.q;
import java.io.Reader;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class e extends i2.a {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final Object f3050v;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Object[] f3051r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f3052s;
    public String[] t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int[] f3053u;

    public class a extends Reader {
        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            throw new AssertionError();
        }

        @Override // java.io.Reader
        public final int read(char[] cArr, int i5, int i6) {
            throw new AssertionError();
        }
    }

    static {
        new a();
        f3050v = new Object();
    }

    private String y() {
        return " at path " + r();
    }

    @Override // i2.a
    public final String F() {
        f0(5);
        Map.Entry entry = (Map.Entry) ((Iterator) g0()).next();
        String str = (String) entry.getKey();
        this.t[this.f3052s - 1] = str;
        i0(entry.getValue());
        return str;
    }

    @Override // i2.a
    public final void K() {
        f0(9);
        h0();
        int i5 = this.f3052s;
        if (i5 > 0) {
            int[] iArr = this.f3053u;
            int i6 = i5 - 1;
            iArr[i6] = iArr[i6] + 1;
        }
    }

    @Override // i2.a
    public final String P() {
        int iY = Y();
        if (iY != 6 && iY != 7) {
            throw new IllegalStateException("Expected " + androidx.activity.b.t(6) + " but was " + androidx.activity.b.t(iY) + y());
        }
        String strC = ((b2.q) h0()).c();
        int i5 = this.f3052s;
        if (i5 > 0) {
            int[] iArr = this.f3053u;
            int i6 = i5 - 1;
            iArr[i6] = iArr[i6] + 1;
        }
        return strC;
    }

    @Override // i2.a
    public final void a() {
        f0(1);
        i0(((b2.k) g0()).iterator());
        this.f3053u[this.f3052s - 1] = 0;
    }

    @Override // i2.a
    public final void b() {
        f0(3);
        i0(new q.b.a((q.b) ((b2.p) g0()).f1915a.entrySet()));
    }

    @Override // i2.a, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f3051r = new Object[]{f3050v};
        this.f3052s = 1;
    }

    @Override // i2.a
    public final void d0() {
        if (Y() == 5) {
            F();
            this.t[this.f3052s - 2] = "null";
        } else {
            h0();
            int i5 = this.f3052s;
            if (i5 > 0) {
                this.t[i5 - 1] = "null";
            }
        }
        int i6 = this.f3052s;
        if (i6 > 0) {
            int[] iArr = this.f3053u;
            int i7 = i6 - 1;
            iArr[i7] = iArr[i7] + 1;
        }
    }

    public final void f0(int i5) {
        if (Y() == i5) {
            return;
        }
        throw new IllegalStateException("Expected " + androidx.activity.b.t(i5) + " but was " + androidx.activity.b.t(Y()) + y());
    }

    public final Object g0() {
        return this.f3051r[this.f3052s - 1];
    }

    @Override // i2.a
    public final void h() {
        f0(2);
        h0();
        h0();
        int i5 = this.f3052s;
        if (i5 > 0) {
            int[] iArr = this.f3053u;
            int i6 = i5 - 1;
            iArr[i6] = iArr[i6] + 1;
        }
    }

    public final Object h0() {
        Object[] objArr = this.f3051r;
        int i5 = this.f3052s - 1;
        this.f3052s = i5;
        Object obj = objArr[i5];
        objArr[i5] = null;
        return obj;
    }

    public final void i0(Object obj) {
        int i5 = this.f3052s;
        Object[] objArr = this.f3051r;
        if (i5 == objArr.length) {
            int i6 = i5 * 2;
            this.f3051r = Arrays.copyOf(objArr, i6);
            this.f3053u = Arrays.copyOf(this.f3053u, i6);
            this.t = (String[]) Arrays.copyOf(this.t, i6);
        }
        Object[] objArr2 = this.f3051r;
        int i7 = this.f3052s;
        this.f3052s = i7 + 1;
        objArr2[i7] = obj;
    }

    @Override // i2.a
    public final void k() {
        f0(4);
        h0();
        h0();
        int i5 = this.f3052s;
        if (i5 > 0) {
            int[] iArr = this.f3053u;
            int i6 = i5 - 1;
            iArr[i6] = iArr[i6] + 1;
        }
    }

    @Override // i2.a
    public final String r() {
        StringBuilder sb = new StringBuilder("$");
        int i5 = 0;
        while (i5 < this.f3052s) {
            Object[] objArr = this.f3051r;
            Object obj = objArr[i5];
            if (obj instanceof b2.k) {
                i5++;
                if (objArr[i5] instanceof Iterator) {
                    sb.append('[');
                    sb.append(this.f3053u[i5]);
                    sb.append(']');
                }
            } else if (obj instanceof b2.p) {
                i5++;
                if (objArr[i5] instanceof Iterator) {
                    sb.append('.');
                    String str = this.t[i5];
                    if (str != null) {
                        sb.append(str);
                    }
                }
            }
            i5++;
        }
        return sb.toString();
    }

    @Override // i2.a
    public final String toString() {
        return e.class.getSimpleName();
    }

    @Override // i2.a
    public final boolean u() {
        int iY = Y();
        return (iY == 4 || iY == 2) ? false : true;
    }

    @Override // i2.a
    public final boolean z() {
        f0(8);
        boolean zA = ((b2.q) h0()).a();
        int i5 = this.f3052s;
        if (i5 > 0) {
            int[] iArr = this.f3053u;
            int i6 = i5 - 1;
            iArr[i6] = iArr[i6] + 1;
        }
        return zA;
    }

    @Override // i2.a
    public final int Y() {
        if (this.f3052s == 0) {
            return 10;
        }
        Object objG0 = g0();
        if (objG0 instanceof Iterator) {
            boolean z5 = this.f3051r[this.f3052s - 2] instanceof b2.p;
            Iterator it = (Iterator) objG0;
            if (!it.hasNext()) {
                return z5 ? 4 : 2;
            }
            if (z5) {
                return 5;
            }
            i0(it.next());
            return Y();
        }
        if (objG0 instanceof b2.p) {
            return 3;
        }
        if (objG0 instanceof b2.k) {
            return 1;
        }
        if (!(objG0 instanceof b2.q)) {
            if (objG0 instanceof b2.o) {
                return 9;
            }
            if (objG0 == f3050v) {
                throw new IllegalStateException("JsonReader is closed");
            }
            throw new AssertionError();
        }
        Serializable serializable = ((b2.q) objG0).f1916a;
        if (serializable instanceof String) {
            return 6;
        }
        if (serializable instanceof Boolean) {
            return 8;
        }
        if (serializable instanceof Number) {
            return 7;
        }
        throw new AssertionError();
    }

    @Override // i2.a
    public final double A() {
        double dDoubleValue;
        int iY = Y();
        if (iY != 7 && iY != 6) {
            throw new IllegalStateException("Expected " + androidx.activity.b.t(7) + " but was " + androidx.activity.b.t(iY) + y());
        }
        b2.q qVar = (b2.q) g0();
        if (qVar.f1916a instanceof Number) {
            dDoubleValue = qVar.b().doubleValue();
        } else {
            dDoubleValue = Double.parseDouble(qVar.c());
        }
        if (!this.f3419c && (Double.isNaN(dDoubleValue) || Double.isInfinite(dDoubleValue))) {
            throw new NumberFormatException("JSON forbids NaN and infinities: " + dDoubleValue);
        }
        h0();
        int i5 = this.f3052s;
        if (i5 > 0) {
            int[] iArr = this.f3053u;
            int i6 = i5 - 1;
            iArr[i6] = iArr[i6] + 1;
        }
        return dDoubleValue;
    }

    @Override // i2.a
    public final int B() {
        int iIntValue;
        int iY = Y();
        if (iY != 7 && iY != 6) {
            throw new IllegalStateException("Expected " + androidx.activity.b.t(7) + " but was " + androidx.activity.b.t(iY) + y());
        }
        b2.q qVar = (b2.q) g0();
        if (qVar.f1916a instanceof Number) {
            iIntValue = qVar.b().intValue();
        } else {
            iIntValue = Integer.parseInt(qVar.c());
        }
        h0();
        int i5 = this.f3052s;
        if (i5 > 0) {
            int[] iArr = this.f3053u;
            int i6 = i5 - 1;
            iArr[i6] = iArr[i6] + 1;
        }
        return iIntValue;
    }

    @Override // i2.a
    public final long E() {
        long jLongValue;
        int iY = Y();
        if (iY != 7 && iY != 6) {
            throw new IllegalStateException("Expected " + androidx.activity.b.t(7) + " but was " + androidx.activity.b.t(iY) + y());
        }
        b2.q qVar = (b2.q) g0();
        if (qVar.f1916a instanceof Number) {
            jLongValue = qVar.b().longValue();
        } else {
            jLongValue = Long.parseLong(qVar.c());
        }
        h0();
        int i5 = this.f3052s;
        if (i5 > 0) {
            int[] iArr = this.f3053u;
            int i6 = i5 - 1;
            iArr[i6] = iArr[i6] + 1;
        }
        return jLongValue;
    }
}
