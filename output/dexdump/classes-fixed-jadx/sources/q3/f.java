package q3;

import a3.a;
import java.lang.ref.SoftReference;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class f extends a implements i3.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String[] f4515a;

    public f(String[] strArr) {
        this.f4515a = strArr;
    }

    @Override // i3.b
    public final String c() {
        return "expires";
    }

    @Override // i3.d
    public final void d(c cVar, String str) throws i3.l {
        Date date;
        if (str == null) {
            throw new i3.l("Missing value for 'expires' attribute");
        }
        String[] strArr = a3.a.f44a;
        String[] strArr2 = this.f4515a;
        if (strArr2 == null) {
            strArr2 = a3.a.f44a;
        }
        String strSubstring = (str.length() > 1 && str.startsWith("'") && str.endsWith("'")) ? str.substring(1, str.length() - 1) : str;
        int length = strArr2.length;
        int i5 = 0;
        while (true) {
            if (i5 >= length) {
                date = null;
                break;
            }
            String str2 = strArr2[i5];
            a.C0002a.C0003a c0003a = a.C0002a.f46a;
            Map<String, SimpleDateFormat> map = c0003a.get().get();
            if (map == null) {
                map = new HashMap<>();
                c0003a.set(new SoftReference(map));
            }
            SimpleDateFormat simpleDateFormat = map.get(str2);
            if (simpleDateFormat == null) {
                simpleDateFormat = new SimpleDateFormat(str2, Locale.US);
                simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
                map.put(str2, simpleDateFormat);
            }
            simpleDateFormat.set2DigitYearStart(a3.a.f45b);
            ParsePosition parsePosition = new ParsePosition(0);
            date = simpleDateFormat.parse(strSubstring, parsePosition);
            if (parsePosition.getIndex() != 0) {
                break;
            } else {
                i5++;
            }
        }
        if (date == null) {
            throw new i3.l("Invalid 'expires' attribute: ".concat(str));
        }
        cVar.f = date;
    }
}
