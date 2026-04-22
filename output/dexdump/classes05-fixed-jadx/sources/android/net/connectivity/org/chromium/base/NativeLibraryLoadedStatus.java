package android.net.connectivity.org.chromium.base;

import android.net.connectivity.org.chromium.build.BuildConfig;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
public class NativeLibraryLoadedStatus {
    private static NativeLibraryLoadedStatusProvider sProvider;

    public interface NativeLibraryLoadedStatusProvider {
        boolean areNativeMethodsReady();
    }

    public static void checkLoaded() {
        NativeLibraryLoadedStatusProvider nativeLibraryLoadedStatusProvider;
        if (BuildConfig.ENABLE_ASSERTS && (nativeLibraryLoadedStatusProvider = sProvider) != null && !nativeLibraryLoadedStatusProvider.areNativeMethodsReady()) {
            throw new JniException(String.format("Native method called before the native library was ready.", new Object[0]));
        }
    }

    public static void setProvider(NativeLibraryLoadedStatusProvider statusProvider) {
        sProvider = statusProvider;
    }

    public static NativeLibraryLoadedStatusProvider getProviderForTesting() {
        return sProvider;
    }
}
