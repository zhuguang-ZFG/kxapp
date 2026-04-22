package com.kvenjoy.drawsoft.lib.remote.pck;

import d4.b;
import m2.a;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
@a
public class ResponseFilePck extends UUIDPck {
    public int fileSize;

    public ResponseFilePck(int i5) {
        super(i5);
    }

    @Override // com.kvenjoy.drawsoft.lib.remote.pck.UUIDPck, com.kvenjoy.drawsoft.lib.remote.pck.Pck
    public void read(b bVar) {
        super.read(bVar);
        this.fileSize = bVar.e();
    }

    @Override // com.kvenjoy.drawsoft.lib.remote.pck.UUIDPck, com.kvenjoy.drawsoft.lib.remote.pck.Pck
    public void write(b bVar) {
        super.write(bVar);
        bVar.l(this.fileSize);
    }
}
