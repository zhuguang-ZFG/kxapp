package androidx.fragment.app;

import android.view.View;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class j0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1325a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ArrayList f1326c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f1327d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f1328e;
    public final /* synthetic */ ArrayList f;

    public j0(int i5, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4) {
        this.f1325a = i5;
        this.f1326c = arrayList;
        this.f1327d = arrayList2;
        this.f1328e = arrayList3;
        this.f = arrayList4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        for (int i5 = 0; i5 < this.f1325a; i5++) {
            View view = (View) this.f1326c.get(i5);
            String str = (String) this.f1327d.get(i5);
            WeakHashMap<View, g0.v> weakHashMap = g0.p.f3208a;
            view.setTransitionName(str);
            ((View) this.f1328e.get(i5)).setTransitionName((String) this.f.get(i5));
        }
    }
}
