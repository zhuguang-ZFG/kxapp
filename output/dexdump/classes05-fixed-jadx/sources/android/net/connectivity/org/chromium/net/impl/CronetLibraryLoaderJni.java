package android.net.connectivity.org.chromium.net.impl;

import android.net.connectivity.org.chromium.base.JniStaticTestMocker;
import android.net.connectivity.org.chromium.base.NativeLibraryLoadedStatus;
import android.net.connectivity.org.chromium.base.natives.GEN_JNI;
import android.net.connectivity.org.chromium.net.impl.CronetLibraryLoader;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
class CronetLibraryLoaderJni implements CronetLibraryLoader.Natives {
    public static final JniStaticTestMocker<CronetLibraryLoader.Natives> TEST_HOOKS = new JniStaticTestMocker<CronetLibraryLoader.Natives>() { // from class: android.net.connectivity.org.chromium.net.impl.CronetLibraryLoaderJni.1
        @Override // android.net.connectivity.org.chromium.base.JniStaticTestMocker
        public void setInstanceForTesting(CronetLibraryLoader.Natives instance) {
            throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
        }
    };
    private static CronetLibraryLoader.Natives testInstance;

    CronetLibraryLoaderJni() {
    }

    @Override // android.net.connectivity.org.chromium.net.impl.CronetLibraryLoader.Natives
    public void cronetInitOnInitThread() {
        GEN_JNI.android_net_connectivity_org_chromium_net_impl_CronetLibraryLoader_cronetInitOnInitThread();
    }

    @Override // android.net.connectivity.org.chromium.net.impl.CronetLibraryLoader.Natives
    public String getCronetVersion() {
        return GEN_JNI.android_net_connectivity_org_chromium_net_impl_CronetLibraryLoader_getCronetVersion();
    }

    public static CronetLibraryLoader.Natives get() {
        NativeLibraryLoadedStatus.checkLoaded();
        return new CronetLibraryLoaderJni();
    }
}
