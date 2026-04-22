package android.net.connectivity.com.android.net.module.util;

import android.content.ContentResolver;
import android.content.Context;
import android.provider.Settings;
import android.text.TextUtils;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
public class ConnectivitySettingsUtils {
    public static final String PRIVATE_DNS_DEFAULT_MODE = "private_dns_default_mode";
    public static final String PRIVATE_DNS_MODE = "private_dns_mode";
    public static final int PRIVATE_DNS_MODE_OFF = 1;
    public static final String PRIVATE_DNS_MODE_OFF_STRING = "off";
    public static final int PRIVATE_DNS_MODE_OPPORTUNISTIC = 2;
    public static final String PRIVATE_DNS_MODE_OPPORTUNISTIC_STRING = "opportunistic";
    public static final int PRIVATE_DNS_MODE_PROVIDER_HOSTNAME = 3;
    public static final String PRIVATE_DNS_MODE_PROVIDER_HOSTNAME_STRING = "hostname";
    public static final String PRIVATE_DNS_SPECIFIER = "private_dns_specifier";

    public static String getPrivateDnsModeAsString(int mode) {
        switch (mode) {
            case 1:
                return PRIVATE_DNS_MODE_OFF_STRING;
            case 2:
                return PRIVATE_DNS_MODE_OPPORTUNISTIC_STRING;
            case 3:
                return PRIVATE_DNS_MODE_PROVIDER_HOSTNAME_STRING;
            default:
                throw new IllegalArgumentException("Invalid private dns mode: " + mode);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static int getPrivateDnsModeAsInt(java.lang.String r3) {
        /*
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            r1 = 2
            if (r0 == 0) goto L8
            return r1
        L8:
            int r0 = r3.hashCode()
            r2 = 1
            switch(r0) {
                case -539229175: goto L25;
                case -299803597: goto L1b;
                case 109935: goto L11;
                default: goto L10;
            }
        L10:
            goto L2f
        L11:
            java.lang.String r0 = "off"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L10
            r0 = 0
            goto L30
        L1b:
            java.lang.String r0 = "hostname"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L10
            r0 = r2
            goto L30
        L25:
            java.lang.String r0 = "opportunistic"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L10
            r0 = r1
            goto L30
        L2f:
            r0 = -1
        L30:
            switch(r0) {
                case 0: goto L37;
                case 1: goto L35;
                case 2: goto L34;
                default: goto L33;
            }
        L33:
            return r1
        L34:
            return r1
        L35:
            r0 = 3
            return r0
        L37:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: android.net.connectivity.com.android.net.module.util.ConnectivitySettingsUtils.getPrivateDnsModeAsInt(java.lang.String):int");
    }

    public static int getPrivateDnsMode(Context context) {
        ContentResolver cr = context.getContentResolver();
        String mode = Settings.Global.getString(cr, "private_dns_mode");
        if (TextUtils.isEmpty(mode)) {
            mode = Settings.Global.getString(cr, "private_dns_default_mode");
        }
        return getPrivateDnsModeAsInt(mode);
    }

    public static void setPrivateDnsMode(Context context, int mode) {
        if (mode != 1 && mode != 2 && mode != 3) {
            throw new IllegalArgumentException("Invalid private dns mode: " + mode);
        }
        Settings.Global.putString(context.getContentResolver(), "private_dns_mode", getPrivateDnsModeAsString(mode));
    }

    public static String getPrivateDnsHostname(Context context) {
        return Settings.Global.getString(context.getContentResolver(), "private_dns_specifier");
    }

    public static void setPrivateDnsHostname(Context context, String specifier) {
        Settings.Global.putString(context.getContentResolver(), "private_dns_specifier", specifier);
    }
}
