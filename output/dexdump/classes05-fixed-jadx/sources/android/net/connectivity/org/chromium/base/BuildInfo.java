package android.net.connectivity.org.chromium.base;

import android.app.UiModeManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.ProxyInfo;
import android.net.connectivity.com.android.modules.utils.build.SdkLevel;
import android.net.connectivity.org.chromium.base.compat.ApiHelperForP;
import android.net.connectivity.org.chromium.build.BuildConfig;
import android.os.Build;
import android.text.TextUtils;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
public class BuildInfo {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int MAX_FINGERPRINT_LENGTH = 128;
    private static final String TAG = "BuildInfo";
    private static ApplicationInfo sBrowserApplicationInfo;
    private static PackageInfo sBrowserPackageInfo;
    private static String sFirebaseAppId = ProxyInfo.LOCAL_EXCL_LIST;
    private static boolean sInitialized;
    public final String abiString;
    public final String androidBuildFingerprint;
    public final String customThemes;
    public final String gmsVersionCode;
    public final String hostPackageLabel;
    public final long hostVersionCode;
    public final String installerPackageName;
    public final boolean isAutomotive;
    public final boolean isTV;
    public final String packageName;
    public final String resourcesVersion;
    public final long versionCode;
    public final String versionName;

    private static class Holder {
        private static BuildInfo sInstance = new BuildInfo();

        private Holder() {
        }
    }

    private static String[] getAll() {
        return getInstance().getAllProperties();
    }

    String[] getAllProperties() {
        String hostPackageName = ContextUtils.getApplicationContext().getPackageName();
        String[] strArr = new String[31];
        strArr[0] = Build.BRAND;
        strArr[1] = Build.DEVICE;
        strArr[2] = Build.ID;
        strArr[3] = Build.MANUFACTURER;
        strArr[4] = Build.MODEL;
        strArr[5] = String.valueOf(Build.VERSION.SDK_INT);
        strArr[6] = Build.TYPE;
        strArr[7] = Build.BOARD;
        strArr[8] = hostPackageName;
        strArr[9] = String.valueOf(this.hostVersionCode);
        strArr[10] = this.hostPackageLabel;
        strArr[11] = this.packageName;
        strArr[12] = String.valueOf(this.versionCode);
        strArr[13] = this.versionName;
        strArr[14] = this.androidBuildFingerprint;
        strArr[15] = this.gmsVersionCode;
        strArr[16] = this.installerPackageName;
        strArr[17] = this.abiString;
        strArr[18] = sFirebaseAppId;
        strArr[19] = this.customThemes;
        strArr[20] = this.resourcesVersion;
        strArr[21] = String.valueOf(ContextUtils.getApplicationContext().getApplicationInfo().targetSdkVersion);
        strArr[22] = isDebugAndroid() ? "1" : "0";
        strArr[23] = this.isTV ? "1" : "0";
        strArr[24] = Build.VERSION.INCREMENTAL;
        strArr[25] = Build.HARDWARE;
        strArr[26] = isAtLeastT() ? "1" : "0";
        strArr[27] = this.isAutomotive ? "1" : "0";
        strArr[28] = SdkLevel.isAtLeastU() ? "1" : "0";
        strArr[29] = targetsAtLeastU() ? "1" : "0";
        strArr[30] = Build.VERSION.CODENAME;
        return strArr;
    }

    private static String nullToEmpty(CharSequence seq) {
        return seq == null ? ProxyInfo.LOCAL_EXCL_LIST : seq.toString();
    }

    public static long packageVersionCode(PackageInfo pi) {
        return ApiHelperForP.getLongVersionCode(pi);
    }

    public static void setBrowserPackageInfo(PackageInfo packageInfo) {
        sBrowserPackageInfo = packageInfo;
    }

    public ApplicationInfo getBrowserApplicationInfo() {
        return sBrowserApplicationInfo;
    }

    public static BuildInfo getInstance() {
        return Holder.sInstance;
    }

