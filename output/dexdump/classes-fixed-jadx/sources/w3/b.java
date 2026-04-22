package w3;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
@Deprecated
public final class b extends a implements Serializable, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f5829a = new ConcurrentHashMap();

    @Override // w3.c
    public final c a() {
        try {
            return (c) clone();
        } catch (CloneNotSupportedException unused) {
            throw new UnsupportedOperationException("Cloning not supported");
        }
    }

    @Override // w3.d
    public final HashSet c() {
        return new HashSet(this.f5829a.keySet());
    }

    public final b f(Object obj, String str) {
        if (str == null) {
            return this;
        }
        ConcurrentHashMap concurrentHashMap = this.f5829a;
        if (obj != null) {
            concurrentHashMap.put(str, obj);
        } else {
            concurrentHashMap.remove(str);
        }
        return this;
    }

    @Override // w3.c
    public final Object getParameter(String str) {
        return this.f5829a.get(str);
    }

    public final Object clone() {
        b bVar = (b) super.clone();
        for (Map.Entry entry : this.f5829a.entrySet()) {
            bVar.f(entry.getValue(), (String) entry.getKey());
        }
        return bVar;
    }
}
