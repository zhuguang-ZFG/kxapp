package v3;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class i implements t2.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<t2.e> f5341a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5342c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5343d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f5344e;

    public i(String str, ArrayList arrayList) {
        c.a.Z(arrayList, "Header list");
        this.f5341a = arrayList;
        this.f5344e = str;
        this.f5342c = a(-1);
        this.f5343d = -1;
    }

    public final int a(int i5) {
        if (i5 < -1) {
            return -1;
        }
        List<t2.e> list = this.f5341a;
        int size = list.size() - 1;
        boolean zEqualsIgnoreCase = false;
        while (!zEqualsIgnoreCase && i5 < size) {
            i5++;
            String str = this.f5344e;
            zEqualsIgnoreCase = str == null ? true : str.equalsIgnoreCase(list.get(i5).getName());
        }
        if (zEqualsIgnoreCase) {
            return i5;
        }
        return -1;
    }

    @Override // t2.g
    public final t2.e b() {
        int i5 = this.f5342c;
        if (i5 < 0) {
            throw new NoSuchElementException("Iteration already finished.");
        }
        this.f5343d = i5;
        this.f5342c = a(i5);
        return this.f5341a.get(i5);
    }

    @Override // t2.g, java.util.Iterator
    public final boolean hasNext() {
        return this.f5342c >= 0;
    }

    @Override // java.util.Iterator
    public final Object next() {
        return b();
    }

    @Override // java.util.Iterator
    public final void remove() {
        c.a.o("No header to remove", this.f5343d >= 0);
        this.f5341a.remove(this.f5343d);
        this.f5343d = -1;
        this.f5342c--;
    }
}
