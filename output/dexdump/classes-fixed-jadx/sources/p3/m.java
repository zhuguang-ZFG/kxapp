package p3;

import java.io.Serializable;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f4335a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Serializable f4336b;

    public /* synthetic */ m() {
        this.f4335a = new LinkedList();
        this.f4336b = new HashMap();
    }

    public /* synthetic */ m(c.a aVar, String str) {
        this.f4335a = aVar;
        this.f4336b = str;
    }

    public final void a(Object obj) {
        Map map = (Map) this.f4336b;
        Object objRemove = map.remove(obj.getClass());
        if (objRemove != null) {
            ((LinkedList) this.f4335a).remove(objRemove);
        }
        map.put(obj.getClass(), obj);
    }
}
