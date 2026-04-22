package d0;

import android.os.Handler;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class n<T> implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Callable<T> f2894a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f0.a<T> f2895c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Handler f2896d;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ f0.a f2897a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Object f2898c;

        public a(f0.a aVar, Object obj) {
            this.f2897a = aVar;
            this.f2898c = obj;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public final void run() {
            this.f2897a.accept(this.f2898c);
        }
    }

    public n(Handler handler, h hVar, i iVar) {
        this.f2894a = hVar;
        this.f2895c = iVar;
        this.f2896d = handler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        T tCall;
        try {
            tCall = this.f2894a.call();
        } catch (Exception unused) {
            tCall = null;
        }
        this.f2896d.post(new a(this.f2895c, tCall));
    }
}
