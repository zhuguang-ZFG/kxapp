package k4;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import javax.annotation.Nullable;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final i f3625e;
    public static final i f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f3626a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f3627b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final String[] f3628c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final String[] f3629d;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f3630a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public String[] f3631b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public String[] f3632c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f3633d;

        public a(i iVar) {
            this.f3630a = iVar.f3626a;
            this.f3631b = iVar.f3628c;
            this.f3632c = iVar.f3629d;
            this.f3633d = iVar.f3627b;
        }

        public a(boolean z5) {
            this.f3630a = z5;
        }

        public final void a(String... strArr) {
            if (!this.f3630a) {
                throw new IllegalStateException("no cipher suites for cleartext connections");
            }
            if (strArr.length == 0) {
                throw new IllegalArgumentException("At least one cipher suite is required");
            }
            this.f3631b = (String[]) strArr.clone();
        }

        public final void b(h... hVarArr) {
            if (!this.f3630a) {
                throw new IllegalStateException("no cipher suites for cleartext connections");
            }
            String[] strArr = new String[hVarArr.length];
            for (int i5 = 0; i5 < hVarArr.length; i5++) {
                strArr[i5] = hVarArr[i5].f3624a;
            }
            a(strArr);
        }

        public final void c(String... strArr) {
            if (!this.f3630a) {
                throw new IllegalStateException("no TLS versions for cleartext connections");
            }
            if (strArr.length == 0) {
                throw new IllegalArgumentException("At least one TLS version is required");
            }
            this.f3632c = (String[]) strArr.clone();
        }

        public final void d(c0... c0VarArr) {
            if (!this.f3630a) {
                throw new IllegalStateException("no TLS versions for cleartext connections");
            }
            String[] strArr = new String[c0VarArr.length];
            for (int i5 = 0; i5 < c0VarArr.length; i5++) {
                strArr[i5] = c0VarArr[i5].f3604a;
            }
            c(strArr);
        }
    }

    public i(a aVar) {
        this.f3626a = aVar.f3630a;
        this.f3628c = aVar.f3631b;
        this.f3629d = aVar.f3632c;
        this.f3627b = aVar.f3633d;
    }

    public final boolean a(SSLSocket sSLSocket) {
        if (!this.f3626a) {
            return false;
        }
        String[] strArr = this.f3629d;
        if (strArr != null && !l4.e.q(l4.e.f3829j, strArr, sSLSocket.getEnabledProtocols())) {
            return false;
        }
        String[] strArr2 = this.f3628c;
        return strArr2 == null || l4.e.q(h.f3608b, strArr2, sSLSocket.getEnabledCipherSuites());
    }

    public final boolean equals(@Nullable Object obj) {
        if (!(obj instanceof i)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        i iVar = (i) obj;
        boolean z5 = iVar.f3626a;
        boolean z6 = this.f3626a;
        if (z6 != z5) {
            return false;
        }
        return !z6 || (Arrays.equals(this.f3628c, iVar.f3628c) && Arrays.equals(this.f3629d, iVar.f3629d) && this.f3627b == iVar.f3627b);
    }

    public final int hashCode() {
        if (this.f3626a) {
            return ((((527 + Arrays.hashCode(this.f3628c)) * 31) + Arrays.hashCode(this.f3629d)) * 31) + (!this.f3627b ? 1 : 0);
        }
        return 17;
    }

    static {
        h hVar = h.f3621q;
        h hVar2 = h.f3622r;
        h hVar3 = h.f3623s;
        h hVar4 = h.f3616k;
        h hVar5 = h.f3618m;
        h hVar6 = h.f3617l;
        h hVar7 = h.f3619n;
        h hVar8 = h.f3620p;
        h hVar9 = h.o;
        h[] hVarArr = {hVar, hVar2, hVar3, hVar4, hVar5, hVar6, hVar7, hVar8, hVar9};
        h[] hVarArr2 = {hVar, hVar2, hVar3, hVar4, hVar5, hVar6, hVar7, hVar8, hVar9, h.f3614i, h.f3615j, h.f3612g, h.f3613h, h.f3611e, h.f, h.f3610d};
        a aVar = new a(true);
        aVar.b(hVarArr);
        c0 c0Var = c0.TLS_1_3;
        c0 c0Var2 = c0.TLS_1_2;
        aVar.d(c0Var, c0Var2);
        aVar.f3633d = true;
        new i(aVar);
        a aVar2 = new a(true);
        aVar2.b(hVarArr2);
        aVar2.d(c0Var, c0Var2);
        aVar2.f3633d = true;
        f3625e = new i(aVar2);
        a aVar3 = new a(true);
        aVar3.b(hVarArr2);
        aVar3.d(c0Var, c0Var2, c0.TLS_1_1, c0.TLS_1_0);
        aVar3.f3633d = true;
        new i(aVar3);
        f = new i(new a(false));
    }

    public final String toString() {
        List listUnmodifiableList;
        if (!this.f3626a) {
            return "ConnectionSpec()";
        }
        StringBuilder sb = new StringBuilder("ConnectionSpec(cipherSuites=");
        List listUnmodifiableList2 = null;
        String[] strArr = this.f3628c;
        if (strArr != null) {
            ArrayList arrayList = new ArrayList(strArr.length);
            for (String str : strArr) {
                arrayList.add(h.a(str));
            }
            listUnmodifiableList = Collections.unmodifiableList(arrayList);
        } else {
            listUnmodifiableList = null;
        }
        sb.append(Objects.toString(listUnmodifiableList, "[all enabled]"));
        sb.append(", tlsVersions=");
        String[] strArr2 = this.f3629d;
        if (strArr2 != null) {
            ArrayList arrayList2 = new ArrayList(strArr2.length);
            for (String str2 : strArr2) {
                arrayList2.add(c0.a(str2));
            }
            listUnmodifiableList2 = Collections.unmodifiableList(arrayList2);
        }
        sb.append(Objects.toString(listUnmodifiableList2, "[all enabled]"));
        sb.append(", supportsTlsExtensions=");
        sb.append(this.f3627b);
        sb.append(")");
        return sb.toString();
    }
}
