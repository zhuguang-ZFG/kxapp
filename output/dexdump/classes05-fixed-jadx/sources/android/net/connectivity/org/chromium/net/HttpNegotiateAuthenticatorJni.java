package android.net.connectivity.org.chromium.net;

import android.net.connectivity.org.chromium.base.JniStaticTestMocker;
import android.net.connectivity.org.chromium.base.NativeLibraryLoadedStatus;
import android.net.connectivity.org.chromium.base.natives.GEN_JNI;
import android.net.connectivity.org.chromium.net.HttpNegotiateAuthenticator;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
class HttpNegotiateAuthenticatorJni implements HttpNegotiateAuthenticator.Natives {
    public static final JniStaticTestMocker<HttpNegotiateAuthenticator.Natives> TEST_HOOKS = new JniStaticTestMocker<HttpNegotiateAuthenticator.Natives>() { // from class: android.net.connectivity.org.chromium.net.HttpNegotiateAuthenticatorJni.1
        @Override // android.net.connectivity.org.chromium.base.JniStaticTestMocker
        public void setInstanceForTesting(HttpNegotiateAuthenticator.Natives instance) {
            throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
        }
    };
    private static HttpNegotiateAuthenticator.Natives testInstance;

    HttpNegotiateAuthenticatorJni() {
    }

    @Override // android.net.connectivity.org.chromium.net.HttpNegotiateAuthenticator.Natives
    public void setResult(long nativeJavaNegotiateResultWrapper, HttpNegotiateAuthenticator caller, int status, String authToken) {
        GEN_JNI.android_net_connectivity_org_chromium_net_HttpNegotiateAuthenticator_setResult(nativeJavaNegotiateResultWrapper, caller, status, authToken);
    }

    public static HttpNegotiateAuthenticator.Natives get() {
        NativeLibraryLoadedStatus.checkLoaded();
        return new HttpNegotiateAuthenticatorJni();
    }
}
