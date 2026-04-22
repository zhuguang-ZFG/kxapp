package w0;

import com.hoho.android.usbserial.driver.FtdiSerialDriver;
import java.io.Serializable;
import java.util.HashMap;
import w0.d0;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public abstract class q implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public o4 f5687a = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile int f5688c = 0;

    public static int l(int i5) {
        return (((i5 & FtdiSerialDriver.FtdiSerialPort.FTDI_DEVICE_IN_REQTYPE) >> 6) + 1) >> 1;
    }

    public static boolean p(int i5) {
        return (i5 & 1024) != 0;
    }

    public abstract void a(o4 o4Var);

    public Object b() {
        throw new RuntimeException("invalid call");
    }

    public final synchronized void c() {
        if (this.f5688c >= 0) {
            this.f5688c -= Integer.MAX_VALUE;
        }
    }

    public abstract void e(m4 m4Var);

    public final void f(o4 o4Var) {
        c();
        if (o4Var == this.f5687a) {
            return;
        }
        a(o4Var);
    }

    public double g() {
        return 0.0d;
    }

    public abstract void h(q qVar);

    public abstract q i();

    public o4 j() {
        return this.f5687a;
    }

    public abstract int k();

    public abstract int m();

    public abstract boolean o();

    public abstract void r(o oVar);

    public void s(o oVar) {
        r(oVar);
    }

    public abstract void t();

    public String toString() {
        HashMap<d0.a, d0> map = q1.f5689a;
        String strA = ((i1) q1.a(d0.a.ExportToJson)).a(null, this);
        if (strA.length() <= 200) {
            return strA;
        }
        return String.valueOf(strA.substring(0, 197)) + "... (" + strA.length() + " characters)";
    }

    public final void d(int i5) {
        c();
        o4 o4VarJ = this.f5687a;
        boolean z5 = true;
        int i6 = 1 << i5;
        int i7 = o4VarJ.f5675b;
        if ((i6 & i7) == 0) {
            z5 = false;
        }
        if (z5) {
            return;
        }
        int i8 = i6 | i7;
        if ((i7 & i8) != i8) {
            o4VarJ = c.a.J(i8);
        }
        a(o4VarJ);
    }

    public final boolean n(int i5) {
        if (((1 << i5) & j().f5675b) != 0) {
            return true;
        }
        return false;
    }

    public void q(o4 o4Var) {
        c();
        o4 o4Var2 = this.f5687a;
        if (o4Var == o4Var2) {
            return;
        }
        int i5 = o4Var2.f5675b;
        int i6 = o4Var.f5675b;
        int i7 = i5 | i6;
        if ((i5 & i7) == i7) {
            o4Var = o4Var2;
        } else if ((i7 & i6) != i7) {
            o4Var = c.a.J(i7);
        }
        if (o4Var == this.f5687a) {
            return;
        }
        a(o4Var);
    }
}
