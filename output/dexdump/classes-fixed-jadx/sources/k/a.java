package k;

import java.util.HashMap;
import k.b;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class a<K, V> extends b<K, V> {
    public final HashMap<K, b.c<K, V>> f = new HashMap<>();

    @Override // k.b
    public final b.c<K, V> a(K k5) {
        return this.f.get(k5);
    }

    @Override // k.b
    public final V b(K k5) {
        V v5 = (V) super.b(k5);
        this.f.remove(k5);
        return v5;
    }

    public final V c(K k5, V v5) {
        b.c<K, V> cVarA = a(k5);
        if (cVarA != null) {
            return cVarA.f3536c;
        }
        HashMap<K, b.c<K, V>> map = this.f;
        b.c<K, V> cVar = new b.c<>(k5, v5);
        this.f3534e++;
        b.c<K, V> cVar2 = this.f3532c;
        if (cVar2 == null) {
            this.f3531a = cVar;
        } else {
            cVar2.f3537d = cVar;
            cVar.f3538e = cVar2;
        }
        this.f3532c = cVar;
        map.put(k5, cVar);
        return null;
    }
}
