package k2;

import java.text.MessageFormat;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f3556a = com.kvenjoy.drawsoft.lib.data.a.f2507a.getBoolean("esp_enable_auth", false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f3557b = com.kvenjoy.drawsoft.lib.data.a.f2507a.getString("esp_admin_pwd", "admin");

    public static String a(int i5, String str) {
        String str2 = MessageFormat.format("[ESP{0}]{1}", Integer.valueOf(i5), str);
        if (!f3556a) {
            return str2;
        }
        return String.valueOf(str2) + " pwd=" + f3557b;
    }
}
