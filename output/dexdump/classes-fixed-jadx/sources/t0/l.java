package t0;

import android.animation.Animator;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowId;
import com.kvenjoy.kdraw.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import t0.h;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t0.a f4903a = new t0.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ThreadLocal<WeakReference<n.b<ViewGroup, ArrayList<h>>>> f4904b = new ThreadLocal<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ArrayList<ViewGroup> f4905c = new ArrayList<>();

    public static class a implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final h f4906a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ViewGroup f4907c;

        /* JADX INFO: renamed from: t0.l$a$a, reason: collision with other inner class name */
        public class C0070a extends k {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ n.b f4908a;

            public C0070a(n.b bVar) {
                this.f4908a = bVar;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // t0.h.d
            public final void e(h hVar) {
                ((ArrayList) this.f4908a.getOrDefault(a.this.f4907c, null)).remove(hVar);
                hVar.v(this);
            }
        }

        public a(ViewGroup viewGroup, h hVar) {
            this.f4906a = hVar;
            this.f4907c = viewGroup;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:105:0x0215  */
        /* JADX WARN: Removed duplicated region for block: B:111:0x0241  */
        /* JADX WARN: Removed duplicated region for block: B:143:0x02b0  */
        /* JADX WARN: Removed duplicated region for block: B:148:0x01ee A[EDGE_INSN: B:148:0x01ee->B:95:0x01ee BREAK  A[LOOP:1: B:19:0x0087->B:94:0x01e4], SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:14:0x004e  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x008c  */
        /* JADX WARN: Removed duplicated region for block: B:98:0x01f4  */
        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final boolean onPreDraw() {
            ArrayList arrayList;
            h hVar;
            n.b bVar;
            n.b bVar2;
            int i5;
            int[] iArr;
            int i6;
            int i7;
            int i8;
            h.b orDefault;
            View view;
            h hVar2;
            o oVar;
            View view2;
            View view3;
            h hVar3;
            ViewGroup viewGroup = this.f4907c;
            viewGroup.getViewTreeObserver().removeOnPreDrawListener(this);
            viewGroup.removeOnAttachStateChangeListener(this);
            int i9 = 1;
            if (!l.f4905c.remove(viewGroup)) {
                return true;
            }
            n.b<ViewGroup, ArrayList<h>> bVarB = l.b();
            Long l5 = null;
            ArrayList<h> orDefault2 = bVarB.getOrDefault(viewGroup, null);
            if (orDefault2 != null) {
                arrayList = orDefault2.size() > 0 ? new ArrayList(orDefault2) : null;
                hVar = this.f4906a;
                orDefault2.add(hVar);
                hVar.a(new C0070a(bVarB));
                hVar.h(viewGroup, false);
                if (arrayList != null) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((h) it.next()).x(viewGroup);
                    }
                }
                hVar.f4887l = new ArrayList<>();
                hVar.f4888m = new ArrayList<>();
                u.a aVar = hVar.f4883h;
                u.a aVar2 = hVar.f4884i;
                bVar = new n.b((n.b) aVar.f5016a);
                bVar2 = new n.b((n.b) aVar2.f5016a);
                i5 = 0;
                while (true) {
                    iArr = hVar.f4886k;
                    if (i5 < iArr.length) {
                        break;
                    }
                    int i10 = iArr[i5];
                    if (i10 == i9) {
                        hVar2 = hVar;
                        int i11 = bVar.f3928d;
                        while (true) {
                            i11--;
                            if (i11 >= 0) {
                                View view4 = (View) bVar.h(i11);
                                if (view4 != null && hVar2.s(view4) && (oVar = (o) bVar2.remove(view4)) != null && hVar2.s(oVar.f4918b)) {
                                    hVar2.f4887l.add((o) bVar.i(i11));
                                    hVar2.f4888m.add(oVar);
                                }
                            }
                        }
                    } else if (i10 == 2) {
                        hVar2 = hVar;
                        n.b bVar3 = (n.b) aVar.f5019d;
                        n.b bVar4 = (n.b) aVar2.f5019d;
                        int i12 = bVar3.f3928d;
                        for (int i13 = 0; i13 < i12; i13++) {
                            View view5 = (View) bVar3.j(i13);
                            if (view5 != null && hVar2.s(view5) && (view2 = (View) bVar4.getOrDefault(bVar3.h(i13), null)) != null && hVar2.s(view2)) {
                                o oVar2 = (o) bVar.getOrDefault(view5, null);
                                o oVar3 = (o) bVar2.getOrDefault(view2, null);
                                if (oVar2 != null && oVar3 != null) {
                                    hVar2.f4887l.add(oVar2);
                                    hVar2.f4888m.add(oVar3);
                                    bVar.remove(view5);
                                    bVar2.remove(view2);
                                }
                            }
                        }
                    } else if (i10 != 3) {
                        if (i10 == 4) {
                            n.e eVar = (n.e) aVar.f5018c;
                            n.e eVar2 = (n.e) aVar2.f5018c;
                            if (eVar.f3900a) {
                                eVar.d();
                            }
                            int i14 = eVar.f3903e;
                            int i15 = 0;
                            while (i15 < i14) {
                                View view6 = (View) eVar.g(i15);
                                if (view6 == null || !hVar.s(view6)) {
                                    hVar3 = hVar;
                                } else {
                                    if (eVar.f3900a) {
                                        eVar.d();
                                    }
                                    View view7 = (View) eVar2.e(eVar.f3901c[i15], l5);
                                    hVar3 = hVar;
                                    if (view7 != null && hVar3.s(view7)) {
                                        o oVar4 = (o) bVar.getOrDefault(view6, l5);
                                        o oVar5 = (o) bVar2.getOrDefault(view7, l5);
                                        if (oVar4 != null && oVar5 != null) {
                                            hVar3.f4887l.add(oVar4);
                                            hVar3.f4888m.add(oVar5);
                                            bVar.remove(view6);
                                            bVar2.remove(view7);
                                        }
                                    }
                                }
                                i15++;
                                hVar = hVar3;
                                l5 = null;
                            }
                        }
                        hVar2 = hVar;
                    } else {
                        hVar2 = hVar;
                        SparseArray sparseArray = (SparseArray) aVar.f5017b;
                        SparseArray sparseArray2 = (SparseArray) aVar2.f5017b;
                        int size = sparseArray.size();
                        for (int i16 = 0; i16 < size; i16++) {
                            View view8 = (View) sparseArray.valueAt(i16);
                            if (view8 != null && hVar2.s(view8) && (view3 = (View) sparseArray2.get(sparseArray.keyAt(i16))) != null && hVar2.s(view3)) {
                                o oVar6 = (o) bVar.getOrDefault(view8, null);
                                o oVar7 = (o) bVar2.getOrDefault(view3, null);
                                if (oVar6 != null && oVar7 != null) {
                                    hVar2.f4887l.add(oVar6);
                                    hVar2.f4888m.add(oVar7);
                                    bVar.remove(view8);
                                    bVar2.remove(view3);
                                }
                            }
                        }
                    }
                    i5++;
                    hVar = hVar2;
                    l5 = null;
                    i9 = 1;
                }
                h hVar4 = hVar;
                for (i6 = 0; i6 < bVar.f3928d; i6++) {
                    o oVar8 = (o) bVar.j(i6);
                    if (hVar4.s(oVar8.f4918b)) {
                        hVar4.f4887l.add(oVar8);
                        hVar4.f4888m.add(null);
                    }
                }
                for (i7 = 0; i7 < bVar2.f3928d; i7++) {
                    o oVar9 = (o) bVar2.j(i7);
                    if (hVar4.s(oVar9.f4918b)) {
                        hVar4.f4888m.add(oVar9);
                        hVar4.f4887l.add(null);
                    }
                }
                n.b<Animator, h.b> bVarO = h.o();
                int i17 = bVarO.f3928d;
                t tVar = q.f4921a;
                WindowId windowId = viewGroup.getWindowId();
                for (i8 = i17 - 1; i8 >= 0; i8--) {
                    Animator animatorH = bVarO.h(i8);
                    if (animatorH != null && (orDefault = bVarO.getOrDefault(animatorH, null)) != null && (view = orDefault.f4895a) != null) {
                        a0 a0Var = orDefault.f4898d;
                        if ((a0Var instanceof z) && ((z) a0Var).f4943a.equals(windowId)) {
                            o oVarQ = hVar4.q(view, true);
                            o oVarN = hVar4.n(view, true);
                            if (oVarQ == null && oVarN == null) {
                                oVarN = (o) ((n.b) hVar4.f4884i.f5016a).getOrDefault(view, null);
                            }
                            if (!(oVarQ == null && oVarN == null) && orDefault.f4899e.r(orDefault.f4897c, oVarN)) {
                                if (animatorH.isRunning() || animatorH.isStarted()) {
                                    animatorH.cancel();
                                } else {
                                    bVarO.remove(animatorH);
                                }
                            }
                        }
                    }
                }
                hVar4.l(viewGroup, hVar4.f4883h, hVar4.f4884i, hVar4.f4887l, hVar4.f4888m);
                hVar4.y();
                return true;
            }
            orDefault2 = new ArrayList<>();
            bVarB.put(viewGroup, orDefault2);
            hVar = this.f4906a;
            orDefault2.add(hVar);
            hVar.a(new C0070a(bVarB));
            hVar.h(viewGroup, false);
            if (arrayList != null) {
            }
            hVar.f4887l = new ArrayList<>();
            hVar.f4888m = new ArrayList<>();
            u.a aVar3 = hVar.f4883h;
            u.a aVar22 = hVar.f4884i;
            bVar = new n.b((n.b) aVar3.f5016a);
            bVar2 = new n.b((n.b) aVar22.f5016a);
            i5 = 0;
            while (true) {
                iArr = hVar.f4886k;
                if (i5 < iArr.length) {
                }
                i5++;
                hVar = hVar2;
                l5 = null;
                i9 = 1;
            }
            h hVar42 = hVar;
            while (i6 < bVar.f3928d) {
            }
            while (i7 < bVar2.f3928d) {
            }
            n.b<Animator, h.b> bVarO2 = h.o();
            int i172 = bVarO2.f3928d;
            t tVar2 = q.f4921a;
            WindowId windowId2 = viewGroup.getWindowId();
            while (i8 >= 0) {
            }
            hVar42.l(viewGroup, hVar42.f4883h, hVar42.f4884i, hVar42.f4887l, hVar42.f4888m);
            hVar42.y();
            return true;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            ViewGroup viewGroup = this.f4907c;
            viewGroup.getViewTreeObserver().removeOnPreDrawListener(this);
            viewGroup.removeOnAttachStateChangeListener(this);
            l.f4905c.remove(viewGroup);
            ArrayList<h> orDefault = l.b().getOrDefault(viewGroup, null);
            if (orDefault != null && orDefault.size() > 0) {
                Iterator<h> it = orDefault.iterator();
                while (it.hasNext()) {
                    it.next().x(viewGroup);
                }
            }
            this.f4906a.i(true);
        }
    }

    public static n.b<ViewGroup, ArrayList<h>> b() {
        n.b<ViewGroup, ArrayList<h>> bVar;
        ThreadLocal<WeakReference<n.b<ViewGroup, ArrayList<h>>>> threadLocal = f4904b;
        WeakReference<n.b<ViewGroup, ArrayList<h>>> weakReference = threadLocal.get();
        if (weakReference != null && (bVar = weakReference.get()) != null) {
            return bVar;
        }
        n.b<ViewGroup, ArrayList<h>> bVar2 = new n.b<>();
        threadLocal.set(new WeakReference<>(bVar2));
        return bVar2;
    }

    public static void a(ViewGroup viewGroup, h hVar) {
        ArrayList<ViewGroup> arrayList = f4905c;
        if (arrayList.contains(viewGroup)) {
            return;
        }
        WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
        if (viewGroup.isLaidOut()) {
            arrayList.add(viewGroup);
            if (hVar == null) {
                hVar = f4903a;
            }
            h hVarClone = hVar.clone();
            ArrayList<h> orDefault = b().getOrDefault(viewGroup, null);
            if (orDefault != null && orDefault.size() > 0) {
                Iterator<h> it = orDefault.iterator();
                while (it.hasNext()) {
                    it.next().u(viewGroup);
                }
            }
            if (hVarClone != null) {
                hVarClone.h(viewGroup, true);
            }
            if (((g) viewGroup.getTag(R.id.transition_current_scene)) != null) {
                throw null;
            }
            viewGroup.setTag(R.id.transition_current_scene, null);
            if (hVarClone != null) {
                a aVar = new a(viewGroup, hVarClone);
                viewGroup.addOnAttachStateChangeListener(aVar);
                viewGroup.getViewTreeObserver().addOnPreDrawListener(aVar);
            }
        }
    }
}
