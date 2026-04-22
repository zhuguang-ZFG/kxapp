package android.net.connectivity.org.chromium.base;

import android.net.connectivity.org.chromium.base.EarlyTraceEvent;
import android.net.connectivity.org.chromium.base.natives.GEN_JNI;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
class EarlyTraceEventJni implements EarlyTraceEvent.Natives {
    public static final JniStaticTestMocker<EarlyTraceEvent.Natives> TEST_HOOKS = new JniStaticTestMocker<EarlyTraceEvent.Natives>() { // from class: android.net.connectivity.org.chromium.base.EarlyTraceEventJni.1
        @Override // android.net.connectivity.org.chromium.base.JniStaticTestMocker
        public void setInstanceForTesting(EarlyTraceEvent.Natives instance) {
            throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
        }
    };
    private static EarlyTraceEvent.Natives testInstance;

    EarlyTraceEventJni() {
    }

    @Override // android.net.connectivity.org.chromium.base.EarlyTraceEvent.Natives
    public void recordEarlyBeginEvent(String name, long timeNanos, int threadId, long threadMillis) {
        GEN_JNI.android_net_connectivity_org_chromium_base_EarlyTraceEvent_recordEarlyBeginEvent(name, timeNanos, threadId, threadMillis);
    }

    @Override // android.net.connectivity.org.chromium.base.EarlyTraceEvent.Natives
    public void recordEarlyEndEvent(String name, long timeNanos, int threadId, long threadMillis) {
        GEN_JNI.android_net_connectivity_org_chromium_base_EarlyTraceEvent_recordEarlyEndEvent(name, timeNanos, threadId, threadMillis);
    }

    @Override // android.net.connectivity.org.chromium.base.EarlyTraceEvent.Natives
    public void recordEarlyToplevelBeginEvent(String name, long timeNanos, int threadId, long threadMillis) {
        GEN_JNI.android_net_connectivity_org_chromium_base_EarlyTraceEvent_recordEarlyToplevelBeginEvent(name, timeNanos, threadId, threadMillis);
    }

    @Override // android.net.connectivity.org.chromium.base.EarlyTraceEvent.Natives
    public void recordEarlyToplevelEndEvent(String name, long timeNanos, int threadId, long threadMillis) {
        GEN_JNI.android_net_connectivity_org_chromium_base_EarlyTraceEvent_recordEarlyToplevelEndEvent(name, timeNanos, threadId, threadMillis);
    }

    @Override // android.net.connectivity.org.chromium.base.EarlyTraceEvent.Natives
    public void recordEarlyAsyncBeginEvent(String name, long id, long timeNanos) {
        GEN_JNI.android_net_connectivity_org_chromium_base_EarlyTraceEvent_recordEarlyAsyncBeginEvent(name, id, timeNanos);
    }

    @Override // android.net.connectivity.org.chromium.base.EarlyTraceEvent.Natives
    public void recordEarlyAsyncEndEvent(long id, long timeNanos) {
        GEN_JNI.android_net_connectivity_org_chromium_base_EarlyTraceEvent_recordEarlyAsyncEndEvent(id, timeNanos);
    }

    public static EarlyTraceEvent.Natives get() {
        NativeLibraryLoadedStatus.checkLoaded();
        return new EarlyTraceEventJni();
    }
}
