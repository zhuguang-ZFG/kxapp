package androidx.fragment.app;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.p0;
import androidx.lifecycle.f;
import com.kvenjoy.kdraw.R;
import com.kvenjoy.kdraw.svg.SVG;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v f1263a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d0 f1264b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Fragment f1265c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f1266d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1267e = -1;

    public class a implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f1268a;

        public a(View view) {
            this.f1268a = view;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            View view2 = this.f1268a;
            view2.removeOnAttachStateChangeListener(this);
            WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
            view2.requestApplyInsets();
        }
    }

    public c0(v vVar, d0 d0Var, Fragment fragment) {
        this.f1263a = vVar;
        this.f1264b = d0Var;
        this.f1265c = fragment;
    }

    public c0(v vVar, d0 d0Var, Fragment fragment, b0 b0Var) {
        this.f1263a = vVar;
        this.f1264b = d0Var;
        this.f1265c = fragment;
        fragment.mSavedViewState = null;
        fragment.mSavedViewRegistryState = null;
        fragment.mBackStackNesting = 0;
        fragment.mInLayout = false;
        fragment.mAdded = false;
        Fragment fragment2 = fragment.mTarget;
        fragment.mTargetWho = fragment2 != null ? fragment2.mWho : null;
        fragment.mTarget = null;
        Bundle bundle = b0Var.f1259n;
        fragment.mSavedFragmentState = bundle == null ? new Bundle() : bundle;
    }

    public final void a() {
        boolean zG = w.G(3);
        Fragment fragment = this.f1265c;
        if (zG) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + fragment);
        }
        fragment.performActivityCreated(fragment.mSavedFragmentState);
        this.f1263a.a(false);
    }

    public final void c() {
        boolean zG = w.G(3);
        Fragment fragment = this.f1265c;
        if (zG) {
            Log.d("FragmentManager", "moveto ATTACHED: " + fragment);
        }
        Fragment fragment2 = fragment.mTarget;
        c0 c0Var = null;
        d0 d0Var = this.f1264b;
        if (fragment2 != null) {
            c0 c0Var2 = d0Var.f1275b.get(fragment2.mWho);
            if (c0Var2 == null) {
                throw new IllegalStateException("Fragment " + fragment + " declared target fragment " + fragment.mTarget + " that does not belong to this FragmentManager!");
            }
            fragment.mTargetWho = fragment.mTarget.mWho;
            fragment.mTarget = null;
            c0Var = c0Var2;
        } else {
            String str = fragment.mTargetWho;
            if (str != null && (c0Var = d0Var.f1275b.get(str)) == null) {
                StringBuilder sb = new StringBuilder("Fragment ");
                sb.append(fragment);
                sb.append(" declared target fragment ");
                throw new IllegalStateException(androidx.activity.b.m(sb, fragment.mTargetWho, " that does not belong to this FragmentManager!"));
            }
        }
        if (c0Var != null) {
            c0Var.k();
        }
        w wVar = fragment.mFragmentManager;
        fragment.mHost = wVar.f1401n;
        fragment.mParentFragment = wVar.f1402p;
        v vVar = this.f1263a;
        vVar.g(false);
        fragment.performAttach();
        vVar.b(false);
    }

    public final void e() {
        boolean zG = w.G(3);
        Fragment fragment = this.f1265c;
        if (zG) {
            Log.d("FragmentManager", "moveto CREATED: " + fragment);
        }
        if (fragment.mIsCreated) {
            fragment.restoreChildFragmentState(fragment.mSavedFragmentState);
            fragment.mState = 1;
        } else {
            v vVar = this.f1263a;
            vVar.h(false);
            fragment.performCreate(fragment.mSavedFragmentState);
            vVar.c(false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g() {
        boolean z5;
        Fragment fragmentB;
        boolean zG = w.G(3);
        Fragment fragment = this.f1265c;
        if (zG) {
            Log.d("FragmentManager", "movefrom CREATED: " + fragment);
        }
        boolean zIsChangingConfigurations = true;
        boolean z6 = fragment.mRemoving && !fragment.isInBackStack();
        d0 d0Var = this.f1264b;
        if (!z6) {
            z zVar = d0Var.f1276c;
            z5 = (zVar.f1433c.containsKey(fragment.mWho) && zVar.f) ? zVar.f1436g : true;
        }
        if (!z5) {
            String str = fragment.mTargetWho;
            if (str != null && (fragmentB = d0Var.b(str)) != null && fragmentB.mRetainInstance) {
                fragment.mTarget = fragmentB;
            }
            fragment.mState = 0;
            return;
        }
        t<?> tVar = fragment.mHost;
        if (tVar instanceof androidx.lifecycle.z) {
            zIsChangingConfigurations = d0Var.f1276c.f1436g;
        } else {
            Context context = tVar.f1381c;
            if (context instanceof Activity) {
                zIsChangingConfigurations = true ^ ((Activity) context).isChangingConfigurations();
            }
        }
        if (z6 || zIsChangingConfigurations) {
            z zVar2 = d0Var.f1276c;
            zVar2.getClass();
            if (w.G(3)) {
                Log.d("FragmentManager", "Clearing non-config state for " + fragment);
            }
            HashMap<String, z> map = zVar2.f1434d;
            z zVar3 = map.get(fragment.mWho);
            if (zVar3 != null) {
                zVar3.a();
                map.remove(fragment.mWho);
            }
            HashMap<String, androidx.lifecycle.y> map2 = zVar2.f1435e;
            androidx.lifecycle.y yVar = map2.get(fragment.mWho);
            if (yVar != null) {
                yVar.a();
                map2.remove(fragment.mWho);
            }
        }
        fragment.performDestroy();
        this.f1263a.d(false);
        for (c0 c0Var : d0Var.d()) {
            if (c0Var != null) {
                String str2 = fragment.mWho;
                Fragment fragment2 = c0Var.f1265c;
                if (str2.equals(fragment2.mTargetWho)) {
                    fragment2.mTarget = fragment;
                    fragment2.mTargetWho = null;
                }
            }
        }
        String str3 = fragment.mTargetWho;
        if (str3 != null) {
            fragment.mTarget = d0Var.b(str3);
        }
        d0Var.h(this);
    }

    public final void h() {
        View view;
        boolean zG = w.G(3);
        Fragment fragment = this.f1265c;
        if (zG) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + fragment);
        }
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null && (view = fragment.mView) != null) {
            viewGroup.removeView(view);
        }
        fragment.performDestroyView();
        this.f1263a.n(false);
        fragment.mContainer = null;
        fragment.mView = null;
        fragment.mViewLifecycleOwner = null;
        fragment.mViewLifecycleOwnerLiveData.h(null);
        fragment.mInLayout = false;
    }

    public final void i() {
        boolean zG = w.G(3);
        Fragment fragment = this.f1265c;
        if (zG) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + fragment);
        }
        fragment.performDetach();
        boolean z5 = false;
        this.f1263a.e(false);
        fragment.mState = -1;
        fragment.mHost = null;
        fragment.mParentFragment = null;
        fragment.mFragmentManager = null;
        boolean z6 = true;
        if (fragment.mRemoving && !fragment.isInBackStack()) {
            z5 = true;
        }
        if (!z5) {
            z zVar = this.f1264b.f1276c;
            if (zVar.f1433c.containsKey(fragment.mWho) && zVar.f) {
                z6 = zVar.f1436g;
            }
            if (!z6) {
                return;
            }
        }
        if (w.G(3)) {
            Log.d("FragmentManager", "initState called for fragment: " + fragment);
        }
        fragment.initState();
    }

    public final void j() {
        Fragment fragment = this.f1265c;
        if (fragment.mFromLayout && fragment.mInLayout && !fragment.mPerformedCreateView) {
            if (w.G(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + fragment);
            }
            fragment.performCreateView(fragment.performGetLayoutInflater(fragment.mSavedFragmentState), null, fragment.mSavedFragmentState);
            View view = fragment.mView;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                fragment.mView.setTag(R.id.fragment_container_view_tag, fragment);
                if (fragment.mHidden) {
                    fragment.mView.setVisibility(8);
                }
                fragment.performViewCreated();
                this.f1263a.m(false);
                fragment.mState = 2;
            }
        }
    }

    public final void l() {
        boolean zG = w.G(3);
        Fragment fragment = this.f1265c;
        if (zG) {
            Log.d("FragmentManager", "movefrom RESUMED: " + fragment);
        }
        fragment.performPause();
        this.f1263a.f(false);
    }

    public final void m(ClassLoader classLoader) {
        Fragment fragment = this.f1265c;
        Bundle bundle = fragment.mSavedFragmentState;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        fragment.mSavedViewState = fragment.mSavedFragmentState.getSparseParcelableArray("android:view_state");
        fragment.mSavedViewRegistryState = fragment.mSavedFragmentState.getBundle("android:view_registry_state");
        fragment.mTargetWho = fragment.mSavedFragmentState.getString("android:target_state");
        if (fragment.mTargetWho != null) {
            fragment.mTargetRequestCode = fragment.mSavedFragmentState.getInt("android:target_req_state", 0);
        }
        Boolean bool = fragment.mSavedUserVisibleHint;
        if (bool != null) {
            fragment.mUserVisibleHint = bool.booleanValue();
            fragment.mSavedUserVisibleHint = null;
        } else {
            fragment.mUserVisibleHint = fragment.mSavedFragmentState.getBoolean("android:user_visible_hint", true);
        }
        if (fragment.mUserVisibleHint) {
            return;
        }
        fragment.mDeferStart = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n() {
        boolean z5;
        boolean zG = w.G(3);
        Fragment fragment = this.f1265c;
        if (zG) {
            Log.d("FragmentManager", "moveto RESUMED: " + fragment);
        }
        View focusedView = fragment.getFocusedView();
        if (focusedView != null) {
            if (focusedView == fragment.mView) {
                z5 = true;
                if (z5) {
                    boolean zRequestFocus = focusedView.requestFocus();
                    if (w.G(2)) {
                        StringBuilder sb = new StringBuilder("requestFocus: Restoring focused view ");
                        sb.append(focusedView);
                        sb.append(" ");
                        sb.append(zRequestFocus ? "succeeded" : "failed");
                        sb.append(" on Fragment ");
                        sb.append(fragment);
                        sb.append(" resulting in focused view ");
                        sb.append(fragment.mView.findFocus());
                        Log.v("FragmentManager", sb.toString());
                    }
                }
            } else {
                for (ViewParent parent = focusedView.getParent(); parent != null; parent = parent.getParent()) {
                    if (parent == fragment.mView) {
                        z5 = true;
                        break;
                    }
                }
                z5 = false;
                if (z5) {
                }
            }
        }
        fragment.setFocusedView(null);
        fragment.performResume();
        this.f1263a.i(false);
        fragment.mSavedFragmentState = null;
        fragment.mSavedViewState = null;
        fragment.mSavedViewRegistryState = null;
    }

    public final void p() {
        boolean zG = w.G(3);
        Fragment fragment = this.f1265c;
        if (zG) {
            Log.d("FragmentManager", "moveto STARTED: " + fragment);
        }
        fragment.performStart();
        this.f1263a.k(false);
    }

    public final void q() {
        boolean zG = w.G(3);
        Fragment fragment = this.f1265c;
        if (zG) {
            Log.d("FragmentManager", "movefrom STARTED: " + fragment);
        }
        fragment.performStop();
        this.f1263a.l(false);
    }

    public final void b() {
        View view;
        View view2;
        d0 d0Var = this.f1264b;
        d0Var.getClass();
        Fragment fragment = this.f1265c;
        ViewGroup viewGroup = fragment.mContainer;
        int iIndexOfChild = -1;
        if (viewGroup != null) {
            ArrayList<Fragment> arrayList = d0Var.f1274a;
            int iIndexOf = arrayList.indexOf(fragment);
            int i5 = iIndexOf - 1;
            while (true) {
                if (i5 < 0) {
                    while (true) {
                        iIndexOf++;
                        if (iIndexOf >= arrayList.size()) {
                            break;
                        }
                        Fragment fragment2 = arrayList.get(iIndexOf);
                        if (fragment2.mContainer == viewGroup && (view = fragment2.mView) != null) {
                            iIndexOfChild = viewGroup.indexOfChild(view);
                            break;
                        }
                    }
                } else {
                    Fragment fragment3 = arrayList.get(i5);
                    if (fragment3.mContainer == viewGroup && (view2 = fragment3.mView) != null) {
                        iIndexOfChild = viewGroup.indexOfChild(view2) + 1;
                        break;
                    }
                    i5--;
                }
            }
        }
        fragment.mContainer.addView(fragment.mView, iIndexOfChild);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00a0 A[PHI: r10
  0x00a0: PHI (r10v2 androidx.fragment.app.p0$b) = (r10v1 androidx.fragment.app.p0$b), (r10v5 androidx.fragment.app.p0$b) binds: [B:34:0x007a, B:45:0x009e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int d() {
        Fragment fragment = this.f1265c;
        if (fragment.mFragmentManager == null) {
            return fragment.mState;
        }
        int iMin = this.f1267e;
        int iOrdinal = fragment.mMaxState.ordinal();
        int i5 = 0;
        if (iOrdinal == 1) {
            iMin = Math.min(iMin, 0);
        } else if (iOrdinal == 2) {
            iMin = Math.min(iMin, 1);
        } else if (iOrdinal == 3) {
            iMin = Math.min(iMin, 5);
        } else if (iOrdinal != 4) {
            iMin = Math.min(iMin, -1);
        }
        if (fragment.mFromLayout) {
            if (fragment.mInLayout) {
                iMin = Math.max(this.f1267e, 2);
                View view = fragment.mView;
                if (view != null && view.getParent() == null) {
                    iMin = Math.min(iMin, 2);
                }
            } else {
                iMin = this.f1267e < 4 ? Math.min(iMin, fragment.mState) : Math.min(iMin, 1);
            }
        }
        if (!fragment.mAdded) {
            iMin = Math.min(iMin, 1);
        }
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null) {
            p0 p0VarF = p0.f(viewGroup, fragment.getParentFragmentManager());
            p0VarF.getClass();
            p0.b bVarD = p0VarF.d(fragment);
            if (bVarD != null) {
                i5 = bVarD.f1368b;
            } else {
                Iterator<p0.b> it = p0VarF.f1363c.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        bVarD = null;
                        break;
                    }
                    bVarD = it.next();
                    if (bVarD.f1369c.equals(fragment) && !bVarD.f) {
                        break;
                    }
                }
                if (bVarD != null) {
                }
            }
        }
        if (i5 == 2) {
            iMin = Math.min(iMin, 6);
        } else if (i5 == 3) {
            iMin = Math.max(iMin, 3);
        } else if (fragment.mRemoving) {
            iMin = fragment.isInBackStack() ? Math.min(iMin, 1) : Math.min(iMin, -1);
        }
        if (fragment.mDeferStart && fragment.mState < 5) {
            iMin = Math.min(iMin, 4);
        }
        if (w.G(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + iMin + " for " + fragment);
        }
        return iMin;
    }

    public final void f() {
        String resourceName;
        Fragment fragment = this.f1265c;
        if (fragment.mFromLayout) {
            return;
        }
        if (w.G(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + fragment);
        }
        LayoutInflater layoutInflaterPerformGetLayoutInflater = fragment.performGetLayoutInflater(fragment.mSavedFragmentState);
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup == null) {
            int i5 = fragment.mContainerId;
            if (i5 == 0) {
                viewGroup = null;
            } else {
                if (i5 == -1) {
                    throw new IllegalArgumentException(androidx.activity.b.j("Cannot create fragment ", fragment, " for a container view with no id"));
                }
                viewGroup = (ViewGroup) fragment.mFragmentManager.o.b(i5);
                if (viewGroup == null && !fragment.mRestored) {
                    try {
                        resourceName = fragment.getResources().getResourceName(fragment.mContainerId);
                    } catch (Resources.NotFoundException unused) {
                        resourceName = "unknown";
                    }
                    throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(fragment.mContainerId) + " (" + resourceName + ") for fragment " + fragment);
                }
            }
        }
        fragment.mContainer = viewGroup;
        fragment.performCreateView(layoutInflaterPerformGetLayoutInflater, viewGroup, fragment.mSavedFragmentState);
        View view = fragment.mView;
        if (view != null) {
            view.setSaveFromParentEnabled(false);
            fragment.mView.setTag(R.id.fragment_container_view_tag, fragment);
            if (viewGroup != null) {
                b();
            }
            if (fragment.mHidden) {
                fragment.mView.setVisibility(8);
            }
            View view2 = fragment.mView;
            WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
            if (view2.isAttachedToWindow()) {
                fragment.mView.requestApplyInsets();
            } else {
                View view3 = fragment.mView;
                view3.addOnAttachStateChangeListener(new a(view3));
            }
            fragment.performViewCreated();
            this.f1263a.m(false);
            int visibility = fragment.mView.getVisibility();
            fragment.setPostOnViewCreatedAlpha(fragment.mView.getAlpha());
            if (fragment.mContainer != null && visibility == 0) {
                View viewFindFocus = fragment.mView.findFocus();
                if (viewFindFocus != null) {
                    fragment.setFocusedView(viewFindFocus);
                    if (w.G(2)) {
                        Log.v("FragmentManager", "requestFocus: Saved focused view " + viewFindFocus + " for Fragment " + fragment);
                    }
                }
                fragment.mView.setAlpha(0.0f);
            }
        }
        fragment.mState = 2;
    }

    public final void k() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        boolean z5 = this.f1266d;
        Fragment fragment = this.f1265c;
        if (z5) {
            if (w.G(2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + fragment);
                return;
            }
            return;
        }
        try {
            this.f1266d = true;
            while (true) {
                int iD = d();
                int i5 = fragment.mState;
                if (iD == i5) {
                    if (fragment.mHiddenChanged) {
                        if (fragment.mView != null && (viewGroup = fragment.mContainer) != null) {
                            p0 p0VarF = p0.f(viewGroup, fragment.getParentFragmentManager());
                            if (fragment.mHidden) {
                                p0VarF.getClass();
                                if (w.G(2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing hide operation for fragment " + fragment);
                                }
                                p0VarF.a(3, 1, this);
                            } else {
                                p0VarF.getClass();
                                if (w.G(2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing show operation for fragment " + fragment);
                                }
                                p0VarF.a(2, 1, this);
                            }
                        }
                        w wVar = fragment.mFragmentManager;
                        if (wVar != null && fragment.mAdded && w.H(fragment)) {
                            wVar.f1409x = true;
                        }
                        fragment.mHiddenChanged = false;
                        fragment.onHiddenChanged(fragment.mHidden);
                    }
                    return;
                }
                if (iD <= i5) {
                    switch (i5 - 1) {
                        case SVG.Style.FONT_WEIGHT_LIGHTER /* -1 */:
                            i();
                            break;
                        case 0:
                            g();
                            break;
                        case 1:
                            h();
                            fragment.mState = 1;
                            break;
                        case 2:
                            fragment.mInLayout = false;
                            fragment.mState = 2;
                            break;
                        case 3:
                            if (w.G(3)) {
                                Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + fragment);
                            }
                            if (fragment.mView != null && fragment.mSavedViewState == null) {
                                o();
                            }
                            if (fragment.mView != null && (viewGroup3 = fragment.mContainer) != null) {
                                p0 p0VarF2 = p0.f(viewGroup3, fragment.getParentFragmentManager());
                                p0VarF2.getClass();
                                if (w.G(2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing remove operation for fragment " + fragment);
                                }
                                p0VarF2.a(1, 3, this);
                            }
                            fragment.mState = 3;
                            break;
                        case 4:
                            q();
                            break;
                        case 5:
                            fragment.mState = 5;
                            break;
                        case 6:
                            l();
                            break;
                    }
                } else {
                    switch (i5 + 1) {
                        case 0:
                            c();
                            break;
                        case 1:
                            e();
                            break;
                        case 2:
                            j();
                            f();
                            break;
                        case 3:
                            a();
                            break;
                        case 4:
                            if (fragment.mView != null && (viewGroup2 = fragment.mContainer) != null) {
                                p0 p0VarF3 = p0.f(viewGroup2, fragment.getParentFragmentManager());
                                int iC = androidx.activity.b.c(fragment.mView.getVisibility());
                                p0VarF3.getClass();
                                if (w.G(2)) {
                                    Log.v("FragmentManager", "SpecialEffectsController: Enqueuing add operation for fragment " + fragment);
                                }
                                p0VarF3.a(iC, 2, this);
                            }
                            fragment.mState = 4;
                            break;
                        case 5:
                            p();
                            break;
                        case 6:
                            fragment.mState = 6;
                            break;
                        case 7:
                            n();
                            break;
                    }
                }
            }
        } finally {
            this.f1266d = false;
        }
    }

    public final void o() {
        Fragment fragment = this.f1265c;
        if (fragment.mView == null) {
            return;
        }
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        fragment.mView.saveHierarchyState(sparseArray);
        if (sparseArray.size() > 0) {
            fragment.mSavedViewState = sparseArray;
        }
        Bundle bundle = new Bundle();
        fragment.mViewLifecycleOwner.f1340d.b(bundle);
        if (bundle.isEmpty()) {
            return;
        }
        fragment.mSavedViewRegistryState = bundle;
    }

    public c0(v vVar, d0 d0Var, ClassLoader classLoader, s sVar, b0 b0Var) {
        this.f1263a = vVar;
        this.f1264b = d0Var;
        Fragment fragmentInstantiate = Fragment.instantiate(w.this.f1401n.f1381c, b0Var.f1248a, null);
        this.f1265c = fragmentInstantiate;
        Bundle bundle = b0Var.f1256k;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
        }
        fragmentInstantiate.setArguments(bundle);
        fragmentInstantiate.mWho = b0Var.f1249c;
        fragmentInstantiate.mFromLayout = b0Var.f1250d;
        fragmentInstantiate.mRestored = true;
        fragmentInstantiate.mFragmentId = b0Var.f1251e;
        fragmentInstantiate.mContainerId = b0Var.f;
        fragmentInstantiate.mTag = b0Var.f1252g;
        fragmentInstantiate.mRetainInstance = b0Var.f1253h;
        fragmentInstantiate.mRemoving = b0Var.f1254i;
        fragmentInstantiate.mDetached = b0Var.f1255j;
        fragmentInstantiate.mHidden = b0Var.f1257l;
        fragmentInstantiate.mMaxState = f.c.values()[b0Var.f1258m];
        Bundle bundle2 = b0Var.f1259n;
        fragmentInstantiate.mSavedFragmentState = bundle2 == null ? new Bundle() : bundle2;
        if (w.G(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + fragmentInstantiate);
        }
    }
}
