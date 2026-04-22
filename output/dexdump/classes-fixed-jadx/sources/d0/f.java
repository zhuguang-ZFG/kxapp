package d0;

import android.content.Context;
import d0.j;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class f implements Callable<j.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f2868a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f2869b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f2870c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f2871d;

    public f(String str, Context context, e eVar, int i5) {
        this.f2868a = str;
        this.f2869b = context;
        this.f2870c = eVar;
        this.f2871d = i5;
    }

    @Override // java.util.concurrent.Callable
    public final j.a call() {
        return j.a(this.f2868a, this.f2869b, this.f2870c, this.f2871d);
    }
}
