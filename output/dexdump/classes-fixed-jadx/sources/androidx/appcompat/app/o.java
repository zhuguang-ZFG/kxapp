package androidx.appcompat.app;

import android.view.View;
import android.view.ViewGroup;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class o implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f262a;

    public class a extends c.a {
        public a() {
        }

        @Override // g0.w
        public final void a() {
            o oVar = o.this;
            oVar.f262a.f221p.setAlpha(1.0f);
            l lVar = oVar.f262a;
            lVar.f224s.d(null);
            lVar.f224s = null;
        }

        @Override // c.a, g0.w
        public final void g() {
            o.this.f262a.f221p.setVisibility(0);
        }
    }

    public o(l lVar) {
        this.f262a = lVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0025  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z5;
        ViewGroup viewGroup;
        l lVar = this.f262a;
        lVar.f222q.showAtLocation(lVar.f221p, 55, 0, 0);
        g0.v vVar = lVar.f224s;
        if (vVar != null) {
            vVar.b();
        }
        if (!lVar.f225u || (viewGroup = lVar.f226v) == null) {
            z5 = false;
        } else {
            WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
            if (viewGroup.isLaidOut()) {
                z5 = true;
            }
        }
        if (!z5) {
            lVar.f221p.setAlpha(1.0f);
            lVar.f221p.setVisibility(0);
            return;
        }
        lVar.f221p.setAlpha(0.0f);
        g0.v vVarA = g0.p.a(lVar.f221p);
        vVarA.a(1.0f);
        lVar.f224s = vVarA;
        vVarA.d(new a());
    }
}
