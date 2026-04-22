package androidx.lifecycle;

import android.annotation.SuppressLint;
import android.app.Application;
import android.os.Bundle;
import androidx.lifecycle.x;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class v extends x.c {
    public static final Class<?>[] f = {Application.class, u.class};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Class<?>[] f1508g = {u.class};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Application f1509a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final x.d f1510b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Bundle f1511c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f1512d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.savedstate.a f1513e;

    @Override // androidx.lifecycle.x.c, androidx.lifecycle.x.b
    public final <T extends w> T a(Class<T> cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return (T) c(cls, canonicalName);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    @Override // androidx.lifecycle.x.e
    public final void b(w wVar) {
        SavedStateHandleController.h(wVar, this.f1513e, this.f1512d);
    }

    @Override // androidx.lifecycle.x.c
    public final w c(Class cls, String str) {
        u uVar;
        boolean zIsAssignableFrom = a.class.isAssignableFrom(cls);
        Constructor<?> constructor = null;
        Application application = this.f1509a;
        if (!zIsAssignableFrom || application == null) {
            Class<?>[] clsArr = f1508g;
            for (Constructor<?> constructor2 : cls.getConstructors()) {
                if (Arrays.equals(clsArr, constructor2.getParameterTypes())) {
                    constructor = constructor2;
                    break;
                }
            }
        } else {
            Class<?>[] clsArr2 = f;
            for (Constructor<?> constructor22 : cls.getConstructors()) {
                if (Arrays.equals(clsArr2, constructor22.getParameterTypes())) {
                    constructor = constructor22;
                    break;
                }
            }
        }
        if (constructor == null) {
            return this.f1510b.a(cls);
        }
        androidx.savedstate.a aVar = this.f1513e;
        Bundle bundleA = aVar.a(str);
        Class[] clsArr3 = u.f1502e;
        Bundle bundle = this.f1511c;
        if (bundleA == null && bundle == null) {
            uVar = new u();
        } else {
            HashMap map = new HashMap();
            if (bundle != null) {
                for (String str2 : bundle.keySet()) {
                    map.put(str2, bundle.get(str2));
                }
            }
            if (bundleA == null) {
                uVar = new u(map);
            } else {
                ArrayList parcelableArrayList = bundleA.getParcelableArrayList("keys");
                ArrayList parcelableArrayList2 = bundleA.getParcelableArrayList("values");
                if (parcelableArrayList == null || parcelableArrayList2 == null || parcelableArrayList.size() != parcelableArrayList2.size()) {
                    throw new IllegalStateException("Invalid bundle passed as restored state");
                }
                for (int i5 = 0; i5 < parcelableArrayList.size(); i5++) {
                    map.put((String) parcelableArrayList.get(i5), parcelableArrayList2.get(i5));
                }
                uVar = new u(map);
            }
        }
        SavedStateHandleController savedStateHandleController = new SavedStateHandleController(str, uVar);
        if (savedStateHandleController.f1458b) {
            throw new IllegalStateException("Already attached to lifecycleOwner");
        }
        savedStateHandleController.f1458b = true;
        f fVar = this.f1512d;
        fVar.a(savedStateHandleController);
        aVar.b(str, uVar.f1506d);
        SavedStateHandleController.i(fVar, aVar);
        try {
            w wVar = (w) ((!zIsAssignableFrom || application == null) ? constructor.newInstance(uVar) : constructor.newInstance(application, uVar));
            wVar.b(savedStateHandleController);
            return wVar;
        } catch (IllegalAccessException e5) {
            throw new RuntimeException("Failed to access " + cls, e5);
        } catch (InstantiationException e6) {
            throw new RuntimeException("A " + cls + " cannot be instantiated.", e6);
        } catch (InvocationTargetException e7) {
            throw new RuntimeException("An exception happened in constructor of " + cls, e7.getCause());
        }
    }

    @SuppressLint({"LambdaLast"})
    public v(Application application, androidx.savedstate.c cVar, Bundle bundle) {
        x.d dVar;
        this.f1513e = cVar.getSavedStateRegistry();
        this.f1512d = cVar.getLifecycle();
        this.f1511c = bundle;
        this.f1509a = application;
        if (application != null) {
            if (x.a.f1518c == null) {
                x.a.f1518c = new x.a(application);
            }
            dVar = x.a.f1518c;
        } else {
            if (x.d.f1520a == null) {
                x.d.f1520a = new x.d();
            }
            dVar = x.d.f1520a;
        }
        this.f1510b = dVar;
    }
}
