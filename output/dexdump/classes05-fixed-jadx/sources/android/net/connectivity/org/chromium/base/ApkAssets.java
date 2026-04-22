package android.net.connectivity.org.chromium.base;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.net.ProxyInfo;
import android.net.connectivity.org.chromium.base.annotations.JNINamespace;
import android.text.TextUtils;
import java.io.IOException;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
@JNINamespace("base::android")
public class ApkAssets {
    private static final String LOGTAG = "ApkAssets";

    public static long[] open(String fileName, String splitName) {
        AssetFileDescriptor afd = null;
        try {
            try {
                Context context = ContextUtils.getApplicationContext();
                if (!TextUtils.isEmpty(splitName) && BundleUtils.isIsolatedSplitInstalled(splitName)) {
                    context = BundleUtils.createIsolatedSplitContext(context, splitName);
                }
                AssetManager manager = context.getAssets();
                afd = manager.openNonAssetFd(fileName);
                long[] jArr = {afd.getParcelFileDescriptor().detachFd(), afd.getStartOffset(), afd.getLength()};
                if (afd != null) {
                    try {
                        afd.close();
                    } catch (IOException e2) {
                        android.util.Log.e(LOGTAG, "Unable to close AssetFileDescriptor", e2);
                    }
                }
                return jArr;
            } catch (IOException e) {
                if (!e.getMessage().equals(ProxyInfo.LOCAL_EXCL_LIST) && !e.getMessage().equals(fileName)) {
                    android.util.Log.e(LOGTAG, "Error while loading asset " + fileName + ": " + e);
                }
                long[] jArr2 = {-1, -1, -1};
                if (afd != null) {
                    try {
                        afd.close();
                    } catch (IOException e22) {
                        android.util.Log.e(LOGTAG, "Unable to close AssetFileDescriptor", e22);
                    }
                }
                return jArr2;
            }
        } catch (Throwable th) {
            if (afd != null) {
                try {
                    afd.close();
                } catch (IOException e23) {
                    android.util.Log.e(LOGTAG, "Unable to close AssetFileDescriptor", e23);
                }
            }
            throw th;
        }
    }
}
