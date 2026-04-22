package e2;

import b2.u;
import b2.v;
import java.sql.Time;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class l extends u<Time> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f3082b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SimpleDateFormat f3083a = new SimpleDateFormat("hh:mm:ss a");

    public class a implements v {
        @Override // b2.v
        public final <T> u<T> a(b2.i iVar, h2.a<T> aVar) {
            if (aVar.f3364a == Time.class) {
                return new l();
            }
            return null;
        }
    }

    @Override // b2.u
    public final Time a(i2.a aVar) {
        synchronized (this) {
            if (aVar.Y() == 9) {
                aVar.K();
                return null;
            }
            try {
                return new Time(this.f3083a.parse(aVar.P()).getTime());
            } catch (ParseException e5) {
                throw new b2.s(e5);
            }
        }
    }

    @Override // b2.u
    public final void b(i2.b bVar, Time time) {
        Time time2 = time;
        synchronized (this) {
            bVar.E(time2 == null ? null : this.f3083a.format((Date) time2));
        }
    }
}
