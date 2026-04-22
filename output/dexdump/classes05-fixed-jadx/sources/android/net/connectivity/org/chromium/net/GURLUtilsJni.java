package android.net.connectivity.org.chromium.net;

import android.net.connectivity.org.chromium.base.JniStaticTestMocker;
import android.net.connectivity.org.chromium.base.NativeLibraryLoadedStatus;
import android.net.connectivity.org.chromium.base.natives.GEN_JNI;
import android.net.connectivity.org.chromium.net.GURLUtils;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
public class GURLUtilsJni implements GURLUtils.Natives {
    public static final JniStaticTestMocker<GURLUtils.Natives> TEST_HOOKS = new JniStaticTestMocker<GURLUtils.Natives>() { // from class: android.net.connectivity.org.chromium.net.GURLUtilsJni.1
        @Override // android.net.connectivity.org.chromium.base.JniStaticTestMocker
        public void setInstanceForTesting(GURLUtils.Natives instance) {
            throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
        }
    };
    private static GURLUtils.Natives testInstance;

    @Override // android.net.connectivity.org.chromium.net.GURLUtils.Natives
    public String getOrigin(String url) {
        return GEN_JNI.android_net_connectivity_org_chromium_net_GURLUtils_getOrigin(url);
    }

    public static GURLUtils.Natives get() {
        NativeLibraryLoadedStatus.checkLoaded();
        return new GURLUtilsJni();
    }
}
