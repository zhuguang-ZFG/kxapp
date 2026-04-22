package k4;

import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import java.util.Objects;
import javax.annotation.Nullable;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import k4.q;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f3563a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m f3564b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SocketFactory f3565c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f3566d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List<v> f3567e;
    public final List<i> f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ProxySelector f3568g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public final Proxy f3569h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public final SSLSocketFactory f3570i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public final HostnameVerifier f3571j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public final f f3572k;

    public a(String str, int i5, m mVar, SocketFactory socketFactory, @Nullable SSLSocketFactory sSLSocketFactory, @Nullable HostnameVerifier hostnameVerifier, @Nullable f fVar, b bVar, @Nullable Proxy proxy, List<v> list, List<i> list2, ProxySelector proxySelector) {
        q.a aVar = new q.a();
        String str2 = "https";
        String str3 = sSLSocketFactory != null ? "https" : "http";
        if (str3.equalsIgnoreCase("http")) {
            str2 = "http";
        } else if (!str3.equalsIgnoreCase("https")) {
            throw new IllegalArgumentException("unexpected scheme: ".concat(str3));
        }
        aVar.f3676a = str2;
        if (str == null) {
            throw new NullPointerException("host == null");
        }
        String strB = l4.e.b(q.i(str, 0, str.length(), false));
        if (strB == null) {
            throw new IllegalArgumentException("unexpected host: ".concat(str));
        }
        aVar.f3679d = strB;
        if (i5 <= 0 || i5 > 65535) {
            throw new IllegalArgumentException(androidx.activity.b.i("unexpected port: ", i5));
        }
        aVar.f3680e = i5;
        this.f3563a = aVar.a();
        if (mVar == null) {
            throw new NullPointerException("dns == null");
        }
        this.f3564b = mVar;
        if (socketFactory == null) {
            throw new NullPointerException("socketFactory == null");
        }
        this.f3565c = socketFactory;
        if (bVar == null) {
            throw new NullPointerException("proxyAuthenticator == null");
        }
        this.f3566d = bVar;
        if (list == null) {
            throw new NullPointerException("protocols == null");
        }
        this.f3567e = l4.e.m(list);
        if (list2 == null) {
            throw new NullPointerException("connectionSpecs == null");
        }
        this.f = l4.e.m(list2);
        if (proxySelector == null) {
            throw new NullPointerException("proxySelector == null");
        }
        this.f3568g = proxySelector;
        this.f3569h = proxy;
        this.f3570i = sSLSocketFactory;
        this.f3571j = hostnameVerifier;
        this.f3572k = fVar;
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f3563a.equals(aVar.f3563a) && a(aVar)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f3572k) + ((Objects.hashCode(this.f3571j) + ((Objects.hashCode(this.f3570i) + ((Objects.hashCode(this.f3569h) + ((this.f3568g.hashCode() + ((this.f.hashCode() + ((this.f3567e.hashCode() + ((this.f3566d.hashCode() + ((this.f3564b.hashCode() + ((this.f3563a.hashCode() + 527) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final boolean a(a aVar) {
        return this.f3564b.equals(aVar.f3564b) && this.f3566d.equals(aVar.f3566d) && this.f3567e.equals(aVar.f3567e) && this.f.equals(aVar.f) && this.f3568g.equals(aVar.f3568g) && Objects.equals(this.f3569h, aVar.f3569h) && Objects.equals(this.f3570i, aVar.f3570i) && Objects.equals(this.f3571j, aVar.f3571j) && Objects.equals(this.f3572k, aVar.f3572k) && this.f3563a.f3673e == aVar.f3563a.f3673e;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Address{");
        q qVar = this.f3563a;
        sb.append(qVar.f3672d);
        sb.append(":");
        sb.append(qVar.f3673e);
        Object obj = this.f3569h;
        if (obj != null) {
            sb.append(", proxy=");
        } else {
            sb.append(", proxySelector=");
            obj = this.f3568g;
        }
        sb.append(obj);
        sb.append("}");
        return sb.toString();
    }
}
