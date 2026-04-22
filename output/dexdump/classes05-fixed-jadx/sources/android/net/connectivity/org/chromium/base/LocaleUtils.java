package android.net.connectivity.org.chromium.base;

import android.content.Context;
import android.content.res.Configuration;
import android.net.ProxyInfo;
import android.os.LocaleList;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes05.fixed.dex */
public class LocaleUtils {
    private LocaleUtils() {
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String getUpdatedLanguageForChromium(java.lang.String r1) {
        /*
            int r0 = r1.hashCode()
            switch(r0) {
                case 3365: goto L30;
                case 3374: goto L26;
                case 3391: goto L1c;
                case 3405: goto L12;
                case 3704: goto L8;
                default: goto L7;
            }
        L7:
            goto L3a
        L8:
            java.lang.String r0 = "tl"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L7
            r0 = 3
            goto L3b
        L12:
            java.lang.String r0 = "jw"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L7
            r0 = 4
            goto L3b
        L1c:
            java.lang.String r0 = "ji"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L7
            r0 = 1
            goto L3b
        L26:
            java.lang.String r0 = "iw"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L7
            r0 = 0
            goto L3b
        L30:
            java.lang.String r0 = "in"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L7
            r0 = 2
            goto L3b
        L3a:
            r0 = -1
        L3b:
            switch(r0) {
                case 0: goto L4b;
                case 1: goto L48;
                case 2: goto L45;
                case 3: goto L42;
                case 4: goto L3f;
                default: goto L3e;
            }
        L3e:
            return r1
        L3f:
            java.lang.String r0 = "jv"
            return r0
        L42:
            java.lang.String r0 = "fil"
            return r0
        L45:
            java.lang.String r0 = "id"
            return r0
        L48:
            java.lang.String r0 = "yi"
            return r0
        L4b:
            java.lang.String r0 = "he"
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: android.net.connectivity.org.chromium.base.LocaleUtils.getUpdatedLanguageForChromium(java.lang.String):java.lang.String");
    }

    public static Locale getUpdatedLocaleForChromium(Locale locale) {
        String language = locale.getLanguage();
        String languageForChrome = getUpdatedLanguageForChromium(language);
        if (languageForChrome.equals(language)) {
            return locale;
        }
        return new Locale.Builder().setLocale(locale).setLanguage(languageForChrome).build();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:11:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String getUpdatedLanguageForAndroid(java.lang.String r1) {
        /*
            int r0 = r1.hashCode()
            switch(r0) {
                case 101385: goto L12;
                case 115947: goto L8;
                default: goto L7;
            }
        L7:
            goto L1c
        L8:
            java.lang.String r0 = "und"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L7
            r0 = 0
            goto L1d
        L12:
            java.lang.String r0 = "fil"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L7
            r0 = 1
            goto L1d
        L1c:
            r0 = -1
        L1d:
            switch(r0) {
                case 0: goto L24;
                case 1: goto L21;
                default: goto L20;
            }
        L20:
            return r1
        L21:
            java.lang.String r0 = "tl"
            return r0
        L24:
            java.lang.String r0 = ""
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: android.net.connectivity.org.chromium.base.LocaleUtils.getUpdatedLanguageForAndroid(java.lang.String):java.lang.String");
    }

    public static Locale getUpdatedLocaleForAndroid(Locale locale) {
        String language = locale.getLanguage();
        String languageForAndroid = getUpdatedLanguageForAndroid(language);
        if (languageForAndroid.equals(language)) {
            return locale;
        }
        return new Locale.Builder().setLocale(locale).setLanguage(languageForAndroid).build();
    }

    public static Locale forLanguageTagCompat(String languageTag) {
        String[] tag = languageTag.split("-");
        if (tag.length == 0) {
            return new Locale(ProxyInfo.LOCAL_EXCL_LIST);
        }
        String language = getUpdatedLanguageForAndroid(tag[0]);
        if (language.length() != 2 && language.length() != 3) {
            return new Locale(ProxyInfo.LOCAL_EXCL_LIST);
        }
        if (tag.length == 1) {
            return new Locale(language);
        }
        String country = tag[1];
        if (country.length() != 2 && country.length() != 3) {
            return new Locale(language);
        }
        return new Locale(language, country);
    }

    public static Locale forLanguageTag(String languageTag) {
        Locale locale = Locale.forLanguageTag(languageTag);
        return getUpdatedLocaleForAndroid(locale);
    }

    public static String toLanguageTag(Locale locale) {
        String language = getUpdatedLanguageForChromium(locale.getLanguage());
        String country = locale.getCountry();
        if (language.equals("no") && country.equals("NO") && locale.getVariant().equals("NY")) {
            return "nn-NO";
        }
        return country.isEmpty() ? language : language + "-" + country;
    }

    public static String toLanguageTags(LocaleList localeList) {
        ArrayList<String> newLocaleList = new ArrayList<>();
        for (int i = 0; i < localeList.size(); i++) {
            Locale locale = getUpdatedLocaleForChromium(localeList.get(i));
            newLocaleList.add(toLanguageTag(locale));
        }
        return TextUtils.join(",", newLocaleList);
    }

    public static String toBaseLanguage(String languageTag) {
        int pos = languageTag.indexOf(45);
        if (pos < 0) {
            return languageTag;
        }
        return languageTag.substring(0, pos);
    }

    public static boolean isBaseLanguageEqual(String first, String second) {
        return TextUtils.equals(toBaseLanguage(first), toBaseLanguage(second));
    }

    public static String getDefaultLocaleString() {
        return toLanguageTag(Locale.getDefault());
    }

    public static String getDefaultLocaleListString() {
        return toLanguageTags(LocaleList.getDefault());
    }

    private static String getDefaultCountryCode() {
        CommandLine commandLine = CommandLine.getInstance();
        if (commandLine.hasSwitch(BaseSwitches.DEFAULT_COUNTRY_CODE_AT_INSTALL)) {
            return commandLine.getSwitchValue(BaseSwitches.DEFAULT_COUNTRY_CODE_AT_INSTALL);
        }
        return Locale.getDefault().getCountry();
    }

    public static String getConfigurationLanguage(Configuration config) {
        Locale locale = config.locale;
        return locale != null ? locale.toLanguageTag() : ProxyInfo.LOCAL_EXCL_LIST;
    }

    public static String getContextLanguage(Context context) {
        return getConfigurationLanguage(context.getResources().getConfiguration());
    }

    public static void updateConfig(Context base, Configuration config, String languageTag) {
        ApisN.setConfigLocales(base, config, languageTag);
    }

    public static void setDefaultLocalesFromConfiguration(Configuration config) {
        ApisN.setLocaleList(config);
    }

    static class ApisN {
        ApisN() {
        }

        static void setConfigLocales(Context base, Configuration config, String language) {
            LocaleList updatedLocales = prependToLocaleList(language, base.getResources().getConfiguration().getLocales());
            config.setLocales(updatedLocales);
        }

        static void setLocaleList(Configuration config) {
            LocaleList.setDefault(config.getLocales());
        }

        static LocaleList prependToLocaleList(String languageTag, LocaleList localeList) {
            String languageList = localeList.toLanguageTags();
            String pattern = String.format("(^|,)%1$s$|%1$s,", languageTag);
            return LocaleList.forLanguageTags(String.format("%1$s,%2$s", languageTag, languageList.replaceFirst(pattern, ProxyInfo.LOCAL_EXCL_LIST)));
        }
    }
}
