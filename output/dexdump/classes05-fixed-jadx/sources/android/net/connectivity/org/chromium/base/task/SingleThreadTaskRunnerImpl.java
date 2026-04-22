package android.net.connectivity.org.chromium.base.task;

import android.net.connectivity.org.chromium.base.annotations.JNINamespace;
import android.os.Handler;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
@JNINamespace("base")
public class SingleThreadTaskRunnerImpl extends TaskRunnerImpl implements SingleThreadTaskRunner {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final Handler mHandler;

    public SingleThreadTaskRunnerImpl(Handler handler, int traits) {
        super(traits, "SingleThreadTaskRunnerImpl", 2);
        this.mHandler = handler;
    }

    @Override // android.net.connectivity.org.chromium.base.task.SingleThreadTaskRunner
    public boolean belongsToCurrentThread() {
        Boolean belongs = belongsToCurrentThreadInternal();
        return belongs != null ? belongs.booleanValue() : this.mHandler.getLooper().getThread() == Thread.currentThread();
    }

    @Override // android.net.connectivity.org.chromium.base.task.TaskRunnerImpl
    protected void schedulePreNativeTask() {
        Handler handler = this.mHandler;
        if (handler == null) {
            return;
        }
        handler.post(this.mRunPreNativeTaskClosure);
    }

    @Override // android.net.connectivity.org.chromium.base.task.TaskRunnerImpl
    protected boolean schedulePreNativeDelayedTask(Runnable task, long delay) {
        Handler handler = this.mHandler;
        if (handler == null) {
            return false;
        }
        handler.postDelayed(task, delay);
        return true;
    }
}
