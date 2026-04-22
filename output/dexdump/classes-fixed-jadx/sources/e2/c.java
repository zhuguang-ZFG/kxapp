package e2;

import b2.u;
import b2.v;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class c extends u<Date> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f3047b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f3048a;

    public class a implements v {
        @Override // b2.v
        public final <T> u<T> a(b2.i iVar, h2.a<T> aVar) {
            if (aVar.f3364a == Date.class) {
                return new c();
            }
            return null;
        }
    }

    @Override // b2.u
    public final void b(i2.b bVar, Date date) {
        Date date2 = date;
        synchronized (this) {
            if (date2 == null) {
                bVar.u();
            } else {
                bVar.E(((DateFormat) this.f3048a.get(0)).format(date2));
            }
        }
    }

    public c() {
        boolean z5;
        ArrayList arrayList = new ArrayList();
        this.f3048a = arrayList;
        Locale locale = Locale.US;
        arrayList.add(DateFormat.getDateTimeInstance(2, 2, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(DateFormat.getDateTimeInstance(2, 2));
        }
        if (d2.o.f2930a >= 9) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (z5) {
            arrayList.add(new SimpleDateFormat("MMM d, yyyy h:mm:ss a", locale));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0029, code lost:
    
        r3 = f2.a.b(r3, new java.text.ParsePosition(0));
     */
    @Override // b2.u
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Date a(i2.a aVar) {
        Date dateB;
        if (aVar.Y() == 9) {
            aVar.K();
            return null;
        }
        String strP = aVar.P();
        synchronized (this) {
            Iterator it = this.f3048a.iterator();
            while (true) {
                if (it.hasNext()) {
                    try {
                        dateB = ((DateFormat) it.next()).parse(strP);
                        break;
                    } catch (ParseException unused) {
                    }
                } else {
                    try {
                        break;
                    } catch (ParseException e5) {
                        throw new b2.s(strP, e5);
                    }
                }
            }
        }
        return dateB;
    }
}
