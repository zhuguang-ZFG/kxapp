package androidx.fragment.app;

import android.animation.Animator;
import android.content.Context;
import android.graphics.Rect;
import android.transition.Transition;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.fragment.app.o;
import androidx.fragment.app.p0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.WeakHashMap;
import n.g;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class l extends p0 {

    public static class a extends b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f1330c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f1331d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public o.a f1332e;

        public a(p0.b bVar, c0.a aVar, boolean z5) {
            super(bVar, aVar);
            this.f1331d = false;
            this.f1330c = z5;
        }

        public final o.a c(Context context) {
            if (this.f1331d) {
                return this.f1332e;
            }
            p0.b bVar = this.f1333a;
            o.a aVarA = o.a(context, bVar.f1369c, bVar.f1367a == 2, this.f1330c);
            this.f1332e = aVarA;
            this.f1331d = true;
            return aVarA;
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p0.b f1333a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final c0.a f1334b;

        public b(p0.b bVar, c0.a aVar) {
            this.f1333a = bVar;
            this.f1334b = aVar;
        }

        public final void a() {
            p0.b bVar = this.f1333a;
            HashSet<c0.a> hashSet = bVar.f1371e;
            if (hashSet.remove(this.f1334b) && hashSet.isEmpty()) {
                bVar.b();
            }
        }

        public final boolean b() {
            p0.b bVar = this.f1333a;
            int iD = androidx.activity.b.d(bVar.f1369c.mView);
            int i5 = bVar.f1367a;
            return iD == i5 || !(iD == 2 || i5 == 2);
        }
    }

    public static class c extends b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Object f1335c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f1336d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Object f1337e;

        public final k0 c(Object obj) {
            if (obj == null) {
                return null;
            }
            h0 h0Var = f0.f1302a;
            if (h0Var != null && (obj instanceof Transition)) {
                return h0Var;
            }
            k0 k0Var = f0.f1303b;
            if (k0Var != null && k0Var.e(obj)) {
                return k0Var;
            }
            throw new IllegalArgumentException("Transition " + obj + " for fragment " + this.f1333a.f1369c + " is not a valid framework Transition or AndroidX Transition");
        }

        public c(p0.b bVar, c0.a aVar, boolean z5, boolean z6) {
            Object exitTransition;
            boolean allowEnterTransitionOverlap;
            Object sharedElementEnterTransition;
            Object enterTransition;
            super(bVar, aVar);
            int i5 = bVar.f1367a;
            Fragment fragment = bVar.f1369c;
            if (i5 == 2) {
                if (z5) {
                    enterTransition = fragment.getReenterTransition();
                } else {
                    enterTransition = fragment.getEnterTransition();
                }
                this.f1335c = enterTransition;
                if (z5) {
                    allowEnterTransitionOverlap = fragment.getAllowReturnTransitionOverlap();
                } else {
                    allowEnterTransitionOverlap = fragment.getAllowEnterTransitionOverlap();
                }
            } else {
                if (z5) {
                    exitTransition = fragment.getReturnTransition();
                } else {
                    exitTransition = fragment.getExitTransition();
                }
                this.f1335c = exitTransition;
                allowEnterTransitionOverlap = true;
            }
            this.f1336d = allowEnterTransitionOverlap;
            if (z6) {
                if (z5) {
                    sharedElementEnterTransition = fragment.getSharedElementReturnTransition();
                } else {
                    sharedElementEnterTransition = fragment.getSharedElementEnterTransition();
                }
            } else {
                sharedElementEnterTransition = null;
            }
            this.f1337e = sharedElementEnterTransition;
        }
    }

    public l(ViewGroup viewGroup) {
        super(viewGroup);
    }

    public static void j(ArrayList arrayList, View view) {
        if (!(view instanceof ViewGroup)) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(view);
            return;
        }
        if (!arrayList.contains(view)) {
            WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
            if (view.getTransitionName() != null) {
                arrayList.add(view);
            }
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = viewGroup.getChildAt(i5);
            if (childAt.getVisibility() == 0) {
                j(arrayList, childAt);
            }
        }
    }

    public static void k(n.b bVar, View view) {
        WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
        String transitionName = view.getTransitionName();
        if (transitionName != null) {
            bVar.put(transitionName, view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = viewGroup.getChildAt(i5);
                if (childAt.getVisibility() == 0) {
                    k(bVar, childAt);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0400  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x040b  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0419  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x041f  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x04ec  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0589  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x060c A[LOOP:6: B:230:0x0606->B:232:0x060c, LOOP_END] */
    @Override // androidx.fragment.app.p0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(ArrayList arrayList, boolean z5) {
        ArrayList<a> arrayList2;
        ArrayList arrayList3;
        HashMap map;
        String str;
        String str2;
        Object obj;
        View view;
        HashMap map2;
        ArrayList arrayList4;
        View view2;
        ArrayList arrayList5;
        n.b bVar;
        k0 k0Var;
        HashMap map3;
        Object obj2;
        Object obj3;
        View view3;
        View view4;
        StringBuilder sb;
        String str3;
        o.a aVarC;
        ArrayList arrayList6;
        Iterator it;
        Iterator it2 = arrayList.iterator();
        p0.b bVar2 = null;
        p0.b bVar3 = null;
        while (it2.hasNext()) {
            p0.b bVar4 = (p0.b) it2.next();
            int iD = androidx.activity.b.d(bVar4.f1369c.mView);
            int iD2 = p.f.d(bVar4.f1367a);
            if (iD2 != 0) {
                if (iD2 != 1) {
                    if (iD2 == 2 || iD2 == 3) {
                    }
                } else if (iD != 2) {
                    bVar3 = bVar4;
                }
            }
            if (iD == 2 && bVar2 == null) {
                bVar2 = bVar4;
            }
        }
        ArrayList arrayList7 = new ArrayList();
        ArrayList<c> arrayList8 = new ArrayList();
        ArrayList arrayList9 = new ArrayList(arrayList);
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            p0.b bVar5 = (p0.b) it3.next();
            c0.a aVar = new c0.a();
            bVar5.d();
            bVar5.f1371e.add(aVar);
            arrayList7.add(new a(bVar5, aVar, z5));
            c0.a aVar2 = new c0.a();
            bVar5.d();
            bVar5.f1371e.add(aVar2);
            arrayList8.add(new c(bVar5, aVar2, z5, !z5 ? bVar5 != bVar3 : bVar5 != bVar2));
            bVar5.f1370d.add(new androidx.fragment.app.c(this, arrayList9, bVar5));
        }
        HashMap map4 = new HashMap();
        Iterator it4 = arrayList8.iterator();
        k0 k0Var2 = null;
        while (it4.hasNext()) {
            c cVar = (c) it4.next();
            if (cVar.b()) {
                it = it4;
            } else {
                Object obj4 = cVar.f1335c;
                k0 k0VarC = cVar.c(obj4);
                Object obj5 = cVar.f1337e;
                k0 k0VarC2 = cVar.c(obj5);
                it = it4;
                p0.b bVar6 = cVar.f1333a;
                if (k0VarC != null && k0VarC2 != null && k0VarC != k0VarC2) {
                    throw new IllegalArgumentException("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + bVar6.f1369c + " returned Transition " + obj4 + " which uses a different Transition  type than its shared element transition " + obj5);
                }
                if (k0VarC == null) {
                    k0VarC = k0VarC2;
                }
                if (k0Var2 == null) {
                    k0Var2 = k0VarC;
                } else if (k0VarC != null && k0Var2 != k0VarC) {
                    throw new IllegalArgumentException("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + bVar6.f1369c + " returned Transition " + obj4 + " which uses a different Transition  type than other Fragments.");
                }
            }
            it4 = it;
        }
        ViewGroup viewGroup = this.f1361a;
        if (k0Var2 != null) {
            View view5 = new View(viewGroup.getContext());
            Rect rect = new Rect();
            ArrayList<View> arrayList10 = new ArrayList<>();
            ArrayList<View> arrayList11 = new ArrayList<>();
            n.b bVar7 = new n.b();
            Iterator it5 = arrayList8.iterator();
            arrayList2 = arrayList7;
            p0.b bVar8 = bVar3;
            String str4 = "FragmentManager";
            Object obj6 = null;
            View view6 = null;
            boolean z6 = false;
            p0.b bVar9 = bVar2;
            while (it5.hasNext()) {
                ArrayList arrayList12 = arrayList9;
                Object obj7 = ((c) it5.next()).f1337e;
                if (!(obj7 != null) || bVar9 == null || bVar8 == null) {
                    arrayList5 = arrayList8;
                    bVar = bVar7;
                    k0Var = k0Var2;
                    map3 = map4;
                } else {
                    Object objT = k0Var2.t(k0Var2.f(obj7));
                    Fragment fragment = bVar8.f1369c;
                    ArrayList<String> sharedElementSourceNames = fragment.getSharedElementSourceNames();
                    Fragment fragment2 = bVar9.f1369c;
                    arrayList5 = arrayList8;
                    ArrayList<String> sharedElementSourceNames2 = fragment2.getSharedElementSourceNames();
                    HashMap map5 = map4;
                    ArrayList<String> sharedElementTargetNames = fragment2.getSharedElementTargetNames();
                    View view7 = view5;
                    Rect rect2 = rect;
                    int i5 = 0;
                    while (true) {
                        obj2 = objT;
                        if (i5 >= sharedElementTargetNames.size()) {
                            break;
                        }
                        int iIndexOf = sharedElementSourceNames.indexOf(sharedElementTargetNames.get(i5));
                        if (iIndexOf != -1) {
                            sharedElementSourceNames.set(iIndexOf, sharedElementSourceNames2.get(i5));
                        }
                        i5++;
                        objT = obj2;
                    }
                    ArrayList<String> sharedElementTargetNames2 = fragment.getSharedElementTargetNames();
                    if (z5) {
                        fragment2.getEnterTransitionCallback();
                        fragment.getExitTransitionCallback();
                    } else {
                        fragment2.getExitTransitionCallback();
                        fragment.getEnterTransitionCallback();
                    }
                    int size = sharedElementSourceNames.size();
                    for (int i6 = 0; i6 < size; i6++) {
                        bVar7.put(sharedElementSourceNames.get(i6), sharedElementTargetNames2.get(i6));
                    }
                    n.b bVar10 = new n.b();
                    k(bVar10, fragment2.mView);
                    n.g.k(bVar10, sharedElementSourceNames);
                    n.g.k(bVar7, bVar10.keySet());
                    n.b bVar11 = new n.b();
                    k(bVar11, fragment.mView);
                    n.g.k(bVar11, sharedElementTargetNames2);
                    n.g.k(bVar11, bVar7.values());
                    h0 h0Var = f0.f1302a;
                    int i7 = bVar7.f3928d;
                    while (true) {
                        i7--;
                        if (i7 < 0) {
                            break;
                        } else if (!bVar11.containsKey((String) bVar7.j(i7))) {
                            bVar7.i(i7);
                        }
                    }
                    l(bVar10, bVar7.keySet());
                    l(bVar11, bVar7.values());
                    if (bVar7.isEmpty()) {
                        arrayList10.clear();
                        arrayList11.clear();
                        bVar9 = bVar2;
                        bVar8 = bVar3;
                        bVar = bVar7;
                        k0Var = k0Var2;
                        map3 = map5;
                        view5 = view7;
                        rect = rect2;
                        obj6 = null;
                    } else {
                        f0.a(fragment, fragment2, z5);
                        g0.n.a(viewGroup, new h(bVar3, bVar2, z5, bVar11));
                        Iterator it6 = ((g.e) bVar10.values()).iterator();
                        while (true) {
                            g.a aVar3 = (g.a) it6;
                            if (!aVar3.hasNext()) {
                                break;
                            } else {
                                j(arrayList10, (View) aVar3.next());
                            }
                        }
                        if (sharedElementSourceNames.isEmpty()) {
                            obj3 = obj2;
                            view3 = view6;
                        } else {
                            view3 = (View) bVar10.getOrDefault(sharedElementSourceNames.get(0), null);
                            obj3 = obj2;
                            k0Var2.n(view3, obj3);
                        }
                        Iterator it7 = ((g.e) bVar11.values()).iterator();
                        while (true) {
                            g.a aVar4 = (g.a) it7;
                            if (!aVar4.hasNext()) {
                                break;
                            } else {
                                j(arrayList11, (View) aVar4.next());
                            }
                        }
                        if (sharedElementTargetNames2.isEmpty() || (view4 = (View) bVar11.getOrDefault(sharedElementTargetNames2.get(0), null)) == null) {
                            rect = rect2;
                            view5 = view7;
                        } else {
                            rect = rect2;
                            g0.n.a(viewGroup, new i(k0Var2, view4, rect));
                            view5 = view7;
                            z6 = true;
                        }
                        k0Var2.r(obj3, view5, arrayList10);
                        bVar = bVar7;
                        k0Var = k0Var2;
                        k0Var2.m(obj3, null, null, null, null, obj3, arrayList11);
                        Boolean bool = Boolean.TRUE;
                        map3 = map5;
                        map3.put(bVar2, bool);
                        map3.put(bVar3, bool);
                        view6 = view3;
                        obj6 = obj3;
                        bVar9 = bVar2;
                        bVar8 = bVar3;
                    }
                }
                bVar7 = bVar;
                map4 = map3;
                arrayList8 = arrayList5;
                k0Var2 = k0Var;
                arrayList9 = arrayList12;
            }
            ArrayList<c> arrayList13 = arrayList8;
            arrayList3 = arrayList9;
            n.b bVar12 = bVar7;
            k0 k0Var3 = k0Var2;
            HashMap map6 = map4;
            ArrayList arrayList14 = new ArrayList();
            Iterator it8 = arrayList13.iterator();
            p0.b bVar13 = bVar8;
            Object objJ = null;
            Object objJ2 = null;
            while (it8.hasNext()) {
                Iterator it9 = it8;
                c cVar2 = (c) it8.next();
                boolean zB = cVar2.b();
                n.b bVar14 = bVar12;
                p0.b bVar15 = cVar2.f1333a;
                p0.b bVar16 = bVar3;
                if (zB) {
                    map6.put(bVar15, Boolean.FALSE);
                    cVar2.a();
                    obj = obj6;
                    view = view5;
                    map2 = map6;
                    view2 = view6;
                } else {
                    Object objF = k0Var3.f(cVar2.f1335c);
                    boolean z7 = obj6 != null && (bVar15 == bVar9 || bVar15 == bVar13);
                    if (objF == null) {
                        if (!z7) {
                            map6.put(bVar15, Boolean.FALSE);
                            cVar2.a();
                        }
                        obj = obj6;
                        view = view5;
                        map2 = map6;
                        view2 = view6;
                    } else {
                        obj = obj6;
                        ArrayList<View> arrayList15 = new ArrayList<>();
                        HashMap map7 = map6;
                        j(arrayList15, bVar15.f1369c.mView);
                        if (z7) {
                            if (bVar15 == bVar9) {
                                arrayList15.removeAll(arrayList10);
                            } else {
                                arrayList15.removeAll(arrayList11);
                            }
                        }
                        if (arrayList15.isEmpty()) {
                            k0Var3.a(view5, objF);
                            view = view5;
                            map2 = map7;
                        } else {
                            k0Var3.b(objF, arrayList15);
                            view = view5;
                            map2 = map7;
                            k0Var3.m(objF, objF, arrayList15, null, null, null, null);
                            if (bVar15.f1367a == 3) {
                                arrayList4 = arrayList3;
                                arrayList4.remove(bVar15);
                                k0Var3.l(objF, bVar15.f1369c.mView, arrayList15);
                                g0.n.a(viewGroup, new j(arrayList15));
                            }
                            arrayList3 = arrayList4;
                            if (bVar15.f1367a != 2) {
                                arrayList14.addAll(arrayList15);
                                if (z6) {
                                    k0Var3.o(objF, rect);
                                }
                                view2 = view6;
                            } else {
                                view2 = view6;
                                k0Var3.n(view2, objF);
                            }
                            map2.put(bVar15, Boolean.TRUE);
                            if (cVar2.f1336d) {
                                objJ = k0Var3.j(objJ, objF, null);
                            } else {
                                objJ2 = k0Var3.j(objJ2, objF, null);
                            }
                        }
                        arrayList4 = arrayList3;
                        arrayList3 = arrayList4;
                        if (bVar15.f1367a != 2) {
                        }
                        map2.put(bVar15, Boolean.TRUE);
                        if (cVar2.f1336d) {
                        }
                    }
                    bVar13 = bVar16;
                }
                it8 = it9;
                view6 = view2;
                map6 = map2;
                bVar12 = bVar14;
                bVar3 = bVar16;
                obj6 = obj;
                view5 = view;
            }
            p0.b bVar17 = bVar3;
            n.b bVar18 = bVar12;
            map = map6;
            Object obj8 = obj6;
            Object objI = k0Var3.i(objJ2, objJ, obj8);
            for (c cVar3 : arrayList13) {
                if (!cVar3.b()) {
                    p0.b bVar19 = cVar3.f1333a;
                    p0.b bVar20 = bVar17;
                    boolean z8 = obj8 != null && (bVar19 == bVar9 || bVar19 == bVar20);
                    if (cVar3.f1335c != null || z8) {
                        WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
                        if (viewGroup.isLaidOut()) {
                            str2 = str4;
                            Fragment fragment3 = bVar19.f1369c;
                            k0Var3.p(objI, new k(cVar3));
                        } else {
                            if (w.G(2)) {
                                str2 = str4;
                                Log.v(str2, "SpecialEffectsController: Container " + viewGroup + " has not been laid out. Completing operation " + bVar19);
                            } else {
                                str2 = str4;
                            }
                            cVar3.a();
                        }
                    } else {
                        str2 = str4;
                    }
                    bVar17 = bVar20;
                    str4 = str2;
                }
            }
            str = str4;
            WeakHashMap<View, g0.v> weakHashMap2 = g0.p.f3208a;
            if (viewGroup.isLaidOut()) {
                f0.b(arrayList14, 4);
                ArrayList arrayListK = k0.k(arrayList11);
                k0Var3.c(viewGroup, objI);
                k0.q(viewGroup, arrayList10, arrayList11, arrayListK, bVar18);
                f0.b(arrayList14, 0);
                k0Var3.s(obj8, arrayList10, arrayList11);
            }
            boolean zContainsValue = map.containsValue(Boolean.TRUE);
            Context context = viewGroup.getContext();
            ArrayList<a> arrayList16 = new ArrayList();
            boolean z9 = false;
            for (a aVar5 : arrayList2) {
                if (!aVar5.b() && (aVarC = aVar5.c(context)) != null) {
                    Animator animator = aVarC.f1354b;
                    if (animator == null) {
                        arrayList16.add(aVar5);
                    } else {
                        p0.b bVar21 = aVar5.f1333a;
                        Fragment fragment4 = bVar21.f1369c;
                        if (!Boolean.TRUE.equals(map.get(bVar21))) {
                            boolean z10 = bVar21.f1367a == 3;
                            if (z10) {
                                arrayList6 = arrayList3;
                                arrayList6.remove(bVar21);
                            } else {
                                arrayList6 = arrayList3;
                            }
                            View view8 = fragment4.mView;
                            viewGroup.startViewTransition(view8);
                            animator.addListener(new d(viewGroup, view8, z10, bVar21, aVar5));
                            animator.setTarget(view8);
                            animator.start();
                            aVar5.f1334b.b(new e(animator));
                            map = map;
                            arrayList3 = arrayList6;
                            z9 = true;
                        } else if (w.G(2)) {
                            Log.v(str, "Ignoring Animator set on " + fragment4 + " as this Fragment was involved in a Transition.");
                        }
                    }
                }
                aVar5.a();
            }
            ArrayList<p0.b> arrayList17 = arrayList3;
            for (a aVar6 : arrayList16) {
                p0.b bVar22 = aVar6.f1333a;
                Fragment fragment5 = bVar22.f1369c;
                if (zContainsValue) {
                    if (w.G(2)) {
                        sb = new StringBuilder("Ignoring Animation set on ");
                        sb.append(fragment5);
                        str3 = " as Animations cannot run alongside Transitions.";
                        sb.append(str3);
                        Log.v(str, sb.toString());
                    }
                    aVar6.a();
                } else if (z9) {
                    if (w.G(2)) {
                        sb = new StringBuilder("Ignoring Animation set on ");
                        sb.append(fragment5);
                        str3 = " as Animations cannot run alongside Animators.";
                        sb.append(str3);
                        Log.v(str, sb.toString());
                    }
                    aVar6.a();
                } else {
                    View view9 = fragment5.mView;
                    o.a aVarC2 = aVar6.c(context);
                    aVarC2.getClass();
                    Animation animation = aVarC2.f1353a;
                    animation.getClass();
                    if (bVar22.f1367a != 1) {
                        view9.startAnimation(animation);
                        aVar6.a();
                    } else {
                        viewGroup.startViewTransition(view9);
                        o.b bVar23 = new o.b(animation, viewGroup, view9);
                        bVar23.setAnimationListener(new f(view9, viewGroup, aVar6));
                        view9.startAnimation(bVar23);
                    }
                    aVar6.f1334b.b(new g(view9, viewGroup, aVar6));
                }
            }
            for (p0.b bVar24 : arrayList17) {
                androidx.activity.b.b(bVar24.f1367a, bVar24.f1369c.mView);
            }
            arrayList17.clear();
        }
        for (c cVar4 : arrayList8) {
            map4.put(cVar4.f1333a, Boolean.FALSE);
            cVar4.a();
        }
        arrayList2 = arrayList7;
        arrayList3 = arrayList9;
        map = map4;
        str = "FragmentManager";
        boolean zContainsValue2 = map.containsValue(Boolean.TRUE);
        Context context2 = viewGroup.getContext();
        ArrayList<a> arrayList162 = new ArrayList();
        boolean z92 = false;
        while (r12.hasNext()) {
        }
        ArrayList<p0.b> arrayList172 = arrayList3;
        while (r2.hasNext()) {
        }
        while (r0.hasNext()) {
        }
        arrayList172.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void l(n.b bVar, Collection collection) {
        Iterator it = ((g.b) bVar.entrySet()).iterator();
        while (true) {
            g.d dVar = (g.d) it;
            if (dVar.hasNext()) {
                dVar.next();
                View view = (View) dVar.getValue();
                WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
                if (!collection.contains(view.getTransitionName())) {
                    dVar.remove();
                }
            } else {
                return;
            }
        }
    }
}
