package com.kvenjoy.drawsoft.lib.remote.pck;

import d4.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import m2.a;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
@a
public class MachineListPck extends Pck {
    public List<RemoteMachine> list;

    public MachineListPck(int i5) {
        super(i5);
        this.list = new ArrayList();
    }

    @Override // com.kvenjoy.drawsoft.lib.remote.pck.Pck
    public void read(b bVar) {
        super.read(bVar);
        int iE = bVar.e();
        for (int i5 = 0; i5 < iE; i5++) {
            RemoteMachine remoteMachine = new RemoteMachine();
            remoteMachine.read(bVar);
            this.list.add(remoteMachine);
        }
    }

    @Override // com.kvenjoy.drawsoft.lib.remote.pck.Pck
    public void write(b bVar) {
        super.write(bVar);
        bVar.l(this.list.size());
        Iterator<RemoteMachine> it = this.list.iterator();
        while (it.hasNext()) {
            it.next().write(bVar);
        }
    }
}
