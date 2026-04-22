package android.net.connectivity.org.chromium.net;

import android.net.connectivity.org.chromium.base.JniStaticTestMocker;
import android.net.connectivity.org.chromium.base.NativeLibraryLoadedStatus;
import android.net.connectivity.org.chromium.base.natives.GEN_JNI;
import android.net.connectivity.org.chromium.net.HttpUtil;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
class HttpUtilJni implements HttpUtil.Natives {
    public static final JniStaticTestMocker<HttpUtil.Natives> TEST_HOOKS = new JniStaticTestMocker<HttpUtil.Natives>() { // from class: android.net.connectivity.org.chromium.net.HttpUtilJni.1
        @Override // android.net.connectivity.org.chromium.base.JniStaticTestMocker
        public void setInstanceForTesting(HttpUtil.Natives instance) {
            throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
        }
    };
    private static HttpUtil.Natives testInstance;

    HttpUtilJni() {
    }

    @Override // android.net.connectivity.org.chromium.net.HttpUtil.Natives
    public boolean isAllowedHeader(String headerName, String headerValue) {
        return GEN_JNI.android_net_connectivity_org_chromium_net_HttpUtil_isAllowedHeader(headerName, headerValue);
    }

    public static HttpUtil.Natives get() {
        NativeLibraryLoadedStatus.checkLoaded();
        return new HttpUtilJni();
    }
}
