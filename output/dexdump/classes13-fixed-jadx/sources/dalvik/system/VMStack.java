package dalvik.system;

import android.annotation.SystemApi;
import dalvik.annotation.optimization.FastNative;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes13.fixed.dex */
@SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
public final class VMStack {
    @FastNative
    public static native int fillStackTraceElements(Thread thread, StackTraceElement[] stackTraceElementArr);

    @FastNative
    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static native AnnotatedStackTraceElement[] getAnnotatedThreadStackTrace(Thread thread);

    @FastNative
    @Deprecated
    public static native ClassLoader getCallingClassLoader();

    @FastNative
    public static native ClassLoader getClosestUserClassLoader();

    @FastNative
    public static native Class<?> getStackClass2();

    @FastNative
    public static native StackTraceElement[] getThreadStackTrace(Thread thread);

    private VMStack() {
    }

    @Deprecated
    public static Class<?> getStackClass1() {
        return getStackClass2();
    }
}
