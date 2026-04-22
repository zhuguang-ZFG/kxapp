package q4;

import java.io.IOException;
import java.util.Arrays;
import q4.f;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class m extends l4.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f4626c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0.d f4627d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f.C0063f f4628e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(f.C0063f c0063f, Object[] objArr, f0.d dVar) {
        super("OkHttp %s ACK Settings", objArr);
        this.f4628e = c0063f;
        this.f4627d = dVar;
    }

    @Override // l4.b
    public final void a() {
        q[] qVarArr;
        long j5;
        f.C0063f c0063f = this.f4628e;
        boolean z5 = this.f4626c;
        f0.d dVar = this.f4627d;
        synchronized (f.this.f4596v) {
            synchronized (f.this) {
                try {
                    int iC = f.this.t.c();
                    if (z5) {
                        f0.d dVar2 = f.this.t;
                        dVar2.f3143a = 0;
                        Arrays.fill((int[]) dVar2.f3144b, 0);
                    }
                    f0.d dVar3 = f.this.t;
                    dVar3.getClass();
                    int i5 = 0;
                    while (true) {
                        boolean z6 = true;
                        if (i5 >= 10) {
                            break;
                        }
                        if (((1 << i5) & dVar.f3143a) == 0) {
                            z6 = false;
                        }
                        if (z6) {
                            dVar3.d(i5, ((int[]) dVar.f3144b)[i5]);
                        }
                        i5++;
                    }
                    int iC2 = f.this.t.c();
                    qVarArr = null;
                    if (iC2 == -1 || iC2 == iC) {
                        j5 = 0;
                    } else {
                        j5 = iC2 - iC;
                        if (!f.this.f4581d.isEmpty()) {
                            qVarArr = (q[]) f.this.f4581d.values().toArray(new q[f.this.f4581d.size()]);
                        }
                    }
                } finally {
                }
            }
            try {
                f fVar = f.this;
                fVar.f4596v.a(fVar.t);
            } catch (IOException e5) {
                f.this.a(2, 2, e5);
            }
        }
        if (qVarArr != null) {
            for (q qVar : qVarArr) {
                synchronized (qVar) {
                    qVar.f4647b += j5;
                    if (j5 > 0) {
                        qVar.notifyAll();
                    }
                }
            }
        }
        f.f4578y.execute(new n(c0063f, f.this.f4582e));
    }
}
