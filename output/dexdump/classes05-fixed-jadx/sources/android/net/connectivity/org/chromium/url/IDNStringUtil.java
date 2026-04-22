package android.net.connectivity.org.chromium.url;

import android.net.connectivity.org.chromium.base.annotations.JNINamespace;
import java.net.IDN;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
@JNINamespace("url::android")
public class IDNStringUtil {
    private static String idnToASCII(String src) {
        try {
            return IDN.toASCII(src, 2);
        } catch (Exception e) {
            return null;
        }
    }
}
