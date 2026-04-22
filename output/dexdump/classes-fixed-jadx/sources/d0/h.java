package d0;

import android.content.Context;
import d0.j;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class h implements Callable<j.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f2873a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f2874b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f2875c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f2876d;

    public h(String str, Context context, e eVar, int i5) {
        this.f2873a = str;
        this.f2874b = context;
        this.f2875c = eVar;
        this.f2876d = i5;
    }

    @Override // java.util.concurrent.Callable
    public final j.a call() {
        return j.a(this.f2873a, this.f2874b, this.f2875c, this.f2876d);
    }
}
