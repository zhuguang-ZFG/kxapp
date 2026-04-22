package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.w;
import com.kvenjoy.kdraw.R;
import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public abstract class p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ViewGroup f1361a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList<b> f1362b = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList<b> f1363c = new ArrayList<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f1364d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1365e = false;

    public static class a extends b {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final c0 f1366h;

        @Override // androidx.fragment.app.p0.b
        public final void b() {
            super.b();
            this.f1366h.k();
        }

        public a(int i5, int i6, c0 c0Var, c0.a aVar) {
            super(i5, i6, c0Var.f1265c, aVar);
            this.f1366h = c0Var;
        }

        @Override // androidx.fragment.app.p0.b
        public final void d() {
            if (this.f1368b == 2) {
                c0 c0Var = this.f1366h;
                Fragment fragment = c0Var.f1265c;
                View viewFindFocus = fragment.mView.findFocus();
                if (viewFindFocus != null) {
                    fragment.setFocusedView(viewFindFocus);
                    if (w.G(2)) {
                        Log.v("FragmentManager", "requestFocus: Saved focused view " + viewFindFocus + " for Fragment " + fragment);
                    }
                }
                View viewRequireView = this.f1369c.requireView();
                if (viewRequireView.getParent() == null) {
                    c0Var.b();
                    viewRequireView.setAlpha(0.0f);
                }
                if (viewRequireView.getAlpha() == 0.0f && viewRequireView.getVisibility() == 0) {
                    viewRequireView.setVisibility(4);
                }
                viewRequireView.setAlpha(fragment.getPostOnViewCreatedAlpha());
            }
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1367a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1368b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Fragment f1369c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final ArrayList f1370d = new ArrayList();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final HashSet<c0.a> f1371e = new HashSet<>();
        public boolean f = false;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f1372g = false;

        public b(int i5, int i6, Fragment fragment, c0.a aVar) {
            this.f1367a = i5;
            this.f1368b = i6;
            this.f1369c = fragment;
            aVar.b(new q0(this));
        }

        public void b() {
            if (this.f1372g) {
                return;
            }
            if (w.G(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: " + this + " has called complete.");
            }
            this.f1372g = true;
            Iterator it = this.f1370d.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
        }

        public final void c(int i5, int i6) {
            if (i6 == 0) {
                throw null;
            }
            int i7 = i6 - 1;
            Fragment fragment = this.f1369c;
            if (i7 == 0) {
                if (this.f1367a != 1) {
                    if (w.G(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: For fragment " + fragment + " mFinalState = " + androidx.activity.b.s(this.f1367a) + " -> " + androidx.activity.b.s(i5) + ". ");
                    }
                    this.f1367a = i5;
                    return;
                }
                return;
            }
            if (i7 == 1) {
                if (this.f1367a == 1) {
                    if (w.G(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: For fragment " + fragment + " mFinalState = REMOVED -> VISIBLE. mLifecycleImpact = " + androidx.activity.b.r(this.f1368b) + " to ADDING.");
                    }
                    this.f1367a = 2;
                    this.f1368b = 2;
                    return;
                }
                return;
            }
            if (i7 != 2) {
                return;
            }
            if (w.G(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: For fragment " + fragment + " mFinalState = " + androidx.activity.b.s(this.f1367a) + " -> REMOVED. mLifecycleImpact  = " + androidx.activity.b.r(this.f1368b) + " to REMOVING.");
            }
            this.f1367a = 1;
            this.f1368b = 3;
        }

        public void d() {
        }

        public final String toString() {
            return "Operation {" + Integer.toHexString(System.identityHashCode(this)) + "} {mFinalState = " + androidx.activity.b.s(this.f1367a) + "} {mLifecycleImpact = " + androidx.activity.b.r(this.f1368b) + "} {mFragment = " + this.f1369c + "}";
        }

        public final void a() {
            if (this.f) {
                return;
            }
            this.f = true;
            HashSet<c0.a> hashSet = this.f1371e;
            if (hashSet.isEmpty()) {
                b();
                return;
            }
            Iterator it = new ArrayList(hashSet).iterator();
            while (it.hasNext()) {
                ((c0.a) it.next()).a();
            }
        }
    }

    public p0(ViewGroup viewGroup) {
        this.f1361a = viewGroup;
    }

    public static p0 f(ViewGroup viewGroup, w wVar) {
        return g(viewGroup, wVar.E());
    }

    public abstract void b(ArrayList arrayList, boolean z5);

    public final void a(int i5, int i6, c0 c0Var) {
        synchronized (this.f1362b) {
            c0.a aVar = new c0.a();
            b bVarD = d(c0Var.f1265c);
            if (bVarD != null) {
                bVarD.c(i5, i6);
                return;
            }
            a aVar2 = new a(i5, i6, c0Var, aVar);
            this.f1362b.add(aVar2);
            aVar2.f1370d.add(new n0(this, aVar2));
            aVar2.f1370d.add(new o0(this, aVar2));
        }
    }

    public final void c() {
        if (this.f1365e) {
            return;
        }
        ViewGroup viewGroup = this.f1361a;
        WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
        if (!viewGroup.isAttachedToWindow()) {
            e();
            this.f1364d = false;
            return;
        }
        synchronized (this.f1362b) {
            if (!this.f1362b.isEmpty()) {
                ArrayList<b> arrayList = new ArrayList(this.f1363c);
                this.f1363c.clear();
                for (b bVar : arrayList) {
                    if (w.G(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Cancelling operation " + bVar);
                    }
                    bVar.a();
                    if (!bVar.f1372g) {
                        this.f1363c.add(bVar);
                    }
                }
                i();
                ArrayList arrayList2 = new ArrayList(this.f1362b);
                this.f1362b.clear();
                this.f1363c.addAll(arrayList2);
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    ((b) it.next()).d();
                }
                b(arrayList2, this.f1364d);
                this.f1364d = false;
            }
        }
    }

    public final b d(Fragment fragment) {
        for (b bVar : this.f1362b) {
            if (bVar.f1369c.equals(fragment) && !bVar.f) {
                return bVar;
            }
        }
        return null;
    }

    public final void e() {
        ViewGroup viewGroup = this.f1361a;
        WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
        boolean zIsAttachedToWindow = viewGroup.isAttachedToWindow();
        synchronized (this.f1362b) {
            i();
            Iterator<b> it = this.f1362b.iterator();
            while (it.hasNext()) {
                it.next().d();
            }
            for (b bVar : new ArrayList(this.f1363c)) {
                if (w.G(2)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("SpecialEffectsController: ");
                    sb.append(zIsAttachedToWindow ? GcodePreprocessorUtils.EMPTY : "Container " + this.f1361a + " is not attached to window. ");
                    sb.append("Cancelling running operation ");
                    sb.append(bVar);
                    Log.v("FragmentManager", sb.toString());
                }
                bVar.a();
            }
            for (b bVar2 : new ArrayList(this.f1362b)) {
                if (w.G(2)) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("SpecialEffectsController: ");
                    sb2.append(zIsAttachedToWindow ? GcodePreprocessorUtils.EMPTY : "Container " + this.f1361a + " is not attached to window. ");
                    sb2.append("Cancelling pending operation ");
                    sb2.append(bVar2);
                    Log.v("FragmentManager", sb2.toString());
                }
                bVar2.a();
            }
        }
    }

    public final void h() {
        synchronized (this.f1362b) {
            i();
            this.f1365e = false;
            int size = this.f1362b.size();
            while (true) {
                size--;
                if (size < 0) {
                    break;
                }
                b bVar = this.f1362b.get(size);
                int iD = androidx.activity.b.d(bVar.f1369c.mView);
                if (bVar.f1367a == 2 && iD != 2) {
                    this.f1365e = bVar.f1369c.isPostponed();
                    break;
                }
            }
        }
    }

    public final void i() {
        for (b bVar : this.f1362b) {
            if (bVar.f1368b == 2) {
                bVar.c(androidx.activity.b.c(bVar.f1369c.requireView().getVisibility()), 1);
            }
        }
    }

    public static p0 g(ViewGroup viewGroup, r0 r0Var) {
        Object tag = viewGroup.getTag(R.id.special_effects_controller_view_tag);
        if (tag instanceof p0) {
            return (p0) tag;
        }
        ((w.f) r0Var).getClass();
        l lVar = new l(viewGroup);
        viewGroup.setTag(R.id.special_effects_controller_view_tag, lVar);
        return lVar;
    }
}
