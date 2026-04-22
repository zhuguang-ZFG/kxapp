package androidx.activity.result;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.util.Log;
import androidx.activity.result.f;
import androidx.lifecycle.f;
import androidx.lifecycle.j;
import androidx.lifecycle.k;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Random f127a = new Random();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f128b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f129c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f130d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList<String> f131e = new ArrayList<>();
    public final transient HashMap f = new HashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashMap f132g = new HashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Bundle f133h = new Bundle();

    public static class a<O> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.activity.result.b<O> f134a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final b.a<?, O> f135b;

        public a(b.a aVar, androidx.activity.result.b bVar) {
            this.f134a = bVar;
            this.f135b = aVar;
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.lifecycle.f f136a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ArrayList<androidx.lifecycle.h> f137b = new ArrayList<>();

        public b(androidx.lifecycle.f fVar) {
            this.f136a = fVar;
        }
    }

    public abstract void b(int i5, b.a aVar, @SuppressLint({"UnknownNullness"}) Object obj);

    public final e d(String str, b.a aVar, androidx.activity.result.b bVar) {
        int iE = e(str);
        this.f.put(str, new a(aVar, bVar));
        HashMap map = this.f132g;
        if (map.containsKey(str)) {
            Object obj = map.get(str);
            map.remove(str);
            bVar.a(obj);
        }
        Bundle bundle = this.f133h;
        androidx.activity.result.a aVar2 = (androidx.activity.result.a) bundle.getParcelable(str);
        if (aVar2 != null) {
            bundle.remove(str);
            bVar.a(aVar.c(aVar2.f118c, aVar2.f117a));
        }
        return new e(this, str, iE, aVar);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*  JADX ERROR: JadxRuntimeException in pass: FinishTypeInference
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r3v7 boolean
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.dex.visitors.typeinference.FinishTypeInference.lambda$visit$0(FinishTypeInference.java:27)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.typeinference.FinishTypeInference.visit(FinishTypeInference.java:22)
        */
    public final boolean a(int r3, int r4, android.content.Intent r5) {
        /*
            r2 = this;
            java.util.HashMap r0 = r2.f128b
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object r3 = r0.get(r3)
            java.lang.String r3 = (java.lang.String) r3
            if (r3 != 0) goto L10
            r3 = 0
            return r3
        L10:
            java.util.ArrayList<java.lang.String> r0 = r2.f131e
            r0.remove(r3)
            java.util.HashMap r0 = r2.f
            java.lang.Object r0 = r0.get(r3)
            androidx.activity.result.f$a r0 = (androidx.activity.result.f.a) r0
            if (r0 == 0) goto L2d
            androidx.activity.result.b<O> r1 = r0.f134a
            if (r1 == 0) goto L2d
            b.a<?, O> r3 = r0.f135b
            java.lang.Object r3 = r3.c(r5, r4)
            r1.a(r3)
            goto L3c
        L2d:
            java.util.HashMap r0 = r2.f132g
            r0.remove(r3)
            androidx.activity.result.a r0 = new androidx.activity.result.a
            r0.<init>(r5, r4)
            android.os.Bundle r4 = r2.f133h
            r4.putParcelable(r3, r0)
        L3c:
            r3 = 1
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.activity.result.f.a(int, int, android.content.Intent):boolean");
    }

    public final int e(String str) {
        int iNextInt;
        HashMap map;
        HashMap map2 = this.f129c;
        Integer num = (Integer) map2.get(str);
        if (num != null) {
            return num.intValue();
        }
        do {
            iNextInt = this.f127a.nextInt(2147418112) + 65536;
            map = this.f128b;
        } while (map.containsKey(Integer.valueOf(iNextInt)));
        map.put(Integer.valueOf(iNextInt), str);
        map2.put(str, Integer.valueOf(iNextInt));
        return iNextInt;
    }

    public final void f(String str) {
        Integer num;
        if (!this.f131e.contains(str) && (num = (Integer) this.f129c.remove(str)) != null) {
            this.f128b.remove(num);
        }
        this.f.remove(str);
        HashMap map = this.f132g;
        if (map.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + map.get(str));
            map.remove(str);
        }
        Bundle bundle = this.f133h;
        if (bundle.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + bundle.getParcelable(str));
            bundle.remove(str);
        }
        HashMap map2 = this.f130d;
        b bVar = (b) map2.get(str);
        if (bVar != null) {
            ArrayList<androidx.lifecycle.h> arrayList = bVar.f137b;
            Iterator<androidx.lifecycle.h> it = arrayList.iterator();
            while (it.hasNext()) {
                bVar.f136a.b(it.next());
            }
            arrayList.clear();
            map2.remove(str);
        }
    }

    public final d c(final String str, j jVar, final b.a aVar, final androidx.activity.result.b bVar) {
        androidx.lifecycle.f lifecycle = jVar.getLifecycle();
        k kVar = (k) lifecycle;
        if (!kVar.f1479b.a(f.c.STARTED)) {
            int iE = e(str);
            HashMap map = this.f130d;
            b bVar2 = (b) map.get(str);
            if (bVar2 == null) {
                bVar2 = new b(lifecycle);
            }
            androidx.lifecycle.h hVar = new androidx.lifecycle.h() { // from class: androidx.activity.result.ActivityResultRegistry$1
                @Override // androidx.lifecycle.h
                public final void a(j jVar2, f.b bVar3) {
                    boolean zEquals = f.b.ON_START.equals(bVar3);
                    String str2 = str;
                    f fVar = this.f116d;
                    if (!zEquals) {
                        if (f.b.ON_STOP.equals(bVar3)) {
                            fVar.f.remove(str2);
                            return;
                        } else {
                            if (f.b.ON_DESTROY.equals(bVar3)) {
                                fVar.f(str2);
                                return;
                            }
                            return;
                        }
                    }
                    HashMap map2 = fVar.f;
                    b.a aVar2 = aVar;
                    b bVar4 = bVar;
                    map2.put(str2, new f.a(aVar2, bVar4));
                    HashMap map3 = fVar.f132g;
                    if (map3.containsKey(str2)) {
                        Object obj = map3.get(str2);
                        map3.remove(str2);
                        bVar4.a(obj);
                    }
                    Bundle bundle = fVar.f133h;
                    a aVar3 = (a) bundle.getParcelable(str2);
                    if (aVar3 != null) {
                        bundle.remove(str2);
                        bVar4.a(aVar2.c(aVar3.f118c, aVar3.f117a));
                    }
                }
            };
            bVar2.f136a.a(hVar);
            bVar2.f137b.add(hVar);
            map.put(str, bVar2);
            return new d(this, str, iE, aVar);
        }
        throw new IllegalStateException("LifecycleOwner " + jVar + " is attempting to register while current state is " + kVar.f1479b + ". LifecycleOwners must call register before they are STARTED.");
    }
}
