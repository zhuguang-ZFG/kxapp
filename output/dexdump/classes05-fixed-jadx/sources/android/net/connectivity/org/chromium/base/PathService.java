package android.net.connectivity.org.chromium.base;

import android.net.connectivity.org.chromium.base.annotations.JNINamespace;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
@JNINamespace("base::android")
public abstract class PathService {
    public static final int DIR_MODULE = 3;

    interface Natives {
        void override(int i, String str);
    }

    private PathService() {
    }

    public static void override(int what, String path) {
        PathServiceJni.get().override(what, path);
    }
}
