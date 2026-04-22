package d3;

import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import java.net.ConnectException;
import java.net.InetAddress;
import java.util.Arrays;
import t2.m;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class i extends ConnectException {
    public i(ConnectException connectException, m mVar, InetAddress... inetAddressArr) {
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
        if (connectException.getMessage() != null) {
            str2 = " failed: " + connectException.getMessage();
        } else {
            str2 = " refused";
        }
        sb.append(str2);
        super(sb.toString());
        initCause(connectException);
    }
}
