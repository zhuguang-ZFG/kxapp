package com.kvenjoy.drawsoft.lib.remote.pck;

import d4.b;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import m2.a;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
@a
public class PckManager {
    private static PckManager inst;
    private Map<Integer, Class<? extends Pck>> pckDefines = new HashMap();

    public PckManager() {
        add(1, StatusPck.class);
        add(2, MachineListPck.class);
        add(3, PrintPck.class);
        add(4, FilePck.class);
        add(5, ResponseFilePck.class);
        add(6, SettingsPck.class);
        add(7, TogglePrintPck.class);
        add(8, StopPrintPck.class);
        add(9, q2.a.class);
    }

    public static PckManager getInst() {
        if (inst == null) {
            inst = new PckManager();
        }
        return inst;
    }

    public void add(int i5, Class<? extends Pck> cls) {
        this.pckDefines.put(Integer.valueOf(i5), cls);
    }

    public Pck newPck(Class<? extends Pck> cls) {
        int iIntValue;
        Iterator<Integer> it = this.pckDefines.keySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                iIntValue = 0;
                break;
            }
            iIntValue = it.next().intValue();
            if (this.pckDefines.get(Integer.valueOf(iIntValue)) == cls) {
                break;
            }
        }
        try {
            return cls.getConstructor(Integer.TYPE).newInstance(Integer.valueOf(iIntValue));
        } catch (IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e5) {
            e5.printStackTrace();
            return null;
        }
    }

    public Pck parse(int i5, b bVar, p2.a aVar) {
        Class<? extends Pck> cls = this.pckDefines.get(Integer.valueOf(i5));
        if (cls == null) {
            return null;
        }
        try {
            Pck pckNewInstance = cls.getConstructor(Integer.TYPE).newInstance(Integer.valueOf(i5));
            pckNewInstance.getClass();
            pckNewInstance.read(bVar);
            return pckNewInstance;
        } catch (IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e5) {
            e5.printStackTrace();
            return null;
        }
    }
}
