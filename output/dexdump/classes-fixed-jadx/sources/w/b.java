package w;

import android.app.Activity;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Activity f5365a;

    public b(Activity activity) {
        this.f5365a = activity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Activity activity = this.f5365a;
        if (activity.isFinishing() || d.a(activity)) {
            return;
        }
        activity.recreate();
    }
}
