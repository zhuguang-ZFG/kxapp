package w0;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class d4 extends d2.w {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q f5455b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<q> f5456c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5457d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f5458e;

    public d4(ArrayList arrayList) {
        this.f5456c = arrayList;
        this.f5457d = -1;
        this.f5458e = arrayList.size();
    }

    public d4(q qVar) {
        this.f5455b = qVar;
        this.f5457d = -1;
        this.f5458e = 1;
    }

    public d4(q[] qVarArr) {
        this.f5456c = Arrays.asList(qVarArr);
        this.f5457d = -1;
        this.f5458e = qVarArr.length;
    }

    @Override // d2.w
    public final int d() {
        return this.f5457d;
    }

    @Override // d2.w
    public final q h() {
        int i5 = this.f5457d;
        if (i5 >= this.f5458e - 1) {
            return null;
        }
        int i6 = i5 + 1;
        this.f5457d = i6;
        q qVar = this.f5455b;
        return qVar != null ? qVar : this.f5456c.get(i6);
    }
}
