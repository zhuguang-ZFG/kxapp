package k4;

import java.net.Proxy;
import java.net.ProxySelector;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import javax.annotation.Nullable;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import k4.n;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class u implements Cloneable {
    public static final List<v> B = l4.e.n(v.HTTP_2, v.HTTP_1_1);
    public static final List<i> C = l4.e.n(i.f3625e, i.f);
    public final int A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f3698a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final Proxy f3699c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<v> f3700d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List<i> f3701e;
    public final List<r> f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List<r> f3702g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final n.b f3703h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ProxySelector f3704i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final k f3705j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final SocketFactory f3706k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final SSLSocketFactory f3707l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final d2.w f3708m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final HostnameVerifier f3709n;
    public final f o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final k4.b f3710p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final k4.b f3711q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final androidx.appcompat.app.u f3712r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final m f3713s;
    public final boolean t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final boolean f3714u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final boolean f3715v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f3716w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int f3717x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f3718y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final int f3719z;

    public class a extends l4.a {
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public l f3720a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public Proxy f3721b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final List<v> f3722c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final List<i> f3723d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final ArrayList f3724e;
        public final ArrayList f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final n.b f3725g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final ProxySelector f3726h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public k f3727i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final SocketFactory f3728j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        @Nullable
        public final SSLSocketFactory f3729k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        @Nullable
        public final d2.w f3730l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public HostnameVerifier f3731m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public final f f3732n;
        public final k4.b o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public final k4.b f3733p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final androidx.appcompat.app.u f3734q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public final m f3735r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public boolean f3736s;
        public boolean t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public boolean f3737u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public final int f3738v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public int f3739w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public int f3740x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public int f3741y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public final int f3742z;

        public b() {
            this.f3724e = new ArrayList();
            this.f = new ArrayList();
            this.f3720a = new l();
            this.f3722c = u.B;
            this.f3723d = u.C;
            this.f3725g = new com.kvenjoy.kdraw.w(7, n.f3661a);
            ProxySelector proxySelector = ProxySelector.getDefault();
            this.f3726h = proxySelector;
            if (proxySelector == null) {
                this.f3726h = new s4.a();
            }
            this.f3727i = k.f3654a;
            this.f3728j = SocketFactory.getDefault();
            this.f3731m = t4.c.f5015a;
            this.f3732n = f.f3605c;
            androidx.activity.b bVar = k4.b.f3580a;
            this.o = bVar;
            this.f3733p = bVar;
            this.f3734q = new androidx.appcompat.app.u(2);
            this.f3735r = m.f3660b;
            this.f3736s = true;
            this.t = true;
            this.f3737u = true;
            this.f3738v = 0;
            this.f3739w = 10000;
            this.f3740x = 10000;
            this.f3741y = 10000;
            this.f3742z = 0;
        }

        public b(u uVar) {
            ArrayList arrayList = new ArrayList();
            this.f3724e = arrayList;
            ArrayList arrayList2 = new ArrayList();
            this.f = arrayList2;
            this.f3720a = uVar.f3698a;
            this.f3721b = uVar.f3699c;
            this.f3722c = uVar.f3700d;
            this.f3723d = uVar.f3701e;
            arrayList.addAll(uVar.f);
            arrayList2.addAll(uVar.f3702g);
            this.f3725g = uVar.f3703h;
            this.f3726h = uVar.f3704i;
            this.f3727i = uVar.f3705j;
            this.f3728j = uVar.f3706k;
            this.f3729k = uVar.f3707l;
            this.f3730l = uVar.f3708m;
            this.f3731m = uVar.f3709n;
            this.f3732n = uVar.o;
            this.o = uVar.f3710p;
            this.f3733p = uVar.f3711q;
            this.f3734q = uVar.f3712r;
            this.f3735r = uVar.f3713s;
            this.f3736s = uVar.t;
            this.t = uVar.f3714u;
            this.f3737u = uVar.f3715v;
            this.f3738v = uVar.f3716w;
            this.f3739w = uVar.f3717x;
            this.f3740x = uVar.f3718y;
            this.f3741y = uVar.f3719z;
            this.f3742z = uVar.A;
        }
    }

    static {
        l4.a.f3817a = new a();
    }

    public u() {
        this(new b());
    }

    public u(b bVar) {
        boolean z5;
        d2.w wVarC;
        this.f3698a = bVar.f3720a;
        this.f3699c = bVar.f3721b;
        this.f3700d = bVar.f3722c;
        List<i> list = bVar.f3723d;
        this.f3701e = list;
        this.f = l4.e.m(bVar.f3724e);
        this.f3702g = l4.e.m(bVar.f);
        this.f3703h = bVar.f3725g;
        this.f3704i = bVar.f3726h;
        this.f3705j = bVar.f3727i;
        this.f3706k = bVar.f3728j;
        Iterator<i> it = list.iterator();
        loop0: while (true) {
            while (it.hasNext()) {
                z5 = z5 || it.next().f3626a;
            }
        }
        SSLSocketFactory sSLSocketFactory = bVar.f3729k;
        if (sSLSocketFactory == null && z5) {
            try {
                TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
                trustManagerFactory.init((KeyStore) null);
                TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
                if (trustManagers.length == 1) {
                    TrustManager trustManager = trustManagers[0];
                    if (trustManager instanceof X509TrustManager) {
                        X509TrustManager x509TrustManager = (X509TrustManager) trustManager;
                        try {
                            r4.f fVar = r4.f.f4775a;
                            SSLContext sSLContextI = fVar.i();
                            sSLContextI.init(null, new TrustManager[]{x509TrustManager}, null);
                            this.f3707l = sSLContextI.getSocketFactory();
                            wVarC = fVar.c(x509TrustManager);
                        } catch (GeneralSecurityException e5) {
                            throw new AssertionError("No System TLS", e5);
                        }
                    }
                }
                throw new IllegalStateException("Unexpected default trust managers:" + Arrays.toString(trustManagers));
            } catch (GeneralSecurityException e6) {
                throw new AssertionError("No System TLS", e6);
            }
        }
        this.f3707l = sSLSocketFactory;
        wVarC = bVar.f3730l;
        this.f3708m = wVarC;
        SSLSocketFactory sSLSocketFactory2 = this.f3707l;
        if (sSLSocketFactory2 != null) {
            r4.f.f4775a.f(sSLSocketFactory2);
        }
        this.f3709n = bVar.f3731m;
        f fVar2 = bVar.f3732n;
        this.o = Objects.equals(fVar2.f3607b, wVarC) ? fVar2 : new f(fVar2.f3606a, wVarC);
        this.f3710p = bVar.o;
        this.f3711q = bVar.f3733p;
        this.f3712r = bVar.f3734q;
        this.f3713s = bVar.f3735r;
        this.t = bVar.f3736s;
        this.f3714u = bVar.t;
        this.f3715v = bVar.f3737u;
        this.f3716w = bVar.f3738v;
        this.f3717x = bVar.f3739w;
        this.f3718y = bVar.f3740x;
        this.f3719z = bVar.f3741y;
        this.A = bVar.f3742z;
        if (this.f.contains(null)) {
            throw new IllegalStateException("Null interceptor: " + this.f);
        }
        if (this.f3702g.contains(null)) {
            throw new IllegalStateException("Null network interceptor: " + this.f3702g);
        }
    }
}
