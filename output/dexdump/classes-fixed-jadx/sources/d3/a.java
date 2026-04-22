package d3;

import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.InetAddress;
import java.util.Arrays;
import t2.m;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class a extends InterruptedIOException {
    public a() {
        super("Timeout waiting for connection from pool");
    }

    public a(IOException iOException, m mVar, InetAddress... inetAddressArr) {
        String str;
        String str2;
        StringBuilder sb = new StringBuilder("Connect to ");
        sb.append(mVar != null ? mVar.a() : "remote host");
        if (inetAddressArr.length > 0) {
            str = " " + Arrays.asList(inetAddressArr);
        } else {
            str = GcodePreprocessorUtils.EMPTY;
        }
        sb.append(str);
        if (iOException.getMessage() != null) {
            str2 = " failed: " + iOException.getMessage();
        } else {
            str2 = " timed out";
        }
        sb.append(str2);
        super(sb.toString());
        initCause(iOException);
    }
}
