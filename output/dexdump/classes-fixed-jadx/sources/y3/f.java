package y3;

import java.util.LinkedList;
import t2.p;
import t2.q;
import t2.t;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class f implements q, t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q[] f6132a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t[] f6133b;

    public f(LinkedList linkedList, LinkedList linkedList2) {
        if (linkedList != null) {
            this.f6132a = (q[]) linkedList.toArray(new q[linkedList.size()]);
        } else {
            this.f6132a = new q[0];
        }
        if (linkedList2 != null) {
            this.f6133b = (t[]) linkedList2.toArray(new t[linkedList2.size()]);
        } else {
            this.f6133b = new t[0];
        }
    }

    public f(q... qVarArr) {
        int length = qVarArr.length;
        q[] qVarArr2 = new q[length];
        this.f6132a = qVarArr2;
        System.arraycopy(qVarArr, 0, qVarArr2, 0, length);
        this.f6133b = new t[0];
    }

    @Override // t2.q
    public final void a(p pVar, c cVar) {
        for (q qVar : this.f6132a) {
            qVar.a(pVar, cVar);
        }
    }

    @Override // t2.t
    public final void b(s3.c cVar, c cVar2) {
        for (t tVar : this.f6133b) {
            tVar.b(cVar, cVar2);
        }
    }
}
