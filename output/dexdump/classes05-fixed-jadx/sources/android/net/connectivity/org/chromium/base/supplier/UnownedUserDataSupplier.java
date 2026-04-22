package android.net.connectivity.org.chromium.base.supplier;

import android.net.connectivity.org.chromium.base.UnownedUserData;
import android.net.connectivity.org.chromium.base.UnownedUserDataHost;
import android.net.connectivity.org.chromium.base.UnownedUserDataKey;
import android.net.connectivity.org.chromium.base.lifetime.DestroyChecker;
import android.net.connectivity.org.chromium.base.lifetime.Destroyable;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
public abstract class UnownedUserDataSupplier<E> extends ObservableSupplierImpl<E> implements Destroyable, UnownedUserData {
    private final DestroyChecker mDestroyChecker = new DestroyChecker();
    private final UnownedUserDataKey<UnownedUserDataSupplier<E>> mUudKey;

    /* JADX WARN: Multi-variable type inference failed */
    protected UnownedUserDataSupplier(UnownedUserDataKey<? extends UnownedUserDataSupplier<E>> unownedUserDataKey) {
        this.mUudKey = unownedUserDataKey;
    }

    public void attach(UnownedUserDataHost host) {
        this.mDestroyChecker.checkNotDestroyed();
        this.mUudKey.attachToHost(host, this);
    }

    @Override // android.net.connectivity.org.chromium.base.lifetime.Destroyable
    public void destroy() {
        this.mDestroyChecker.destroy();
        this.mUudKey.detachFromAllHosts(this);
    }
}
