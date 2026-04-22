package y;

import android.graphics.Typeface;
import y.g;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Typeface f6050a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g.a f6051c;

    public e(g.a aVar, Typeface typeface) {
        this.f6051c = aVar;
        this.f6050a = typeface;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f6051c.d(this.f6050a);
    }
}
