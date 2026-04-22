package android.net.connectivity.org.chromium.base;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
public interface UnownedUserData {
    default void onDetachedFromHost(UnownedUserDataHost host) {
    }

    default boolean informOnDetachmentFromHost() {
        return true;
    }
}
