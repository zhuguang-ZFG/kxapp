package t0;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.k0;
import java.util.ArrayList;
import t0.h;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
@SuppressLint({"RestrictedApi"})
public class f extends k0 {

    public class a implements h.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f4867a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ArrayList f4868b;

        public a(View view, ArrayList arrayList) {
            this.f4867a = view;
            this.f4868b = arrayList;
        }

        @Override // t0.h.d
        public final void a() {
        }

        @Override // t0.h.d
        public final void b() {
        }

        @Override // t0.h.d
        public final void c() {
        }

        @Override // t0.h.d
        public final void d() {
        }

        @Override // t0.h.d
        public final void e(h hVar) {
            hVar.v(this);
            this.f4867a.setVisibility(8);
            ArrayList arrayList = this.f4868b;
            int size = arrayList.size();
            for (int i5 = 0; i5 < size; i5++) {
                ((View) arrayList.get(i5)).setVisibility(0);
            }
        }
    }

    public class b extends k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f4869a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ArrayList f4870b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Object f4871c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ ArrayList f4872d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ Object f4873e;
        public final /* synthetic */ ArrayList f;

        public b(Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2, Object obj3, ArrayList arrayList3) {
            this.f4869a = obj;
            this.f4870b = arrayList;
            this.f4871c = obj2;
            this.f4872d = arrayList2;
            this.f4873e = obj3;
            this.f = arrayList3;
        }

        @Override // t0.k, t0.h.d
        public final void a() {
            f fVar = f.this;
            Object obj = this.f4869a;
            if (obj != null) {
                fVar.u(obj, this.f4870b, null);
            }
            Object obj2 = this.f4871c;
            if (obj2 != null) {
                fVar.u(obj2, this.f4872d, null);
            }
            Object obj3 = this.f4873e;
            if (obj3 != null) {
                fVar.u(obj3, this.f, null);
            }
        }

        @Override // t0.h.d
        public final void e(h hVar) {
            hVar.v(this);
        }
    }

    public class c extends h.c {
    }

    @Override // androidx.fragment.app.k0
    public final void a(View view, Object obj) {
        if (obj != null) {
            ((h) obj).b(view);
        }
    }

    @Override // androidx.fragment.app.k0
    public final void c(ViewGroup viewGroup, Object obj) {
        l.a(viewGroup, (h) obj);
    }

    @Override // androidx.fragment.app.k0
    public final boolean e(Object obj) {
        return obj instanceof h;
    }

    @Override // androidx.fragment.app.k0
    public final Object f(Object obj) {
        if (obj != null) {
            return ((h) obj).clone();
        }
        return null;
    }

    @Override // androidx.fragment.app.k0
    public final Object i(Object obj, Object obj2, Object obj3) {
        h hVar = (h) obj;
        h hVar2 = (h) obj2;
        h hVar3 = (h) obj3;
        if (hVar != null && hVar2 != null) {
            m mVar = new m();
            mVar.H(hVar);
            mVar.H(hVar2);
            mVar.K(1);
            hVar = mVar;
        } else if (hVar == null) {
            hVar = hVar2 != null ? hVar2 : null;
        }
        if (hVar3 == null) {
            return hVar;
        }
        m mVar2 = new m();
        if (hVar != null) {
            mVar2.H(hVar);
        }
        mVar2.H(hVar3);
        return mVar2;
    }

    @Override // androidx.fragment.app.k0
    public final Object j(Object obj, Object obj2, Object obj3) {
        m mVar = new m();
        if (obj != null) {
            mVar.H((h) obj);
        }
        if (obj2 != null) {
            mVar.H((h) obj2);
        }
        if (obj3 != null) {
            mVar.H((h) obj3);
        }
        return mVar;
    }

    @Override // androidx.fragment.app.k0
    public final void l(Object obj, View view, ArrayList<View> arrayList) {
        ((h) obj).a(new a(view, arrayList));
    }

    @Override // androidx.fragment.app.k0
    public final void m(Object obj, Object obj2, ArrayList<View> arrayList, Object obj3, ArrayList<View> arrayList2, Object obj4, ArrayList<View> arrayList3) {
        ((h) obj).a(new b(obj2, arrayList, obj3, arrayList2, obj4, arrayList3));
    }

    @Override // androidx.fragment.app.k0
    public final void n(View view, Object obj) {
        if (view != null) {
            k0.g(view, new Rect());
            ((h) obj).A(new e());
        }
    }

    @Override // androidx.fragment.app.k0
    public final void o(Object obj, Rect rect) {
        if (obj != null) {
            ((h) obj).A(new c());
        }
    }

    @Override // androidx.fragment.app.k0
    public final Object t(Object obj) {
        if (obj == null) {
            return null;
        }
        m mVar = new m();
        mVar.H((h) obj);
        return mVar;
    }

    @Override // androidx.fragment.app.k0
    public final void b(Object obj, ArrayList<View> arrayList) {
        h hVar = (h) obj;
        if (hVar == null) {
            return;
        }
        int i5 = 0;
        if (hVar instanceof m) {
            m mVar = (m) hVar;
            int size = mVar.f4910y.size();
            while (i5 < size) {
                b((i5 < 0 || i5 >= mVar.f4910y.size()) ? null : mVar.f4910y.get(i5), arrayList);
                i5++;
            }
            return;
        }
        if (((k0.h(hVar.f) && k0.h(null) && k0.h(null)) ? false : true) || !k0.h(hVar.f4882g)) {
            return;
        }
        int size2 = arrayList.size();
        while (i5 < size2) {
            hVar.b(arrayList.get(i5));
            i5++;
        }
    }

    @Override // androidx.fragment.app.k0
    public final void r(Object obj, View view, ArrayList<View> arrayList) {
        m mVar = (m) obj;
        ArrayList<View> arrayList2 = mVar.f4882g;
        arrayList2.clear();
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            k0.d(arrayList2, arrayList.get(i5));
        }
        arrayList2.add(view);
        arrayList.add(view);
        b(mVar, arrayList);
    }

    @Override // androidx.fragment.app.k0
    public final void s(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        m mVar = (m) obj;
        if (mVar != null) {
            ArrayList<View> arrayList3 = mVar.f4882g;
            arrayList3.clear();
            arrayList3.addAll(arrayList2);
            u(mVar, arrayList, arrayList2);
        }
    }

    public final void u(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        h hVar = (h) obj;
        int i5 = 0;
        if (hVar instanceof m) {
            m mVar = (m) hVar;
            int size = mVar.f4910y.size();
            while (i5 < size) {
                u((i5 < 0 || i5 >= mVar.f4910y.size()) ? null : mVar.f4910y.get(i5), arrayList, arrayList2);
                i5++;
            }
            return;
        }
        if ((k0.h(hVar.f) && k0.h(null) && k0.h(null)) ? false : true) {
            return;
        }
        ArrayList<View> arrayList3 = hVar.f4882g;
        if (arrayList3.size() != arrayList.size() || !arrayList3.containsAll(arrayList)) {
            return;
        }
        int size2 = arrayList2 == null ? 0 : arrayList2.size();
        while (i5 < size2) {
            hVar.b(arrayList2.get(i5));
            i5++;
        }
        int size3 = arrayList.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                return;
            } else {
                hVar.w(arrayList.get(size3));
            }
        }
    }
}
