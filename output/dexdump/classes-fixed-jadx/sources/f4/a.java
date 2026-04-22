package f4;

import j4.d;
import j4.e;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.NetworkInterface;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p.f;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class a extends e4.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final C0041a f3165i = new C0041a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList f3168c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3170e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public MulticastSocket f3171g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ArrayList f3172h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ScheduledExecutorService f3166a = Executors.newScheduledThreadPool(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ExecutorService f3167b = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public j4.a f3169d = f3165i;
    public final ConcurrentHashMap f = new ConcurrentHashMap();

    /* JADX INFO: renamed from: f4.a$a, reason: collision with other inner class name */
    public class C0041a implements j4.a {
        @Override // j4.a
        public final void onFailed(Exception exc) {
        }

        @Override // j4.a
        public final void onServiceAnnouncement(e eVar) {
        }

        @Override // j4.a
        public final void onServiceDiscovered(d dVar) {
        }
    }

    public final void b(InetAddress inetAddress) throws IOException {
        ArrayList arrayList = this.f3172h;
        if (arrayList == null || arrayList.size() <= 0) {
            this.f3171g.leaveGroup(inetAddress);
            return;
        }
        InetSocketAddress inetSocketAddress = new InetSocketAddress(inetAddress, 65535);
        Iterator it = this.f3172h.iterator();
        while (it.hasNext()) {
            this.f3171g.leaveGroup(inetSocketAddress, (NetworkInterface) it.next());
        }
    }

    public final void c(DatagramPacket datagramPacket) throws IOException {
        ArrayList arrayList = this.f3172h;
        if (arrayList == null || arrayList.size() <= 0) {
            this.f3171g.send(datagramPacket);
            return;
        }
        Iterator it = this.f3172h.iterator();
        while (it.hasNext()) {
            this.f3171g.setNetworkInterface((NetworkInterface) it.next());
            this.f3171g.send(datagramPacket);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void a(a aVar, DatagramPacket datagramPacket) {
        int i5;
        long time;
        byte[] bArrCopyOfRange;
        aVar.getClass();
        Pattern pattern = g4.a.f3278a;
        HashMap map = new HashMap();
        byte[] data = datagramPacket.getData();
        int length = 0;
        while (true) {
            if (length < data.length - 3) {
                byte b6 = data[length];
                byte[] bArr = g4.a.f;
                byte b7 = bArr[0];
                if (b6 == b7) {
                    byte b8 = data[length + 1];
                    byte b9 = bArr[1];
                    if (b8 == b9 && data[length + 2] == b7 && data[length + 3] == b9) {
                        break;
                    }
                }
                length++;
            } else {
                length = -1;
                break;
            }
        }
        if (length == -1) {
            length = datagramPacket.getLength();
        }
        String[] strArrSplit = new String(Arrays.copyOfRange(data, 0, length)).split("\r\n");
        if (g4.a.f3280c.matcher(strArrSplit[0]).matches()) {
            i5 = 1;
        } else if (g4.a.f3281d.matcher(strArrSplit[0]).matches()) {
            i5 = 2;
        } else {
            i5 = 0;
        }
        h4.a aVar2 = null;
        if (i5 != 0) {
            for (int i6 = 1; i6 < strArrSplit.length; i6++) {
                Matcher matcher = g4.a.f3282e.matcher(strArrSplit[i6]);
                if (matcher.matches()) {
                    map.put(matcher.group(1).toUpperCase().trim(), matcher.group(2).trim());
                }
            }
            if (map.get("CACHE-CONTROL") != null) {
                Matcher matcher2 = g4.a.f3278a.matcher((String) map.get("CACHE-CONTROL"));
                if (matcher2.matches()) {
                    time = (Long.parseLong(matcher2.group(1)) * 1000) + new Date().getTime();
                } else if (map.get("EXPIRES") != null) {
                    try {
                        time = g4.a.f3279b.parse((String) map.get("EXPIRES")).getTime();
                    } catch (ParseException unused) {
                        time = 0;
                    }
                } else {
                    time = 0;
                }
                int length2 = datagramPacket.getLength();
                int i7 = length + 4;
                if (length2 > i7) {
                    bArrCopyOfRange = Arrays.copyOfRange(data, i7, length2);
                } else {
                    bArrCopyOfRange = null;
                }
                aVar2 = new h4.a(i5, map, bArrCopyOfRange, time, datagramPacket.getAddress());
            }
        }
        if (aVar2 != null) {
            int i8 = aVar2.f3377e;
            boolean zB = f.b(i8, 1);
            ConcurrentHashMap concurrentHashMap = aVar.f;
            if (zB) {
                d dVar = new d(aVar2);
                String str = dVar.f3521a;
                if (str == null) {
                    aVar.f3169d.onFailed(new i4.a());
                    return;
                }
                if (!concurrentHashMap.containsKey(str)) {
                    aVar.f3169d.onServiceDiscovered(dVar);
                }
                concurrentHashMap.put(str, dVar);
                return;
            }
            if (f.b(i8, 2)) {
                e eVar = new e(aVar2);
                String str2 = eVar.f3526a;
                if (str2 == null) {
                    aVar.f3169d.onFailed(new i4.a());
                    return;
                }
                if (concurrentHashMap.containsKey(str2)) {
                    aVar.f3169d.onServiceAnnouncement(eVar);
                    return;
                }
                ArrayList arrayList = aVar.f3168c;
                HashSet hashSet = new HashSet();
                j4.b bVar = new j4.b();
                hashSet.add(eVar.f3527b);
                j4.c cVar = new j4.c();
                cVar.f3519b = new ArrayList(hashSet);
                cVar.f3520c = bVar;
                arrayList.add(cVar);
            }
        }
    }
}
