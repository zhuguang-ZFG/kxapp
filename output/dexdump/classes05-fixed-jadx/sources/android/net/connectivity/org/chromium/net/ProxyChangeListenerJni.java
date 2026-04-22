package android.net.connectivity.org.chromium.net;

import android.net.connectivity.org.chromium.base.JniStaticTestMocker;
import android.net.connectivity.org.chromium.base.NativeLibraryLoadedStatus;
import android.net.connectivity.org.chromium.base.natives.GEN_JNI;
import android.net.connectivity.org.chromium.net.ProxyChangeListener;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
class ProxyChangeListenerJni implements ProxyChangeListener.Natives {
    public static final JniStaticTestMocker<ProxyChangeListener.Natives> TEST_HOOKS = new JniStaticTestMocker<ProxyChangeListener.Natives>() { // from class: android.net.connectivity.org.chromium.net.ProxyChangeListenerJni.1
        @Override // android.net.connectivity.org.chromium.base.JniStaticTestMocker
        public void setInstanceForTesting(ProxyChangeListener.Natives instance) {
            throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
        }
    };
    private static ProxyChangeListener.Natives testInstance;

    ProxyChangeListenerJni() {
    }

    @Override // android.net.connectivity.org.chromium.net.ProxyChangeListener.Natives
    public void proxySettingsChangedTo(long nativePtr, ProxyChangeListener caller, String host, int port, String pacUrl, String[] exclusionList) {
        GEN_JNI.android_net_connectivity_org_chromium_net_ProxyChangeListener_proxySettingsChangedTo(nativePtr, caller, host, port, pacUrl, exclusionList);
    }

    @Override // android.net.connectivity.org.chromium.net.ProxyChangeListener.Natives
    public void proxySettingsChanged(long nativePtr, ProxyChangeListener caller) {
        GEN_JNI.android_net_connectivity_org_chromium_net_ProxyChangeListener_proxySettingsChanged(nativePtr, caller);
    }

    public static ProxyChangeListener.Natives get() {
        NativeLibraryLoadedStatus.checkLoaded();
        return new ProxyChangeListenerJni();
    }
}
