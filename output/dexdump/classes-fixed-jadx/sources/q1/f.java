package q1;

import android.view.View;
import g0.p;
import g0.v;
import g0.y;
import java.util.WeakHashMap;
import p1.n;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class f implements n.b {
    @Override // p1.n.b
    public final y a(View view, y yVar, n.c cVar) {
        cVar.f4295d = yVar.a() + cVar.f4295d;
        WeakHashMap<View, v> weakHashMap = p.f3208a;
        boolean z5 = view.getLayoutDirection() == 1;
        int iB = yVar.b();
        int iC = yVar.c();
        int i5 = cVar.f4292a + (z5 ? iC : iB);
        cVar.f4292a = i5;
        int i6 = cVar.f4294c;
        if (!z5) {
            iB = iC;
        }
        int i7 = i6 + iB;
        cVar.f4294c = i7;
        view.setPaddingRelative(i5, cVar.f4293b, i7, cVar.f4295d);
        return yVar;
    }
}
