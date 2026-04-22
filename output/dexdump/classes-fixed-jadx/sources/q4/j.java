package q4;

import java.io.IOException;
import q4.t;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class j extends l4.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f4619c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u4.d f4620d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f4621e;
    public final /* synthetic */ f f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(f fVar, Object[] objArr, int i5, u4.d dVar, int i6, boolean z5) {
        super("OkHttp %s Push Data[%s]", objArr);
        this.f = fVar;
        this.f4619c = i5;
        this.f4620d = dVar;
        this.f4621e = i6;
    }

    @Override // l4.b
    public final void a() {
        try {
            t.a aVar = this.f.f4587k;
            u4.d dVar = this.f4620d;
            int i5 = this.f4621e;
            aVar.getClass();
            dVar.skip(i5);
            this.f.f4596v.o(this.f4619c, 6);
            synchronized (this.f) {
                this.f.f4598x.remove(Integer.valueOf(this.f4619c));
            }
        } catch (IOException unused) {
        }
    }
}
