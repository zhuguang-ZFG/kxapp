package android.net.connectivity.org.chromium.base;

import android.net.connectivity.org.chromium.base.JavaHandlerThread;
import android.net.connectivity.org.chromium.base.natives.GEN_JNI;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
class JavaHandlerThreadJni implements JavaHandlerThread.Natives {
    public static final JniStaticTestMocker<JavaHandlerThread.Natives> TEST_HOOKS = new JniStaticTestMocker<JavaHandlerThread.Natives>() { // from class: android.net.connectivity.org.chromium.base.JavaHandlerThreadJni.1
        @Override // android.net.connectivity.org.chromium.base.JniStaticTestMocker
        public void setInstanceForTesting(JavaHandlerThread.Natives instance) {
            throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
        }
    };
    private static JavaHandlerThread.Natives testInstance;

    JavaHandlerThreadJni() {
    }

    @Override // android.net.connectivity.org.chromium.base.JavaHandlerThread.Natives
    public void initializeThread(long nativeJavaHandlerThread, long nativeEvent) {
        GEN_JNI.android_net_connectivity_org_chromium_base_JavaHandlerThread_initializeThread(nativeJavaHandlerThread, nativeEvent);
    }

    @Override // android.net.connectivity.org.chromium.base.JavaHandlerThread.Natives
    public void onLooperStopped(long nativeJavaHandlerThread) {
        GEN_JNI.android_net_connectivity_org_chromium_base_JavaHandlerThread_onLooperStopped(nativeJavaHandlerThread);
    }

    public static JavaHandlerThread.Natives get() {
        NativeLibraryLoadedStatus.checkLoaded();
        return new JavaHandlerThreadJni();
    }
}
