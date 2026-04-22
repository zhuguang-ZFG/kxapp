package f4;

import com.alibaba.sdk.android.oss.common.OSSConstants;
import java.io.IOException;
import java.net.DatagramPacket;
import p.f;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j4.a f3174a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f3175c;

    public c(a aVar, j4.a aVar2) {
        this.f3175c = aVar;
        this.f3174a = aVar2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a aVar = this.f3175c;
        while (f.b(1, aVar.f3170e)) {
            try {
                DatagramPacket datagramPacket = new DatagramPacket(new byte[OSSConstants.DEFAULT_BUFFER_SIZE], OSSConstants.DEFAULT_BUFFER_SIZE);
                aVar.f3171g.receive(datagramPacket);
                a.a(aVar, datagramPacket);
            } catch (IOException e5) {
                if (!aVar.f3171g.isClosed() || f.b(1, aVar.f3170e)) {
                    this.f3174a.onFailed(e5);
                    return;
                }
                return;
            }
        }
    }
}
