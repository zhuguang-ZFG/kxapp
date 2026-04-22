package e4;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static InetAddress f3141a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Charset f3142b = StandardCharsets.UTF_8;

    public static InetAddress a() {
        if (f3141a == null) {
            synchronized (b.class) {
                if (f3141a == null) {
                    try {
                        f3141a = InetAddress.getByName("239.255.255.250");
                    } catch (UnknownHostException e5) {
                        throw new IllegalStateException(e5);
                    }
                }
            }
        }
        return f3141a;
    }
}
