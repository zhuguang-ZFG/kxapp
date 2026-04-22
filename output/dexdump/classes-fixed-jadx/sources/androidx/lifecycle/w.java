package androidx.lifecycle;

import java.io.Closeable;
import java.io.IOException;
import java.util.HashMap;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public abstract class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f1514a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile boolean f1515b = false;

    public void a() {
    }

    public final void b(Object obj) {
        Object obj2;
        synchronized (this.f1514a) {
            obj2 = this.f1514a.get("androidx.lifecycle.savedstate.vm.tag");
            if (obj2 == null) {
                this.f1514a.put("androidx.lifecycle.savedstate.vm.tag", obj);
            }
        }
        if (obj2 != null) {
            obj = obj2;
        }
        if (this.f1515b && (obj instanceof Closeable)) {
            try {
                ((Closeable) obj).close();
            } catch (IOException e5) {
                throw new RuntimeException(e5);
            }
        }
    }
}
