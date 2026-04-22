package android.net.connectivity.org.chromium.base;

import android.net.connectivity.org.chromium.base.annotations.JNINamespace;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
@JNINamespace("base::android")
public class ImportantFileWriterAndroid {

    interface Natives {
        boolean writeFileAtomically(String str, byte[] bArr);
    }

    public static boolean writeFileAtomically(String fileName, byte[] data) {
        return ImportantFileWriterAndroidJni.get().writeFileAtomically(fileName, data);
    }
}
