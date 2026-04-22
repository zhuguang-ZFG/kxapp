package i3;

import java.util.Comparator;
import java.util.Date;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class h implements Comparator<c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f3445a = new h();

    @Override // java.util.Comparator
    public final int compare(c cVar, c cVar2) {
        c cVar3 = cVar;
        c cVar4 = cVar2;
        String strE = cVar3.e();
        int length = strE != null ? strE.length() : 1;
        String strE2 = cVar4.e();
        int length2 = (strE2 != null ? strE2.length() : 1) - length;
        if (length2 != 0 || !(cVar3 instanceof q3.c) || !(cVar4 instanceof q3.c)) {
            return length2;
        }
        Date date = ((q3.c) cVar3).f4512j;
        Date date2 = ((q3.c) cVar4).f4512j;
        return (date == null || date2 == null) ? length2 : (int) (date.getTime() - date2.getTime());
    }
}
