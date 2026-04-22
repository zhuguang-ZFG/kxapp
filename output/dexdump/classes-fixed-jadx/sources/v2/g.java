package v2;

import java.io.IOException;
import t2.a0;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class g extends a0 {
    public g() {
        super("Cannot retry request with a non-repeatable request entity.");
    }

    public g(IOException iOException) {
        super("Cannot retry request with a non-repeatable request entity", iOException);
    }
}
