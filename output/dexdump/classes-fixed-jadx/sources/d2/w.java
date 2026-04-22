package d2;

import android.graphics.Path;
import android.graphics.Typeface;
import i2.a;
import java.lang.reflect.Modifier;
import java.net.DatagramPacket;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public abstract class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static a.C0047a f2957a;

    public static void a(Class cls) {
        int modifiers = cls.getModifiers();
        if (Modifier.isInterface(modifiers)) {
            throw new UnsupportedOperationException("Interface can't be instantiated! Interface name: ".concat(cls.getName()));
        }
        if (Modifier.isAbstract(modifiers)) {
            throw new UnsupportedOperationException("Abstract class can't be instantiated! Class name: ".concat(cls.getName()));
        }
    }

    public static ArrayList e() throws SocketException {
        ArrayList arrayList = new ArrayList();
        Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
        while (networkInterfaces.hasMoreElements()) {
            NetworkInterface networkInterfaceNextElement = networkInterfaces.nextElement();
            Enumeration<InetAddress> inetAddresses = networkInterfaceNextElement.getInetAddresses();
            while (inetAddresses.hasMoreElements()) {
                InetAddress inetAddressNextElement = inetAddresses.nextElement();
                if (inetAddressNextElement.isSiteLocalAddress() && !inetAddressNextElement.isAnyLocalAddress() && !inetAddressNextElement.isLinkLocalAddress() && !inetAddressNextElement.isLoopbackAddress() && !inetAddressNextElement.isMulticastAddress()) {
                    arrayList.add(NetworkInterface.getByName(networkInterfaceNextElement.getName()));
                }
            }
        }
        return arrayList;
    }

    public abstract List b(String str, List list);

    public abstract int d();

    public abstract Path f(float f, float f5, float f6, float f7);

    public abstract Object g(Class cls);

    public abstract w0.q h();

    public abstract void i(int i5);

    public abstract void j(Typeface typeface, boolean z5);

    public static DatagramPacket c(String str, j4.b bVar) {
        StringBuilder sb = new StringBuilder("M-SEARCH * HTTP/1.1\r\n");
        sb.append("HOST: " + e4.b.a().getHostAddress() + ":1900\r\n");
        sb.append("MAN: \"ssdp:discover\"\r\n");
        StringBuilder sb2 = new StringBuilder("MX: ");
        bVar.getClass();
        sb2.append(j4.b.f3518b);
        sb2.append("\r\n");
        sb.append(sb2.toString());
        sb.append("USER-AGENT: Resourcepool SSDP Client\r\n");
        byte[] bytes = androidx.activity.b.m(sb, (str == null || str.trim().isEmpty()) ? "ST: ssdp:all\r\n" : androidx.activity.b.l("ST: ", str, "\r\n"), "\r\n").getBytes(e4.b.f3142b);
        return new DatagramPacket(bytes, bytes.length, e4.b.a(), 1900);
    }
}
