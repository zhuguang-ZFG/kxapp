package r;

import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<q.d> f4682a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f4683b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q.e f4684c;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f4685a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f4686b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f4687c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f4688d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f4689e;
        public int f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f4690g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f4691h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f4692i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f4693j;
    }

    /* JADX INFO: renamed from: r.b$b, reason: collision with other inner class name */
    public interface InterfaceC0064b {
    }

    public b(q.e eVar) {
        this.f4684c = eVar;
    }

    public final boolean a(InterfaceC0064b interfaceC0064b, q.d dVar, int i5) {
        int[] iArr = dVar.P;
        int i6 = iArr[0];
        a aVar = this.f4683b;
        aVar.f4685a = i6;
        aVar.f4686b = iArr[1];
        aVar.f4687c = dVar.k();
        aVar.f4688d = dVar.i();
        aVar.f4692i = false;
        aVar.f4693j = i5;
        boolean z5 = aVar.f4685a == 3;
        boolean z6 = aVar.f4686b == 3;
        boolean z7 = z5 && dVar.T > 0.0f;
        boolean z8 = z6 && dVar.T > 0.0f;
        int[] iArr2 = dVar.o;
        if (z7 && iArr2[0] == 4) {
            aVar.f4685a = 1;
        }
        if (z8 && iArr2[1] == 4) {
            aVar.f4686b = 1;
        }
        ((ConstraintLayout.b) interfaceC0064b).b(dVar, aVar);
        dVar.C(aVar.f4689e);
        dVar.z(aVar.f);
        dVar.f4424z = aVar.f4691h;
        int i7 = aVar.f4690g;
        dVar.X = i7;
        dVar.f4424z = i7 > 0;
        aVar.f4693j = 0;
        return aVar.f4692i;
    }

    public final void b(q.e eVar, int i5, int i6) {
        int i7 = eVar.Y;
        int i8 = eVar.Z;
        eVar.Y = 0;
        eVar.Z = 0;
        eVar.C(i5);
        eVar.z(i6);
        if (i7 < 0) {
            i7 = 0;
        }
        eVar.Y = i7;
        if (i8 < 0) {
            i8 = 0;
        }
        eVar.Z = i8;
        this.f4684c.F();
    }

    public final void c(q.e eVar) {
        ArrayList<q.d> arrayList = this.f4682a;
        arrayList.clear();
        int size = eVar.f4440m0.size();
        for (int i5 = 0; i5 < size; i5++) {
            q.d dVar = eVar.f4440m0.get(i5);
            int[] iArr = dVar.P;
            if (iArr[0] == 3 || iArr[1] == 3) {
                arrayList.add(dVar);
            }
        }
        eVar.f4425o0.f4697b = true;
    }
}
