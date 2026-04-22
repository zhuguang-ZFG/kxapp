package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.OnBackPressedDispatcher;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.e0;
import androidx.lifecycle.f;
import com.kvenjoy.kdraw.R;
import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public abstract class w {
    public boolean A;
    public boolean B;
    public ArrayList<androidx.fragment.app.a> C;
    public ArrayList<Boolean> D;
    public ArrayList<Fragment> E;
    public z F;
    public final g G;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1390b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList<androidx.fragment.app.a> f1392d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList<Fragment> f1393e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public OnBackPressedDispatcher f1394g;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final v f1398k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final CopyOnWriteArrayList<a0> f1399l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f1400m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public t<?> f1401n;
    public p o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Fragment f1402p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Fragment f1403q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final e f1404r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final f f1405s;
    public androidx.activity.result.e t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public androidx.activity.result.e f1406u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public androidx.activity.result.e f1407v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public ArrayDeque<k> f1408w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f1409x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f1410y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f1411z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<l> f1389a = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d0 f1391c = new d0();
    public final u f = new u(this);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final c f1395h = new c();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AtomicInteger f1396i = new AtomicInteger();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Map<String, Bundle> f1397j = Collections.synchronizedMap(new HashMap());

    public class a implements androidx.activity.result.b<androidx.activity.result.a> {
        public a() {
        }

        @Override // androidx.activity.result.b
        public final void a(androidx.activity.result.a aVar) {
            StringBuilder sb;
            androidx.activity.result.a aVar2 = aVar;
            w wVar = w.this;
            k kVarPollFirst = wVar.f1408w.pollFirst();
            if (kVarPollFirst == null) {
                sb = new StringBuilder("No IntentSenders were started for ");
                sb.append(this);
            } else {
                d0 d0Var = wVar.f1391c;
                String str = kVarPollFirst.f1419a;
                Fragment fragmentC = d0Var.c(str);
                if (fragmentC != null) {
                    fragmentC.onActivityResult(kVarPollFirst.f1420c, aVar2.f117a, aVar2.f118c);
                    return;
                } else {
                    sb = new StringBuilder("Intent Sender result delivered for unknown Fragment ");
                    sb.append(str);
                }
            }
            Log.w("FragmentManager", sb.toString());
        }
    }

    public class b implements androidx.activity.result.b<Map<String, Boolean>> {
        public b() {
        }

        @Override // androidx.activity.result.b
        @SuppressLint({"SyntheticAccessor"})
        public final void a(Map<String, Boolean> map) {
            StringBuilder sb;
            Map<String, Boolean> map2 = map;
            String[] strArr = (String[]) map2.keySet().toArray(new String[0]);
            ArrayList arrayList = new ArrayList(map2.values());
            int[] iArr = new int[arrayList.size()];
            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                iArr[i5] = ((Boolean) arrayList.get(i5)).booleanValue() ? 0 : -1;
            }
            w wVar = w.this;
            k kVarPollFirst = wVar.f1408w.pollFirst();
            if (kVarPollFirst == null) {
                sb = new StringBuilder("No permissions were requested for ");
                sb.append(this);
            } else {
                d0 d0Var = wVar.f1391c;
                String str = kVarPollFirst.f1419a;
                Fragment fragmentC = d0Var.c(str);
                if (fragmentC != null) {
                    fragmentC.onRequestPermissionsResult(kVarPollFirst.f1420c, strArr, iArr);
                    return;
                } else {
                    sb = new StringBuilder("Permission request result delivered for unknown Fragment ");
                    sb.append(str);
                }
            }
            Log.w("FragmentManager", sb.toString());
        }
    }

    public class c extends androidx.activity.e {
        public c() {
        }

        @Override // androidx.activity.e
        public final void a() {
            w wVar = w.this;
            wVar.x(true);
            if (wVar.f1395h.f111a) {
                wVar.L();
            } else {
                wVar.f1394g.b();
            }
        }
    }

    public class d {
        public d(w wVar) {
        }
    }

    public class e extends s {
        public e() {
        }
    }

    public class f implements r0 {
    }

    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            w.this.x(true);
        }
    }

    public class h implements a0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Fragment f1417a;

        public h(Fragment fragment) {
            this.f1417a = fragment;
        }

        @Override // androidx.fragment.app.a0
        public final void a(Fragment fragment) {
            this.f1417a.onAttachFragment(fragment);
        }
    }

    public class i implements androidx.activity.result.b<androidx.activity.result.a> {
        public i() {
        }

        @Override // androidx.activity.result.b
        public final void a(androidx.activity.result.a aVar) {
            StringBuilder sb;
            androidx.activity.result.a aVar2 = aVar;
            w wVar = w.this;
            k kVarPollFirst = wVar.f1408w.pollFirst();
            if (kVarPollFirst == null) {
                sb = new StringBuilder("No Activities were started for result for ");
                sb.append(this);
            } else {
                d0 d0Var = wVar.f1391c;
                String str = kVarPollFirst.f1419a;
                Fragment fragmentC = d0Var.c(str);
                if (fragmentC != null) {
                    fragmentC.onActivityResult(kVarPollFirst.f1420c, aVar2.f117a, aVar2.f118c);
                    return;
                } else {
                    sb = new StringBuilder("Activity result delivered for unknown Fragment ");
                    sb.append(str);
                }
            }
            Log.w("FragmentManager", sb.toString());
        }
    }

    public static class j extends b.a<androidx.activity.result.h, androidx.activity.result.a> {
        @Override // b.a
        public final Object c(Intent intent, int i5) {
            return new androidx.activity.result.a(intent, i5);
        }

        @Override // b.a
        public final Intent a(Object obj) {
            Bundle bundleExtra;
            androidx.activity.result.h hVar = (androidx.activity.result.h) obj;
            Intent intent = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
            Intent intent2 = hVar.f139c;
            if (intent2 != null && (bundleExtra = intent2.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) != null) {
                intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundleExtra);
                intent2.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                if (intent2.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                    hVar = new androidx.activity.result.h(hVar.f138a, null, hVar.f140d, hVar.f141e);
                }
            }
            intent.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", hVar);
            if (w.G(2)) {
                Log.v("FragmentManager", "CreateIntent created the following intent: " + intent);
            }
            return intent;
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    public static class k implements Parcelable {
        public static final Parcelable.Creator<k> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f1419a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f1420c;

        public class a implements Parcelable.Creator<k> {
            @Override // android.os.Parcelable.Creator
            public final k createFromParcel(Parcel parcel) {
                return new k(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final k[] newArray(int i5) {
                return new k[i5];
            }
        }

        public k(Parcel parcel) {
            this.f1419a = parcel.readString();
            this.f1420c = parcel.readInt();
        }

        public k(String str, int i5) {
            this.f1419a = str;
            this.f1420c = i5;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i5) {
            parcel.writeString(this.f1419a);
            parcel.writeInt(this.f1420c);
        }
    }

    public interface l {
        boolean a(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2);
    }

    public class m implements l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f1421a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f1422b = 1;

        public m(int i5) {
            this.f1421a = i5;
        }

        @Override // androidx.fragment.app.w.l
        public final boolean a(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2) {
            Fragment fragment = w.this.f1403q;
            if (fragment == null || this.f1421a >= 0 || !fragment.getChildFragmentManager().L()) {
                return w.this.M(arrayList, arrayList2, null, this.f1421a, this.f1422b);
            }
            return false;
        }
    }

    public static class n implements Fragment.l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1424a;
    }

    public w() {
        Collections.synchronizedMap(new HashMap());
        Collections.synchronizedMap(new HashMap());
        new d(this);
        this.f1398k = new v(this);
        this.f1399l = new CopyOnWriteArrayList<>();
        this.f1400m = -1;
        this.f1404r = new e();
        this.f1405s = new f();
        this.f1408w = new ArrayDeque<>();
        this.G = new g();
    }

    public static boolean G(int i5) {
        return Log.isLoggable("FragmentManager", i5);
    }

    public static boolean I(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        w wVar = fragment.mFragmentManager;
        return fragment.equals(wVar.f1403q) && I(wVar.f1402p);
    }

    public static void W(Fragment fragment) {
        if (G(2)) {
            Log.v("FragmentManager", "show: " + fragment);
        }
        if (fragment.mHidden) {
            fragment.mHidden = false;
            fragment.mHiddenChanged = !fragment.mHiddenChanged;
        }
    }

    public final Fragment A(String str) {
        return this.f1391c.b(str);
    }

    public final ViewGroup C(Fragment fragment) {
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (fragment.mContainerId > 0 && this.o.c()) {
            View viewB = this.o.b(fragment.mContainerId);
            if (viewB instanceof ViewGroup) {
                return (ViewGroup) viewB;
            }
        }
        return null;
    }

    public final s D() {
        Fragment fragment = this.f1402p;
        return fragment != null ? fragment.mFragmentManager.D() : this.f1404r;
    }

    public final r0 E() {
        Fragment fragment = this.f1402p;
        return fragment != null ? fragment.mFragmentManager.E() : this.f1405s;
    }

    public final void F(Fragment fragment) {
        if (G(2)) {
            Log.v("FragmentManager", "hide: " + fragment);
        }
        if (fragment.mHidden) {
            return;
        }
        fragment.mHidden = true;
        fragment.mHiddenChanged = true ^ fragment.mHiddenChanged;
        V(fragment);
    }

    public final boolean L() {
        x(false);
        w(true);
        Fragment fragment = this.f1403q;
        if (fragment != null && fragment.getChildFragmentManager().L()) {
            return true;
        }
        boolean zM = M(this.C, this.D, null, -1, 0);
        if (zM) {
            this.f1390b = true;
            try {
                O(this.C, this.D);
            } finally {
                e();
            }
        }
        Y();
        if (this.B) {
            this.B = false;
            X();
        }
        this.f1391c.f1275b.values().removeAll(Collections.singleton(null));
        return zM;
    }

    public final void N(Fragment fragment) {
        if (G(2)) {
            Log.v("FragmentManager", "remove: " + fragment + " nesting=" + fragment.mBackStackNesting);
        }
        boolean z5 = !fragment.isInBackStack();
        if (!fragment.mDetached || z5) {
            d0 d0Var = this.f1391c;
            synchronized (d0Var.f1274a) {
                d0Var.f1274a.remove(fragment);
            }
            fragment.mAdded = false;
            if (H(fragment)) {
                this.f1409x = true;
            }
            fragment.mRemoving = true;
            V(fragment);
        }
    }

    public final void O(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            throw new IllegalStateException("Internal error with the back stack records");
        }
        int size = arrayList.size();
        int i5 = 0;
        int i6 = 0;
        while (i5 < size) {
            if (!arrayList.get(i5).o) {
                if (i6 != i5) {
                    z(arrayList, arrayList2, i6, i5);
                }
                i6 = i5 + 1;
                if (arrayList2.get(i5).booleanValue()) {
                    while (i6 < size && arrayList2.get(i6).booleanValue() && !arrayList.get(i6).o) {
                        i6++;
                    }
                }
                z(arrayList, arrayList2, i5, i6);
                i5 = i6 - 1;
            }
            i5++;
        }
        if (i6 != size) {
            z(arrayList, arrayList2, i6, size);
        }
    }

    public final void S(Fragment fragment, boolean z5) {
        ViewGroup viewGroupC = C(fragment);
        if (viewGroupC == null || !(viewGroupC instanceof q)) {
            return;
        }
        ((q) viewGroupC).setDrawDisappearingViewsLast(!z5);
    }

    public final void T(Fragment fragment, f.c cVar) {
        if (fragment.equals(A(fragment.mWho)) && (fragment.mHost == null || fragment.mFragmentManager == this)) {
            fragment.mMaxState = cVar;
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    public final void U(Fragment fragment) {
        if (fragment == null || (fragment.equals(A(fragment.mWho)) && (fragment.mHost == null || fragment.mFragmentManager == this))) {
            Fragment fragment2 = this.f1403q;
            this.f1403q = fragment;
            q(fragment2);
            q(this.f1403q);
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    public final void V(Fragment fragment) {
        ViewGroup viewGroupC = C(fragment);
        if (viewGroupC != null) {
            if (fragment.getPopExitAnim() + fragment.getPopEnterAnim() + fragment.getExitAnim() + fragment.getEnterAnim() > 0) {
                if (viewGroupC.getTag(R.id.visible_removing_fragment_view_tag) == null) {
                    viewGroupC.setTag(R.id.visible_removing_fragment_view_tag, fragment);
                }
                ((Fragment) viewGroupC.getTag(R.id.visible_removing_fragment_view_tag)).setPopDirection(fragment.getPopDirection());
            }
        }
    }

    public final c0 a(Fragment fragment) {
        if (G(2)) {
            Log.v("FragmentManager", "add: " + fragment);
        }
        c0 c0VarG = g(fragment);
        fragment.mFragmentManager = this;
        d0 d0Var = this.f1391c;
        d0Var.g(c0VarG);
        if (!fragment.mDetached) {
            d0Var.a(fragment);
            fragment.mRemoving = false;
            if (fragment.mView == null) {
                fragment.mHiddenChanged = false;
            }
            if (H(fragment)) {
                this.f1409x = true;
            }
        }
        return c0VarG;
    }

    public final void b(a0 a0Var) {
        this.f1399l.add(a0Var);
    }

    public final void d(Fragment fragment) {
        if (G(2)) {
            Log.v("FragmentManager", "attach: " + fragment);
        }
        if (fragment.mDetached) {
            fragment.mDetached = false;
            if (fragment.mAdded) {
                return;
            }
            this.f1391c.a(fragment);
            if (G(2)) {
                Log.v("FragmentManager", "add from attach: " + fragment);
            }
            if (H(fragment)) {
                this.f1409x = true;
            }
        }
    }

    public final void e() {
        this.f1390b = false;
        this.D.clear();
        this.C.clear();
    }

    public final void h(Fragment fragment) {
        if (G(2)) {
            Log.v("FragmentManager", "detach: " + fragment);
        }
        if (fragment.mDetached) {
            return;
        }
        fragment.mDetached = true;
        if (fragment.mAdded) {
            if (G(2)) {
                Log.v("FragmentManager", "remove from detach: " + fragment);
            }
            d0 d0Var = this.f1391c;
            synchronized (d0Var.f1274a) {
                d0Var.f1274a.remove(fragment);
            }
            fragment.mAdded = false;
            if (H(fragment)) {
                this.f1409x = true;
            }
            V(fragment);
        }
    }

    public final void i(Configuration configuration) {
        for (Fragment fragment : this.f1391c.f()) {
            if (fragment != null) {
                fragment.performConfigurationChanged(configuration);
            }
        }
    }

    public final boolean j(MenuItem menuItem) {
        if (this.f1400m < 1) {
            return false;
        }
        for (Fragment fragment : this.f1391c.f()) {
            if (fragment != null && fragment.performContextItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public final void l() {
        this.A = true;
        x(true);
        Iterator it = f().iterator();
        while (it.hasNext()) {
            ((p0) it.next()).e();
        }
        t(-1);
        this.f1401n = null;
        this.o = null;
        this.f1402p = null;
        if (this.f1394g != null) {
            Iterator<androidx.activity.a> it2 = this.f1395h.f112b.iterator();
            while (it2.hasNext()) {
                it2.next().cancel();
            }
            this.f1394g = null;
        }
        androidx.activity.result.e eVar = this.t;
        if (eVar != null) {
            eVar.b();
            this.f1406u.b();
            this.f1407v.b();
        }
    }

    public final void m() {
        for (Fragment fragment : this.f1391c.f()) {
            if (fragment != null) {
                fragment.performLowMemory();
            }
        }
    }

    public final void n(boolean z5) {
        for (Fragment fragment : this.f1391c.f()) {
            if (fragment != null) {
                fragment.performMultiWindowModeChanged(z5);
            }
        }
    }

    public final boolean o(MenuItem menuItem) {
        if (this.f1400m < 1) {
            return false;
        }
        for (Fragment fragment : this.f1391c.f()) {
            if (fragment != null && fragment.performOptionsItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public final void p(Menu menu) {
        if (this.f1400m < 1) {
            return;
        }
        for (Fragment fragment : this.f1391c.f()) {
            if (fragment != null) {
                fragment.performOptionsMenuClosed(menu);
            }
        }
    }

    public final void q(Fragment fragment) {
        if (fragment == null || !fragment.equals(A(fragment.mWho))) {
            return;
        }
        fragment.performPrimaryNavigationFragmentChanged();
    }

    public final void r(boolean z5) {
        for (Fragment fragment : this.f1391c.f()) {
            if (fragment != null) {
                fragment.performPictureInPictureModeChanged(z5);
            }
        }
    }

    public final void t(int i5) {
        try {
            this.f1390b = true;
            for (c0 c0Var : this.f1391c.f1275b.values()) {
                if (c0Var != null) {
                    c0Var.f1267e = i5;
                }
            }
            J(i5, false);
            Iterator it = f().iterator();
            while (it.hasNext()) {
                ((p0) it.next()).e();
            }
            this.f1390b = false;
            x(true);
        } catch (Throwable th) {
            this.f1390b = false;
            throw th;
        }
    }

    public final String toString() {
        Object obj;
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        Fragment fragment = this.f1402p;
        if (fragment != null) {
            sb.append(fragment.getClass().getSimpleName());
            sb.append("{");
            obj = this.f1402p;
        } else {
            t<?> tVar = this.f1401n;
            if (tVar == null) {
                sb.append("null");
                sb.append("}}");
                return sb.toString();
            }
            sb.append(tVar.getClass().getSimpleName());
            sb.append("{");
            obj = this.f1401n;
        }
        sb.append(Integer.toHexString(System.identityHashCode(obj)));
        sb.append("}");
        sb.append("}}");
        return sb.toString();
    }

    public static boolean H(Fragment fragment) {
        boolean z5;
        if (fragment.mHasMenu && fragment.mMenuVisible) {
            return true;
        }
        Iterator it = fragment.mChildFragmentManager.f1391c.e().iterator();
        boolean zH = false;
        while (true) {
            if (!it.hasNext()) {
                z5 = false;
                break;
            }
            Fragment fragment2 = (Fragment) it.next();
            if (fragment2 != null) {
                zH = H(fragment2);
            }
            if (zH) {
                z5 = true;
                break;
            }
        }
        return z5;
    }

    public final Fragment B(int i5) {
        d0 d0Var = this.f1391c;
        ArrayList<Fragment> arrayList = d0Var.f1274a;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                for (c0 c0Var : d0Var.f1275b.values()) {
                    if (c0Var != null) {
                        Fragment fragment = c0Var.f1265c;
                        if (fragment.mFragmentId == i5) {
                            return fragment;
                        }
                    }
                }
                return null;
            }
            Fragment fragment2 = arrayList.get(size);
            if (fragment2 != null && fragment2.mFragmentId == i5) {
                return fragment2;
            }
        }
    }

    public final void J(int i5, boolean z5) {
        HashMap<String, c0> map;
        t<?> tVar;
        if (this.f1401n == null && i5 != -1) {
            throw new IllegalStateException("No activity");
        }
        if (z5 || i5 != this.f1400m) {
            this.f1400m = i5;
            d0 d0Var = this.f1391c;
            Iterator<Fragment> it = d0Var.f1274a.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                map = d0Var.f1275b;
                if (!zHasNext) {
                    break;
                }
                c0 c0Var = map.get(it.next().mWho);
                if (c0Var != null) {
                    c0Var.k();
                }
            }
            Iterator<c0> it2 = map.values().iterator();
            while (true) {
                boolean z6 = false;
                if (!it2.hasNext()) {
                    break;
                }
                c0 next = it2.next();
                if (next != null) {
                    next.k();
                    Fragment fragment = next.f1265c;
                    if (fragment.mRemoving && !fragment.isInBackStack()) {
                        z6 = true;
                    }
                    if (z6) {
                        d0Var.h(next);
                    }
                }
            }
            X();
            if (this.f1409x && (tVar = this.f1401n) != null && this.f1400m == 7) {
                tVar.g();
                this.f1409x = false;
            }
        }
    }

    public final void K() {
        if (this.f1401n == null) {
            return;
        }
        this.f1410y = false;
        this.f1411z = false;
        this.F.f1437h = false;
        for (Fragment fragment : this.f1391c.f()) {
            if (fragment != null) {
                fragment.noteStateNotSaved();
            }
        }
    }

    public final boolean M(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2, String str, int i5, int i6) {
        ArrayList<androidx.fragment.app.a> arrayList3 = this.f1392d;
        if (arrayList3 == null) {
            return false;
        }
        if (str == null && i5 < 0 && (i6 & 1) == 0) {
            int size = arrayList3.size() - 1;
            if (size < 0) {
                return false;
            }
            arrayList.add(this.f1392d.remove(size));
            arrayList2.add(Boolean.TRUE);
        } else {
            int i7 = -1;
            if (str != null || i5 >= 0) {
                int size2 = arrayList3.size() - 1;
                while (size2 >= 0) {
                    androidx.fragment.app.a aVar = this.f1392d.get(size2);
                    if ((str != null && str.equals(aVar.f1284h)) || (i5 >= 0 && i5 == aVar.f1235r)) {
                        break;
                    }
                    size2--;
                }
                if (size2 < 0) {
                    return false;
                }
                if ((i6 & 1) != 0) {
                    while (true) {
                        size2--;
                        if (size2 < 0) {
                            break;
                        }
                        androidx.fragment.app.a aVar2 = this.f1392d.get(size2);
                        if (str == null || !str.equals(aVar2.f1284h)) {
                            if (i5 < 0 || i5 != aVar2.f1235r) {
                                break;
                            }
                        }
                    }
                }
                i7 = size2;
            }
            if (i7 == this.f1392d.size() - 1) {
                return false;
            }
            for (int size3 = this.f1392d.size() - 1; size3 > i7; size3--) {
                arrayList.add(this.f1392d.remove(size3));
                arrayList2.add(Boolean.TRUE);
            }
        }
        return true;
    }

    public final void P(Parcelable parcelable) {
        v vVar;
        int i5;
        c0 c0Var;
        if (parcelable == null) {
            return;
        }
        y yVar = (y) parcelable;
        if (yVar.f1425a == null) {
            return;
        }
        d0 d0Var = this.f1391c;
        d0Var.f1275b.clear();
        Iterator<b0> it = yVar.f1425a.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            vVar = this.f1398k;
            if (!zHasNext) {
                break;
            }
            b0 next = it.next();
            if (next != null) {
                Fragment fragment = this.F.f1433c.get(next.f1249c);
                if (fragment != null) {
                    if (G(2)) {
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + fragment);
                    }
                    c0Var = new c0(vVar, d0Var, fragment, next);
                } else {
                    c0Var = new c0(this.f1398k, this.f1391c, this.f1401n.f1381c.getClassLoader(), D(), next);
                }
                Fragment fragment2 = c0Var.f1265c;
                fragment2.mFragmentManager = this;
                if (G(2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + fragment2.mWho + "): " + fragment2);
                }
                c0Var.m(this.f1401n.f1381c.getClassLoader());
                d0Var.g(c0Var);
                c0Var.f1267e = this.f1400m;
            }
        }
        z zVar = this.F;
        zVar.getClass();
        Iterator it2 = new ArrayList(zVar.f1433c.values()).iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Fragment fragment3 = (Fragment) it2.next();
            if ((d0Var.f1275b.get(fragment3.mWho) != null ? 1 : 0) == 0) {
                if (G(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + fragment3 + " that was not found in the set of active Fragments " + yVar.f1425a);
                }
                this.F.d(fragment3);
                fragment3.mFragmentManager = this;
                c0 c0Var2 = new c0(vVar, d0Var, fragment3);
                c0Var2.f1267e = 1;
                c0Var2.k();
                fragment3.mRemoving = true;
                c0Var2.k();
            }
        }
        ArrayList<String> arrayList = yVar.f1426c;
        d0Var.f1274a.clear();
        if (arrayList != null) {
            for (String str : arrayList) {
                Fragment fragmentB = d0Var.b(str);
                if (fragmentB == null) {
                    throw new IllegalStateException(androidx.activity.b.l("No instantiated fragment for (", str, ")"));
                }
                if (G(2)) {
                    Log.v("FragmentManager", "restoreSaveState: added (" + str + "): " + fragmentB);
                }
                d0Var.a(fragmentB);
            }
        }
        if (yVar.f1427d != null) {
            this.f1392d = new ArrayList<>(yVar.f1427d.length);
            int i6 = 0;
            while (true) {
                androidx.fragment.app.b[] bVarArr = yVar.f1427d;
                if (i6 >= bVarArr.length) {
                    break;
                }
                androidx.fragment.app.b bVar = bVarArr[i6];
                bVar.getClass();
                androidx.fragment.app.a aVar = new androidx.fragment.app.a(this);
                int i7 = 0;
                int i8 = 0;
                while (true) {
                    int[] iArr = bVar.f1236a;
                    if (i7 >= iArr.length) {
                        break;
                    }
                    e0.a aVar2 = new e0.a();
                    int i9 = i7 + 1;
                    aVar2.f1291a = iArr[i7];
                    if (G(2)) {
                        Log.v("FragmentManager", "Instantiate " + aVar + " op #" + i8 + " base fragment #" + iArr[i9]);
                    }
                    String str2 = bVar.f1237c.get(i8);
                    aVar2.f1292b = str2 != null ? A(str2) : null;
                    aVar2.f1296g = f.c.values()[bVar.f1238d[i8]];
                    aVar2.f1297h = f.c.values()[bVar.f1239e[i8]];
                    int i10 = i9 + 1;
                    int i11 = iArr[i9];
                    aVar2.f1293c = i11;
                    int i12 = i10 + 1;
                    int i13 = iArr[i10];
                    aVar2.f1294d = i13;
                    int i14 = i12 + 1;
                    int i15 = iArr[i12];
                    aVar2.f1295e = i15;
                    int i16 = iArr[i14];
                    aVar2.f = i16;
                    aVar.f1279b = i11;
                    aVar.f1280c = i13;
                    aVar.f1281d = i15;
                    aVar.f1282e = i16;
                    aVar.b(aVar2);
                    i8++;
                    i7 = i14 + 1;
                }
                aVar.f = bVar.f;
                aVar.f1284h = bVar.f1240g;
                aVar.f1235r = bVar.f1241h;
                aVar.f1283g = true;
                aVar.f1285i = bVar.f1242i;
                aVar.f1286j = bVar.f1243j;
                aVar.f1287k = bVar.f1244k;
                aVar.f1288l = bVar.f1245l;
                aVar.f1289m = bVar.f1246m;
                aVar.f1290n = bVar.f1247n;
                aVar.o = bVar.o;
                aVar.e(1);
                if (G(2)) {
                    Log.v("FragmentManager", "restoreAllState: back stack #" + i6 + " (index " + aVar.f1235r + "): " + aVar);
                    PrintWriter printWriter = new PrintWriter(new m0());
                    aVar.g("  ", printWriter, false);
                    printWriter.close();
                }
                this.f1392d.add(aVar);
                i6++;
            }
        } else {
            this.f1392d = null;
        }
        this.f1396i.set(yVar.f1428e);
        String str3 = yVar.f;
        if (str3 != null) {
            Fragment fragmentA = A(str3);
            this.f1403q = fragmentA;
            q(fragmentA);
        }
        ArrayList<String> arrayList2 = yVar.f1429g;
        if (arrayList2 != null) {
            while (i5 < arrayList2.size()) {
                Bundle bundle = yVar.f1430h.get(i5);
                bundle.setClassLoader(this.f1401n.f1381c.getClassLoader());
                this.f1397j.put(arrayList2.get(i5), bundle);
                i5++;
            }
        }
        this.f1408w = new ArrayDeque<>(yVar.f1431i);
    }

    public final void R() {
        synchronized (this.f1389a) {
            boolean z5 = true;
            if (this.f1389a.size() != 1) {
                z5 = false;
            }
            if (z5) {
                this.f1401n.f1382d.removeCallbacks(this.G);
                this.f1401n.f1382d.post(this.G);
                Y();
            }
        }
    }

    public final void X() {
        for (c0 c0Var : this.f1391c.d()) {
            Fragment fragment = c0Var.f1265c;
            if (fragment.mDeferStart) {
                if (this.f1390b) {
                    this.B = true;
                } else {
                    fragment.mDeferStart = false;
                    c0Var.k();
                }
            }
        }
    }

    public final void Y() {
        synchronized (this.f1389a) {
            if (!this.f1389a.isEmpty()) {
                this.f1395h.f111a = true;
                return;
            }
            c cVar = this.f1395h;
            ArrayList<androidx.fragment.app.a> arrayList = this.f1392d;
            cVar.f111a = (arrayList != null ? arrayList.size() : 0) > 0 && I(this.f1402p);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    @SuppressLint({"SyntheticAccessor"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(t<?> tVar, p pVar, Fragment fragment) {
        a0 hVar;
        Object obj;
        if (this.f1401n != null) {
            throw new IllegalStateException("Already attached");
        }
        this.f1401n = tVar;
        this.o = pVar;
        this.f1402p = fragment;
        if (fragment == null) {
            if (tVar instanceof a0) {
                hVar = (a0) tVar;
            }
            if (this.f1402p != null) {
                Y();
            }
            if (tVar instanceof androidx.activity.f) {
                androidx.activity.f fVar = (androidx.activity.f) tVar;
                OnBackPressedDispatcher onBackPressedDispatcher = fVar.getOnBackPressedDispatcher();
                this.f1394g = onBackPressedDispatcher;
                androidx.lifecycle.j jVar = fVar;
                if (fragment != null) {
                    jVar = fragment;
                }
                onBackPressedDispatcher.a(jVar, this.f1395h);
            }
            if (fragment == null) {
                z zVar = fragment.mFragmentManager.F;
                HashMap<String, z> map = zVar.f1434d;
                z zVar2 = map.get(fragment.mWho);
                if (zVar2 == null) {
                    zVar2 = new z(zVar.f);
                    map.put(fragment.mWho, zVar2);
                }
                this.F = zVar2;
            } else {
                this.F = tVar instanceof androidx.lifecycle.z ? (z) new androidx.lifecycle.x(((androidx.lifecycle.z) tVar).getViewModelStore(), z.f1432i).a(z.class) : new z(false);
            }
            z zVar3 = this.F;
            zVar3.f1437h = !this.f1410y || this.f1411z;
            this.f1391c.f1276c = zVar3;
            obj = this.f1401n;
            if (obj instanceof androidx.activity.result.g) {
                return;
            }
            androidx.activity.result.f activityResultRegistry = ((androidx.activity.result.g) obj).getActivityResultRegistry();
            String strK = androidx.activity.b.k("FragmentManager:", fragment != null ? androidx.activity.b.m(new StringBuilder(), fragment.mWho, ":") : GcodePreprocessorUtils.EMPTY);
            this.t = activityResultRegistry.d(p.f.c(strK, "StartActivityForResult"), new b.c(), new i());
            this.f1406u = activityResultRegistry.d(p.f.c(strK, "StartIntentSenderForResult"), new j(), new a());
            this.f1407v = activityResultRegistry.d(p.f.c(strK, "RequestPermissions"), new b.b(), new b());
            return;
        }
        hVar = new h(fragment);
        b(hVar);
        if (this.f1402p != null) {
        }
        if (tVar instanceof androidx.activity.f) {
        }
        if (fragment == null) {
        }
        z zVar32 = this.F;
        zVar32.f1437h = !this.f1410y || this.f1411z;
        this.f1391c.f1276c = zVar32;
        obj = this.f1401n;
        if (obj instanceof androidx.activity.result.g) {
        }
    }

    public final HashSet f() {
        HashSet hashSet = new HashSet();
        Iterator it = this.f1391c.d().iterator();
        while (it.hasNext()) {
            ViewGroup viewGroup = ((c0) it.next()).f1265c.mContainer;
            if (viewGroup != null) {
                hashSet.add(p0.g(viewGroup, E()));
            }
        }
        return hashSet;
    }

    public final c0 g(Fragment fragment) {
        String str = fragment.mWho;
        d0 d0Var = this.f1391c;
        c0 c0Var = d0Var.f1275b.get(str);
        if (c0Var != null) {
            return c0Var;
        }
        c0 c0Var2 = new c0(this.f1398k, d0Var, fragment);
        c0Var2.m(this.f1401n.f1381c.getClassLoader());
        c0Var2.f1267e = this.f1400m;
        return c0Var2;
    }

    public final boolean k(Menu menu, MenuInflater menuInflater) {
        if (this.f1400m < 1) {
            return false;
        }
        ArrayList<Fragment> arrayList = null;
        boolean z5 = false;
        for (Fragment fragment : this.f1391c.f()) {
            if (fragment != null && fragment.isMenuVisible() && fragment.performCreateOptionsMenu(menu, menuInflater)) {
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                arrayList.add(fragment);
                z5 = true;
            }
        }
        if (this.f1393e != null) {
            for (int i5 = 0; i5 < this.f1393e.size(); i5++) {
                Fragment fragment2 = this.f1393e.get(i5);
                if (arrayList == null || !arrayList.contains(fragment2)) {
                    fragment2.onDestroyOptionsMenu();
                }
            }
        }
        this.f1393e = arrayList;
        return z5;
    }

    public final boolean s(Menu menu) {
        boolean z5 = false;
        if (this.f1400m < 1) {
            return false;
        }
        for (Fragment fragment : this.f1391c.f()) {
            if (fragment != null && fragment.isMenuVisible() && fragment.performPrepareOptionsMenu(menu)) {
                z5 = true;
            }
        }
        return z5;
    }

    public final void u(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        int size2;
        String strC = p.f.c(str, "    ");
        d0 d0Var = this.f1391c;
        d0Var.getClass();
        String str2 = str + "    ";
        HashMap<String, c0> map = d0Var.f1275b;
        if (!map.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (c0 c0Var : map.values()) {
                printWriter.print(str);
                if (c0Var != null) {
                    Fragment fragment = c0Var.f1265c;
                    printWriter.println(fragment);
                    fragment.dump(str2, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        ArrayList<Fragment> arrayList = d0Var.f1274a;
        int size3 = arrayList.size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i5 = 0; i5 < size3; i5++) {
                Fragment fragment2 = arrayList.get(i5);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i5);
                printWriter.print(": ");
                printWriter.println(fragment2.toString());
            }
        }
        ArrayList<Fragment> arrayList2 = this.f1393e;
        if (arrayList2 != null && (size2 = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i6 = 0; i6 < size2; i6++) {
                Fragment fragment3 = this.f1393e.get(i6);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i6);
                printWriter.print(": ");
                printWriter.println(fragment3.toString());
            }
        }
        ArrayList<androidx.fragment.app.a> arrayList3 = this.f1392d;
        if (arrayList3 != null && (size = arrayList3.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i7 = 0; i7 < size; i7++) {
                androidx.fragment.app.a aVar = this.f1392d.get(i7);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i7);
                printWriter.print(": ");
                printWriter.println(aVar.toString());
                aVar.g(strC, printWriter, true);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.f1396i.get());
        synchronized (this.f1389a) {
            int size4 = this.f1389a.size();
            if (size4 > 0) {
                printWriter.print(str);
                printWriter.println("Pending Actions:");
                for (int i8 = 0; i8 < size4; i8++) {
                    Object obj = (l) this.f1389a.get(i8);
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(i8);
                    printWriter.print(": ");
                    printWriter.println(obj);
                }
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.f1401n);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.o);
        if (this.f1402p != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.f1402p);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.f1400m);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.f1410y);
        printWriter.print(" mStopped=");
        printWriter.print(this.f1411z);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.A);
        if (this.f1409x) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.f1409x);
        }
    }

    public final void v(l lVar, boolean z5) {
        if (!z5) {
            if (this.f1401n == null) {
                if (!this.A) {
                    throw new IllegalStateException("FragmentManager has not been attached to a host.");
                }
                throw new IllegalStateException("FragmentManager has been destroyed");
            }
            if (this.f1410y || this.f1411z) {
                throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
            }
        }
        synchronized (this.f1389a) {
            if (this.f1401n == null) {
                if (!z5) {
                    throw new IllegalStateException("Activity has been destroyed");
                }
            } else {
                this.f1389a.add(lVar);
                R();
            }
        }
    }

    public final void w(boolean z5) {
        if (this.f1390b) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        }
        if (this.f1401n == null) {
            if (!this.A) {
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            throw new IllegalStateException("FragmentManager has been destroyed");
        }
        if (Looper.myLooper() != this.f1401n.f1382d.getLooper()) {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
        if (!z5) {
            if (this.f1410y || this.f1411z) {
                throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
            }
        }
        if (this.C == null) {
            this.C = new ArrayList<>();
            this.D = new ArrayList<>();
        }
        this.f1390b = false;
    }

    public final void y(l lVar, boolean z5) {
        if (z5 && (this.f1401n == null || this.A)) {
            return;
        }
        w(z5);
        if (lVar.a(this.C, this.D)) {
            this.f1390b = true;
            try {
                O(this.C, this.D);
            } finally {
                e();
            }
        }
        Y();
        if (this.B) {
            this.B = false;
            X();
        }
        this.f1391c.f1275b.values().removeAll(Collections.singleton(null));
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0149  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void z(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2, int i5, int i6) {
        ViewGroup viewGroup;
        d0 d0Var;
        d0 d0Var2;
        d0 d0Var3;
        int i7;
        ArrayList<androidx.fragment.app.a> arrayList3 = arrayList;
        ArrayList<Boolean> arrayList4 = arrayList2;
        boolean z5 = arrayList3.get(i5).o;
        ArrayList<Fragment> arrayList5 = this.E;
        if (arrayList5 == null) {
            this.E = new ArrayList<>();
        } else {
            arrayList5.clear();
        }
        ArrayList<Fragment> arrayList6 = this.E;
        d0 d0Var4 = this.f1391c;
        arrayList6.addAll(d0Var4.f());
        Fragment fragment = this.f1403q;
        int i8 = i5;
        boolean z6 = false;
        while (true) {
            int i9 = 1;
            if (i8 >= i6) {
                d0 d0Var5 = d0Var4;
                this.E.clear();
                if (!z5 && this.f1400m >= 1) {
                    for (int i10 = i5; i10 < i6; i10++) {
                        Iterator<e0.a> it = arrayList.get(i10).f1278a.iterator();
                        while (it.hasNext()) {
                            Fragment fragment2 = it.next().f1292b;
                            if (fragment2 == null || fragment2.mFragmentManager == null) {
                                d0Var = d0Var5;
                            } else {
                                d0Var = d0Var5;
                                d0Var.g(g(fragment2));
                            }
                            d0Var5 = d0Var;
                        }
                    }
                }
                for (int i11 = i5; i11 < i6; i11++) {
                    androidx.fragment.app.a aVar = arrayList.get(i11);
                    if (arrayList2.get(i11).booleanValue()) {
                        aVar.e(-1);
                        aVar.i();
                    } else {
                        aVar.e(1);
                        aVar.h();
                    }
                }
                boolean zBooleanValue = arrayList2.get(i6 - 1).booleanValue();
                for (int i12 = i5; i12 < i6; i12++) {
                    androidx.fragment.app.a aVar2 = arrayList.get(i12);
                    if (zBooleanValue) {
                        for (int size = aVar2.f1278a.size() - 1; size >= 0; size--) {
                            Fragment fragment3 = aVar2.f1278a.get(size).f1292b;
                            if (fragment3 != null) {
                                g(fragment3).k();
                            }
                        }
                    } else {
                        Iterator<e0.a> it2 = aVar2.f1278a.iterator();
                        while (it2.hasNext()) {
                            Fragment fragment4 = it2.next().f1292b;
                            if (fragment4 != null) {
                                g(fragment4).k();
                            }
                        }
                    }
                }
                J(this.f1400m, true);
                HashSet<p0> hashSet = new HashSet();
                for (int i13 = i5; i13 < i6; i13++) {
                    Iterator<e0.a> it3 = arrayList.get(i13).f1278a.iterator();
                    while (it3.hasNext()) {
                        Fragment fragment5 = it3.next().f1292b;
                        if (fragment5 != null && (viewGroup = fragment5.mContainer) != null) {
                            hashSet.add(p0.g(viewGroup, E()));
                        }
                    }
                }
                for (p0 p0Var : hashSet) {
                    p0Var.f1364d = zBooleanValue;
                    p0Var.h();
                    p0Var.c();
                }
                for (int i14 = i5; i14 < i6; i14++) {
                    androidx.fragment.app.a aVar3 = arrayList.get(i14);
                    if (arrayList2.get(i14).booleanValue() && aVar3.f1235r >= 0) {
                        aVar3.f1235r = -1;
                    }
                    aVar3.getClass();
                }
                return;
            }
            androidx.fragment.app.a aVar4 = arrayList3.get(i8);
            if (arrayList4.get(i8).booleanValue()) {
                d0Var2 = d0Var4;
                int i15 = 1;
                ArrayList<Fragment> arrayList7 = this.E;
                ArrayList<e0.a> arrayList8 = aVar4.f1278a;
                int size2 = arrayList8.size() - 1;
                while (size2 >= 0) {
                    e0.a aVar5 = arrayList8.get(size2);
                    int i16 = aVar5.f1291a;
                    if (i16 != i15) {
                        if (i16 != 3) {
                            switch (i16) {
                                case 6:
                                    arrayList7.add(aVar5.f1292b);
                                    break;
                                case 8:
                                    fragment = null;
                                    break;
                                case 9:
                                    fragment = aVar5.f1292b;
                                    break;
                                case 10:
                                    aVar5.f1297h = aVar5.f1296g;
                                    break;
                            }
                        }
                        size2--;
                        i15 = 1;
                    }
                    arrayList7.remove(aVar5.f1292b);
                    size2--;
                    i15 = 1;
                }
            } else {
                ArrayList<Fragment> arrayList9 = this.E;
                int i17 = 0;
                while (true) {
                    ArrayList<e0.a> arrayList10 = aVar4.f1278a;
                    if (i17 < arrayList10.size()) {
                        e0.a aVar6 = arrayList10.get(i17);
                        int i18 = aVar6.f1291a;
                        if (i18 == i9) {
                            d0Var3 = d0Var4;
                            i7 = 1;
                            arrayList9.add(aVar6.f1292b);
                        } else if (i18 != 2) {
                            if (i18 == 3 || i18 == 6) {
                                arrayList9.remove(aVar6.f1292b);
                                Fragment fragment6 = aVar6.f1292b;
                                if (fragment6 == fragment) {
                                    arrayList10.add(i17, new e0.a(fragment6, 9));
                                    i17++;
                                    d0Var3 = d0Var4;
                                    i7 = 1;
                                    fragment = null;
                                }
                            } else {
                                if (i18 != 7) {
                                    if (i18 == 8) {
                                        arrayList10.add(i17, new e0.a(fragment, 9));
                                        i17++;
                                        fragment = aVar6.f1292b;
                                    }
                                }
                                d0Var3 = d0Var4;
                                i7 = 1;
                                arrayList9.add(aVar6.f1292b);
                            }
                            d0Var3 = d0Var4;
                            i7 = 1;
                        } else {
                            Fragment fragment7 = aVar6.f1292b;
                            int i19 = fragment7.mContainerId;
                            int size3 = arrayList9.size() - 1;
                            boolean z7 = false;
                            while (size3 >= 0) {
                                d0 d0Var6 = d0Var4;
                                Fragment fragment8 = arrayList9.get(size3);
                                if (fragment8.mContainerId == i19) {
                                    if (fragment8 == fragment7) {
                                        z7 = true;
                                    } else {
                                        if (fragment8 == fragment) {
                                            arrayList10.add(i17, new e0.a(fragment8, 9));
                                            i17++;
                                            fragment = null;
                                        }
                                        e0.a aVar7 = new e0.a(fragment8, 3);
                                        aVar7.f1293c = aVar6.f1293c;
                                        aVar7.f1295e = aVar6.f1295e;
                                        aVar7.f1294d = aVar6.f1294d;
                                        aVar7.f = aVar6.f;
                                        arrayList10.add(i17, aVar7);
                                        arrayList9.remove(fragment8);
                                        i17++;
                                        fragment = fragment;
                                    }
                                }
                                size3--;
                                d0Var4 = d0Var6;
                            }
                            d0Var3 = d0Var4;
                            i7 = 1;
                            if (z7) {
                                arrayList10.remove(i17);
                                i17--;
                            } else {
                                aVar6.f1291a = 1;
                                arrayList9.add(fragment7);
                            }
                        }
                        i17 += i7;
                        d0Var4 = d0Var3;
                        i9 = 1;
                    } else {
                        d0Var2 = d0Var4;
                    }
                }
            }
            z6 = z6 || aVar4.f1283g;
            i8++;
            arrayList3 = arrayList;
            arrayList4 = arrayList2;
            d0Var4 = d0Var2;
        }
    }

    public final y Q() {
        int i5;
        androidx.fragment.app.b[] bVarArr;
        ArrayList<String> arrayList;
        int size;
        Iterator it = f().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            p0 p0Var = (p0) it.next();
            if (p0Var.f1365e) {
                p0Var.f1365e = false;
                p0Var.c();
            }
        }
        Iterator it2 = f().iterator();
        while (it2.hasNext()) {
            ((p0) it2.next()).e();
        }
        x(true);
        this.f1410y = true;
        this.F.f1437h = true;
        d0 d0Var = this.f1391c;
        d0Var.getClass();
        HashMap<String, c0> map = d0Var.f1275b;
        ArrayList<b0> arrayList2 = new ArrayList<>(map.size());
        Iterator<c0> it3 = map.values().iterator();
        while (true) {
            bVarArr = null;
            Bundle bundle = null;
            bVarArr = null;
            if (!it3.hasNext()) {
                break;
            }
            c0 next = it3.next();
            if (next != null) {
                Fragment fragment = next.f1265c;
                b0 b0Var = new b0(fragment);
                if (fragment.mState > -1 && b0Var.f1259n == null) {
                    Bundle bundle2 = new Bundle();
                    fragment.performSaveInstanceState(bundle2);
                    next.f1263a.j(false);
                    if (!bundle2.isEmpty()) {
                        bundle = bundle2;
                    }
                    if (fragment.mView != null) {
                        next.o();
                    }
                    if (fragment.mSavedViewState != null) {
                        if (bundle == null) {
                            bundle = new Bundle();
                        }
                        bundle.putSparseParcelableArray("android:view_state", fragment.mSavedViewState);
                    }
                    if (fragment.mSavedViewRegistryState != null) {
                        if (bundle == null) {
                            bundle = new Bundle();
                        }
                        bundle.putBundle("android:view_registry_state", fragment.mSavedViewRegistryState);
                    }
                    if (!fragment.mUserVisibleHint) {
                        if (bundle == null) {
                            bundle = new Bundle();
                        }
                        bundle.putBoolean("android:user_visible_hint", fragment.mUserVisibleHint);
                    }
                    b0Var.f1259n = bundle;
                    if (fragment.mTargetWho != null) {
                        if (bundle == null) {
                            b0Var.f1259n = new Bundle();
                        }
                        b0Var.f1259n.putString("android:target_state", fragment.mTargetWho);
                        int i6 = fragment.mTargetRequestCode;
                        if (i6 != 0) {
                            b0Var.f1259n.putInt("android:target_req_state", i6);
                        }
                    }
                } else {
                    b0Var.f1259n = fragment.mSavedFragmentState;
                }
                arrayList2.add(b0Var);
                if (G(2)) {
                    Log.v("FragmentManager", "Saved state of " + fragment + ": " + b0Var.f1259n);
                }
            }
        }
        if (arrayList2.isEmpty()) {
            if (G(2)) {
                Log.v("FragmentManager", "saveAllState: no fragments!");
            }
            return null;
        }
        d0 d0Var2 = this.f1391c;
        synchronized (d0Var2.f1274a) {
            if (d0Var2.f1274a.isEmpty()) {
                arrayList = null;
            } else {
                arrayList = new ArrayList<>(d0Var2.f1274a.size());
                for (Fragment fragment2 : d0Var2.f1274a) {
                    arrayList.add(fragment2.mWho);
                    if (G(2)) {
                        Log.v("FragmentManager", "saveAllState: adding fragment (" + fragment2.mWho + "): " + fragment2);
                    }
                }
            }
        }
        ArrayList<androidx.fragment.app.a> arrayList3 = this.f1392d;
        if (arrayList3 != null && (size = arrayList3.size()) > 0) {
            bVarArr = new androidx.fragment.app.b[size];
            for (i5 = 0; i5 < size; i5++) {
                bVarArr[i5] = new androidx.fragment.app.b(this.f1392d.get(i5));
                if (G(2)) {
                    Log.v("FragmentManager", "saveAllState: adding back stack #" + i5 + ": " + this.f1392d.get(i5));
                }
            }
        }
        y yVar = new y();
        yVar.f1425a = arrayList2;
        yVar.f1426c = arrayList;
        yVar.f1427d = bVarArr;
        yVar.f1428e = this.f1396i.get();
        Fragment fragment3 = this.f1403q;
        if (fragment3 != null) {
            yVar.f = fragment3.mWho;
        }
        yVar.f1429g.addAll(this.f1397j.keySet());
        yVar.f1430h.addAll(this.f1397j.values());
        yVar.f1431i = new ArrayList<>(this.f1408w);
        return yVar;
    }

    public final boolean x(boolean z5) {
        boolean zA;
        w(z5);
        boolean z6 = false;
        while (true) {
            ArrayList<androidx.fragment.app.a> arrayList = this.C;
            ArrayList<Boolean> arrayList2 = this.D;
            synchronized (this.f1389a) {
                if (this.f1389a.isEmpty()) {
                    zA = false;
                } else {
                    int size = this.f1389a.size();
                    zA = false;
                    for (int i5 = 0; i5 < size; i5++) {
                        zA |= this.f1389a.get(i5).a(arrayList, arrayList2);
                    }
                    this.f1389a.clear();
                    this.f1401n.f1382d.removeCallbacks(this.G);
                }
            }
            if (!zA) {
                break;
            }
            z6 = true;
            this.f1390b = true;
            try {
                O(this.C, this.D);
            } finally {
                e();
            }
        }
        Y();
        if (this.B) {
            this.B = false;
            X();
        }
        this.f1391c.f1275b.values().removeAll(Collections.singleton(null));
        return z6;
    }
}
