package d0;

import android.graphics.Typeface;
import y.g;
import z.d;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c.a f2856a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Typeface f2857c;

    public a(c.a aVar, Typeface typeface) {
        this.f2856a = aVar;
        this.f2857c = typeface;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g.a aVar = ((d.a) this.f2856a).f6178j0;
        if (aVar != null) {
            aVar.d(this.f2857c);
        }
    }
}
