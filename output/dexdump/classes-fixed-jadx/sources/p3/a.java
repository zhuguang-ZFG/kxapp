package p3;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import p3.l;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class a extends x3.a<e3.a, d3.j, b> {
    public static final AtomicLong o = new AtomicLong();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final c.a f4297l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final long f4298m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final TimeUnit f4299n;

    public a(l.b bVar, TimeUnit timeUnit) {
        super(bVar);
        this.f4297l = new c.a(a.class);
        this.f4298m = -1L;
        this.f4299n = timeUnit;
    }
}
