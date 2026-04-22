package o3;

import java.io.InterruptedIOException;
import java.net.ConnectException;
import java.net.UnknownHostException;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLException;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class e implements v2.f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e f4128c = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4129a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashSet f4130b;

    public e() {
        List listAsList = Arrays.asList(InterruptedIOException.class, UnknownHostException.class, ConnectException.class, SSLException.class);
        this.f4129a = 3;
        this.f4130b = new HashSet();
        Iterator it = listAsList.iterator();
        while (it.hasNext()) {
            this.f4130b.add((Class) it.next());
        }
    }
}
