package com.hoho.android.usbserial.driver;

import android.util.Pair;
import java.lang.reflect.InvocationTargetException;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class ProbeTable {
    private final Map<Pair<Integer, Integer>, Class<? extends UsbSerialDriver>> mProbeTable = new LinkedHashMap();

    public ProbeTable addDriver(Class<? extends UsbSerialDriver> cls) {
        try {
            try {
                for (Map.Entry entry : ((Map) cls.getMethod("getSupportedDevices", new Class[0]).invoke(null, new Object[0])).entrySet()) {
                    int iIntValue = ((Integer) entry.getKey()).intValue();
                    for (int i5 : (int[]) entry.getValue()) {
                        addProduct(iIntValue, i5, cls);
                    }
                }
                return this;
            } catch (IllegalAccessException e5) {
                throw new RuntimeException(e5);
            } catch (IllegalArgumentException e6) {
                throw new RuntimeException(e6);
            } catch (InvocationTargetException e7) {
                throw new RuntimeException(e7);
            }
        } catch (NoSuchMethodException e8) {
            throw new RuntimeException(e8);
        } catch (SecurityException e9) {
            throw new RuntimeException(e9);
        }
    }

    public ProbeTable addProduct(int i5, int i6, Class<? extends UsbSerialDriver> cls) {
        this.mProbeTable.put(Pair.create(Integer.valueOf(i5), Integer.valueOf(i6)), cls);
        return this;
    }

    public Class<? extends UsbSerialDriver> findDriver(int i5, int i6) {
        return this.mProbeTable.get(Pair.create(Integer.valueOf(i5), Integer.valueOf(i6)));
    }
}
