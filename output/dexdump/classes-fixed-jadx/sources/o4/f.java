package o4;

import java.util.List;
import javax.annotation.Nullable;
import k4.r;
import k4.x;
import k4.z;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class f implements r.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<r> f4152a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n4.i f4153b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final n4.c f4154c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f4155d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final x f4156e;
    public final k4.d f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f4157g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f4158h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f4159i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f4160j;

    public f(List<r> list, n4.i iVar, @Nullable n4.c cVar, int i5, x xVar, k4.d dVar, int i6, int i7, int i8) {
        this.f4152a = list;
        this.f4153b = iVar;
        this.f4154c = cVar;
        this.f4155d = i5;
        this.f4156e = xVar;
        this.f = dVar;
        this.f4157g = i6;
        this.f4158h = i7;
        this.f4159i = i8;
    }

    public final z a(x xVar) {
        return b(xVar, this.f4153b, this.f4154c);
    }

    public final z b(x xVar, n4.i iVar, @Nullable n4.c cVar) {
        List<r> list = this.f4152a;
        int size = list.size();
        int i5 = this.f4155d;
        if (i5 >= size) {
            throw new AssertionError();
        }
        this.f4160j++;
        n4.c cVar2 = this.f4154c;
        if (cVar2 != null && !cVar2.a().k(xVar.f3757a)) {
            throw new IllegalStateException("network interceptor " + list.get(i5 - 1) + " must retain the same host and port");
        }
        if (cVar2 != null && this.f4160j > 1) {
            throw new IllegalStateException("network interceptor " + list.get(i5 - 1) + " must call proceed() exactly once");
        }
        List<r> list2 = this.f4152a;
        f fVar = new f(list2, iVar, cVar, i5 + 1, xVar, this.f, this.f4157g, this.f4158h, this.f4159i);
        r rVar = list2.get(i5);
        z zVarIntercept = rVar.intercept(fVar);
        if (cVar != null && i5 + 1 < list.size() && fVar.f4160j != 1) {
            throw new IllegalStateException("network interceptor " + rVar + " must call proceed() exactly once");
        }
        if (zVarIntercept == null) {
            throw new NullPointerException("interceptor " + rVar + " returned null");
        }
        if (zVarIntercept.f3780h != null) {
            return zVarIntercept;
        }
        throw new IllegalStateException("interceptor " + rVar + " returned a response with no body");
    }
}
