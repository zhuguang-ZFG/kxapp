package android.net.connectivity.org.chromium.net.impl;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
public class ImplVersion {
    private static final int API_LEVEL = 24;
    private static final String CRONET_VERSION = "114.0.5735.84";
    private static final String LAST_CHANGE = "8154150933b488112e0d3876e132d1d2b5e54d4b-refs/branch-heads/5735@{#997}";

    private ImplVersion() {
    }

    public static String getCronetVersionWithLastChange() {
        return "114.0.5735.84@" + LAST_CHANGE.substring(0, 8);
    }

    public static int getApiLevel() {
        return 24;
    }

    public static String getCronetVersion() {
        return CRONET_VERSION;
    }

    public static String getLastChange() {
        return LAST_CHANGE;
    }
}
