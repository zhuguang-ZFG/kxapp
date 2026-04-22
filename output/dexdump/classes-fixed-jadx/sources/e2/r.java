package e2;

import b2.u;
import b2.v;
import e2.o;
import java.util.Calendar;
import java.util.GregorianCalendar;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class r implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Class f3123a = Calendar.class;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Class f3124c = GregorianCalendar.class;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f3125d;

    public r(o.s sVar) {
        this.f3125d = sVar;
    }

    public final String toString() {
        return "Factory[type=" + this.f3123a.getName() + "+" + this.f3124c.getName() + ",adapter=" + this.f3125d + "]";
    }

    @Override // b2.v
    public final <T> u<T> a(b2.i iVar, h2.a<T> aVar) {
        Class<? super T> cls = aVar.f3364a;
        if (cls == this.f3123a || cls == this.f3124c) {
            return this.f3125d;
        }
        return null;
    }
}
