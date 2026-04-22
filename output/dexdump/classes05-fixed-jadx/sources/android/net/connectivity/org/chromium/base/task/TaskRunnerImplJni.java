package android.net.connectivity.org.chromium.base.task;

import android.net.connectivity.org.chromium.base.JniStaticTestMocker;
import android.net.connectivity.org.chromium.base.NativeLibraryLoadedStatus;
import android.net.connectivity.org.chromium.base.natives.GEN_JNI;
import android.net.connectivity.org.chromium.base.task.TaskRunnerImpl;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
class TaskRunnerImplJni implements TaskRunnerImpl.Natives {
    public static final JniStaticTestMocker<TaskRunnerImpl.Natives> TEST_HOOKS = new JniStaticTestMocker<TaskRunnerImpl.Natives>() { // from class: android.net.connectivity.org.chromium.base.task.TaskRunnerImplJni.1
        @Override // android.net.connectivity.org.chromium.base.JniStaticTestMocker
        public void setInstanceForTesting(TaskRunnerImpl.Natives instance) {
            throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
        }
    };
    private static TaskRunnerImpl.Natives testInstance;

    TaskRunnerImplJni() {
    }

    @Override // android.net.connectivity.org.chromium.base.task.TaskRunnerImpl.Natives
    public long init(int taskRunnerType, int taskTraits) {
        return GEN_JNI.android_net_connectivity_org_chromium_base_task_TaskRunnerImpl_init(taskRunnerType, taskTraits);
    }

    @Override // android.net.connectivity.org.chromium.base.task.TaskRunnerImpl.Natives
    public void destroy(long nativeTaskRunnerAndroid) {
        GEN_JNI.android_net_connectivity_org_chromium_base_task_TaskRunnerImpl_destroy(nativeTaskRunnerAndroid);
    }

    @Override // android.net.connectivity.org.chromium.base.task.TaskRunnerImpl.Natives
    public void postDelayedTask(long nativeTaskRunnerAndroid, Runnable task, long delay, String runnableClassName) {
        GEN_JNI.android_net_connectivity_org_chromium_base_task_TaskRunnerImpl_postDelayedTask(nativeTaskRunnerAndroid, task, delay, runnableClassName);
    }

    @Override // android.net.connectivity.org.chromium.base.task.TaskRunnerImpl.Natives
    public boolean belongsToCurrentThread(long nativeTaskRunnerAndroid) {
        return GEN_JNI.android_net_connectivity_org_chromium_base_task_TaskRunnerImpl_belongsToCurrentThread(nativeTaskRunnerAndroid);
    }

    public static TaskRunnerImpl.Natives get() {
        NativeLibraryLoadedStatus.checkLoaded();
        return new TaskRunnerImplJni();
    }
}
