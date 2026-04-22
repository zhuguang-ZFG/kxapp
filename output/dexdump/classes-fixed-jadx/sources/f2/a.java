package f2;

import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.TimeZone;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final TimeZone f3163a = TimeZone.getTimeZone("UTC");

    public static boolean a(String str, int i5, char c6) {
        return i5 < str.length() && str.charAt(i5) == c6;
    }

    public static int c(String str, int i5, int i6) {
        int i7;
        int i8;
        if (i5 < 0 || i6 > str.length() || i5 > i6) {
            throw new NumberFormatException(str);
        }
        if (i5 < i6) {
            i8 = i5 + 1;
            int iDigit = Character.digit(str.charAt(i5), 10);
            if (iDigit < 0) {
                throw new NumberFormatException("Invalid number: " + str.substring(i5, i6));
            }
            i7 = -iDigit;
        } else {
            i7 = 0;
            i8 = i5;
        }
        while (i8 < i6) {
            int i9 = i8 + 1;
            int iDigit2 = Character.digit(str.charAt(i8), 10);
            if (iDigit2 < 0) {
                throw new NumberFormatException("Invalid number: " + str.substring(i5, i6));
            }
            i7 = (i7 * 10) - iDigit2;
            i8 = i9;
        }
        return -i7;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x00e1 A[Catch: IllegalArgumentException -> 0x01ce, NumberFormatException | IllegalArgumentException | IndexOutOfBoundsException -> 0x01d0, IndexOutOfBoundsException -> 0x01d2, TRY_LEAVE, TryCatch #2 {NumberFormatException | IllegalArgumentException | IndexOutOfBoundsException -> 0x01d0, blocks: (B:3:0x0004, B:5:0x0016, B:6:0x0018, B:8:0x0024, B:9:0x0026, B:11:0x0035, B:13:0x003b, B:17:0x0050, B:19:0x0060, B:20:0x0062, B:22:0x006e, B:23:0x0070, B:25:0x0076, B:29:0x0080, B:34:0x0090, B:36:0x0098, B:37:0x009c, B:39:0x00a2, B:44:0x00af, B:46:0x00b9, B:57:0x00db, B:59:0x00e1, B:86:0x0196, B:68:0x00f6, B:69:0x0111, B:70:0x0112, B:74:0x012e, B:76:0x013b, B:79:0x0144, B:81:0x0163, B:84:0x0173, B:85:0x0195, B:73:0x011d, B:88:0x01c6, B:89:0x01cd, B:50:0x00c9, B:51:0x00cc, B:45:0x00b4), top: B:105:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01c6 A[Catch: IllegalArgumentException -> 0x01ce, NumberFormatException | IllegalArgumentException | IndexOutOfBoundsException -> 0x01d0, IndexOutOfBoundsException -> 0x01d2, TryCatch #2 {NumberFormatException | IllegalArgumentException | IndexOutOfBoundsException -> 0x01d0, blocks: (B:3:0x0004, B:5:0x0016, B:6:0x0018, B:8:0x0024, B:9:0x0026, B:11:0x0035, B:13:0x003b, B:17:0x0050, B:19:0x0060, B:20:0x0062, B:22:0x006e, B:23:0x0070, B:25:0x0076, B:29:0x0080, B:34:0x0090, B:36:0x0098, B:37:0x009c, B:39:0x00a2, B:44:0x00af, B:46:0x00b9, B:57:0x00db, B:59:0x00e1, B:86:0x0196, B:68:0x00f6, B:69:0x0111, B:70:0x0112, B:74:0x012e, B:76:0x013b, B:79:0x0144, B:81:0x0163, B:84:0x0173, B:85:0x0195, B:73:0x011d, B:88:0x01c6, B:89:0x01cd, B:50:0x00c9, B:51:0x00cc, B:45:0x00b4), top: B:105:0x0004 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Date b(String str, ParsePosition parsePosition) throws ParseException {
        String str2;
        int i5;
        int iC;
        int i6;
        int iC2;
        int iC3;
        int iC4;
        int length;
        char cCharAt;
        try {
            int index = parsePosition.getIndex();
            int i7 = index + 4;
            int iC5 = c(str, index, i7);
            if (a(str, i7, '-')) {
                i7++;
            }
            int i8 = i7 + 2;
            int iC6 = c(str, i7, i8);
            if (a(str, i8, '-')) {
                i8++;
            }
            int i9 = i8 + 2;
            int iC7 = c(str, i8, i9);
            boolean zA = a(str, i9, 'T');
            if (!zA && str.length() <= i9) {
                GregorianCalendar gregorianCalendar = new GregorianCalendar(iC5, iC6 - 1, iC7);
                parsePosition.setIndex(i9);
                return gregorianCalendar.getTime();
            }
            if (zA) {
                int i10 = i9 + 1;
                int i11 = i10 + 2;
                iC4 = c(str, i10, i11);
                if (a(str, i11, ':')) {
                    i11++;
                }
                int i12 = i11 + 2;
                iC = c(str, i11, i12);
                if (a(str, i12, ':')) {
                    i12++;
                }
                if (str.length() > i12 && (cCharAt = str.charAt(i12)) != 'Z' && cCharAt != '+' && cCharAt != '-') {
                    i6 = i12 + 2;
                    iC3 = c(str, i12, i6);
                    if (iC3 > 59 && iC3 < 63) {
                        iC3 = 59;
                    }
                    if (a(str, i6, '.')) {
                        int i13 = i6 + 1;
                        int length2 = i13 + 1;
                        while (true) {
                            if (length2 >= str.length()) {
                                length2 = str.length();
                                break;
                            }
                            char cCharAt2 = str.charAt(length2);
                            if (cCharAt2 < '0' || cCharAt2 > '9') {
                                break;
                            }
                            length2++;
                        }
                        int iMin = Math.min(length2, i13 + 3);
                        iC2 = c(str, i13, iMin);
                        int i14 = iMin - i13;
                        if (i14 == 1) {
                            iC2 *= 100;
                        } else if (i14 == 2) {
                            iC2 *= 10;
                        }
                        i6 = length2;
                    } else {
                        iC2 = 0;
                    }
                    if (str.length() > i6) {
                        throw new IllegalArgumentException("No time zone indicator");
                    }
                    char cCharAt3 = str.charAt(i6);
                    TimeZone timeZone = f3163a;
                    if (cCharAt3 == 'Z') {
                        length = i6 + 1;
                    } else {
                        if (cCharAt3 != '+' && cCharAt3 != '-') {
                            throw new IndexOutOfBoundsException("Invalid time zone indicator '" + cCharAt3 + "'");
                        }
                        String strSubstring = str.substring(i6);
                        if (strSubstring.length() < 5) {
                            strSubstring = strSubstring + "00";
                        }
                        length = i6 + strSubstring.length();
                        if (!"+0000".equals(strSubstring) && !"+00:00".equals(strSubstring)) {
                            String str3 = "GMT" + strSubstring;
                            timeZone = TimeZone.getTimeZone(str3);
                            String id = timeZone.getID();
                            if (!id.equals(str3) && !id.replace(":", GcodePreprocessorUtils.EMPTY).equals(str3)) {
                                throw new IndexOutOfBoundsException("Mismatching time zone indicator: " + str3 + " given, resolves to " + timeZone.getID());
                            }
                        }
                    }
                    GregorianCalendar gregorianCalendar2 = new GregorianCalendar(timeZone);
                    gregorianCalendar2.setLenient(false);
                    gregorianCalendar2.set(1, iC5);
                    gregorianCalendar2.set(2, iC6 - 1);
                    gregorianCalendar2.set(5, iC7);
                    gregorianCalendar2.set(11, iC4);
                    gregorianCalendar2.set(12, iC);
                    gregorianCalendar2.set(13, iC3);
                    gregorianCalendar2.set(14, iC2);
                    parsePosition.setIndex(length);
                    return gregorianCalendar2.getTime();
                }
                i5 = iC4;
                i9 = i12;
            } else {
                i5 = 0;
                iC = 0;
            }
            i6 = i9;
            iC2 = 0;
            iC3 = 0;
            iC4 = i5;
            if (str.length() > i6) {
            }
        } catch (NumberFormatException | IllegalArgumentException | IndexOutOfBoundsException e5) {
            if (str == null) {
                str2 = null;
            } else {
                str2 = "\"" + str + '\"';
            }
            String message = e5.getMessage();
            if (message == null || message.isEmpty()) {
                message = "(" + e5.getClass().getName() + ")";
            }
            ParseException parseException = new ParseException("Failed to parse date [" + str2 + "]: " + message, parsePosition.getIndex());
            parseException.initCause(e5);
            throw parseException;
        }
    }
}
