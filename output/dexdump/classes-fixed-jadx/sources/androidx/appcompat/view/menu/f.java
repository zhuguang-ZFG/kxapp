package androidx.appcompat.view.menu;

import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import g0.s;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class f implements b0.a {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int[] f415y = {1, 4, 5, 3, 2, 0};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f416a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Resources f417b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f418c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f419d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f420e;
    public final ArrayList<h> f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList<h> f421g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f422h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList<h> f423i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList<h> f424j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f425k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public CharSequence f427m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Drawable f428n;
    public View o;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public h f434v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f436x;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f426l = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f429p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f430q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f431r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f432s = false;
    public final ArrayList<h> t = new ArrayList<>();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final CopyOnWriteArrayList<WeakReference<j>> f433u = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f435w = false;

    public interface a {
        boolean a(f fVar, MenuItem menuItem);

        void b(f fVar);
    }

    public interface b {
        boolean a(h hVar);
    }

    @Override // android.view.Menu
    public final MenuItem add(int i5) {
        return a(0, 0, 0, this.f417b.getString(i5));
    }

    @Override // android.view.Menu
    public final MenuItem add(int i5, int i6, int i7, int i8) {
        return a(i5, i6, i7, this.f417b.getString(i8));
    }

    @Override // android.view.Menu
    public final MenuItem add(int i5, int i6, int i7, CharSequence charSequence) {
        return a(i5, i6, i7, charSequence);
    }

    @Override // android.view.Menu
    public final MenuItem add(CharSequence charSequence) {
        return a(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public final int addIntentOptions(int i5, int i6, int i7, ComponentName componentName, Intent[] intentArr, Intent intent, int i8, MenuItem[] menuItemArr) {
        int i9;
        PackageManager packageManager = this.f416a.getPackageManager();
        List<ResolveInfo> listQueryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        int size = listQueryIntentActivityOptions != null ? listQueryIntentActivityOptions.size() : 0;
        if ((i8 & 1) == 0) {
            removeGroup(i5);
        }
        for (int i10 = 0; i10 < size; i10++) {
            ResolveInfo resolveInfo = listQueryIntentActivityOptions.get(i10);
            int i11 = resolveInfo.specificIndex;
            Intent intent2 = new Intent(i11 < 0 ? intent : intentArr[i11]);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            h hVarA = a(i5, i6, i7, resolveInfo.loadLabel(packageManager));
            hVarA.setIcon(resolveInfo.loadIcon(packageManager));
            hVarA.f445g = intent2;
            if (menuItemArr != null && (i9 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i9] = hVarA;
            }
        }
        return size;
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i5) {
        return addSubMenu(0, 0, 0, this.f417b.getString(i5));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i5, int i6, int i7, int i8) {
        return addSubMenu(i5, i6, i7, this.f417b.getString(i8));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    public final void b(j jVar, Context context) {
        this.f433u.add(new WeakReference<>(jVar));
        jVar.e(context, this);
        this.f425k = true;
    }

    public final void c(boolean z5) {
        if (this.f432s) {
            return;
        }
        this.f432s = true;
        CopyOnWriteArrayList<WeakReference<j>> copyOnWriteArrayList = this.f433u;
        for (WeakReference<j> weakReference : copyOnWriteArrayList) {
            j jVar = weakReference.get();
            if (jVar == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                jVar.a(this, z5);
            }
        }
        this.f432s = false;
    }

    @Override // android.view.Menu
    public final void clear() {
        h hVar = this.f434v;
        if (hVar != null) {
            d(hVar);
        }
        this.f.clear();
        p(true);
    }

    public final void clearHeader() {
        this.f428n = null;
        this.f427m = null;
        this.o = null;
        p(false);
    }

    @Override // android.view.Menu
    public final void close() {
        c(true);
    }

    public boolean d(h hVar) {
        CopyOnWriteArrayList<WeakReference<j>> copyOnWriteArrayList = this.f433u;
        boolean zC = false;
        if (!copyOnWriteArrayList.isEmpty() && this.f434v == hVar) {
            w();
            for (WeakReference<j> weakReference : copyOnWriteArrayList) {
                j jVar = weakReference.get();
                if (jVar != null) {
                    zC = jVar.c(hVar);
                    if (zC) {
                        break;
                    }
                } else {
                    copyOnWriteArrayList.remove(weakReference);
                }
            }
            v();
            if (zC) {
                this.f434v = null;
            }
        }
        return zC;
    }

    public boolean e(f fVar, MenuItem menuItem) {
        a aVar = this.f420e;
        return aVar != null && aVar.a(fVar, menuItem);
    }

    public boolean f(h hVar) {
        CopyOnWriteArrayList<WeakReference<j>> copyOnWriteArrayList = this.f433u;
        boolean zM = false;
        if (copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        w();
        for (WeakReference<j> weakReference : copyOnWriteArrayList) {
            j jVar = weakReference.get();
            if (jVar != null) {
                zM = jVar.m(hVar);
                if (zM) {
                    break;
                }
            } else {
                copyOnWriteArrayList.remove(weakReference);
            }
        }
        v();
        if (zM) {
            this.f434v = hVar;
        }
        return zM;
    }

    @Override // android.view.Menu
    public final MenuItem getItem(int i5) {
        return this.f.get(i5);
    }

    @Override // android.view.Menu
    public final boolean hasVisibleItems() {
        if (this.f436x) {
            return true;
        }
        int size = size();
        for (int i5 = 0; i5 < size; i5++) {
            if (this.f.get(i5).isVisible()) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.Menu
    public final boolean isShortcutKey(int i5, KeyEvent keyEvent) {
        return g(i5, keyEvent) != null;
    }

    public String j() {
        return "android:menu:actionviewstates";
    }

    public f k() {
        return this;
    }

    public final ArrayList<h> l() {
        boolean z5 = this.f422h;
        ArrayList<h> arrayList = this.f421g;
        if (!z5) {
            return arrayList;
        }
        arrayList.clear();
        ArrayList<h> arrayList2 = this.f;
        int size = arrayList2.size();
        for (int i5 = 0; i5 < size; i5++) {
            h hVar = arrayList2.get(i5);
            if (hVar.isVisible()) {
                arrayList.add(hVar);
            }
        }
        this.f422h = false;
        this.f425k = true;
        return arrayList;
    }

    public boolean m() {
        return this.f435w;
    }

    public boolean n() {
        return this.f418c;
    }

    public boolean o() {
        return this.f419d;
    }

    public final void r(j jVar) {
        CopyOnWriteArrayList<WeakReference<j>> copyOnWriteArrayList = this.f433u;
        for (WeakReference<j> weakReference : copyOnWriteArrayList) {
            j jVar2 = weakReference.get();
            if (jVar2 == null || jVar2 == jVar) {
                copyOnWriteArrayList.remove(weakReference);
            }
        }
    }

    public final void s(Bundle bundle) {
        MenuItem menuItemFindItem;
        if (bundle == null) {
            return;
        }
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(j());
        int size = size();
        for (int i5 = 0; i5 < size; i5++) {
            MenuItem item = getItem(i5);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                actionView.restoreHierarchyState(sparseParcelableArray);
            }
            if (item.hasSubMenu()) {
                ((m) item.getSubMenu()).s(bundle);
            }
        }
        int i6 = bundle.getInt("android:menu:expandedactionview");
        if (i6 <= 0 || (menuItemFindItem = findItem(i6)) == null) {
            return;
        }
        menuItemFindItem.expandActionView();
    }

    @Override // android.view.Menu
    public void setGroupDividerEnabled(boolean z5) {
        this.f435w = z5;
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z5) {
        this.f418c = z5;
        p(false);
    }

    @Override // android.view.Menu
    public final int size() {
        return this.f.size();
    }

    public final void t(Bundle bundle) {
        int size = size();
        SparseArray<? extends Parcelable> sparseArray = null;
        for (int i5 = 0; i5 < size; i5++) {
            MenuItem item = getItem(i5);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                }
                actionView.saveHierarchyState(sparseArray);
                if (item.isActionViewExpanded()) {
                    bundle.putInt("android:menu:expandedactionview", item.getItemId());
                }
            }
            if (item.hasSubMenu()) {
                ((m) item.getSubMenu()).t(bundle);
            }
        }
        if (sparseArray != null) {
            bundle.putSparseParcelableArray(j(), sparseArray);
        }
    }

    public final void u(int i5, CharSequence charSequence, int i6, Drawable drawable, View view) {
        if (view != null) {
            this.o = view;
            this.f427m = null;
            this.f428n = null;
        } else {
            if (i5 > 0) {
                this.f427m = this.f417b.getText(i5);
            } else if (charSequence != null) {
                this.f427m = charSequence;
            }
            if (i6 > 0) {
                Object obj = x.a.f5997a;
                this.f428n = this.f416a.getDrawable(i6);
            } else if (drawable != null) {
                this.f428n = drawable;
            }
            this.o = null;
        }
        p(false);
    }

    public final void v() {
        this.f429p = false;
        if (this.f430q) {
            this.f430q = false;
            p(this.f431r);
        }
    }

    public final void w() {
        if (this.f429p) {
            return;
        }
        this.f429p = true;
        this.f430q = false;
        this.f431r = false;
    }

    public h a(int i5, int i6, int i7, CharSequence charSequence) {
        int i8;
        int i9 = ((-65536) & i7) >> 16;
        if (i9 < 0 || i9 >= 6) {
            throw new IllegalArgumentException("order does not contain a valid category.");
        }
        int i10 = (f415y[i9] << 16) | (65535 & i7);
        h hVar = new h(this, i5, i6, i7, i10, charSequence, this.f426l);
        ArrayList<h> arrayList = this.f;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                i8 = 0;
                break;
            }
            if (arrayList.get(size).f443d <= i10) {
                i8 = size + 1;
                break;
            }
        }
        arrayList.add(i8, hVar);
        p(true);
        return hVar;
    }

    public final h g(int i5, KeyEvent keyEvent) {
        ArrayList<h> arrayList = this.t;
        arrayList.clear();
        h(arrayList, i5, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return arrayList.get(0);
        }
        boolean zN = n();
        for (int i6 = 0; i6 < size; i6++) {
            h hVar = arrayList.get(i6);
            char c6 = zN ? hVar.f448j : hVar.f446h;
            char[] cArr = keyData.meta;
            if ((c6 == cArr[0] && (metaState & 2) == 0) || ((c6 == cArr[2] && (metaState & 2) != 0) || (zN && c6 == '\b' && i5 == 67))) {
                return hVar;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(ArrayList arrayList, int i5, KeyEvent keyEvent) {
        boolean zN = n();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i5 == 67) {
            ArrayList<h> arrayList2 = this.f;
            int size = arrayList2.size();
            for (int i6 = 0; i6 < size; i6++) {
                h hVar = arrayList2.get(i6);
                if (hVar.hasSubMenu()) {
                    hVar.o.h(arrayList, i5, keyEvent);
                }
                char c6 = zN ? hVar.f448j : hVar.f446h;
                if (((modifiers & 69647) == ((zN ? hVar.f449k : hVar.f447i) & 69647)) && c6 != 0) {
                    char[] cArr = keyData.meta;
                    if (c6 != cArr[0] && c6 != cArr[2]) {
                        if (zN && c6 == '\b') {
                            if (i5 == 67) {
                            }
                        }
                    }
                    if (hVar.isEnabled()) {
                        arrayList.add(hVar);
                    }
                }
            }
        }
    }

    public final void p(boolean z5) {
        if (this.f429p) {
            this.f430q = true;
            if (z5) {
                this.f431r = true;
                return;
            }
            return;
        }
        if (z5) {
            this.f422h = true;
            this.f425k = true;
        }
        CopyOnWriteArrayList<WeakReference<j>> copyOnWriteArrayList = this.f433u;
        if (copyOnWriteArrayList.isEmpty()) {
            return;
        }
        w();
        for (WeakReference<j> weakReference : copyOnWriteArrayList) {
            j jVar = weakReference.get();
            if (jVar == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                jVar.i(z5);
            }
        }
        v();
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c1 A[PHI: r1
  0x00c1: PHI (r1v10 boolean) = (r1v9 boolean), (r1v8 boolean), (r1v12 boolean) binds: [B:68:0x00bf, B:43:0x0067, B:36:0x0059] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean q(MenuItem menuItem, j jVar, int i5) {
        boolean zExpandActionView;
        h hVar = (h) menuItem;
        if (hVar == null || !hVar.isEnabled()) {
            return false;
        }
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = hVar.f453p;
        if (onMenuItemClickListener == null || !onMenuItemClickListener.onMenuItemClick(hVar)) {
            f fVar = hVar.f452n;
            if (!fVar.e(fVar, hVar)) {
                Intent intent = hVar.f445g;
                if (intent != null) {
                    try {
                        fVar.f416a.startActivity(intent);
                    } catch (ActivityNotFoundException e5) {
                        Log.e("MenuItemImpl", "Can't find activity to handle intent; ignoring", e5);
                        g0.b bVar = hVar.A;
                        if (bVar == null) {
                        }
                        g0.b bVar2 = hVar.A;
                        if (bVar2 == null) {
                        }
                        if (!hVar.e()) {
                        }
                        return zExpandActionView;
                    }
                } else {
                    g0.b bVar3 = hVar.A;
                    zExpandActionView = bVar3 == null && bVar3.e();
                }
            }
        }
        g0.b bVar22 = hVar.A;
        boolean z5 = bVar22 == null && bVar22.a();
        if (!hVar.e()) {
            zExpandActionView |= hVar.expandActionView();
            if (zExpandActionView) {
                c(true);
            }
        } else if (hVar.hasSubMenu() || z5) {
            if ((i5 & 4) == 0) {
                c(false);
            }
            if (!hVar.hasSubMenu()) {
                m mVar = new m(this.f416a, this, hVar);
                hVar.o = mVar;
                mVar.setHeaderTitle(hVar.f444e);
            }
            m mVar2 = hVar.o;
            if (z5) {
                bVar22.f(mVar2);
            }
            CopyOnWriteArrayList<WeakReference<j>> copyOnWriteArrayList = this.f433u;
            if (!copyOnWriteArrayList.isEmpty()) {
                zH = jVar != null ? jVar.h(mVar2) : false;
                for (WeakReference<j> weakReference : copyOnWriteArrayList) {
                    j jVar2 = weakReference.get();
                    if (jVar2 == null) {
                        copyOnWriteArrayList.remove(weakReference);
                    } else if (!zH) {
                        zH = jVar2.h(mVar2);
                    }
                }
            }
            zExpandActionView |= zH;
            if (!zExpandActionView) {
            }
        } else if ((i5 & 1) == 0) {
        }
        return zExpandActionView;
    }

    @Override // android.view.Menu
    public final void setGroupCheckable(int i5, boolean z5, boolean z6) {
        ArrayList<h> arrayList = this.f;
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            h hVar = arrayList.get(i6);
            if (hVar.f441b == i5) {
                hVar.f460x = (hVar.f460x & (-5)) | (z6 ? 4 : 0);
                hVar.setCheckable(z5);
            }
        }
    }

    @Override // android.view.Menu
    public final void setGroupEnabled(int i5, boolean z5) {
        ArrayList<h> arrayList = this.f;
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            h hVar = arrayList.get(i6);
            if (hVar.f441b == i5) {
                hVar.setEnabled(z5);
            }
        }
    }

    @Override // android.view.Menu
    public final void setGroupVisible(int i5, boolean z5) {
        ArrayList<h> arrayList = this.f;
        int size = arrayList.size();
        boolean z6 = false;
        for (int i6 = 0; i6 < size; i6++) {
            h hVar = arrayList.get(i6);
            if (hVar.f441b == i5) {
                int i7 = hVar.f460x;
                int i8 = (i7 & (-9)) | (z5 ? 0 : 8);
                hVar.f460x = i8;
                if (i7 != i8) {
                    z6 = true;
                }
            }
        }
        if (z6) {
            p(true);
        }
    }

    public f(Context context) {
        boolean zShouldShowMenuShortcutsWhenKeyboardPresent;
        boolean z5 = false;
        this.f416a = context;
        Resources resources = context.getResources();
        this.f417b = resources;
        this.f = new ArrayList<>();
        this.f421g = new ArrayList<>();
        this.f422h = true;
        this.f423i = new ArrayList<>();
        this.f424j = new ArrayList<>();
        this.f425k = true;
        if (resources.getConfiguration().keyboard != 1) {
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            Method method = s.f3224a;
            if (Build.VERSION.SDK_INT >= 28) {
                zShouldShowMenuShortcutsWhenKeyboardPresent = viewConfiguration.shouldShowMenuShortcutsWhenKeyboardPresent();
            } else {
                Resources resources2 = context.getResources();
                int identifier = resources2.getIdentifier("config_showMenuShortcutsWhenKeyboardPresent", "bool", "android");
                if (identifier != 0 && resources2.getBoolean(identifier)) {
                    zShouldShowMenuShortcutsWhenKeyboardPresent = true;
                } else {
                    zShouldShowMenuShortcutsWhenKeyboardPresent = false;
                }
            }
            if (zShouldShowMenuShortcutsWhenKeyboardPresent) {
                z5 = true;
            }
        }
        this.f419d = z5;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i5, int i6, int i7, CharSequence charSequence) {
        h hVarA = a(i5, i6, i7, charSequence);
        m mVar = new m(this.f416a, this, hVarA);
        hVarA.o = mVar;
        mVar.setHeaderTitle(hVarA.f444e);
        return mVar;
    }

    @Override // android.view.Menu
    public final MenuItem findItem(int i5) {
        MenuItem menuItemFindItem;
        int size = size();
        for (int i6 = 0; i6 < size; i6++) {
            h hVar = this.f.get(i6);
            if (hVar.f440a == i5) {
                return hVar;
            }
            if (hVar.hasSubMenu() && (menuItemFindItem = hVar.o.findItem(i5)) != null) {
                return menuItemFindItem;
            }
        }
        return null;
    }

    public final void i() {
        boolean z5;
        ArrayList<h> arrayListL = l();
        if (!this.f425k) {
            return;
        }
        CopyOnWriteArrayList<WeakReference<j>> copyOnWriteArrayList = this.f433u;
        boolean zJ = false;
        for (WeakReference<j> weakReference : copyOnWriteArrayList) {
            j jVar = weakReference.get();
            if (jVar == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                zJ |= jVar.j();
            }
        }
        ArrayList<h> arrayList = this.f423i;
        ArrayList<h> arrayList2 = this.f424j;
        arrayList.clear();
        arrayList2.clear();
        if (zJ) {
            int size = arrayListL.size();
            for (int i5 = 0; i5 < size; i5++) {
                h hVar = arrayListL.get(i5);
                if ((hVar.f460x & 32) == 32) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (z5) {
                    arrayList.add(hVar);
                } else {
                    arrayList2.add(hVar);
                }
            }
        } else {
            arrayList2.addAll(l());
        }
        this.f425k = false;
    }

    @Override // android.view.Menu
    public final boolean performIdentifierAction(int i5, int i6) {
        return q(findItem(i5), null, i6);
    }

    @Override // android.view.Menu
    public final boolean performShortcut(int i5, KeyEvent keyEvent, int i6) {
        boolean zQ;
        h hVarG = g(i5, keyEvent);
        if (hVarG != null) {
            zQ = q(hVarG, null, i6);
        } else {
            zQ = false;
        }
        if ((i6 & 2) != 0) {
            c(true);
        }
        return zQ;
    }

    @Override // android.view.Menu
    public final void removeGroup(int i5) {
        ArrayList<h> arrayList;
        int size = size();
        int i6 = 0;
        int i7 = 0;
        while (true) {
            arrayList = this.f;
            if (i7 < size) {
                if (arrayList.get(i7).f441b == i5) {
                    break;
                } else {
                    i7++;
                }
            } else {
                i7 = -1;
                break;
            }
        }
        if (i7 >= 0) {
            int size2 = arrayList.size() - i7;
            while (true) {
                int i8 = i6 + 1;
                if (i6 >= size2 || arrayList.get(i7).f441b != i5) {
                    break;
                }
                if (i7 >= 0 && i7 < arrayList.size()) {
                    arrayList.remove(i7);
                }
                i6 = i8;
            }
            p(true);
        }
    }

    @Override // android.view.Menu
    public final void removeItem(int i5) {
        ArrayList<h> arrayList;
        int size = size();
        int i6 = 0;
        while (true) {
            arrayList = this.f;
            if (i6 < size) {
                if (arrayList.get(i6).f440a == i5) {
                    break;
                } else {
                    i6++;
                }
            } else {
                i6 = -1;
                break;
            }
        }
        if (i6 >= 0 && i6 < arrayList.size()) {
            arrayList.remove(i6);
            p(true);
        }
    }
}
