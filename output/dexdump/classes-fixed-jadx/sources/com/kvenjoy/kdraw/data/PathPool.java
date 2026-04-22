package com.kvenjoy.kdraw.data;

import com.kvenjoy.drawsoft.lib.font.j;
import f0.c;
import f0.d;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class PathPool {
    private static final c<j> pathPool = new d(100000);

    public static void recycle(j jVar) {
        jVar.o();
        pathPool.a(jVar);
    }

    public static void recycle(List<j> list) {
        Iterator<j> it = list.iterator();
        while (it.hasNext()) {
            recycle(it.next());
        }
        list.clear();
    }

    public static j obtain() {
        j jVarB = pathPool.b();
        return jVarB == null ? new j(new float[4], new byte[2], 4, 2) : jVarB;
    }
}
