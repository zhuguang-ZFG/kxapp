package libcore.icu;

import android.icu.text.DateTimePatternGenerator;
import android.icu.text.TimeZoneFormat;
import android.icu.util.Currency;
import android.icu.util.IllformedLocaleException;
import android.icu.util.ULocale;
import com.android.icu.util.ExtendedCalendar;
import com.android.icu.util.LocaleNative;
import dalvik.bytecode.Opcodes;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import libcore.util.BasicLruCache;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes13.fixed.dex */
public final class ICU {
    private static final BasicLruCache<String, String> CACHED_PATTERNS = new BasicLruCache<>(8);
    private static final int IDX_LANGUAGE = 0;
    private static final int IDX_REGION = 2;
    private static final int IDX_SCRIPT = 1;
    private static final int IDX_VARIANT = 3;
    private static Locale[] availableLocalesCache;
    private static String[] isoCountries;
    private static Set<String> isoCountriesSet;
    private static String[] isoLanguages;

    private static native String[] getAvailableLocalesNative();

    public static native String getCldrVersion();

    public static native String getDefaultLocale();

    public static native String getISO3Country(String str);

    public static native String getISO3Language(String str);

    private static native String[] getISOCountriesNative();

    private static native String[] getISOLanguagesNative();

    public static native String getIcuVersion();

    @Deprecated
    public static native String getScript(String str);

    public static native String getUnicodeVersion();

    private ICU() {
    }

    public static void initializeCacheInZygote() {
        Locale[] localeArr = {Locale.US, Locale.getDefault()};
        for (int i = 0; i < 2; i++) {
            Locale locale = localeArr[i];
            getTimePattern(locale, false, false);
            getTimePattern(locale, false, true);
            getTimePattern(locale, true, false);
            getTimePattern(locale, true, true);
        }
    }

    public static String[] getISOLanguages() {
        if (isoLanguages == null) {
            isoLanguages = getISOLanguagesNative();
        }
        return (String[]) isoLanguages.clone();
    }

    public static String[] getISOCountries() {
        return (String[]) getISOCountriesInternal().clone();
    }

    public static boolean isIsoCountry(String country) {
        if (isoCountriesSet == null) {
            String[] isoCountries2 = getISOCountriesInternal();
            Set<String> newSet = new HashSet<>(isoCountries2.length);
            for (String isoCountry : isoCountries2) {
                newSet.add(isoCountry);
            }
            isoCountriesSet = newSet;
        }
        return country != null && isoCountriesSet.contains(country);
    }

    private static String[] getISOCountriesInternal() {
        if (isoCountries == null) {
            isoCountries = getISOCountriesNative();
        }
        return isoCountries;
    }

    private static void parseLangScriptRegionAndVariants(String string, String[] outputArray) {
        int first = string.indexOf(95);
        int second = string.indexOf(95, first + 1);
        int third = string.indexOf(95, second + 1);
        if (first == -1) {
            outputArray[0] = string;
            return;
        }
        if (second == -1) {
            outputArray[0] = string.substring(0, first);
            String secondString = string.substring(first + 1);
            if (secondString.length() == 4) {
                outputArray[1] = secondString;
                return;
            } else if (secondString.length() == 2 || secondString.length() == 3) {
                outputArray[2] = secondString;
                return;
            } else {
                outputArray[3] = secondString;
                return;
            }
        }
        if (third == -1) {
            outputArray[0] = string.substring(0, first);
            String secondString2 = string.substring(first + 1, second);
            String thirdString = string.substring(second + 1);
            if (secondString2.length() == 4) {
                outputArray[1] = secondString2;
                if (thirdString.length() == 2 || thirdString.length() == 3 || thirdString.isEmpty()) {
                    outputArray[2] = thirdString;
                    return;
                } else {
                    outputArray[3] = thirdString;
                    return;
                }
            }
            if (secondString2.isEmpty() || secondString2.length() == 2 || secondString2.length() == 3) {
                outputArray[2] = secondString2;
                outputArray[3] = thirdString;
                return;
            } else {
                outputArray[3] = string.substring(first + 1);
                return;
            }
        }
        outputArray[0] = string.substring(0, first);
        String secondString3 = string.substring(first + 1, second);
        if (secondString3.length() == 4) {
            outputArray[1] = secondString3;
            outputArray[2] = string.substring(second + 1, third);
            outputArray[3] = string.substring(third + 1);
        } else {
            outputArray[2] = secondString3;
            outputArray[3] = string.substring(second + 1);
        }
    }

