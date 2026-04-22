package b4;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class a<T> implements Iterable<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f1918a;

    public a(int i5) {
        this.f1918a = new ArrayList();
        this.f1918a = new ArrayList(i5);
    }

    public final int a() {
        return this.f1918a.size();
    }

    public final void b(Object... objArr) {
        for (Object obj : objArr) {
            this.f1918a.add(obj);
        }
        a();
    }

    public final void c(int i5, Integer num) {
        ArrayList arrayList = this.f1918a;
        if (i5 > arrayList.size() - 1) {
            while (arrayList.size() < i5 + 1) {
                arrayList.add(null);
            }
        }
        arrayList.set(i5, num);
    }

    public final Object clone() {
        a aVar = new a(a());
        Iterator it = this.f1918a.iterator();
        while (it.hasNext()) {
            aVar.b(it.next());
        }
        return aVar;
    }

    public final T get(int i5) {
        return (T) this.f1918a.get(i5);
    }

    @Override // java.lang.Iterable
    public final Iterator<T> iterator() {
        return this.f1918a.iterator();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Array[");
        StringBuilder sb2 = new StringBuilder();
        for (int i5 = 0; i5 < a(); i5++) {
            sb2.append(get(i5).toString());
            if (i5 != a() - 1) {
                sb2.append(",");
            }
        }
        sb.append(sb2.toString());
        sb.append("]");
        return sb.toString();
    }
}
