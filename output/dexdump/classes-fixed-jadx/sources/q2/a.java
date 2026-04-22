package q2;

import com.kvenjoy.drawsoft.lib.remote.DrawFileItem;
import com.kvenjoy.drawsoft.lib.remote.FileStatus;
import com.kvenjoy.drawsoft.lib.remote.pck.UUIDPck;
import d4.b;
import java.io.File;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class a extends UUIDPck {
    @Override // com.kvenjoy.drawsoft.lib.remote.pck.UUIDPck, com.kvenjoy.drawsoft.lib.remote.pck.Pck
    public final void read(b bVar) {
        super.read(bVar);
        if (bVar.e() <= 0) {
            return;
        }
        new DrawFileItem(new File(bVar.f())).status = FileStatus.valueOf(bVar.f());
        throw null;
    }

    @Override // com.kvenjoy.drawsoft.lib.remote.pck.UUIDPck, com.kvenjoy.drawsoft.lib.remote.pck.Pck
    public final void write(b bVar) {
        super.write(bVar);
        throw null;
    }
}
