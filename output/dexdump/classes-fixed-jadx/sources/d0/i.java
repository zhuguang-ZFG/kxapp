package d0;

import d0.j;
import java.util.ArrayList;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class i implements f0.a<j.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f2877a;

    public i(String str) {
        this.f2877a = str;
    }

    @Override // f0.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void accept(j.a aVar) {
        synchronized (j.f2880c) {
            n.h<String, ArrayList<f0.a<j.a>>> hVar = j.f2881d;
            ArrayList<f0.a<j.a>> orDefault = hVar.getOrDefault(this.f2877a, null);
            if (orDefault == null) {
                return;
            }
            hVar.remove(this.f2877a);
            for (int i5 = 0; i5 < orDefault.size(); i5++) {
                orDefault.get(i5).accept(aVar);
            }
        }
    }
}
