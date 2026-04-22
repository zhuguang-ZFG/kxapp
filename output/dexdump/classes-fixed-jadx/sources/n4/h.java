package n4;

import androidx.lifecycle.n;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import k4.b0;
import k4.q;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k4.a f4051a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n f4052b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k4.d f4053c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k4.n f4054d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public List<Proxy> f4055e;
    public int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public List<InetSocketAddress> f4056g = Collections.emptyList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f4057h = new ArrayList();

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<b0> f4058a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f4059b = 0;

        public a(ArrayList arrayList) {
            this.f4058a = arrayList;
        }
    }

    public final a a() throws SocketException, UnknownHostException {
        String hostName;
        int port;
        boolean zContains;
        if (!((this.f < this.f4055e.size()) || !this.f4057h.isEmpty())) {
            throw new NoSuchElementException();
        }
        ArrayList arrayList = new ArrayList();
        do {
            if (!(this.f < this.f4055e.size())) {
                break;
            }
            boolean z5 = this.f < this.f4055e.size();
            k4.a aVar = this.f4051a;
            if (!z5) {
                throw new SocketException("No route to " + aVar.f3563a.f3672d + "; exhausted proxy configurations: " + this.f4055e);
            }
            List<Proxy> list = this.f4055e;
            int i5 = this.f;
            this.f = i5 + 1;
            Proxy proxy = list.get(i5);
            this.f4056g = new ArrayList();
            if (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
                q qVar = aVar.f3563a;
                hostName = qVar.f3672d;
                port = qVar.f3673e;
            } else {
                SocketAddress socketAddressAddress = proxy.address();
                if (!(socketAddressAddress instanceof InetSocketAddress)) {
                    throw new IllegalArgumentException("Proxy.address() is not an InetSocketAddress: " + socketAddressAddress.getClass());
                }
                InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddressAddress;
                InetAddress address = inetSocketAddress.getAddress();
                hostName = address == null ? inetSocketAddress.getHostName() : address.getHostAddress();
                port = inetSocketAddress.getPort();
            }
            if (port < 1 || port > 65535) {
                throw new SocketException("No route to " + hostName + ":" + port + "; port is out of range");
            }
            if (proxy.type() == Proxy.Type.SOCKS) {
                this.f4056g.add(InetSocketAddress.createUnresolved(hostName, port));
            } else {
                this.f4054d.getClass();
                ((androidx.activity.b) aVar.f3564b).getClass();
                if (hostName == null) {
                    throw new UnknownHostException("hostname == null");
                }
                try {
                    List listAsList = Arrays.asList(InetAddress.getAllByName(hostName));
                    if (listAsList.isEmpty()) {
                        throw new UnknownHostException(aVar.f3564b + " returned no addresses for " + hostName);
                    }
                    int size = listAsList.size();
                    for (int i6 = 0; i6 < size; i6++) {
                        this.f4056g.add(new InetSocketAddress((InetAddress) listAsList.get(i6), port));
                    }
                } catch (NullPointerException e5) {
                    UnknownHostException unknownHostException = new UnknownHostException("Broken system behaviour for dns lookup of ".concat(hostName));
                    unknownHostException.initCause(e5);
                    throw unknownHostException;
                }
            }
            int size2 = this.f4056g.size();
            for (int i7 = 0; i7 < size2; i7++) {
                b0 b0Var = new b0(this.f4051a, proxy, this.f4056g.get(i7));
                n nVar = this.f4052b;
                synchronized (nVar) {
                    zContains = ((Set) nVar.f1489a).contains(b0Var);
                }
                if (zContains) {
                    this.f4057h.add(b0Var);
                } else {
                    arrayList.add(b0Var);
                }
            }
        } while (arrayList.isEmpty());
        if (arrayList.isEmpty()) {
            arrayList.addAll(this.f4057h);
            this.f4057h.clear();
        }
        return new a(arrayList);
    }

    public h(k4.a aVar, n nVar, k4.d dVar, k4.n nVar2) {
        List<Proxy> listN;
        this.f4055e = Collections.emptyList();
        this.f4051a = aVar;
        this.f4052b = nVar;
        this.f4053c = dVar;
        this.f4054d = nVar2;
        Proxy proxy = aVar.f3569h;
        if (proxy != null) {
            listN = Collections.singletonList(proxy);
        } else {
            List<Proxy> listSelect = aVar.f3568g.select(aVar.f3563a.n());
            if (listSelect != null && !listSelect.isEmpty()) {
                listN = l4.e.m(listSelect);
            } else {
                listN = l4.e.n(Proxy.NO_PROXY);
            }
        }
        this.f4055e = listN;
        this.f = 0;
    }
}
