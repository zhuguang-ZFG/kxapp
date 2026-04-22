package q4;

import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class h extends l4.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f4615c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f4616d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(f fVar, Object[] objArr, int i5, ArrayList arrayList) {
        super("OkHttp %s Push Request[%s]", objArr);
        this.f4616d = fVar;
        this.f4615c = i5;
    }

    @Override // l4.b
    public final void a() {
        this.f4616d.f4587k.getClass();
        try {
            this.f4616d.f4596v.o(this.f4615c, 6);
            synchronized (this.f4616d) {
                this.f4616d.f4598x.remove(Integer.valueOf(this.f4615c));
            }
        } catch (IOException unused) {
        }
    }
}
