package android.net.connectivity.org.chromium.base;

import android.net.connectivity.org.chromium.base.TraceEvent;
import android.net.connectivity.org.chromium.base.natives.GEN_JNI;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
class TraceEventJni implements TraceEvent.Natives {
    public static final JniStaticTestMocker<TraceEvent.Natives> TEST_HOOKS = new JniStaticTestMocker<TraceEvent.Natives>() { // from class: android.net.connectivity.org.chromium.base.TraceEventJni.1
        @Override // android.net.connectivity.org.chromium.base.JniStaticTestMocker
        public void setInstanceForTesting(TraceEvent.Natives instance) {
            throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
        }
    };
    private static TraceEvent.Natives testInstance;

    TraceEventJni() {
    }

    @Override // android.net.connectivity.org.chromium.base.TraceEvent.Natives
    public void registerEnabledObserver() {
        GEN_JNI.android_net_connectivity_org_chromium_base_TraceEvent_registerEnabledObserver();
    }

    @Override // android.net.connectivity.org.chromium.base.TraceEvent.Natives
    public void instant(String name, String arg) {
        GEN_JNI.android_net_connectivity_org_chromium_base_TraceEvent_instant(name, arg);
    }

    @Override // android.net.connectivity.org.chromium.base.TraceEvent.Natives
    public void begin(String name, String arg) {
        GEN_JNI.android_net_connectivity_org_chromium_base_TraceEvent_begin(name, arg);
    }

    @Override // android.net.connectivity.org.chromium.base.TraceEvent.Natives
    public void end(String name, String arg, long flow) {
        GEN_JNI.android_net_connectivity_org_chromium_base_TraceEvent_end(name, arg, flow);
    }

    @Override // android.net.connectivity.org.chromium.base.TraceEvent.Natives
    public void beginToplevel(String target) {
        GEN_JNI.android_net_connectivity_org_chromium_base_TraceEvent_beginToplevel(target);
    }

    @Override // android.net.connectivity.org.chromium.base.TraceEvent.Natives
    public void endToplevel(String target) {
        GEN_JNI.android_net_connectivity_org_chromium_base_TraceEvent_endToplevel(target);
    }

    @Override // android.net.connectivity.org.chromium.base.TraceEvent.Natives
    public void startAsync(String name, long id) {
        GEN_JNI.android_net_connectivity_org_chromium_base_TraceEvent_startAsync(name, id);
    }

    @Override // android.net.connectivity.org.chromium.base.TraceEvent.Natives
    public void finishAsync(String name, long id) {
        GEN_JNI.android_net_connectivity_org_chromium_base_TraceEvent_finishAsync(name, id);
    }

    @Override // android.net.connectivity.org.chromium.base.TraceEvent.Natives
    public boolean viewHierarchyDumpEnabled() {
        return GEN_JNI.android_net_connectivity_org_chromium_base_TraceEvent_viewHierarchyDumpEnabled();
    }

    @Override // android.net.connectivity.org.chromium.base.TraceEvent.Natives
    public void initViewHierarchyDump(long id, Object list) {
        GEN_JNI.android_net_connectivity_org_chromium_base_TraceEvent_initViewHierarchyDump(id, list);
    }

    @Override // android.net.connectivity.org.chromium.base.TraceEvent.Natives
    public long startActivityDump(String name, long dumpProtoPtr) {
        return GEN_JNI.android_net_connectivity_org_chromium_base_TraceEvent_startActivityDump(name, dumpProtoPtr);
    }

    @Override // android.net.connectivity.org.chromium.base.TraceEvent.Natives
    public void addViewDump(int id, int parentId, boolean isShown, boolean isDirty, String className, String resourceName, long activityProtoPtr) {
        GEN_JNI.android_net_connectivity_org_chromium_base_TraceEvent_addViewDump(id, parentId, isShown, isDirty, className, resourceName, activityProtoPtr);
    }

    @Override // android.net.connectivity.org.chromium.base.TraceEvent.Natives
    public void instantAndroidIPC(String name, long durMs) {
        GEN_JNI.android_net_connectivity_org_chromium_base_TraceEvent_instantAndroidIPC(name, durMs);
    }

    @Override // android.net.connectivity.org.chromium.base.TraceEvent.Natives
    public void instantAndroidToolbar(int blockReason, int allowReason, int snapshotDiff) {
        GEN_JNI.android_net_connectivity_org_chromium_base_TraceEvent_instantAndroidToolbar(blockReason, allowReason, snapshotDiff);
    }

    public static TraceEvent.Natives get() {
        NativeLibraryLoadedStatus.checkLoaded();
        return new TraceEventJni();
    }
}
