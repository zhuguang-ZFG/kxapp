package android.net.connectivity.org.chromium.base;

import android.net.connectivity.org.chromium.base.JavaExceptionReporter;
import android.net.connectivity.org.chromium.base.natives.GEN_JNI;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
class JavaExceptionReporterJni implements JavaExceptionReporter.Natives {
    public static final JniStaticTestMocker<JavaExceptionReporter.Natives> TEST_HOOKS = new JniStaticTestMocker<JavaExceptionReporter.Natives>() { // from class: android.net.connectivity.org.chromium.base.JavaExceptionReporterJni.1
        @Override // android.net.connectivity.org.chromium.base.JniStaticTestMocker
        public void setInstanceForTesting(JavaExceptionReporter.Natives instance) {
            throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
        }
    };
    private static JavaExceptionReporter.Natives testInstance;

    JavaExceptionReporterJni() {
    }

    @Override // android.net.connectivity.org.chromium.base.JavaExceptionReporter.Natives
    public void reportJavaException(boolean crashAfterReport, Throwable e) {
        GEN_JNI.android_net_connectivity_org_chromium_base_JavaExceptionReporter_reportJavaException(crashAfterReport, e);
    }

    @Override // android.net.connectivity.org.chromium.base.JavaExceptionReporter.Natives
    public void reportJavaStackTrace(String stackTrace) {
        GEN_JNI.android_net_connectivity_org_chromium_base_JavaExceptionReporter_reportJavaStackTrace(stackTrace);
    }

    public static JavaExceptionReporter.Natives get() {
        NativeLibraryLoadedStatus.checkLoaded();
        return new JavaExceptionReporterJni();
    }
}
