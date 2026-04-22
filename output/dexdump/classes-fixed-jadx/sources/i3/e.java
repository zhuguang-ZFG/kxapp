package i3;

import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import java.io.Serializable;
import java.util.Comparator;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class e implements Serializable, Comparator<c> {
    @Override // java.util.Comparator
    public final int compare(c cVar, c cVar2) {
        c cVar3 = cVar;
        c cVar4 = cVar2;
        int iCompareTo = cVar3.getName().compareTo(cVar4.getName());
        if (iCompareTo == 0) {
            String strF = cVar3.f();
            String strConcat = GcodePreprocessorUtils.EMPTY;
            if (strF == null) {
                strF = GcodePreprocessorUtils.EMPTY;
            } else if (strF.indexOf(46) == -1) {
                strF = strF.concat(".local");
            }
            String strF2 = cVar4.f();
            if (strF2 != null) {
                strConcat = strF2.indexOf(46) == -1 ? strF2.concat(".local") : strF2;
            }
            iCompareTo = strF.compareToIgnoreCase(strConcat);
        }
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        String strE = cVar3.e();
        if (strE == null) {
            strE = "/";
        }
        String strE2 = cVar4.e();
        return strE.compareTo(strE2 != null ? strE2 : "/");
    }
}
