package androidx.lifecycle;

import java.io.Closeable;
import java.io.IOException;
import java.util.HashMap;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap<String, w> f1521a = new HashMap<>();

    public final void a() {
        for (w wVar : this.f1521a.values()) {
            wVar.f1515b = true;
            HashMap map = wVar.f1514a;
            if (map != null) {
                synchronized (map) {
                    for (Object obj : wVar.f1514a.values()) {
                        if (obj instanceof Closeable) {
                            try {
                                ((Closeable) obj).close();
                            } catch (IOException e5) {
                                throw new RuntimeException(e5);
                            }
                        }
                    }
                }
            }
            wVar.a();
        }
        this.f1521a.clear();
    }
}
