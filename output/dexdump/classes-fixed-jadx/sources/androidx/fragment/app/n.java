package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.app.SharedElementCallback;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.activity.ComponentActivity;
import androidx.activity.OnBackPressedDispatcher;
import androidx.lifecycle.f;
import androidx.savedstate.a;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import w.c;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class n extends ComponentActivity implements c.a, c.b {
    static final String FRAGMENTS_TAG = "android:support:fragments";
    boolean mCreated;
    final androidx.lifecycle.k mFragmentLifecycleRegistry;
    final r mFragments;
    boolean mResumed;
    boolean mStopped;

    public class a implements a.b {
        public a() {
        }

        @Override // androidx.savedstate.a.b
        public final Bundle a() {
            Bundle bundle = new Bundle();
            n nVar = n.this;
            nVar.markFragmentsCreated();
            nVar.mFragmentLifecycleRegistry.e(f.b.ON_STOP);
            y yVarQ = nVar.mFragments.f1378a.f1383e.Q();
            if (yVarQ != null) {
                bundle.putParcelable(n.FRAGMENTS_TAG, yVarQ);
            }
            return bundle;
        }
    }

    public class b implements a.b {
        public b() {
        }

        @Override // a.b
        public final void a() {
            n nVar = n.this;
            t<?> tVar = nVar.mFragments.f1378a;
            tVar.f1383e.c(tVar, tVar, null);
            Bundle bundleA = nVar.getSavedStateRegistry().a(n.FRAGMENTS_TAG);
            if (bundleA != null) {
                Parcelable parcelable = bundleA.getParcelable(n.FRAGMENTS_TAG);
                t<?> tVar2 = nVar.mFragments.f1378a;
                if (!(tVar2 instanceof androidx.lifecycle.z)) {
                    throw new IllegalStateException("Your FragmentHostCallback must implement ViewModelStoreOwner to call restoreSaveState(). Call restoreAllState()  if you're still using retainNestedNonConfig().");
                }
                tVar2.f1383e.P(parcelable);
            }
        }
    }

    public class c extends t<n> implements androidx.lifecycle.z, androidx.activity.f, androidx.activity.result.g, a0 {
        public c() {
            super(n.this);
        }

        @Override // androidx.fragment.app.a0
        public final void a(Fragment fragment) {
            n.this.onAttachFragment(fragment);
        }

        @Override // androidx.fragment.app.p
        public final View b(int i5) {
            return n.this.findViewById(i5);
        }

        @Override // androidx.fragment.app.p
        public final boolean c() {
            Window window = n.this.getWindow();
            return (window == null || window.peekDecorView() == null) ? false : true;
        }

        @Override // androidx.fragment.app.t
        public final n d() {
            return n.this;
        }

        @Override // androidx.fragment.app.t
        public final LayoutInflater e() {
            n nVar = n.this;
            return nVar.getLayoutInflater().cloneInContext(nVar);
        }

        @Override // androidx.fragment.app.t
        public final void g() {
            n.this.supportInvalidateOptionsMenu();
        }

        @Override // androidx.activity.result.g
        public final androidx.activity.result.f getActivityResultRegistry() {
            return n.this.getActivityResultRegistry();
        }

        @Override // androidx.lifecycle.j
        public final androidx.lifecycle.f getLifecycle() {
            return n.this.mFragmentLifecycleRegistry;
        }

        @Override // androidx.activity.f
        public final OnBackPressedDispatcher getOnBackPressedDispatcher() {
            return n.this.getOnBackPressedDispatcher();
        }

        @Override // androidx.lifecycle.z
        public final androidx.lifecycle.y getViewModelStore() {
            return n.this.getViewModelStore();
        }

        @Override // androidx.fragment.app.t
        public final boolean f(String str) {
            int i5 = w.c.f5366b;
            if (Build.VERSION.SDK_INT >= 23) {
                return n.this.shouldShowRequestPermissionRationale(str);
            }
            return false;
        }
    }

    public n() {
        this.mFragments = new r(new c());
        this.mFragmentLifecycleRegistry = new androidx.lifecycle.k(this);
        this.mStopped = true;
        init();
    }

    private void init() {
        getSavedStateRegistry().b(FRAGMENTS_TAG, new a());
        addOnContextAvailableListener(new b());
    }

    @Deprecated
    public p0.a getSupportLoaderManager() {
        return p0.a.a(this);
    }

    public void markFragmentsCreated() {
        while (markState(getSupportFragmentManager(), f.c.CREATED)) {
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i5, int i6, Intent intent) {
        this.mFragments.a();
        super.onActivityResult(i5, i6, intent);
    }

    @Deprecated
    public void onAttachFragment(Fragment fragment) {
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View viewDispatchFragmentsOnCreateView = dispatchFragmentsOnCreateView(view, str, context, attributeSet);
        return viewDispatchFragmentsOnCreateView == null ? super.onCreateView(view, str, context, attributeSet) : viewDispatchFragmentsOnCreateView;
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View viewDispatchFragmentsOnCreateView = dispatchFragmentsOnCreateView(null, str, context, attributeSet);
        return viewDispatchFragmentsOnCreateView == null ? super.onCreateView(str, context, attributeSet) : viewDispatchFragmentsOnCreateView;
    }

    @Override // android.app.Activity
    public void onNewIntent(@SuppressLint({"UnknownNullness"}) Intent intent) {
        super.onNewIntent(intent);
        this.mFragments.a();
    }

    @Override // android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        onResumeFragments();
    }

    @Deprecated
    public boolean onPrepareOptionsPanel(View view, Menu menu) {
        return super.onPreparePanel(0, view, menu);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i5, String[] strArr, int[] iArr) {
        this.mFragments.a();
        super.onRequestPermissionsResult(i5, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onStateNotSaved() {
        this.mFragments.a();
    }

    public void startActivityFromFragment(Fragment fragment, @SuppressLint({"UnknownNullness"}) Intent intent, int i5) {
        startActivityFromFragment(fragment, intent, i5, (Bundle) null);
    }

    public void startActivityFromFragment(Fragment fragment, @SuppressLint({"UnknownNullness"}) Intent intent, int i5, Bundle bundle) {
        if (i5 != -1) {
            fragment.startActivityForResult(intent, i5, bundle);
        } else {
            int i6 = w.c.f5366b;
            startActivityForResult(intent, -1, bundle);
        }
    }

    @Deprecated
    public void startIntentSenderFromFragment(Fragment fragment, @SuppressLint({"UnknownNullness"}) IntentSender intentSender, int i5, Intent intent, int i6, int i7, int i8, Bundle bundle) throws IntentSender.SendIntentException {
        if (i5 != -1) {
            fragment.startIntentSenderForResult(intentSender, i5, intent, i6, i7, i8, bundle);
        } else {
            int i9 = w.c.f5366b;
            startIntentSenderForResult(intentSender, i5, intent, i6, i7, i8, bundle);
        }
    }

    @Deprecated
    public void supportInvalidateOptionsMenu() {
        invalidateOptionsMenu();
    }

    @Override // w.c.b
    @Deprecated
    public final void validateRequestPermissionsRequestCode(int i5) {
    }

    private static boolean markState(w wVar, f.c cVar) {
        boolean zMarkState = false;
        for (Fragment fragment : wVar.f1391c.f()) {
            if (fragment != null) {
                if (fragment.getHost() != null) {
                    zMarkState |= markState(fragment.getChildFragmentManager(), cVar);
                }
                l0 l0Var = fragment.mViewLifecycleOwner;
                f.c cVar2 = f.c.STARTED;
                if (l0Var != null) {
                    l0Var.b();
                    if (l0Var.f1339c.f1479b.a(cVar2)) {
                        androidx.lifecycle.k kVar = fragment.mViewLifecycleOwner.f1339c;
                        kVar.d("setCurrentState");
                        kVar.f(cVar);
                        zMarkState = true;
                    }
                }
                if (fragment.mLifecycleRegistry.f1479b.a(cVar2)) {
                    androidx.lifecycle.k kVar2 = fragment.mLifecycleRegistry;
                    kVar2.d("setCurrentState");
                    kVar2.f(cVar);
                    zMarkState = true;
                }
            }
        }
        return zMarkState;
    }

    public final View dispatchFragmentsOnCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return this.mFragments.f1378a.f1383e.f.onCreateView(view, str, context, attributeSet);
    }

    public w getSupportFragmentManager() {
        return this.mFragments.f1378a.f1383e;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onCreatePanelMenu(int i5, Menu menu) {
        if (i5 != 0) {
            return super.onCreatePanelMenu(i5, menu);
        }
        boolean zOnCreatePanelMenu = super.onCreatePanelMenu(i5, menu);
        r rVar = this.mFragments;
        return zOnCreatePanelMenu | rVar.f1378a.f1383e.k(menu, getMenuInflater());
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z5) {
        this.mFragments.f1378a.f1383e.n(z5);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i5, Menu menu) {
        if (i5 == 0) {
            this.mFragments.f1378a.f1383e.p(menu);
        }
        super.onPanelClosed(i5, menu);
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z5) {
        this.mFragments.f1378a.f1383e.r(z5);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onPreparePanel(int i5, View view, Menu menu) {
        return i5 == 0 ? onPrepareOptionsPanel(view, menu) | this.mFragments.f1378a.f1383e.s(menu) : super.onPreparePanel(i5, view, menu);
    }

    public void onResumeFragments() {
        this.mFragmentLifecycleRegistry.e(f.b.ON_RESUME);
        x xVar = this.mFragments.f1378a.f1383e;
        xVar.f1410y = false;
        xVar.f1411z = false;
        xVar.F.f1437h = false;
        xVar.t(7);
    }

    public void setEnterSharedElementCallback(w.m mVar) {
        int i5 = w.c.f5366b;
        setEnterSharedElementCallback((SharedElementCallback) null);
    }

    public void setExitSharedElementCallback(w.m mVar) {
        int i5 = w.c.f5366b;
        setExitSharedElementCallback((SharedElementCallback) null);
    }

    public void supportFinishAfterTransition() {
        int i5 = w.c.f5366b;
        finishAfterTransition();
    }

    public void supportPostponeEnterTransition() {
        int i5 = w.c.f5366b;
        postponeEnterTransition();
    }

    public void supportStartPostponedEnterTransition() {
        int i5 = w.c.f5366b;
        startPostponedEnterTransition();
    }

    public n(int i5) {
        super(i5);
        this.mFragments = new r(new c());
        this.mFragmentLifecycleRegistry = new androidx.lifecycle.k(this);
        this.mStopped = true;
        init();
    }

    @Override // android.app.Activity
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        printWriter.print(str);
        printWriter.print("Local FragmentActivity ");
        printWriter.print(Integer.toHexString(System.identityHashCode(this)));
        printWriter.println(" State:");
        String str2 = str + "  ";
        printWriter.print(str2);
        printWriter.print("mCreated=");
        printWriter.print(this.mCreated);
        printWriter.print(" mResumed=");
        printWriter.print(this.mResumed);
        printWriter.print(" mStopped=");
        printWriter.print(this.mStopped);
        if (getApplication() != null) {
            p0.a.a(this).b(str2, printWriter);
        }
        this.mFragments.f1378a.f1383e.u(str, fileDescriptor, printWriter, strArr);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.mFragments.a();
        this.mFragments.f1378a.f1383e.i(configuration);
    }

    @Override // androidx.activity.ComponentActivity, w.f, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mFragmentLifecycleRegistry.e(f.b.ON_CREATE);
        x xVar = this.mFragments.f1378a.f1383e;
        xVar.f1410y = false;
        xVar.f1411z = false;
        xVar.F.f1437h = false;
        xVar.t(1);
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.mFragments.f1378a.f1383e.l();
        this.mFragmentLifecycleRegistry.e(f.b.ON_DESTROY);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onLowMemory() {
        super.onLowMemory();
        this.mFragments.f1378a.f1383e.m();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i5, MenuItem menuItem) {
        if (super.onMenuItemSelected(i5, menuItem)) {
            return true;
        }
        if (i5 != 0) {
            if (i5 != 6) {
                return false;
            }
            return this.mFragments.f1378a.f1383e.j(menuItem);
        }
        return this.mFragments.f1378a.f1383e.o(menuItem);
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.mResumed = false;
        this.mFragments.f1378a.f1383e.t(5);
        this.mFragmentLifecycleRegistry.e(f.b.ON_PAUSE);
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        this.mResumed = true;
        this.mFragments.a();
        this.mFragments.f1378a.f1383e.x(true);
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        this.mStopped = false;
        if (!this.mCreated) {
            this.mCreated = true;
            x xVar = this.mFragments.f1378a.f1383e;
            xVar.f1410y = false;
            xVar.f1411z = false;
            xVar.F.f1437h = false;
            xVar.t(4);
        }
        this.mFragments.a();
        this.mFragments.f1378a.f1383e.x(true);
        this.mFragmentLifecycleRegistry.e(f.b.ON_START);
        x xVar2 = this.mFragments.f1378a.f1383e;
        xVar2.f1410y = false;
        xVar2.f1411z = false;
        xVar2.F.f1437h = false;
        xVar2.t(5);
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        this.mStopped = true;
        markFragmentsCreated();
        x xVar = this.mFragments.f1378a.f1383e;
        xVar.f1411z = true;
        xVar.F.f1437h = true;
        xVar.t(4);
        this.mFragmentLifecycleRegistry.e(f.b.ON_STOP);
    }
}