    public static Locale localeFromIcuLocaleId(String localeId) {
        char c;
        int extensionsIndex = localeId.indexOf(64);
        Map<Character, String> extensionsMap = Collections.EMPTY_MAP;
        Map<String, String> unicodeKeywordsMap = Collections.EMPTY_MAP;
        Set<String> unicodeAttributeSet = Collections.EMPTY_SET;
        if (extensionsIndex != -1) {
            extensionsMap = new HashMap<>();
            unicodeKeywordsMap = new HashMap<>();
            unicodeAttributeSet = new HashSet<>();
            String extensionsString = localeId.substring(extensionsIndex + 1);
            String[] extensions = extensionsString.split(";");
            for (String extension : extensions) {
                if (extension.startsWith("attribute=")) {
                    String unicodeAttributeValues = extension.substring("attribute=".length());
                    for (String unicodeAttribute : unicodeAttributeValues.split("-")) {
                        unicodeAttributeSet.add(unicodeAttribute);
                    }
                } else {
                    int separatorIndex = extension.indexOf(61);
                    if (separatorIndex == 1) {
                        String value = extension.substring(2);
                        char extensionId = extension.charAt(0);
                        extensionsMap.put(Character.valueOf(extensionId), value);
                    } else {
                        unicodeKeywordsMap.put(extension.substring(0, separatorIndex), extension.substring(separatorIndex + 1));
                    }
                }
            }
        }
        String[] outputArray = {"", "", "", ""};
        if (extensionsIndex == -1) {
            parseLangScriptRegionAndVariants(localeId, outputArray);
            c = 0;
        } else {
            c = 0;
            parseLangScriptRegionAndVariants(localeId.substring(0, extensionsIndex), outputArray);
        }
        Locale.Builder builder = new Locale.Builder();
        builder.setLanguage(outputArray[c]);
        builder.setRegion(outputArray[2]);
        builder.setVariant(outputArray[3]);
        builder.setScript(outputArray[1]);
        for (String attribute : unicodeAttributeSet) {
            builder.addUnicodeLocaleAttribute(attribute);
        }
        for (Map.Entry<String, String> keyword : unicodeKeywordsMap.entrySet()) {
            builder.setUnicodeLocaleKeyword(keyword.getKey(), keyword.getValue());
        }
        for (Map.Entry<Character, String> extension2 : extensionsMap.entrySet()) {
            builder.setExtension(extension2.getKey().charValue(), extension2.getValue());
        }
        return builder.build();
    }

    public static Locale[] localesFromStrings(String[] localeNames) {
        LinkedHashSet<Locale> set = new LinkedHashSet<>();
        for (String localeName : localeNames) {
            set.add(localeFromIcuLocaleId(localeName));
        }
        return (Locale[]) set.toArray(new Locale[set.size()]);
    }

    public static Locale[] getAvailableLocales() {
        if (availableLocalesCache == null) {
            availableLocalesCache = localesFromStrings(getAvailableLocalesNative());
        }
        return (Locale[]) availableLocalesCache.clone();
    }

    static String getTimePattern(Locale locale, boolean is24Hour, boolean withSecond) {
        String skeleton;
        if (withSecond) {
            skeleton = is24Hour ? "Hms" : "hms";
        } else {
            skeleton = is24Hour ? "Hm" : "hm";
        }
        return getBestDateTimePattern(skeleton, locale);
    }

    public static String getBestDateTimePattern(String skeleton, Locale locale) {
        String pattern;
        String languageTag = locale.toLanguageTag();
        String key = skeleton + "\t" + languageTag;
        BasicLruCache<String, String> basicLruCache = CACHED_PATTERNS;
        synchronized (basicLruCache) {
            pattern = basicLruCache.get(key);
            if (pattern == null) {
                pattern = getBestDateTimePattern0(skeleton, locale);
                basicLruCache.put(key, pattern);
            }
        }
        return pattern;
    }

    private static String getBestDateTimePattern0(String skeleton, Locale locale) {
        DateTimePatternGenerator dtpg = DateTimePatternGenerator.getInstance(locale);
        return dtpg.getBestPattern(skeleton);
    }

    private static String getBestDateTimePatternNative(String skeleton, String languageTag) {
        return getBestDateTimePattern0(skeleton, Locale.forLanguageTag(languageTag));
    }

