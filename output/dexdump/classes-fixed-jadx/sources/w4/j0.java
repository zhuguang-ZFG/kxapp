package w4;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public enum j0 {
    /* JADX INFO: Fake field, exist only in values array */
    STORED(0),
    /* JADX INFO: Fake field, exist only in values array */
    UNSHRINKING(1),
    /* JADX INFO: Fake field, exist only in values array */
    EXPANDING_LEVEL_1(2),
    /* JADX INFO: Fake field, exist only in values array */
    EXPANDING_LEVEL_2(3),
    /* JADX INFO: Fake field, exist only in values array */
    EXPANDING_LEVEL_3(4),
    /* JADX INFO: Fake field, exist only in values array */
    EXPANDING_LEVEL_4(5),
    /* JADX INFO: Fake field, exist only in values array */
    IMPLODING(6),
    /* JADX INFO: Fake field, exist only in values array */
    TOKENIZATION(7),
    /* JADX INFO: Fake field, exist only in values array */
    DEFLATED(8),
    /* JADX INFO: Fake field, exist only in values array */
    ENHANCED_DEFLATED(9),
    /* JADX INFO: Fake field, exist only in values array */
    PKWARE_IMPLODING(10),
    /* JADX INFO: Fake field, exist only in values array */
    BZIP2(12),
    /* JADX INFO: Fake field, exist only in values array */
    LZMA(14),
    /* JADX INFO: Fake field, exist only in values array */
    JPEG(96),
    /* JADX INFO: Fake field, exist only in values array */
    WAVPACK(97),
    /* JADX INFO: Fake field, exist only in values array */
    PPMD(98),
    /* JADX INFO: Fake field, exist only in values array */
    AES_ENCRYPTED(99),
    /* JADX INFO: Fake field, exist only in values array */
    UNKNOWN(-1);


    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Map<Integer, j0> f5938c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5940a;

    j0() {
        throw null;
    }

    j0(int i5) {
        this.f5940a = i5;
    }

    static {
        HashMap map = new HashMap();
        for (j0 j0Var : values()) {
            map.put(Integer.valueOf(j0Var.f5940a), j0Var);
        }
        f5938c = Collections.unmodifiableMap(map);
    }
}
