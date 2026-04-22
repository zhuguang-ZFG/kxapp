package com.kvenjoy.drawsoft.lib.font;

import java.io.File;
import java.io.FileInputStream;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f2522a = new HashMap();

    public class a implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
            Iterator it = d.f2522a.values().iterator();
            while (it.hasNext()) {
                c cVar = (c) ((SoftReference) it.next()).get();
                if (cVar != null) {
                    cVar.destroy();
                }
            }
        }
    }

    static {
        Runtime.getRuntime().addShutdownHook(new Thread(new a()));
    }

    public static void a() {
        HashMap map = f2522a;
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            c cVar = (c) ((SoftReference) it.next()).get();
            if (cVar != null) {
                cVar.destroy();
            }
        }
        map.clear();
    }

    public static c b(String str) {
        HashMap map = f2522a;
        if (map.containsKey(str)) {
            c cVar = (c) ((SoftReference) map.get(str)).get();
            if (cVar != null) {
                return cVar;
            }
            map.remove(str);
            System.out.println("GcodeFont ：" + str + " was destroyed, now create");
        }
        c cVar2 = new c();
        cVar2.fileName = str;
        File file = new File(k2.b.f3558a.getGcodeFontsPath(), str);
        if (!file.exists()) {
            return null;
        }
        try {
            cVar2.read(new FileInputStream(file));
            map.put(str, new SoftReference(cVar2));
            return cVar2;
        } catch (Exception unused) {
            return null;
        }
    }
}
