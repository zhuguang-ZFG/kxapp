package t0;

import android.animation.TimeInterpolator;
import android.util.AndroidRuntimeException;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;
import t0.h;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class m extends h {
    public int A;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public ArrayList<h> f4910y = new ArrayList<>();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f4911z = true;
    public boolean B = false;
    public int C = 0;

    public class a extends k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ h f4912a;

        public a(h hVar) {
            this.f4912a = hVar;
        }

        @Override // t0.h.d
        public final void e(h hVar) {
            this.f4912a.y();
            hVar.v(this);
        }
    }

    public static class b extends k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final m f4913a;

        public b(m mVar) {
            this.f4913a = mVar;
        }

        @Override // t0.k, t0.h.d
        public final void a() {
            m mVar = this.f4913a;
            if (mVar.B) {
                return;
            }
            mVar.F();
            mVar.B = true;
        }

        @Override // t0.h.d
        public final void e(h hVar) {
            m mVar = this.f4913a;
            int i5 = mVar.A - 1;
            mVar.A = i5;
            if (i5 == 0) {
                mVar.B = false;
                mVar.m();
            }
            hVar.v(this);
        }
    }

    @Override // t0.h
    public final void C(d2.w wVar) {
        super.C(wVar);
        this.C |= 4;
        if (this.f4910y != null) {
            for (int i5 = 0; i5 < this.f4910y.size(); i5++) {
                this.f4910y.get(i5).C(wVar);
            }
        }
    }

    @Override // t0.h
    public final void D() {
        this.C |= 2;
        int size = this.f4910y.size();
        for (int i5 = 0; i5 < size; i5++) {
            this.f4910y.get(i5).D();
        }
    }

    @Override // t0.h
    public final void E(long j5) {
        this.f4879c = j5;
    }

    @Override // t0.h
    public final String G(String str) {
        String strG = super.G(str);
        for (int i5 = 0; i5 < this.f4910y.size(); i5++) {
            StringBuilder sb = new StringBuilder();
            sb.append(strG);
            sb.append("\n");
            sb.append(this.f4910y.get(i5).G(str + "  "));
            strG = sb.toString();
        }
        return strG;
    }

    public final void K(int i5) {
        if (i5 == 0) {
            this.f4911z = true;
        } else {
            if (i5 != 1) {
                throw new AndroidRuntimeException(androidx.activity.b.i("Invalid parameter for TransitionSet ordering: ", i5));
            }
            this.f4911z = false;
        }
    }

    @Override // t0.h
    public final void a(h.d dVar) {
        super.a(dVar);
    }

    @Override // t0.h
    public final void b(View view) {
        for (int i5 = 0; i5 < this.f4910y.size(); i5++) {
            this.f4910y.get(i5).b(view);
        }
        this.f4882g.add(view);
    }

    @Override // t0.h
    public final void d(o oVar) {
        View view = oVar.f4918b;
        if (s(view)) {
            for (h hVar : this.f4910y) {
                if (hVar.s(view)) {
                    hVar.d(oVar);
                    oVar.f4919c.add(hVar);
                }
            }
        }
    }

    @Override // t0.h
    public final void f(o oVar) {
        int size = this.f4910y.size();
        for (int i5 = 0; i5 < size; i5++) {
            this.f4910y.get(i5).f(oVar);
        }
    }

    @Override // t0.h
    public final void g(o oVar) {
        View view = oVar.f4918b;
        if (s(view)) {
            for (h hVar : this.f4910y) {
                if (hVar.s(view)) {
                    hVar.g(oVar);
                    oVar.f4919c.add(hVar);
                }
            }
        }
    }

    @Override // t0.h
    public final void l(ViewGroup viewGroup, u.a aVar, u.a aVar2, ArrayList<o> arrayList, ArrayList<o> arrayList2) {
        long j5 = this.f4879c;
        int size = this.f4910y.size();
        for (int i5 = 0; i5 < size; i5++) {
            h hVar = this.f4910y.get(i5);
            if (j5 > 0 && (this.f4911z || i5 == 0)) {
                long j6 = hVar.f4879c;
                if (j6 > 0) {
                    hVar.E(j6 + j5);
                } else {
                    hVar.E(j5);
                }
            }
            hVar.l(viewGroup, aVar, aVar2, arrayList, arrayList2);
        }
    }

    @Override // t0.h
    public final void u(View view) {
        super.u(view);
        int size = this.f4910y.size();
        for (int i5 = 0; i5 < size; i5++) {
            this.f4910y.get(i5).u(view);
        }
    }

    @Override // t0.h
    public final void v(h.d dVar) {
        super.v(dVar);
    }

    @Override // t0.h
    public final void w(View view) {
        for (int i5 = 0; i5 < this.f4910y.size(); i5++) {
            this.f4910y.get(i5).w(view);
        }
        this.f4882g.remove(view);
    }

    @Override // t0.h
    public final void x(ViewGroup viewGroup) {
        super.x(viewGroup);
        int size = this.f4910y.size();
        for (int i5 = 0; i5 < size; i5++) {
            this.f4910y.get(i5).x(viewGroup);
        }
    }

    @Override // t0.h
    public final void A(h.c cVar) {
        this.t = cVar;
        this.C |= 8;
        int size = this.f4910y.size();
        for (int i5 = 0; i5 < size; i5++) {
            this.f4910y.get(i5).A(cVar);
        }
    }

    public final void H(h hVar) {
        this.f4910y.add(hVar);
        hVar.f4885j = this;
        long j5 = this.f4880d;
        if (j5 >= 0) {
            hVar.z(j5);
        }
        if ((this.C & 1) != 0) {
            hVar.B(this.f4881e);
        }
        if ((this.C & 2) != 0) {
            hVar.D();
        }
        if ((this.C & 4) != 0) {
            hVar.C(this.f4894u);
        }
        if ((this.C & 8) != 0) {
            hVar.A(this.t);
        }
    }

    @Override // t0.h
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public final void z(long j5) {
        ArrayList<h> arrayList;
        this.f4880d = j5;
        if (j5 < 0 || (arrayList = this.f4910y) == null) {
            return;
        }
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            this.f4910y.get(i5).z(j5);
        }
    }

    @Override // t0.h
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public final void B(TimeInterpolator timeInterpolator) {
        this.C |= 1;
        ArrayList<h> arrayList = this.f4910y;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i5 = 0; i5 < size; i5++) {
                this.f4910y.get(i5).B(timeInterpolator);
            }
        }
        this.f4881e = timeInterpolator;
    }

    @Override // t0.h
    public final void y() {
        if (this.f4910y.isEmpty()) {
            F();
            m();
            return;
        }
        b bVar = new b(this);
        Iterator<h> it = this.f4910y.iterator();
        while (it.hasNext()) {
            it.next().a(bVar);
        }
        this.A = this.f4910y.size();
        if (this.f4911z) {
            Iterator<h> it2 = this.f4910y.iterator();
            while (it2.hasNext()) {
                it2.next().y();
            }
            return;
        }
        for (int i5 = 1; i5 < this.f4910y.size(); i5++) {
            this.f4910y.get(i5 - 1).a(new a(this.f4910y.get(i5)));
        }
        h hVar = this.f4910y.get(0);
        if (hVar != null) {
            hVar.y();
        }
    }

    @Override // t0.h
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public final h clone() {
        m mVar = (m) super.clone();
        mVar.f4910y = new ArrayList<>();
        int size = this.f4910y.size();
        for (int i5 = 0; i5 < size; i5++) {
            h hVarClone = this.f4910y.get(i5).clone();
            mVar.f4910y.add(hVarClone);
            hVarClone.f4885j = mVar;
        }
        return mVar;
    }
}
