package q3;

import java.util.Date;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class n extends a implements i3.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pattern f4531a = Pattern.compile("^\\-?[0-9]+$");

    @Override // i3.b
    public final String c() {
        return "max-age";
    }

    @Override // i3.d
    public final void d(c cVar, String str) {
        Date date;
        if (!c.a.P(str) && f4531a.matcher(str).matches()) {
            try {
                int i5 = Integer.parseInt(str);
                if (i5 >= 0) {
                    date = new Date((((long) i5) * 1000) + System.currentTimeMillis());
                } else {
                    date = new Date(Long.MIN_VALUE);
                }
                cVar.f = date;
            } catch (NumberFormatException unused) {
            }
        }
    }
}
