package w2;

import java.net.InetAddress;
import java.util.Collection;
import t2.m;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class a implements Cloneable {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final a f5814r = new a(false, null, null, false, null, true, true, false, 50, true, null, null, -1, -1, -1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f5815a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m f5816c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final InetAddress f5817d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f5818e;
    public final String f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f5819g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f5820h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f5821i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f5822j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f5823k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Collection<String> f5824l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Collection<String> f5825m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f5826n;
    public final int o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f5827p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f5828q = true;

    public a(boolean z5, m mVar, InetAddress inetAddress, boolean z6, String str, boolean z7, boolean z8, boolean z9, int i5, boolean z10, Collection collection, Collection collection2, int i6, int i7, int i8) {
        this.f5815a = z5;
        this.f5816c = mVar;
        this.f5817d = inetAddress;
        this.f5818e = z6;
        this.f = str;
        this.f5819g = z7;
        this.f5820h = z8;
        this.f5821i = z9;
        this.f5822j = i5;
        this.f5823k = z10;
        this.f5824l = collection;
        this.f5825m = collection2;
        this.f5826n = i6;
        this.o = i7;
        this.f5827p = i8;
    }

    public final Object clone() {
        return (a) super.clone();
    }

    public final String toString() {
        return "[expectContinueEnabled=" + this.f5815a + ", proxy=" + this.f5816c + ", localAddress=" + this.f5817d + ", cookieSpec=" + this.f + ", redirectsEnabled=" + this.f5819g + ", relativeRedirectsAllowed=" + this.f5820h + ", maxRedirects=" + this.f5822j + ", circularRedirectsAllowed=" + this.f5821i + ", authenticationEnabled=" + this.f5823k + ", targetPreferredAuthSchemes=" + this.f5824l + ", proxyPreferredAuthSchemes=" + this.f5825m + ", connectionRequestTimeout=" + this.f5826n + ", connectTimeout=" + this.o + ", socketTimeout=" + this.f5827p + ", decompressionEnabled=" + this.f5828q + "]";
    }
}
