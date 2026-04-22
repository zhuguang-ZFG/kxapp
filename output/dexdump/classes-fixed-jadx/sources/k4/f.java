package k4;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import javax.annotation.Nullable;
import javax.net.ssl.SSLPeerUnverifiedException;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f f3605c = new f(new LinkedHashSet(new ArrayList()), null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set<a> f3606a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final d2.w f3607b;

    public static final class a {
        public final boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            ((a) obj).getClass();
            throw null;
        }

        public final int hashCode() {
            throw null;
        }

        public final String toString() {
            throw null;
        }
    }

    public f(Set<a> set, @Nullable d2.w wVar) {
        this.f3606a = set;
        this.f3607b = wVar;
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (Objects.equals(this.f3607b, fVar.f3607b) && this.f3606a.equals(fVar.f3606a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f3606a.hashCode() + (Objects.hashCode(this.f3607b) * 31);
    }

    public static String b(X509Certificate x509Certificate) {
        if (!(x509Certificate instanceof X509Certificate)) {
            throw new IllegalArgumentException("Certificate pinning requires X509 certificates");
        }
        StringBuilder sb = new StringBuilder("sha256/");
        try {
            sb.append(u4.g.g(MessageDigest.getInstance("SHA-256").digest(u4.g.g(x509Certificate.getPublicKey().getEncoded()).f5140a)).a());
            return sb.toString();
        } catch (NoSuchAlgorithmException e5) {
            throw new AssertionError(e5);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(String str, List<Certificate> list) throws SSLPeerUnverifiedException {
        List listEmptyList = Collections.emptyList();
        Iterator<a> it = this.f3606a.iterator();
        if (!it.hasNext()) {
            if (listEmptyList.isEmpty()) {
                return;
            }
            d2.w wVar = this.f3607b;
            if (wVar != 0) {
                list = wVar.b(str, list);
            }
            int size = list.size();
            for (int i5 = 0; i5 < size; i5++) {
                if (listEmptyList.size() > 0) {
                    ((a) listEmptyList.get(0)).getClass();
                    throw null;
                }
            }
            StringBuilder sb = new StringBuilder("Certificate pinning failure!\n  Peer certificate chain:");
            int size2 = list.size();
            for (int i6 = 0; i6 < size2; i6++) {
                X509Certificate x509Certificate = (X509Certificate) list.get(i6);
                sb.append("\n    ");
                sb.append(b(x509Certificate));
                sb.append(": ");
                sb.append(x509Certificate.getSubjectDN().getName());
            }
            sb.append("\n  Pinned certificates for ");
            sb.append(str);
            sb.append(":");
            int size3 = listEmptyList.size();
            for (int i7 = 0; i7 < size3; i7++) {
                a aVar = (a) listEmptyList.get(i7);
                sb.append("\n    ");
                sb.append(aVar);
            }
            throw new SSLPeerUnverifiedException(sb.toString());
        }
        it.next().getClass();
        throw null;
    }
}
