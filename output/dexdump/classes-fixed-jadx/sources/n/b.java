package n;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import n.g;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class b<K, V> extends h<K, V> implements Map<K, V> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public a f3889i;

    public b() {
    }

    public b(b bVar) {
        if (bVar != null) {
            int i5 = bVar.f3928d;
            b(this.f3928d + i5);
            if (this.f3928d != 0) {
                for (int i6 = 0; i6 < i5; i6++) {
                    put(bVar.h(i6), bVar.j(i6));
                }
            } else if (i5 > 0) {
                System.arraycopy(bVar.f3926a, 0, this.f3926a, 0, i5);
                System.arraycopy(bVar.f3927c, 0, this.f3927c, 0, i5 << 1);
                this.f3928d = i5;
            }
        }
    }

    @Override // java.util.Map
    public final void putAll(Map<? extends K, ? extends V> map) {
        b(map.size() + this.f3928d);
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        if (this.f3889i == null) {
            this.f3889i = new a(this);
        }
        a aVar = this.f3889i;
        if (aVar.f3909a == null) {
            aVar.f3909a = new g.b();
        }
        return aVar.f3909a;
    }

    @Override // java.util.Map
    public final Set<K> keySet() {
        if (this.f3889i == null) {
            this.f3889i = new a(this);
        }
        a aVar = this.f3889i;
        if (aVar.f3910b == null) {
            aVar.f3910b = new g.c();
        }
        return aVar.f3910b;
    }

    @Override // java.util.Map
    public final Collection<V> values() {
        if (this.f3889i == null) {
            this.f3889i = new a(this);
        }
        a aVar = this.f3889i;
        if (aVar.f3911c == null) {
            aVar.f3911c = new g.e();
        }
        return aVar.f3911c;
    }
}
