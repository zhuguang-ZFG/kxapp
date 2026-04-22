package com.kvenjoy.kdraw.machine.connectFragment;

import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.net.nsd.NsdManager;
import android.net.nsd.NsdServiceInfo;
import android.net.wifi.WifiManager;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.format.Formatter;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import com.kvenjoy.kdraw.KDrawApp;
import com.kvenjoy.kdraw.R;
import com.kvenjoy.kdraw.Utils;
import com.kvenjoy.kdraw.machine.connectFragment.AddressItem;
import com.kvenjoy.kdraw.machine.connection.NetConnection;
import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import com.stub.StubApp;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.NetworkInterface;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import k4.a0;
import k4.u;
import k4.w;
import k4.x;
import k4.z;
import org.jdom.Element;
import org.jdom.JDOMException;
import org.jdom.input.SAXBuilder;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class NetConnectFragment extends BasicConnectFragment {
    private static final int DEFAULT_PORT = 23;
    private String address;
    private AddressAdapter addressAdapter;
    private EditText etAddress;
    private EditText etPort;
    private String name;
    private NsdManager nsdManager;
    private int port;
    private SharedPreferences preferences;
    private int retryCount;
    private e4.a ssdpClient;
    private TextView tvSearching;
    private final int RETRY_MAX = 2;
    private final j4.a discoveryListener = new AnonymousClass1();
    private final NsdManager.DiscoveryListener nsdDiscoveryListener = new NsdManager.DiscoveryListener() { // from class: com.kvenjoy.kdraw.machine.connectFragment.NetConnectFragment.2

        /* JADX INFO: renamed from: com.kvenjoy.kdraw.machine.connectFragment.NetConnectFragment$2$1, reason: invalid class name */
        public class AnonymousClass1 implements NsdManager.ResolveListener {
            public AnonymousClass1() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void lambda$onServiceResolved$0(AddressItem addressItem) {
                NetConnectFragment.this.addressAdapter.addItem(addressItem);
            }

            @Override // android.net.nsd.NsdManager.ResolveListener
            public void onResolveFailed(NsdServiceInfo nsdServiceInfo, int i5) {
            }

            @Override // android.net.nsd.NsdManager.ResolveListener
            public void onServiceResolved(NsdServiceInfo nsdServiceInfo) {
                final AddressItem addressItem = new AddressItem(nsdServiceInfo.getServiceName(), nsdServiceInfo.getHost().getHostAddress(), 23, AddressItem.Type.Search);
                NetConnectFragment.this.homeActivity.runOnUiThread(new Runnable() { // from class: com.kvenjoy.kdraw.machine.connectFragment.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f2724a.lambda$onServiceResolved$0(addressItem);
                    }
                });
            }
        }

        @Override // android.net.nsd.NsdManager.DiscoveryListener
        public void onDiscoveryStarted(String str) {
        }

        @Override // android.net.nsd.NsdManager.DiscoveryListener
        public void onDiscoveryStopped(String str) {
        }

        @Override // android.net.nsd.NsdManager.DiscoveryListener
        public void onServiceFound(NsdServiceInfo nsdServiceInfo) {
            NetConnectFragment.this.nsdManager.resolveService(nsdServiceInfo, new AnonymousClass1());
        }

        @Override // android.net.nsd.NsdManager.DiscoveryListener
        public void onServiceLost(NsdServiceInfo nsdServiceInfo) {
        }

        @Override // android.net.nsd.NsdManager.DiscoveryListener
        public void onStartDiscoveryFailed(String str, int i5) {
        }

        @Override // android.net.nsd.NsdManager.DiscoveryListener
        public void onStopDiscoveryFailed(String str, int i5) {
        }
    };

    /* JADX INFO: renamed from: com.kvenjoy.kdraw.machine.connectFragment.NetConnectFragment$1, reason: invalid class name */
    public class AnonymousClass1 implements j4.a {
        public AnonymousClass1() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onServiceDiscovered$0(AddressItem addressItem) {
            NetConnectFragment.this.addressAdapter.addItem(addressItem);
        }

        @Override // j4.a
        public void onFailed(Exception exc) {
        }

        @Override // j4.a
        public void onServiceAnnouncement(j4.e eVar) {
        }

        @Override // j4.a
        public void onServiceDiscovered(j4.d dVar) {
            a0 a0Var;
            Element child;
            String str = dVar.f3523c;
            if (str.endsWith("description.xml")) {
                u httpClient = KDrawApp.getInst().getNetUtils().getHttpClient();
                try {
                    x.a aVar = new x.a();
                    aVar.d(str);
                    aVar.b("GET", null);
                    x xVarA = aVar.a();
                    httpClient.getClass();
                    z zVarB = w.d(httpClient, xVarA, false).b();
                    if (zVarB.b() && (a0Var = zVarB.f3780h) != null) {
                        try {
                            Element child2 = NetConnectFragment.this.getChild(new SAXBuilder().build(a0Var.byteStream()).getRootElement(), "device");
                            if (child2 != null && (child = NetConnectFragment.this.getChild(child2, "modelNumber")) != null && child.getText().equals("Marlin")) {
                                final AddressItem addressItem = new AddressItem(null, dVar.f3524d.getHostAddress(), 23, AddressItem.Type.Search);
                                NetConnectFragment.this.homeActivity.runOnUiThread(new Runnable() { // from class: com.kvenjoy.kdraw.machine.connectFragment.d
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        this.f2722a.lambda$onServiceDiscovered$0(addressItem);
                                    }
                                });
                            }
                        } catch (JDOMException unused) {
                            return;
                        }
                    }
                    zVarB.close();
                } catch (IOException unused2) {
                    if (NetConnectFragment.access$108(NetConnectFragment.this) <= 2) {
                        onServiceDiscovered(dVar);
                    }
                } catch (IllegalArgumentException unused3) {
                }
            }
        }
    }

    public static /* synthetic */ int access$108(NetConnectFragment netConnectFragment) {
        int i5 = netConnectFragment.retryCount;
        netConnectFragment.retryCount = i5 + 1;
        return i5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clickConnect(View view) {
        String string = this.etAddress.getText().toString();
        String string2 = this.etPort.getText().toString();
        if (TextUtils.isEmpty(string) || TextUtils.isEmpty(string2)) {
            Toast.makeText(getContext(), R.string.input_net_address, 0).show();
        } else {
            connect(null, string, Integer.parseInt(this.etPort.getText().toString()));
        }
    }

    private void connect(String str, String str2, int i5) {
        this.name = str;
        this.address = str2;
        this.port = i5;
        connect(new NetConnection(this.homeActivity.getMachine(), str2, i5));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Element getChild(Element element, String str) {
        for (Element element2 : element.getChildren()) {
            if (element2.getName().equals(str)) {
                return element2;
            }
        }
        return null;
    }

    private String getRouteIp() {
        return Formatter.formatIpAddress(((WifiManager) StubApp.getOrigApplicationContext(this.homeActivity.getApplicationContext()).getSystemService("wifi")).getDhcpInfo().gateway);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$0(AdapterView adapterView, View view, int i5, long j5) {
        AddressItem addressItem = (AddressItem) this.addressAdapter.getItem(i5);
        connect(this.name, addressItem.getAddress(), addressItem.getPort());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$1(int i5, DialogInterface dialogInterface, int i6) {
        if (i6 == -1) {
            this.addressAdapter.removeItem(i5);
            save();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onCreateView$2(AdapterView adapterView, View view, int i5, long j5) {
        int i6 = 1;
        if (((AddressItem) this.addressAdapter.getItem(i5)).getType() == AddressItem.Type.History) {
            Utils.showChooseDialog(requireContext(), R.string.delete_reconfirm, new com.kvenjoy.kdraw.fileBrowser.c(i5, i6, this));
        }
        return true;
    }

    public static NetConnectFragment newInstance() {
        return new NetConnectFragment();
    }

    private void save() {
        HashSet hashSet = new HashSet();
        for (int i5 = 0; i5 < this.addressAdapter.getCount(); i5++) {
            AddressItem addressItem = (AddressItem) this.addressAdapter.getItem(i5);
            if (addressItem.getType() == AddressItem.Type.History) {
                hashSet.add(addressItem.getTitle());
            }
        }
        SharedPreferences.Editor editorEdit = this.preferences.edit();
        editorEdit.putStringSet("net_address", hashSet);
        editorEdit.apply();
    }

    @Override // com.kvenjoy.kdraw.machine.connectFragment.BasicConnectFragment
    public void onConnected() {
        super.onConnected();
        this.addressAdapter.addItem(new AddressItem(this.name, this.address, this.port, AddressItem.Type.History));
        save();
    }

    @Override // com.kvenjoy.kdraw.machine.connectFragment.BasicConnectFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        if (!this.isDestroyed) {
            f4.a aVar = (f4.a) this.ssdpClient;
            aVar.f3170e = 3;
            aVar.f3167b.shutdownNow();
            aVar.f3166a.shutdownNow();
            aVar.f3169d = f4.a.f3165i;
            aVar.f3168c = null;
            try {
                aVar.b(e4.b.a());
            } catch (IOException unused) {
            } catch (Throwable th) {
                aVar.f3171g.close();
                throw th;
            }
            aVar.f3171g.close();
            aVar.f3172h = null;
            aVar.f3170e = 2;
            NsdManager nsdManager = this.nsdManager;
            if (nsdManager != null) {
                try {
                    nsdManager.stopServiceDiscovery(this.nsdDiscoveryListener);
                } catch (Exception unused2) {
                }
                this.nsdManager = null;
            }
            this.tvSearching.setVisibility(8);
        }
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        boolean z5;
        String str;
        int i5;
        String str2;
        View viewInflate = layoutInflater.inflate(R.layout.fragment_net_connect, viewGroup, false);
        viewInflate.findViewById(R.id.btnConnect).setOnClickListener(new View.OnClickListener() { // from class: com.kvenjoy.kdraw.machine.connectFragment.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f2719a.clickConnect(view);
            }
        });
        this.tvSearching = (TextView) viewInflate.findViewById(R.id.tvSearching);
        EditText editText = (EditText) viewInflate.findViewById(R.id.etAddress);
        this.etAddress = editText;
        editText.setText(getRouteIp());
        EditText editText2 = (EditText) viewInflate.findViewById(R.id.etPort);
        this.etPort = editText2;
        editText2.setText(String.valueOf(23));
        ListView listView = (ListView) viewInflate.findViewById(R.id.lvAddress);
        AddressAdapter addressAdapter = new AddressAdapter(this.homeActivity);
        this.addressAdapter = addressAdapter;
        listView.setAdapter((ListAdapter) addressAdapter);
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.kvenjoy.kdraw.machine.connectFragment.b
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i6, long j5) {
                this.f2720a.lambda$onCreateView$0(adapterView, view, i6, j5);
            }
        });
        listView.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() { // from class: com.kvenjoy.kdraw.machine.connectFragment.c
            @Override // android.widget.AdapterView.OnItemLongClickListener
            public final boolean onItemLongClick(AdapterView adapterView, View view, int i6, long j5) {
                return this.f2721a.lambda$onCreateView$2(adapterView, view, i6, j5);
            }
        });
        SharedPreferences preferences = this.homeActivity.getPreferences(0);
        this.preferences = preferences;
        Set<String> stringSet = preferences.getStringSet("net_address", null);
        if (stringSet != null) {
            Iterator<String> it = stringSet.iterator();
            while (it.hasNext()) {
                String[] strArrSplit = it.next().split(":");
                if (strArrSplit.length == 2) {
                    String str3 = strArrSplit[0];
                    i5 = Integer.parseInt(strArrSplit[1]);
                    str = str3;
                } else if (strArrSplit.length == 3) {
                    str2 = strArrSplit[0];
                    str = strArrSplit[1];
                    i5 = Integer.parseInt(strArrSplit[2]);
                    this.addressAdapter.addItem(new AddressItem(str2, str, i5, AddressItem.Type.History));
                } else {
                    str = GcodePreprocessorUtils.EMPTY;
                    i5 = 23;
                }
                str2 = null;
                this.addressAdapter.addItem(new AddressItem(str2, str, i5, AddressItem.Type.History));
            }
        }
        this.ssdpClient = new f4.a();
        HashSet hashSet = new HashSet();
        j4.b bVar = new j4.b();
        e4.a aVar = this.ssdpClient;
        j4.c cVar = new j4.c();
        cVar.f3519b = new ArrayList(hashSet);
        cVar.f3520c = bVar;
        j4.a aVar2 = this.discoveryListener;
        f4.a aVar3 = (f4.a) aVar;
        if (p.f.b(1, aVar3.f3170e)) {
            aVar2.onFailed(new IllegalStateException("Another discovery is in progress. Stop the first discovery before starting a new one."));
        } else {
            aVar3.f3169d = aVar2;
            aVar3.f3170e = 1;
            ArrayList arrayList = new ArrayList();
            aVar3.f3168c = arrayList;
            arrayList.add(cVar);
            ConcurrentHashMap concurrentHashMap = aVar3.f;
            for (Map.Entry entry : concurrentHashMap.entrySet()) {
                long j5 = ((j4.d) entry.getValue()).f3525e.f3376d;
                if (j5 > 0 && new Date().getTime() <= j5) {
                    z5 = false;
                } else {
                    z5 = true;
                }
                if (z5) {
                    concurrentHashMap.remove(entry.getKey());
                } else {
                    aVar2.onServiceDiscovered((j4.d) entry.getValue());
                }
            }
            try {
                aVar3.f3171g = new MulticastSocket();
                aVar3.f3172h = d2.w.e();
                InetAddress inetAddressA = e4.b.a();
                ArrayList arrayList2 = aVar3.f3172h;
                if (arrayList2 != null && arrayList2.size() > 0) {
                    InetSocketAddress inetSocketAddress = new InetSocketAddress(inetAddressA, 65535);
                    Iterator it2 = aVar3.f3172h.iterator();
                    while (it2.hasNext()) {
                        aVar3.f3171g.joinGroup(inetSocketAddress, (NetworkInterface) it2.next());
                    }
                } else {
                    aVar3.f3171g.joinGroup(inetAddressA);
                }
            } catch (IOException e5) {
                aVar3.f3169d.onFailed(e5);
            }
            ScheduledExecutorService scheduledExecutorService = aVar3.f3166a;
            f4.b bVar2 = new f4.b(aVar3);
            cVar.f3520c.getClass();
            scheduledExecutorService.scheduleAtFixedRate(bVar2, 0L, j4.b.f3517a.longValue(), TimeUnit.MILLISECONDS);
            aVar3.f3167b.execute(new f4.c(aVar3, aVar2));
        }
        this.tvSearching.setVisibility(0);
        NsdManager nsdManager = (NsdManager) this.homeActivity.getSystemService("servicediscovery");
        this.nsdManager = nsdManager;
        nsdManager.discoverServices("_http._tcp", 1, this.nsdDiscoveryListener);
        return viewInflate;
    }
}
