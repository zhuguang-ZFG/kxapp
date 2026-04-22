package androidx.fragment.app;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.LayoutInflater;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public abstract class t<E> extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Activity f1380a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f1381c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Handler f1382d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final x f1383e;

    public abstract n d();

    public abstract LayoutInflater e();

    public abstract boolean f(String str);

    public abstract void g();

    public t(n nVar) {
        Handler handler = new Handler();
        this.f1383e = new x();
        this.f1380a = nVar;
        if (nVar == null) {
            throw new NullPointerException("context == null");
        }
        this.f1381c = nVar;
        this.f1382d = handler;
    }
}
