package androidx.lifecycle;

import android.os.Binder;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import androidx.savedstate.a;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class u {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Class[] f1502e = {Boolean.TYPE, boolean[].class, Double.TYPE, double[].class, Integer.TYPE, int[].class, Long.TYPE, long[].class, String.class, String[].class, Binder.class, Bundle.class, Byte.TYPE, byte[].class, Character.TYPE, char[].class, CharSequence.class, CharSequence[].class, ArrayList.class, Float.TYPE, float[].class, Parcelable.class, Parcelable[].class, Serializable.class, Short.TYPE, short[].class, SparseArray.class, Size.class, SizeF.class};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f1503a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f1504b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f1505c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f1506d;

    public class a implements a.b {
        public a() {
        }

        @Override // androidx.savedstate.a.b
        public final Bundle a() {
            u uVar = u.this;
            Iterator it = new HashMap(uVar.f1504b).entrySet().iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                HashMap map = uVar.f1503a;
                if (!zHasNext) {
                    Set<String> setKeySet = map.keySet();
                    ArrayList<? extends Parcelable> arrayList = new ArrayList<>(setKeySet.size());
                    ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>(arrayList.size());
                    for (String str : setKeySet) {
                        arrayList.add(str);
                        arrayList2.add(map.get(str));
                    }
                    Bundle bundle = new Bundle();
                    bundle.putParcelableArrayList("keys", arrayList);
                    bundle.putParcelableArrayList("values", arrayList2);
                    return bundle;
                }
                Map.Entry entry = (Map.Entry) it.next();
                Bundle bundleA = ((a.b) entry.getValue()).a();
                String str2 = (String) entry.getKey();
                if (bundleA != null) {
                    Class[] clsArr = u.f1502e;
                    for (int i5 = 0; i5 < 29; i5++) {
                        if (!clsArr[i5].isInstance(bundleA)) {
                        }
                    }
                    throw new IllegalArgumentException("Can't put value with type " + bundleA.getClass() + " into saved state");
                }
                o oVar = (o) uVar.f1505c.get(str2);
                if (oVar != null) {
                    oVar.h(bundleA);
                } else {
                    map.put(str2, bundleA);
                }
            }
        }
    }

    public u() {
        this.f1504b = new HashMap();
        this.f1505c = new HashMap();
        this.f1506d = new a();
        this.f1503a = new HashMap();
    }

    public u(HashMap map) {
        this.f1504b = new HashMap();
        this.f1505c = new HashMap();
        this.f1506d = new a();
        this.f1503a = new HashMap(map);
    }
}
