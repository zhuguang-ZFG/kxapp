package androidx.fragment.app;

import android.util.Log;
import androidx.fragment.app.e0;
import androidx.fragment.app.w;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import java.util.ArrayList;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class a extends e0 implements w.l {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final w f1233p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f1234q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f1235r;

    @Override // androidx.fragment.app.w.l
    public final boolean a(ArrayList<a> arrayList, ArrayList<Boolean> arrayList2) {
        if (w.G(2)) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.f1283g) {
            return true;
        }
        w wVar = this.f1233p;
        if (wVar.f1392d == null) {
            wVar.f1392d = new ArrayList<>();
        }
        wVar.f1392d.add(this);
        return true;
    }

    public final void e(int i5) {
        if (this.f1283g) {
            if (w.G(2)) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i5);
            }
            ArrayList<e0.a> arrayList = this.f1278a;
            int size = arrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                e0.a aVar = arrayList.get(i6);
                Fragment fragment = aVar.f1292b;
                if (fragment != null) {
                    fragment.mBackStackNesting += i5;
                    if (w.G(2)) {
                        Log.v("FragmentManager", "Bump nesting of " + aVar.f1292b + " to " + aVar.f1292b.mBackStackNesting);
                    }
                }
            }
        }
    }

    public final void g(String str, PrintWriter printWriter, boolean z5) {
        String str2;
        if (z5) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.f1284h);
            printWriter.print(" mIndex=");
            printWriter.print(this.f1235r);
            printWriter.print(" mCommitted=");
            printWriter.println(this.f1234q);
            if (this.f != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f));
            }
            if (this.f1279b != 0 || this.f1280c != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f1279b));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f1280c));
            }
            if (this.f1281d != 0 || this.f1282e != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f1281d));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f1282e));
            }
            if (this.f1285i != 0 || this.f1286j != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.f1285i));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.f1286j);
            }
            if (this.f1287k != 0 || this.f1288l != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.f1287k));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.f1288l);
            }
        }
        ArrayList<e0.a> arrayList = this.f1278a;
        if (arrayList.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            e0.a aVar = arrayList.get(i5);
            switch (aVar.f1291a) {
                case 0:
                    str2 = "NULL";
                    break;
                case 1:
                    str2 = "ADD";
                    break;
                case 2:
                    str2 = "REPLACE";
                    break;
                case 3:
                    str2 = "REMOVE";
                    break;
                case 4:
                    str2 = "HIDE";
                    break;
                case 5:
                    str2 = "SHOW";
                    break;
                case 6:
                    str2 = "DETACH";
                    break;
                case 7:
                    str2 = "ATTACH";
                    break;
                case 8:
                    str2 = "SET_PRIMARY_NAV";
                    break;
                case 9:
                    str2 = "UNSET_PRIMARY_NAV";
                    break;
                case 10:
                    str2 = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    str2 = "cmd=" + aVar.f1291a;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i5);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(" ");
            printWriter.println(aVar.f1292b);
            if (z5) {
                if (aVar.f1293c != 0 || aVar.f1294d != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.f1293c));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.f1294d));
                }
                if (aVar.f1295e != 0 || aVar.f != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.f1295e));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.f));
                }
            }
        }
    }

    public final void h() {
        ArrayList<e0.a> arrayList = this.f1278a;
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            e0.a aVar = arrayList.get(i5);
            Fragment fragment = aVar.f1292b;
            if (fragment != null) {
                fragment.setPopDirection(false);
                fragment.setNextTransition(this.f);
                fragment.setSharedElementNames(this.f1289m, this.f1290n);
            }
            int i6 = aVar.f1291a;
            w wVar = this.f1233p;
            switch (i6) {
                case 1:
                    fragment.setAnimations(aVar.f1293c, aVar.f1294d, aVar.f1295e, aVar.f);
                    wVar.S(fragment, false);
                    wVar.a(fragment);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + aVar.f1291a);
                case 3:
                    fragment.setAnimations(aVar.f1293c, aVar.f1294d, aVar.f1295e, aVar.f);
                    wVar.N(fragment);
                    break;
                case 4:
                    fragment.setAnimations(aVar.f1293c, aVar.f1294d, aVar.f1295e, aVar.f);
                    wVar.F(fragment);
                    break;
                case 5:
                    fragment.setAnimations(aVar.f1293c, aVar.f1294d, aVar.f1295e, aVar.f);
                    wVar.S(fragment, false);
                    w.W(fragment);
                    break;
                case 6:
                    fragment.setAnimations(aVar.f1293c, aVar.f1294d, aVar.f1295e, aVar.f);
                    wVar.h(fragment);
                    break;
                case 7:
                    fragment.setAnimations(aVar.f1293c, aVar.f1294d, aVar.f1295e, aVar.f);
                    wVar.S(fragment, false);
                    wVar.d(fragment);
                    break;
                case 8:
                    wVar.U(fragment);
                    break;
                case 9:
                    wVar.U(null);
                    break;
                case 10:
                    wVar.T(fragment, aVar.f1297h);
                    break;
            }
        }
    }

    public final void i() {
        ArrayList<e0.a> arrayList = this.f1278a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            e0.a aVar = arrayList.get(size);
            Fragment fragment = aVar.f1292b;
            if (fragment != null) {
                fragment.setPopDirection(true);
                int i5 = this.f;
                fragment.setNextTransition(i5 != 4097 ? i5 != 4099 ? i5 != 8194 ? 0 : 4097 : 4099 : 8194);
                fragment.setSharedElementNames(this.f1290n, this.f1289m);
            }
            int i6 = aVar.f1291a;
            w wVar = this.f1233p;
            switch (i6) {
                case 1:
                    fragment.setAnimations(aVar.f1293c, aVar.f1294d, aVar.f1295e, aVar.f);
                    wVar.S(fragment, true);
                    wVar.N(fragment);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + aVar.f1291a);
                case 3:
                    fragment.setAnimations(aVar.f1293c, aVar.f1294d, aVar.f1295e, aVar.f);
                    wVar.a(fragment);
                    break;
                case 4:
                    fragment.setAnimations(aVar.f1293c, aVar.f1294d, aVar.f1295e, aVar.f);
                    wVar.getClass();
                    w.W(fragment);
                    break;
                case 5:
                    fragment.setAnimations(aVar.f1293c, aVar.f1294d, aVar.f1295e, aVar.f);
                    wVar.S(fragment, true);
                    wVar.F(fragment);
                    break;
                case 6:
                    fragment.setAnimations(aVar.f1293c, aVar.f1294d, aVar.f1295e, aVar.f);
                    wVar.d(fragment);
                    break;
                case 7:
                    fragment.setAnimations(aVar.f1293c, aVar.f1294d, aVar.f1295e, aVar.f);
                    wVar.S(fragment, true);
                    wVar.h(fragment);
                    break;
                case 8:
                    wVar.U(null);
                    break;
                case 9:
                    wVar.U(fragment);
                    break;
                case 10:
                    wVar.T(fragment, aVar.f1296g);
                    break;
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f1235r >= 0) {
            sb.append(" #");
            sb.append(this.f1235r);
        }
        if (this.f1284h != null) {
            sb.append(" ");
            sb.append(this.f1284h);
        }
        sb.append("}");
        return sb.toString();
    }

    public final int f(boolean z5) {
        if (this.f1234q) {
            throw new IllegalStateException("commit already called");
        }
        if (w.G(2)) {
            Log.v("FragmentManager", "Commit: " + this);
            PrintWriter printWriter = new PrintWriter(new m0());
            g("  ", printWriter, true);
            printWriter.close();
        }
        this.f1234q = true;
        boolean z6 = this.f1283g;
        w wVar = this.f1233p;
        this.f1235r = z6 ? wVar.f1396i.getAndIncrement() : -1;
        wVar.v(this, z5);
        return this.f1235r;
    }

    public final a j(Fragment fragment) {
        w wVar = fragment.mFragmentManager;
        if (wVar == null || wVar == this.f1233p) {
            b(new e0.a(fragment, 3));
            return this;
        }
        throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    public a(w wVar) {
        wVar.D();
        t<?> tVar = wVar.f1401n;
        if (tVar != null) {
            tVar.f1381c.getClassLoader();
        }
        this.f1235r = -1;
        this.f1233p = wVar;
    }

    @Override // androidx.fragment.app.e0
    public final void c(int i5, Fragment fragment, String str, int i6) {
        Class<?> cls = fragment.getClass();
        int modifiers = cls.getModifiers();
        if (!cls.isAnonymousClass() && Modifier.isPublic(modifiers) && (!cls.isMemberClass() || Modifier.isStatic(modifiers))) {
            if (str != null) {
                String str2 = fragment.mTag;
                if (str2 != null && !str.equals(str2)) {
                    throw new IllegalStateException("Can't change tag of fragment " + fragment + ": was " + fragment.mTag + " now " + str);
                }
                fragment.mTag = str;
            }
            if (i5 != 0) {
                if (i5 != -1) {
                    int i7 = fragment.mFragmentId;
                    if (i7 != 0 && i7 != i5) {
                        throw new IllegalStateException("Can't change container ID of fragment " + fragment + ": was " + fragment.mFragmentId + " now " + i5);
                    }
                    fragment.mFragmentId = i5;
                    fragment.mContainerId = i5;
                } else {
                    throw new IllegalArgumentException("Can't add fragment " + fragment + " with tag " + str + " to container view with no id");
                }
            }
            b(new e0.a(fragment, i6));
            fragment.mFragmentManager = this.f1233p;
            return;
        }
        throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
    }
}
