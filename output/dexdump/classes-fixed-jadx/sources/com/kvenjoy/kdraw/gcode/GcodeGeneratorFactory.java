package com.kvenjoy.kdraw.gcode;

import com.kvenjoy.drawsoft.lib.font.j;
import com.kvenjoy.kdraw.machine.machines.Machine;
import java.util.List;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class GcodeGeneratorFactory {
    public static j2.a createGcodeGenerator(Machine machine, List<j> list) {
        return new NetGcodeGenerator(machine, list, false);
    }

    public static j2.a createGcodeGenerator(Machine machine, List<j> list, boolean z5) {
        return new NetGcodeGenerator(machine, list, z5);
    }
}
