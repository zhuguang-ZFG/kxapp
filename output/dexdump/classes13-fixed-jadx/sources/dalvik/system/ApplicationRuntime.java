package dalvik.system;

import dalvik.system.DexFile;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes13.fixed.dex */
public final class ApplicationRuntime {
    private ApplicationRuntime() {
    }

    public static DexFile.OptimizationInfo getBaseApkOptimizationInfo() {
        return VMRuntime.getBaseApkOptimizationInfo();
    }
}
