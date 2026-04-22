package n;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class f<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap<K, V> f3904a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3905b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3906c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3907d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3908e;

    public f(int i5) {
        if (i5 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.f3906c = i5;
        this.f3904a = new LinkedHashMap<>(0, 0.75f, true);
    }

    public final V a(K k5) {
        if (k5 == null) {
            throw new NullPointerException("key == null");
        }
        synchronized (this) {
            V v5 = this.f3904a.get(k5);
            if (v5 != null) {
                this.f3907d++;
                return v5;
            }
            this.f3908e++;
            return null;
        }
    }

    public final V b(K k5, V v5) {
        V vPut;
        if (k5 == null) {
            throw new NullPointerException("key == null || value == null");
        }
        synchronized (this) {
            this.f3905b++;
            vPut = this.f3904a.put(k5, v5);
            if (vPut != null) {
                this.f3905b--;
            }
        }
        c(this.f3906c);
        return vPut;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0062, code lost:
    
        throw new java.lang.IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results!");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(int i5) {
        while (true) {
            synchronized (this) {
                if (this.f3905b >= 0 && (!this.f3904a.isEmpty() || this.f3905b == 0)) {
                    if (this.f3905b <= i5 || this.f3904a.isEmpty()) {
                        break;
                    }
                    Map.Entry<K, V> next = this.f3904a.entrySet().iterator().next();
                    K key = next.getKey();
                    next.getValue();
                    this.f3904a.remove(key);
                    this.f3905b--;
                } else {
                    break;
                }
            }
        }
    }

    public final synchronized String toString() {
        int i5;
        int i6;
        i5 = this.f3907d;
        i6 = this.f3908e + i5;
        return String.format(Locale.US, "LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", Integer.valueOf(this.f3906c), Integer.valueOf(this.f3907d), Integer.valueOf(this.f3908e), Integer.valueOf(i6 != 0 ? (i5 * 100) / i6 : 0));
    }
}
