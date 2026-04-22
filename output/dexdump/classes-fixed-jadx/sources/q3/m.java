package q3;

import com.kvenjoy.kdraw.R;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class m extends a implements i3.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final TimeZone f4525a = TimeZone.getTimeZone("UTC");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final BitSet f4526b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ConcurrentHashMap f4527c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Pattern f4528d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Pattern f4529e;
    public static final Pattern f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Pattern f4530g;

    static {
        BitSet bitSet = new BitSet();
        bitSet.set(9);
        for (int i5 = 32; i5 <= 47; i5++) {
            bitSet.set(i5);
        }
        for (int i6 = 59; i6 <= 64; i6++) {
            bitSet.set(i6);
        }
        for (int i7 = 91; i7 <= 96; i7++) {
            bitSet.set(i7);
        }
        for (int i8 = R.styleable.AppCompatTheme_windowFixedWidthMinor; i8 <= 126; i8++) {
            bitSet.set(i8);
        }
        f4526b = bitSet;
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(12);
        concurrentHashMap.put("jan", 0);
        concurrentHashMap.put("feb", 1);
        concurrentHashMap.put("mar", 2);
        concurrentHashMap.put("apr", 3);
        concurrentHashMap.put("may", 4);
        concurrentHashMap.put("jun", 5);
        concurrentHashMap.put("jul", 6);
        concurrentHashMap.put("aug", 7);
        concurrentHashMap.put("sep", 8);
        concurrentHashMap.put("oct", 9);
        concurrentHashMap.put("nov", 10);
        concurrentHashMap.put("dec", 11);
        f4527c = concurrentHashMap;
        f4528d = Pattern.compile("^([0-9]{1,2}):([0-9]{1,2}):([0-9]{1,2})([^0-9].*)?$");
        f4529e = Pattern.compile("^([0-9]{1,2})([^0-9].*)?$");
        f = Pattern.compile("^(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec)(.*)?$", 2);
        f4530g = Pattern.compile("^([0-9]{2,4})([^0-9].*)?$");
    }

    @Override // i3.b
    public final String c() {
        return "max-age";
    }

    @Override // i3.d
    public final void d(c cVar, String str) throws i3.l {
        String str2;
        String str3;
        int i5;
        int i6;
        int i7;
        BitSet bitSet;
        int i8;
        String str4 = "Invalid 'expires' attribute: ";
        l2.a aVar = new l2.a(0, str.length());
        StringBuilder sb = new StringBuilder();
        int i9 = 0;
        int iIntValue = 0;
        boolean z5 = false;
        int i10 = 0;
        boolean z6 = false;
        boolean z7 = false;
        boolean z8 = false;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (true) {
            try {
                if (aVar.a()) {
                    str3 = str4;
                    i5 = i9;
                    i6 = iIntValue;
                    break;
                }
                try {
                    int i14 = aVar.f3808d;
                    str3 = str4;
                    int i15 = i14;
                    while (true) {
                        bitSet = f4526b;
                        i6 = iIntValue;
                        i8 = aVar.f3807c;
                        i5 = i9;
                        if (i14 >= i8) {
                            break;
                        }
                        try {
                            if (!bitSet.get(str.charAt(i14))) {
                                break;
                            }
                            i15++;
                            i14++;
                            iIntValue = i6;
                            i9 = i5;
                        } catch (NumberFormatException unused) {
                            str2 = str3;
                            throw new i3.l(str2.concat(str));
                        }
                    }
                    aVar.b(i15);
                    sb.setLength(0);
                    int i16 = aVar.f3808d;
                    int i17 = i16;
                    while (i16 < i8) {
                        char cCharAt = str.charAt(i16);
                        if (bitSet.get(cCharAt)) {
                            break;
                        }
                        i17++;
                        sb.append(cCharAt);
                        i16++;
                    }
                    aVar.b(i17);
                    if (sb.length() == 0) {
                        break;
                    }
                    if (!z5) {
                        Matcher matcher = f4528d.matcher(sb);
                        if (matcher.matches()) {
                            i12 = Integer.parseInt(matcher.group(1));
                            i13 = Integer.parseInt(matcher.group(2));
                            i9 = Integer.parseInt(matcher.group(3));
                            str4 = str3;
                            iIntValue = i6;
                            z5 = true;
                        }
                    }
                    if (!z6) {
                        Matcher matcher2 = f4529e.matcher(sb);
                        if (matcher2.matches()) {
                            i11 = Integer.parseInt(matcher2.group(1));
                            str4 = str3;
                            iIntValue = i6;
                            i9 = i5;
                            z6 = true;
                        }
                    }
                    if (!z7) {
                        Matcher matcher3 = f.matcher(sb);
                        if (matcher3.matches()) {
                            iIntValue = ((Integer) f4527c.get(matcher3.group(1).toLowerCase(Locale.ROOT))).intValue();
                            str4 = str3;
                            i9 = i5;
                            z7 = true;
                        }
                    }
                    if (!z8) {
                        Matcher matcher4 = f4530g.matcher(sb);
                        if (matcher4.matches()) {
                            i10 = Integer.parseInt(matcher4.group(1));
                            str4 = str3;
                            iIntValue = i6;
                            i9 = i5;
                            z8 = true;
                        }
                    }
                    str4 = str3;
                    iIntValue = i6;
                    i9 = i5;
                } catch (NumberFormatException unused2) {
                    str3 = str4;
                }
            } catch (NumberFormatException unused3) {
                str2 = str4;
            }
        }
        if (!z5 || !z6 || !z7 || !z8) {
            throw new i3.l(str3.concat(str));
        }
        if (i10 >= 70 && i10 <= 99) {
            i10 += 1900;
        }
        if (i10 >= 0 && i10 <= 69) {
            i10 += 2000;
        }
        if (i11 < 1 || i11 > 31 || i10 < 1601 || i12 > 23 || i13 > 59 || (i7 = i5) > 59) {
            throw new i3.l(str3.concat(str));
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeZone(f4525a);
        calendar.setTimeInMillis(0L);
        calendar.set(13, i7);
        calendar.set(12, i13);
        calendar.set(11, i12);
        calendar.set(5, i11);
        calendar.set(2, i6);
        calendar.set(1, i10);
        cVar.f = calendar.getTime();
    }
}
