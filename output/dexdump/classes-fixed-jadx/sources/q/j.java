package q;

import java.util.ArrayList;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class j extends d {

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public ArrayList<d> f4440m0 = new ArrayList<>();

    public void F() {
        ArrayList<d> arrayList = this.f4440m0;
        if (arrayList == null) {
            return;
        }
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            d dVar = this.f4440m0.get(i5);
            if (dVar instanceof j) {
                ((j) dVar).F();
            }
        }
    }

    @Override // q.d
    public void v() {
        this.f4440m0.clear();
        super.v();
    }

    @Override // q.d
    public final void w(u.a aVar) {
        super.w(aVar);
        int size = this.f4440m0.size();
        for (int i5 = 0; i5 < size; i5++) {
            this.f4440m0.get(i5).w(aVar);
        }
    }
}
