package q4;

import java.io.IOException;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class e extends l4.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f4575c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4576d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f4577e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, Object[] objArr, int i5, int i6) {
        super("OkHttp %s stream %d", objArr);
        this.f4577e = fVar;
        this.f4575c = i5;
        this.f4576d = i6;
    }

    @Override // l4.b
    public final void a() {
        f fVar = this.f4577e;
        try {
            fVar.f4596v.o(this.f4575c, this.f4576d);
        } catch (IOException e5) {
            fVar.a(2, 2, e5);
        }
    }
}
