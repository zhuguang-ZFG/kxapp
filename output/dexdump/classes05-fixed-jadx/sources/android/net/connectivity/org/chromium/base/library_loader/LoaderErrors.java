package android.net.connectivity.org.chromium.base.library_loader;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
@Retention(RetentionPolicy.SOURCE)
public @interface LoaderErrors {
    public static final int FAILED_TO_REGISTER_JNI = 1;
    public static final int NATIVE_LIBRARY_LOAD_FAILED = 2;
    public static final int NATIVE_LIBRARY_WRONG_VERSION = 3;
    public static final int NATIVE_STARTUP_FAILED = 4;
    public static final int NORMAL_COMPLETION = 0;
}
