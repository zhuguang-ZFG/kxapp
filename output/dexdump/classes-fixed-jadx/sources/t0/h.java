package t0;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.graphics.Path;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowId;
import android.widget.ListView;
import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public abstract class h implements Cloneable {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int[] f4875v = {2, 1, 3, 4};

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final a f4876w = new a();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final ThreadLocal<n.b<Animator, b>> f4877x = new ThreadLocal<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public u.a f4883h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public u.a f4884i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ArrayList<o> f4887l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ArrayList<o> f4888m;
    public c t;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4878a = getClass().getName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f4879c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f4880d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TimeInterpolator f4881e = null;
    public final ArrayList<Integer> f = new ArrayList<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList<View> f4882g = new ArrayList<>();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public m f4885j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int[] f4886k = f4875v;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ArrayList<Animator> f4889n = new ArrayList<>();
    public int o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f4890p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f4891q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ArrayList<d> f4892r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ArrayList<Animator> f4893s = new ArrayList<>();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public d2.w f4894u = f4876w;

    public static class a extends d2.w {
        @Override // d2.w
        public final Path f(float f, float f5, float f6, float f7) {
            Path path = new Path();
            path.moveTo(f, f5);
            path.lineTo(f6, f7);
            return path;
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final View f4895a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f4896b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final o f4897c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final a0 f4898d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final h f4899e;

        public b(View view, String str, h hVar, z zVar, o oVar) {
            this.f4895a = view;
            this.f4896b = str;
            this.f4897c = oVar;
            this.f4898d = zVar;
            this.f4899e = hVar;
        }
    }

    public static abstract class c {
    }

    public interface d {
        void a();

        void b();

        void c();

        void d();

        void e(h hVar);
    }

    public h() {
        int i5 = 1;
        this.f4883h = new u.a(i5);
        this.f4884i = new u.a(i5);
    }

    public static n.b<Animator, b> o() {
        ThreadLocal<n.b<Animator, b>> threadLocal = f4877x;
        n.b<Animator, b> bVar = threadLocal.get();
        if (bVar != null) {
            return bVar;
        }
        n.b<Animator, b> bVar2 = new n.b<>();
        threadLocal.set(bVar2);
        return bVar2;
    }

    public static boolean t(o oVar, o oVar2, String str) {
        Object obj = oVar.f4917a.get(str);
        Object obj2 = oVar2.f4917a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !obj.equals(obj2);
    }

    public void A(c cVar) {
        this.t = cVar;
    }

    public void B(TimeInterpolator timeInterpolator) {
        this.f4881e = timeInterpolator;
    }

    public void C(d2.w wVar) {
        if (wVar == null) {
            wVar = f4876w;
        }
        this.f4894u = wVar;
    }

    public void D() {
    }

    public void E(long j5) {
        this.f4879c = j5;
    }

    public final void F() {
        if (this.o == 0) {
            ArrayList<d> arrayList = this.f4892r;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.f4892r.clone();
                int size = arrayList2.size();
                for (int i5 = 0; i5 < size; i5++) {
                    ((d) arrayList2.get(i5)).a();
                }
            }
            this.f4891q = false;
        }
        this.o++;
    }

    public void a(d dVar) {
        if (this.f4892r == null) {
            this.f4892r = new ArrayList<>();
        }
        this.f4892r.add(dVar);
    }

    public void b(View view) {
        this.f4882g.add(view);
    }

    public abstract void d(o oVar);

    public final void e(View view, boolean z5) {
        if (view == null) {
            return;
        }
        view.getId();
        if (view.getParent() instanceof ViewGroup) {
            o oVar = new o(view);
            if (z5) {
                g(oVar);
            } else {
                d(oVar);
            }
            oVar.f4919c.add(this);
            f(oVar);
            c(z5 ? this.f4883h : this.f4884i, view, oVar);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i5 = 0; i5 < viewGroup.getChildCount(); i5++) {
                e(viewGroup.getChildAt(i5), z5);
            }
        }
    }

    public void f(o oVar) {
    }

    public abstract void g(o oVar);

    public final void h(ViewGroup viewGroup, boolean z5) {
        i(z5);
        ArrayList<Integer> arrayList = this.f;
        int size = arrayList.size();
        ArrayList<View> arrayList2 = this.f4882g;
        if (size <= 0 && arrayList2.size() <= 0) {
            e(viewGroup, z5);
            return;
        }
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            View viewFindViewById = viewGroup.findViewById(arrayList.get(i5).intValue());
            if (viewFindViewById != null) {
                o oVar = new o(viewFindViewById);
                if (z5) {
                    g(oVar);
                } else {
                    d(oVar);
                }
                oVar.f4919c.add(this);
                f(oVar);
                c(z5 ? this.f4883h : this.f4884i, viewFindViewById, oVar);
            }
        }
        for (int i6 = 0; i6 < arrayList2.size(); i6++) {
            View view = arrayList2.get(i6);
            o oVar2 = new o(view);
            if (z5) {
                g(oVar2);
            } else {
                d(oVar2);
            }
            oVar2.f4919c.add(this);
            f(oVar2);
            c(z5 ? this.f4883h : this.f4884i, view, oVar2);
        }
    }

    public final void i(boolean z5) {
        u.a aVar;
        if (z5) {
            ((n.b) this.f4883h.f5016a).clear();
            ((SparseArray) this.f4883h.f5017b).clear();
            aVar = this.f4883h;
        } else {
            ((n.b) this.f4884i.f5016a).clear();
            ((SparseArray) this.f4884i.f5017b).clear();
            aVar = this.f4884i;
        }
        ((n.e) aVar.f5018c).b();
    }

    @Override // 
    /* JADX INFO: renamed from: j */
    public h clone() {
        try {
            h hVar = (h) super.clone();
            hVar.f4893s = new ArrayList<>();
            int i5 = 1;
            hVar.f4883h = new u.a(i5);
            hVar.f4884i = new u.a(i5);
            hVar.f4887l = null;
            hVar.f4888m = null;
            return hVar;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    public Animator k(ViewGroup viewGroup, o oVar, o oVar2) {
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x002d, code lost:
    
        if (r3 < 0) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x002f, code lost:
    
        if (r7 == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0031, code lost:
    
        r6 = r5.f4888m;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0034, code lost:
    
        r6 = r5.f4887l;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x003d, code lost:
    
        return r6.get(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:?, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final o n(View view, boolean z5) {
        m mVar = this.f4885j;
        if (mVar != null) {
            return mVar.n(view, z5);
        }
        ArrayList<o> arrayList = z5 ? this.f4887l : this.f4888m;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size) {
                i5 = -1;
                break;
            }
            o oVar = arrayList.get(i5);
            if (oVar == null) {
                return null;
            }
            if (oVar.f4918b == view) {
                break;
            }
            i5++;
        }
    }

    public String[] p() {
        return null;
    }

    public boolean r(o oVar, o oVar2) {
        if (oVar == null || oVar2 == null) {
            return false;
        }
        String[] strArrP = p();
        if (strArrP == null) {
            Iterator it = oVar.f4917a.keySet().iterator();
            while (it.hasNext()) {
                if (t(oVar, oVar2, (String) it.next())) {
                }
            }
            return false;
        }
        for (String str : strArrP) {
            if (!t(oVar, oVar2, str)) {
            }
        }
        return false;
        return true;
    }

    public final boolean s(View view) {
        int id = view.getId();
        ArrayList<Integer> arrayList = this.f;
        int size = arrayList.size();
        ArrayList<View> arrayList2 = this.f4882g;
        return (size == 0 && arrayList2.size() == 0) || arrayList.contains(Integer.valueOf(id)) || arrayList2.contains(view);
    }

    public final String toString() {
        return G(GcodePreprocessorUtils.EMPTY);
    }

    public void v(d dVar) {
        ArrayList<d> arrayList = this.f4892r;
        if (arrayList == null) {
            return;
        }
        arrayList.remove(dVar);
        if (this.f4892r.size() == 0) {
            this.f4892r = null;
        }
    }

    public void w(View view) {
        this.f4882g.remove(view);
    }

    public void z(long j5) {
        this.f4880d = j5;
    }

    public static void c(u.a aVar, View view, o oVar) {
        ((n.b) aVar.f5016a).put(view, oVar);
        int id = view.getId();
        if (id >= 0) {
            SparseArray sparseArray = (SparseArray) aVar.f5017b;
            if (sparseArray.indexOfKey(id) >= 0) {
                sparseArray.put(id, null);
            } else {
                sparseArray.put(id, view);
            }
        }
        WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
        String transitionName = view.getTransitionName();
        if (transitionName != null) {
            if (((n.b) aVar.f5019d).containsKey(transitionName)) {
                ((n.b) aVar.f5019d).put(transitionName, null);
            } else {
                ((n.b) aVar.f5019d).put(transitionName, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                n.e eVar = (n.e) aVar.f5018c;
                if (eVar.f3900a) {
                    eVar.d();
                }
                if (c.a.l(eVar.f3901c, eVar.f3903e, itemIdAtPosition) < 0) {
                    view.setHasTransientState(true);
                    eVar.f(itemIdAtPosition, view);
                    return;
                }
                View view2 = (View) eVar.e(itemIdAtPosition, null);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                    eVar.f(itemIdAtPosition, null);
                }
            }
        }
    }

    public String G(String str) {
        String str2 = str + getClass().getSimpleName() + "@" + Integer.toHexString(hashCode()) + ": ";
        if (this.f4880d != -1) {
            str2 = str2 + "dur(" + this.f4880d + ") ";
        }
        if (this.f4879c != -1) {
            str2 = str2 + "dly(" + this.f4879c + ") ";
        }
        if (this.f4881e != null) {
            str2 = str2 + "interp(" + this.f4881e + ") ";
        }
        ArrayList<Integer> arrayList = this.f;
        int size = arrayList.size();
        ArrayList<View> arrayList2 = this.f4882g;
        if (size <= 0 && arrayList2.size() <= 0) {
            return str2;
        }
        String strC = p.f.c(str2, "tgts(");
        if (arrayList.size() > 0) {
            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                if (i5 > 0) {
                    strC = p.f.c(strC, ", ");
                }
                strC = strC + arrayList.get(i5);
            }
        }
        if (arrayList2.size() > 0) {
            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                if (i6 > 0) {
                    strC = p.f.c(strC, ", ");
                }
                strC = strC + arrayList2.get(i6);
            }
        }
        return p.f.c(strC, ")");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void l(ViewGroup viewGroup, u.a aVar, u.a aVar2, ArrayList<o> arrayList, ArrayList<o> arrayList2) {
        Animator animatorK;
        View view;
        Animator animator;
        o oVar;
        Animator animator2;
        o oVar2;
        ViewGroup viewGroup2 = viewGroup;
        n.b<Animator, b> bVarO = o();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            o oVar3 = arrayList.get(i5);
            o oVar4 = arrayList2.get(i5);
            if (oVar3 != null && !oVar3.f4919c.contains(this)) {
                oVar3 = null;
            }
            if (oVar4 != null && !oVar4.f4919c.contains(this)) {
                oVar4 = null;
            }
            if (oVar3 != null || oVar4 != null) {
                if ((oVar3 == null || oVar4 == null || r(oVar3, oVar4)) && (animatorK = k(viewGroup2, oVar3, oVar4)) != null) {
                    if (oVar4 != null) {
                        String[] strArrP = p();
                        view = oVar4.f4918b;
                        if (strArrP != null && strArrP.length > 0) {
                            oVar2 = new o(view);
                            o oVar5 = (o) ((n.b) aVar2.f5016a).getOrDefault(view, null);
                            if (oVar5 != null) {
                                int i6 = 0;
                                while (i6 < strArrP.length) {
                                    HashMap map = oVar2.f4917a;
                                    Animator animator3 = animatorK;
                                    String str = strArrP[i6];
                                    map.put(str, oVar5.f4917a.get(str));
                                    i6++;
                                    animatorK = animator3;
                                    strArrP = strArrP;
                                }
                            }
                            Animator animator4 = animatorK;
                            int i7 = bVarO.f3928d;
                            int i8 = 0;
                            while (true) {
                                if (i8 >= i7) {
                                    animator2 = animator4;
                                    break;
                                }
                                b orDefault = bVarO.getOrDefault(bVarO.h(i8), null);
                                if (orDefault.f4897c != null && orDefault.f4895a == view && orDefault.f4896b.equals(this.f4878a) && orDefault.f4897c.equals(oVar2)) {
                                    animator2 = null;
                                    break;
                                }
                                i8++;
                            }
                        } else {
                            animator2 = animatorK;
                            oVar2 = null;
                        }
                        animator = animator2;
                        oVar = oVar2;
                    } else {
                        view = oVar3.f4918b;
                        animator = animatorK;
                        oVar = null;
                    }
                    if (animator != null) {
                        String str2 = this.f4878a;
                        t tVar = q.f4921a;
                        bVarO.put(animator, new b(view, str2, this, new z(viewGroup2), oVar));
                        this.f4893s.add(animator);
                    }
                }
            }
            i5++;
            viewGroup2 = viewGroup;
        }
        if (sparseIntArray.size() != 0) {
            for (int i9 = 0; i9 < sparseIntArray.size(); i9++) {
                Animator animator5 = this.f4893s.get(sparseIntArray.keyAt(i9));
                animator5.setStartDelay(animator5.getStartDelay() + (((long) sparseIntArray.valueAt(i9)) - Long.MAX_VALUE));
            }
        }
    }

    public final void m() {
        int i5 = this.o - 1;
        this.o = i5;
        if (i5 != 0) {
            return;
        }
        ArrayList<d> arrayList = this.f4892r;
        if (arrayList != null && arrayList.size() > 0) {
            ArrayList arrayList2 = (ArrayList) this.f4892r.clone();
            int size = arrayList2.size();
            for (int i6 = 0; i6 < size; i6++) {
                ((d) arrayList2.get(i6)).e(this);
            }
        }
        int i7 = 0;
        while (true) {
            n.e eVar = (n.e) this.f4883h.f5018c;
            if (eVar.f3900a) {
                eVar.d();
            }
            if (i7 >= eVar.f3903e) {
                break;
            }
            View view = (View) ((n.e) this.f4883h.f5018c).g(i7);
            if (view != null) {
                WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
                view.setHasTransientState(false);
            }
            i7++;
        }
        int i8 = 0;
        while (true) {
            n.e eVar2 = (n.e) this.f4884i.f5018c;
            if (eVar2.f3900a) {
                eVar2.d();
            }
            if (i8 >= eVar2.f3903e) {
                this.f4891q = true;
                return;
            }
            View view2 = (View) ((n.e) this.f4884i.f5018c).g(i8);
            if (view2 != null) {
                WeakHashMap<View, g0.v> weakHashMap2 = g0.p.f3208a;
                view2.setHasTransientState(false);
            }
            i8++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final o q(View view, boolean z5) {
        m mVar = this.f4885j;
        if (mVar != null) {
            return mVar.q(view, z5);
        }
        return (o) ((n.b) (z5 ? this.f4883h : this.f4884i).f5016a).getOrDefault(view, null);
    }

    public void u(View view) {
        int i5;
        if (this.f4891q) {
            return;
        }
        n.b<Animator, b> bVarO = o();
        int i6 = bVarO.f3928d;
        t tVar = q.f4921a;
        WindowId windowId = view.getWindowId();
        int i7 = i6 - 1;
        while (true) {
            i5 = 0;
            if (i7 < 0) {
                break;
            }
            b bVarJ = bVarO.j(i7);
            if (bVarJ.f4895a != null) {
                a0 a0Var = bVarJ.f4898d;
                if ((a0Var instanceof z) && ((z) a0Var).f4943a.equals(windowId)) {
                    i5 = 1;
                }
                if (i5 != 0) {
                    bVarO.h(i7).pause();
                }
            }
            i7--;
        }
        ArrayList<d> arrayList = this.f4892r;
        if (arrayList != null && arrayList.size() > 0) {
            ArrayList arrayList2 = (ArrayList) this.f4892r.clone();
            int size = arrayList2.size();
            while (i5 < size) {
                ((d) arrayList2.get(i5)).b();
                i5++;
            }
        }
        this.f4890p = true;
    }

    public void x(ViewGroup viewGroup) {
        if (this.f4890p) {
            if (!this.f4891q) {
                n.b<Animator, b> bVarO = o();
                int i5 = bVarO.f3928d;
                t tVar = q.f4921a;
                WindowId windowId = viewGroup.getWindowId();
                for (int i6 = i5 - 1; i6 >= 0; i6--) {
                    b bVarJ = bVarO.j(i6);
                    if (bVarJ.f4895a != null) {
                        a0 a0Var = bVarJ.f4898d;
                        if ((a0Var instanceof z) && ((z) a0Var).f4943a.equals(windowId)) {
                            bVarO.h(i6).resume();
                        }
                    }
                }
                ArrayList<d> arrayList = this.f4892r;
                if (arrayList != null && arrayList.size() > 0) {
                    ArrayList arrayList2 = (ArrayList) this.f4892r.clone();
                    int size = arrayList2.size();
                    for (int i7 = 0; i7 < size; i7++) {
                        ((d) arrayList2.get(i7)).c();
                    }
                }
            }
            this.f4890p = false;
        }
    }

    public void y() {
        F();
        n.b<Animator, b> bVarO = o();
        for (Animator animator : this.f4893s) {
            if (bVarO.containsKey(animator)) {
                F();
                if (animator != null) {
                    animator.addListener(new i(this, bVarO));
                    long j5 = this.f4880d;
                    if (j5 >= 0) {
                        animator.setDuration(j5);
                    }
                    long j6 = this.f4879c;
                    if (j6 >= 0) {
                        animator.setStartDelay(animator.getStartDelay() + j6);
                    }
                    TimeInterpolator timeInterpolator = this.f4881e;
                    if (timeInterpolator != null) {
                        animator.setInterpolator(timeInterpolator);
                    }
                    animator.addListener(new j(this));
                    animator.start();
                }
            }
        }
        this.f4893s.clear();
        m();
    }
}
