package q4;

import java.io.IOException;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class g extends l4.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f4614c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(f fVar, Object... objArr) {
        super("OkHttp %s ping", objArr);
        this.f4614c = fVar;
    }

    @Override // l4.b
    public final void a() {
        f fVar = this.f4614c;
        fVar.getClass();
        try {
            fVar.f4596v.k(2, false, 0);
        } catch (IOException e5) {
            fVar.a(2, 2, e5);
        }
    }
}
