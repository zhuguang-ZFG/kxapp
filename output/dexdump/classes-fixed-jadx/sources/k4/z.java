package k4;

import java.io.Closeable;
import javax.annotation.Nullable;
import k4.p;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class z implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x f3775a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final v f3776c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3777d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f3778e;

    @Nullable
    public final o f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p f3779g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public final a0 f3780h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public final z f3781i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public final z f3782j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public final z f3783k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f3784l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final long f3785m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    public final n4.c f3786n;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public x f3787a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public v f3788b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f3789c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f3790d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Nullable
        public o f3791e;
        public p.a f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @Nullable
        public a0 f3792g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @Nullable
        public z f3793h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @Nullable
        public z f3794i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @Nullable
        public z f3795j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public long f3796k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public long f3797l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        @Nullable
        public n4.c f3798m;

        public a() {
            this.f3789c = -1;
            this.f = new p.a();
        }

        public a(z zVar) {
            this.f3789c = -1;
            this.f3787a = zVar.f3775a;
            this.f3788b = zVar.f3776c;
            this.f3789c = zVar.f3777d;
            this.f3790d = zVar.f3778e;
            this.f3791e = zVar.f;
            this.f = zVar.f3779g.e();
            this.f3792g = zVar.f3780h;
            this.f3793h = zVar.f3781i;
            this.f3794i = zVar.f3782j;
            this.f3795j = zVar.f3783k;
            this.f3796k = zVar.f3784l;
            this.f3797l = zVar.f3785m;
            this.f3798m = zVar.f3786n;
        }

        public static void b(String str, z zVar) {
            if (zVar.f3780h != null) {
                throw new IllegalArgumentException(str.concat(".body != null"));
            }
            if (zVar.f3781i != null) {
                throw new IllegalArgumentException(str.concat(".networkResponse != null"));
            }
            if (zVar.f3782j != null) {
                throw new IllegalArgumentException(str.concat(".cacheResponse != null"));
            }
            if (zVar.f3783k != null) {
                throw new IllegalArgumentException(str.concat(".priorResponse != null"));
            }
        }

        public final z a() {
            if (this.f3787a == null) {
                throw new IllegalStateException("request == null");
            }
            if (this.f3788b == null) {
                throw new IllegalStateException("protocol == null");
            }
            if (this.f3789c >= 0) {
                if (this.f3790d != null) {
                    return new z(this);
                }
                throw new IllegalStateException("message == null");
            }
            throw new IllegalStateException("code < 0: " + this.f3789c);
        }
    }

    @Nullable
    public final String a(String str) {
        String strC = this.f3779g.c(str);
        if (strC != null) {
            return strC;
        }
        return null;
    }

    public final boolean b() {
        int i5 = this.f3777d;
        return i5 >= 200 && i5 < 300;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        a0 a0Var = this.f3780h;
        if (a0Var == null) {
            throw new IllegalStateException("response is not eligible for a body and must not be closed");
        }
        a0Var.close();
    }

    public final String toString() {
        return "Response{protocol=" + this.f3776c + ", code=" + this.f3777d + ", message=" + this.f3778e + ", url=" + this.f3775a.f3757a + '}';
    }

    public z(a aVar) {
        this.f3775a = aVar.f3787a;
        this.f3776c = aVar.f3788b;
        this.f3777d = aVar.f3789c;
        this.f3778e = aVar.f3790d;
        this.f = aVar.f3791e;
        p.a aVar2 = aVar.f;
        aVar2.getClass();
        this.f3779g = new p(aVar2);
        this.f3780h = aVar.f3792g;
        this.f3781i = aVar.f3793h;
        this.f3782j = aVar.f3794i;
        this.f3783k = aVar.f3795j;
        this.f3784l = aVar.f3796k;
        this.f3785m = aVar.f3797l;
        this.f3786n = aVar.f3798m;
    }
}
