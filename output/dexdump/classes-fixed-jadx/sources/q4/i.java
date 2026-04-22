package q4;

import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class i extends l4.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f4617c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f4618d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(f fVar, Object[] objArr, int i5, ArrayList arrayList, boolean z5) {
        super("OkHttp %s Push Headers[%s]", objArr);
        this.f4618d = fVar;
        this.f4617c = i5;
    }

    @Override // l4.b
    public final void a() {
        this.f4618d.f4587k.getClass();
        try {
            this.f4618d.f4596v.o(this.f4617c, 6);
            synchronized (this.f4618d) {
                this.f4618d.f4598x.remove(Integer.valueOf(this.f4617c));
            }
        } catch (IOException unused) {
        }
    }
}
