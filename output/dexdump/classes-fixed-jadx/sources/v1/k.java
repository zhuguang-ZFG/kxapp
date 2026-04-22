package v1;

import android.graphics.Canvas;
import android.graphics.Matrix;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import v1.l;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class k extends l.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f5294b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Matrix f5295c;

    public k(ArrayList arrayList, Matrix matrix) {
        this.f5294b = arrayList;
        this.f5295c = matrix;
    }

    @Override // v1.l.f
    public final void a(Matrix matrix, u1.a aVar, int i5, Canvas canvas) {
        Iterator it = this.f5294b.iterator();
        while (it.hasNext()) {
            ((l.f) it.next()).a(this.f5295c, aVar, i5, canvas);
        }
    }
}
