package n4;

import androidx.lifecycle.n;
import java.io.IOException;
import java.lang.ref.Reference;
import java.net.Proxy;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
import javax.net.ssl.SSLPeerUnverifiedException;
import k4.b0;
import k4.q;
import k4.u;
import n4.i;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class f {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ThreadPoolExecutor f4043g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f4045b;
    public boolean f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.kvenjoy.kdraw.note.a f4046c = new com.kvenjoy.kdraw.note.a(1, this);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayDeque f4047d = new ArrayDeque();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final n f4048e = new n(4, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4044a = 5;

    public f(TimeUnit timeUnit) {
        this.f4045b = timeUnit.toNanos(5L);
    }

    public final long a(long j5) {
        synchronized (this) {
            e eVar = null;
            long j6 = Long.MIN_VALUE;
            int i5 = 0;
            int i6 = 0;
            for (e eVar2 : this.f4047d) {
                if (c(eVar2, j5) > 0) {
                    i6++;
                } else {
                    i5++;
                    long j7 = j5 - eVar2.f4042q;
                    if (j7 > j6) {
                        eVar = eVar2;
                        j6 = j7;
                    }
                }
            }
            long j8 = this.f4045b;
            if (j6 < j8 && i5 <= this.f4044a) {
                if (i5 > 0) {
                    return j8 - j6;
                }
                if (i6 > 0) {
                    return j8;
                }
                this.f = false;
                return -1L;
            }
            this.f4047d.remove(eVar);
            l4.e.e(eVar.f4032e);
            return 0L;
        }
    }

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        SynchronousQueue synchronousQueue = new SynchronousQueue();
        byte[] bArr = l4.e.f3821a;
        f4043g = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, timeUnit, synchronousQueue, new l4.c("OkHttp ConnectionPool", true));
    }

    public final void b(b0 b0Var, IOException iOException) {
        if (b0Var.f3582b.type() != Proxy.Type.DIRECT) {
            k4.a aVar = b0Var.f3581a;
            aVar.f3568g.connectFailed(aVar.f3563a.n(), b0Var.f3582b.address(), iOException);
        }
        n nVar = this.f4048e;
        synchronized (nVar) {
            ((Set) nVar.f1489a).add(b0Var);
        }
    }

    public final int c(e eVar, long j5) {
        ArrayList arrayList = eVar.f4041p;
        int i5 = 0;
        while (i5 < arrayList.size()) {
            Reference reference = (Reference) arrayList.get(i5);
            if (reference.get() != null) {
                i5++;
            } else {
                r4.f.f4775a.n(((i.b) reference).f4074a, "A connection to " + eVar.f4030c.f3581a.f3563a + " was leaked. Did you forget to close a response body?");
                arrayList.remove(i5);
                eVar.f4037k = true;
                if (arrayList.isEmpty()) {
                    eVar.f4042q = j5 - this.f4045b;
                    return 0;
                }
            }
        }
        return arrayList.size();
    }

    public final boolean d(k4.a aVar, i iVar, @Nullable ArrayList arrayList, boolean z5) {
        boolean z6;
        Iterator it = this.f4047d.iterator();
        while (true) {
            boolean z7 = false;
            if (!it.hasNext()) {
                return false;
            }
            e eVar = (e) it.next();
            if (z5) {
                if (!(eVar.f4034h != null)) {
                    continue;
                }
            }
            if (eVar.f4041p.size() < eVar.o && !eVar.f4037k) {
                u.a aVar2 = l4.a.f3817a;
                b0 b0Var = eVar.f4030c;
                k4.a aVar3 = b0Var.f3581a;
                aVar2.getClass();
                if (aVar3.a(aVar)) {
                    q qVar = aVar.f3563a;
                    if (qVar.f3672d.equals(b0Var.f3581a.f3563a.f3672d)) {
                        z7 = true;
                    } else if (eVar.f4034h != null && arrayList != null) {
                        int size = arrayList.size();
                        int i5 = 0;
                        while (true) {
                            if (i5 >= size) {
                                z6 = false;
                                break;
                            }
                            b0 b0Var2 = (b0) arrayList.get(i5);
                            if (b0Var2.f3582b.type() == Proxy.Type.DIRECT && b0Var.f3582b.type() == Proxy.Type.DIRECT && b0Var.f3583c.equals(b0Var2.f3583c)) {
                                z6 = true;
                                break;
                            }
                            i5++;
                        }
                        if (z6) {
                            if (aVar.f3571j == t4.c.f5015a && eVar.k(qVar)) {
                                try {
                                    aVar.f3572k.a(qVar.f3672d, eVar.f.f3664c);
                                    z7 = true;
                                } catch (SSLPeerUnverifiedException unused) {
                                }
                            }
                        }
                    }
                }
            }
            if (z7) {
                if (iVar.f4067i != null) {
                    throw new IllegalStateException();
                }
                iVar.f4067i = eVar;
                eVar.f4041p.add(new i.b(iVar, iVar.f));
                return true;
            }
        }
    }
}
