package android.net.connectivity.com.android.modules.utils.build;

import android.os.Build;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
public final class SdkLevel {
    private SdkLevel() {
    }

    public static boolean isAtLeastR() {
        return true;
    }

    public static boolean isAtLeastS() {
        return Build.VERSION.SDK_INT >= 31;
    }

    public static boolean isAtLeastSv2() {
        return Build.VERSION.SDK_INT >= 32;
    }

    public static boolean isAtLeastT() {
        return Build.VERSION.SDK_INT >= 33;
    }

    public static boolean isAtLeastU() {
        return Build.VERSION.SDK_INT >= 34 || (Build.VERSION.SDK_INT == 33 && isAtLeastPreReleaseCodename("UpsideDownCake"));
    }

    public static boolean isAtLeastV() {
        return Build.VERSION.SDK_INT >= 34 && isAtLeastPreReleaseCodename("VanillaIceCream");
    }

    private static boolean isAtLeastPreReleaseCodename(String codename) {
        return !"REL".equals(Build.VERSION.CODENAME) && Build.VERSION.CODENAME.compareTo(codename) >= 0;
    }
}
