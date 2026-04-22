package q4;

import java.io.IOException;
import q4.f;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class l extends l4.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q f4624c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f.C0063f f4625d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(f.C0063f c0063f, Object[] objArr, q qVar) {
        super("OkHttp %s stream %d", objArr);
        this.f4625d = c0063f;
        this.f4624c = qVar;
    }

    @Override // l4.b
    public final void a() {
        q qVar = this.f4624c;
        f.C0063f c0063f = this.f4625d;
        try {
            f.this.f4580c.b(qVar);
        } catch (IOException e5) {
            r4.f.f4775a.m(4, "Http2Connection.Listener failure for " + f.this.f4582e, e5);
            try {
                qVar.c(2, e5);
            } catch (IOException unused) {
            }
        }
    }
}
