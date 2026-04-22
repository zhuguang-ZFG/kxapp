package android.net;

import android.annotation.SystemApi;
import android.net.connectivity.android.net.QosSocketFilter;
import java.net.InetAddress;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
@SystemApi
public abstract class QosFilter {
    public abstract Network getNetwork();

    public abstract boolean matchesLocalAddress(InetAddress inetAddress, int i, int i2);

    public abstract boolean matchesRemoteAddress(InetAddress inetAddress, int i, int i2);

    public abstract int validate();

    protected QosFilter() {
        if (!(this instanceof QosSocketFilter)) {
            throw new UnsupportedOperationException("Unsupported QosFilter type: " + getClass().getName());
        }
    }

    public boolean matchesProtocol(int protocol) {
        return false;
    }
}
