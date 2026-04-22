package o3;

import java.net.URI;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class k extends AbstractList<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashSet f4145a = new HashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f4146c = new ArrayList();

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i5, Object obj) {
        URI uri = (URI) obj;
        this.f4146c.add(i5, uri);
        this.f4145a.add(uri);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.f4145a.contains(obj);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i5) {
        return (URI) this.f4146c.get(i5);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i5) {
        ArrayList arrayList = this.f4146c;
        URI uri = (URI) arrayList.remove(i5);
        HashSet hashSet = this.f4145a;
        hashSet.remove(uri);
        if (arrayList.size() != hashSet.size()) {
            hashSet.addAll(arrayList);
        }
        return uri;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i5, Object obj) {
        ArrayList arrayList = this.f4146c;
        URI uri = (URI) obj;
        URI uri2 = (URI) arrayList.set(i5, uri);
        HashSet hashSet = this.f4145a;
        hashSet.remove(uri2);
        hashSet.add(uri);
        if (arrayList.size() != hashSet.size()) {
            hashSet.addAll(arrayList);
        }
        return uri2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f4146c.size();
    }
}
