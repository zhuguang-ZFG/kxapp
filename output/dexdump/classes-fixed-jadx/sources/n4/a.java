package n4;

import java.io.IOException;
import k4.r;
import k4.u;
import k4.x;
import k4.z;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class a implements r {
    @Override // k4.r
    public final z intercept(r.a aVar) {
        o4.f fVar = (o4.f) aVar;
        x xVar = fVar.f4156e;
        i iVar = fVar.f4153b;
        boolean z5 = !xVar.f3758b.equals("GET");
        synchronized (iVar.f4061b) {
            if (iVar.o) {
                throw new IllegalStateException("released");
            }
            if (iVar.f4068j != null) {
                throw new IllegalStateException("cannot make a new request because the previous response is still open: please call response.close()");
            }
        }
        d dVar = iVar.f4066h;
        u uVar = iVar.f4060a;
        dVar.getClass();
        o4.f fVar2 = (o4.f) aVar;
        try {
            c cVar = new c(iVar, iVar.f4062c, iVar.f4063d, iVar.f4066h, dVar.b(fVar2.f4157g, fVar2.f4158h, fVar2.f4159i, uVar.A, uVar.f3715v, z5).h(uVar, (o4.f) aVar));
            synchronized (iVar.f4061b) {
                iVar.f4068j = cVar;
                iVar.f4069k = false;
                iVar.f4070l = false;
            }
            return fVar.b(xVar, iVar, cVar);
        } catch (IOException e5) {
            dVar.e();
            throw new g(e5);
        } catch (g e6) {
            dVar.e();
            throw e6;
        }
    }
}
