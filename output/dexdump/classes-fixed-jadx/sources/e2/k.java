package e2;

import b2.u;
import b2.v;
import java.sql.Date;
import java.text.ParseException;
import java.text.SimpleDateFormat;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class k extends u<Date> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f3080b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SimpleDateFormat f3081a = new SimpleDateFormat("MMM d, yyyy");

    public class a implements v {
        @Override // b2.v
        public final <T> u<T> a(b2.i iVar, h2.a<T> aVar) {
            if (aVar.f3364a == Date.class) {
                return new k();
            }
            return null;
        }
    }

    @Override // b2.u
    public final Date a(i2.a aVar) {
        synchronized (this) {
            if (aVar.Y() == 9) {
                aVar.K();
                return null;
            }
            try {
                return new Date(this.f3081a.parse(aVar.P()).getTime());
            } catch (ParseException e5) {
                throw new b2.s(e5);
            }
        }
    }

    @Override // b2.u
    public final void b(i2.b bVar, Date date) {
        Date date2 = date;
        synchronized (this) {
            bVar.E(date2 == null ? null : this.f3081a.format((java.util.Date) date2));
        }
    }
}