    public static char[] getDateFormatOrder(String pattern) {
        char[] result = new char[3];
        int resultIndex = 0;
        boolean sawDay = false;
        boolean sawMonth = false;
        boolean sawYear = false;
        int i = 0;
        while (i < pattern.length()) {
            char ch = pattern.charAt(i);
            if (ch == 'd' || ch == 'L' || ch == 'M' || ch == 'y') {
                if (ch == 'd' && !sawDay) {
                    result[resultIndex] = 'd';
                    sawDay = true;
                    resultIndex++;
                } else if ((ch == 'L' || ch == 'M') && !sawMonth) {
                    result[resultIndex] = 'M';
                    sawMonth = true;
                    resultIndex++;
                } else if (ch == 'y' && !sawYear) {
                    result[resultIndex] = 'y';
                    sawYear = true;
                    resultIndex++;
                }
            } else if (ch == 'G') {
                continue;
            } else {
                if ((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z')) {
                    throw new IllegalArgumentException("Bad pattern character '" + ch + "' in " + pattern);
                }
                if (ch != '\'') {
                    continue;
                } else if (i >= pattern.length() - 1 || pattern.charAt(i + 1) != '\'') {
                    int i2 = pattern.indexOf(39, i + 1);
                    if (i2 == -1) {
                        throw new IllegalArgumentException("Bad quoting in " + pattern);
                    }
                    i = i2 + 1;
                } else {
                    i++;
                }
            }
            i++;
        }
        return result;
    }

    public static String transformIcuDateTimePattern_forJavaTime(String pattern) {
        return transformIcuDateTimePattern(pattern);
    }

    public static String transformIcuDateTimePattern_forJavaText(String pattern) {
        return transformIcuDateTimePattern(pattern);
    }

    private static String transformIcuDateTimePattern(String pattern) {
        if (pattern == null) {
            return null;
        }
        boolean contains_B = pattern.indexOf(66) != -1;
        boolean contains_b = pattern.indexOf(98) != -1;
        boolean remove_B_and_b = (contains_B || contains_b) && pattern.indexOf(72) != -1;
        if (remove_B_and_b) {
            return removeBFromDateTimePattern(pattern);
        }
        if (pattern.indexOf(Opcodes.OP_SPUT_WIDE) != -1) {
            if (contains_b) {
                pattern = pattern.replace('b', 'a');
            }
            if (contains_B) {
                return pattern.replace('B', 'a');
            }
            return pattern;
        }
        return pattern;
    }

    private static String removeBFromDateTimePattern(String pattern) {
        StringBuilder sb = new StringBuilder(pattern.length());
        char prev = ' ';
        for (int i = 0; i < pattern.length(); i++) {
            char curr = pattern.charAt(i);
            switch (curr) {
                case ' ':
                    if (i == 0 || (prev != 'B' && prev != 'b')) {
                        sb.append(curr);
                    }
                    break;
                case 'B':
                case Opcodes.OP_SGET_OBJECT /* 98 */:
                    break;
                default:
                    sb.append(curr);
                    break;
            }
            prev = curr;
        }
        int i2 = sb.length();
        int lastIndex = i2 - 1;
        if (lastIndex >= 0 && sb.charAt(lastIndex) == ' ') {
            sb.deleteCharAt(lastIndex);
        }
        return sb.toString();
    }

    public static String getCurrencyCode(String countryCode) {
        if (countryCode == null || countryCode.length() == 0) {
            return null;
        }
        try {
            ULocale countryLocale = new ULocale.Builder().setRegion(countryCode).build();
            String[] isoCodes = Currency.getAvailableCurrencyCodes(countryLocale, new Date());
            if (isoCodes == null || isoCodes.length == 0) {
                return null;
            }
            return isoCodes[0];
        } catch (IllformedLocaleException e) {
            return null;
        }
    }

    @Deprecated
    public static Locale addLikelySubtags(Locale locale) {
        return ULocale.addLikelySubtags(ULocale.forLocale(locale)).toLocale();
    }

    @Deprecated
    public static String addLikelySubtags(String locale) {
        return ULocale.addLikelySubtags(new ULocale(locale)).getName();
    }

    public static void setDefaultLocale(String languageTag) {
        LocaleNative.setDefault(languageTag);
    }

    public static ExtendedCalendar getExtendedCalendar(Locale locale, String calendarType) {
        ULocale uLocale = ULocale.forLocale(locale).setKeywordValue("calendar", calendarType);
        return ExtendedCalendar.getInstance(uLocale);
    }

    public static String convertToTzId(String cldrShortTzId) {
        String tzid;
        if (cldrShortTzId == null || (tzid = ULocale.toLegacyType("tz", cldrShortTzId)) == null || tzid.equals(cldrShortTzId.toLowerCase(Locale.ROOT))) {
            return null;
        }
        return tzid;
    }

    public static String getGMTZeroFormatString(Locale locale) {
        return TimeZoneFormat.getInstance(locale).getGMTZeroFormat();
    }
}