    BuildInfo() {
        boolean isAutomotive;
        sInitialized = true;
        Context appContext = ContextUtils.getApplicationContext();
        String hostPackageName = appContext.getPackageName();
        PackageManager pm = appContext.getPackageManager();
        PackageInfo pi = PackageUtils.getPackageInfo(hostPackageName, 0);
        long jPackageVersionCode = packageVersionCode(pi);
        this.hostVersionCode = jPackageVersionCode;
        PackageInfo packageInfo = sBrowserPackageInfo;
        if (packageInfo != null) {
            this.packageName = packageInfo.packageName;
            this.versionCode = packageVersionCode(sBrowserPackageInfo);
            this.versionName = nullToEmpty(sBrowserPackageInfo.versionName);
            sBrowserApplicationInfo = sBrowserPackageInfo.applicationInfo;
            sBrowserPackageInfo = null;
        } else {
            this.packageName = hostPackageName;
            this.versionCode = jPackageVersionCode;
            this.versionName = nullToEmpty(pi.versionName);
            sBrowserApplicationInfo = appContext.getApplicationInfo();
        }
        this.hostPackageLabel = nullToEmpty(pm.getApplicationLabel(pi.applicationInfo));
        this.installerPackageName = nullToEmpty(pm.getInstallerPackageName(this.packageName));
        PackageInfo gmsPackageInfo = PackageUtils.getPackageInfo("com.google.android.gms", 0);
        this.gmsVersionCode = gmsPackageInfo != null ? String.valueOf(packageVersionCode(gmsPackageInfo)) : "gms versionCode not available.";
        this.customThemes = String.valueOf(PackageUtils.isPackageInstalled("projekt.substratum"));
        String currentResourcesVersion = "Not Enabled";
        if (BuildConfig.R_STRING_PRODUCT_VERSION != 0) {
            try {
                currentResourcesVersion = ContextUtils.getApplicationContext().getString(BuildConfig.R_STRING_PRODUCT_VERSION);
            } catch (Exception e) {
                currentResourcesVersion = "Not found";
            }
        }
        this.resourcesVersion = currentResourcesVersion;
        this.abiString = TextUtils.join(", ", Build.SUPPORTED_ABIS);
        this.androidBuildFingerprint = Build.FINGERPRINT.substring(0, Math.min(Build.FINGERPRINT.length(), 128));
        UiModeManager uiModeManager = (UiModeManager) appContext.getSystemService("uimode");
        this.isTV = uiModeManager != null && uiModeManager.getCurrentModeType() == 4;
        try {
            isAutomotive = pm.hasSystemFeature("android.hardware.type.automotive");
        } catch (SecurityException e2) {
            Log.e(TAG, "Unable to query for Automotive system feature", (Throwable) e2);
            isAutomotive = false;
        }
        this.isAutomotive = isAutomotive;
    }

    public static boolean isDebugAndroid() {
        return "eng".equals(Build.TYPE) || "userdebug".equals(Build.TYPE);
    }

    public static boolean isDebugApp() {
        int appFlags = ContextUtils.getApplicationContext().getApplicationInfo().flags;
        return (appFlags & 2) != 0;
    }

    public static boolean isDebugAndroidOrApp() {
        return isDebugAndroid() || isDebugApp();
    }

    @Deprecated
    public static boolean isAtLeastT() {
        return SdkLevel.isAtLeastT();
    }

    @Deprecated
    public static boolean targetsAtLeastT() {
        int target = ContextUtils.getApplicationContext().getApplicationInfo().targetSdkVersion;
        return target >= 33;
    }

    public static boolean targetsAtLeastU() {
        int target = ContextUtils.getApplicationContext().getApplicationInfo().targetSdkVersion;
        return target >= 34;
    }

    public static void setFirebaseAppId(String id) {
        sFirebaseAppId = id;
    }

    public static String getFirebaseAppId() {
        return sFirebaseAppId;
    }

    public static void resetForTesting() {
        Holder.sInstance = new BuildInfo();
    }
}
