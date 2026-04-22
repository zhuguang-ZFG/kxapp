package w1;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static d f5811b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f5812a = new Object();

    public class a implements Handler.Callback {
        public a() {
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            d dVar = d.this;
            b bVar = (b) message.obj;
            synchronized (dVar.f5812a) {
                if (bVar == null) {
                    bVar.getClass();
                    throw null;
                }
            }
            return true;
        }
    }

    public static class b {
    }

    public d() {
        new Handler(Looper.getMainLooper(), new a());
    }

    public final void a() {
        synchronized (this.f5812a) {
        }
    }
}
