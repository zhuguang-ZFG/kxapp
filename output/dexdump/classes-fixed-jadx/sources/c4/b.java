package c4;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Vector;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class b implements c {
    private Map<String, List<C0019b>> map = new ConcurrentHashMap();
    private Comparator<C0019b> sortListener = new a();

    public class a implements Comparator<C0019b> {
        @Override // java.util.Comparator
        public final int compare(C0019b c0019b, C0019b c0019b2) {
            return c0019b2.f1996c - c0019b.f1996c;
        }
    }

    /* JADX INFO: renamed from: c4.b$b, reason: collision with other inner class name */
    public class C0019b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public WeakReference<d> f1994a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public d f1995b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1996c;
    }

    public void addEventListener(String str, d dVar) {
        addEventListener(str, dVar, 0, false);
    }

    public void addEventListener(String str, d dVar, int i5) {
        addEventListener(str, dVar, i5, false);
    }

    public void addEventListener(String str, d dVar, int i5, boolean z5) {
        List<C0019b> vector = this.map.get(str);
        if (vector == null) {
            vector = new Vector<>();
            this.map.put(str, vector);
        }
        for (C0019b c0019b : vector) {
            WeakReference<d> weakReference = c0019b.f1994a;
            if ((weakReference != null && weakReference.get() == dVar) || c0019b.f1995b == dVar) {
                return;
            }
        }
        C0019b c0019b2 = new C0019b();
        c0019b2.f1996c = i5;
        if (z5) {
            c0019b2.f1994a = new WeakReference<>(dVar);
        } else {
            c0019b2.f1995b = dVar;
        }
        vector.add(c0019b2);
        Collections.sort(vector, this.sortListener);
    }

    public void dispatchEvent(c4.a aVar) {
        List<C0019b> list = this.map.get(aVar.getType());
        if (list == null) {
            return;
        }
        List<C0019b> listAsList = Arrays.asList(new C0019b[list.size()]);
        Collections.copy(listAsList, list);
        ArrayList arrayList = new ArrayList();
        for (C0019b c0019b : listAsList) {
            WeakReference<d> weakReference = c0019b.f1994a;
            if (weakReference != null) {
                d dVar = weakReference.get();
                if (dVar != null) {
                    dVar.onEvent(aVar);
                } else {
                    arrayList.add(c0019b);
                }
            } else {
                d dVar2 = c0019b.f1995b;
                if (dVar2 != null) {
                    dVar2.onEvent(aVar);
                }
            }
            if (aVar.isStopPropagation()) {
                break;
            }
        }
        if (arrayList.size() > 0) {
            list.removeAll(arrayList);
        }
        if (list.size() == 0 && this.map.containsKey(aVar.getType())) {
            this.map.remove(aVar.getType());
        }
    }

    public boolean hasEventListener(String str) {
        return this.map.containsKey(str);
    }

    public void removeAllListener() {
        Iterator<List<C0019b>> it = this.map.values().iterator();
        while (it.hasNext()) {
            it.next().clear();
        }
        this.map.clear();
    }

    public void removeEventListener(String str, d dVar) {
        List<C0019b> list = this.map.get(str);
        if (list == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (C0019b c0019b : list) {
            WeakReference<d> weakReference = c0019b.f1994a;
            if (weakReference != null && weakReference.get() == dVar) {
                arrayList.add(c0019b);
            }
            if (c0019b.f1995b == dVar) {
                arrayList.add(c0019b);
            }
        }
        if (arrayList.size() > 0) {
            list.removeAll(arrayList);
        }
        if (list.size() == 0) {
            this.map.remove(str);
        }
    }
}
