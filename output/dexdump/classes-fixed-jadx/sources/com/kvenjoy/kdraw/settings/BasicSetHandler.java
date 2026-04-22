package com.kvenjoy.kdraw.settings;

import android.content.Context;
import android.view.View;
import com.kvenjoy.kdraw.machine.machines.Machine;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public abstract class BasicSetHandler {
    protected Context context;
    protected Machine machine;

    public BasicSetHandler(Context context, View view, Machine machine) {
        this.context = context;
        this.machine = machine;
    }

    public void destroy() {
        this.context = null;
    }
}
