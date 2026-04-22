package n3;

import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import java.io.IOException;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Formatter;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.StringTokenizer;
import java.util.concurrent.ConcurrentHashMap;
import t2.p;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class d extends m {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final char[] f3943j = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f3944e;
    public String f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f3945g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f3946h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f3947i;

    public d(Charset charset) {
        super(charset);
        this.f3944e = false;
    }

    public static String i(byte[] bArr) {
        int length = bArr.length;
        char[] cArr = new char[length * 2];
        for (int i5 = 0; i5 < length; i5++) {
            byte b6 = bArr[i5];
            int i6 = i5 * 2;
            char[] cArr2 = f3943j;
            cArr[i6] = cArr2[(b6 & 240) >> 4];
            cArr[i6 + 1] = cArr2[b6 & 15];
        }
        return new String(cArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02e8  */
    @Override // n3.a, u2.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final t2.e a(u2.i iVar, p pVar) throws u2.f {
        String str;
        String str2;
        byte b6;
        String str3;
        StringBuilder sb;
        char c6;
        ArrayList arrayList;
        String str4;
        int i5;
        String str5;
        c.a.Z(iVar, "Credentials");
        if (h("realm") == null) {
            throw new u2.f("missing realm in challenge");
        }
        if (h("nonce") == null) {
            throw new u2.f("missing nonce in challenge");
        }
        HashMap map = this.f4001c;
        map.put("methodname", pVar.u().c());
        map.put("uri", pVar.u().b());
        if (h("charset") == null) {
            String strName = (String) pVar.k().getParameter("http.auth.credential-charset");
            if (strName == null) {
                Charset charset = this.f4002d;
                if (charset == null) {
                    charset = t2.c.f4953b;
                }
                strName = charset.name();
            }
            map.put("charset", strName);
        }
        String strH = h("uri");
        String strH2 = h("realm");
        String strH3 = h("nonce");
        String strH4 = h("opaque");
        String strH5 = h("methodname");
        String strH6 = h("algorithm");
        if (strH6 == null) {
            strH6 = "MD5";
        }
        HashSet hashSet = new HashSet(8);
        String strH7 = h("qop");
        if (strH7 != null) {
            str2 = "qop";
            str = "uri";
            for (StringTokenizer stringTokenizer = new StringTokenizer(strH7, ","); stringTokenizer.hasMoreTokens(); stringTokenizer = stringTokenizer) {
                hashSet.add(stringTokenizer.nextToken().trim().toLowerCase(Locale.ROOT));
            }
            b6 = ((pVar instanceof t2.k) && hashSet.contains("auth-int")) ? (byte) 1 : hashSet.contains("auth") ? (byte) 2 : (byte) -1;
        } else {
            str = "uri";
            str2 = "qop";
            b6 = 0;
        }
        if (b6 == -1) {
            throw new u2.f(androidx.activity.b.k("None of the qop methods is supported: ", strH7));
        }
        String strH8 = h("charset");
        if (strH8 == null) {
            strH8 = "ISO-8859-1";
        }
        String str6 = strH6.equalsIgnoreCase("MD5-sess") ? "MD5" : strH6;
        try {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance(str6);
                String name = iVar.b().getName();
                String strA = iVar.a();
                if (strH3.equals(this.f)) {
                    this.f3945g++;
                } else {
                    this.f3945g = 1L;
                    this.f3946h = null;
                    this.f = strH3;
                }
                StringBuilder sb2 = new StringBuilder(256);
                Formatter formatter = new Formatter(sb2, Locale.US);
                byte b7 = b6;
                formatter.format("%08x", Long.valueOf(this.f3945g));
                formatter.close();
                String string = sb2.toString();
                if (this.f3946h == null) {
                    byte[] bArr = new byte[8];
                    new SecureRandom().nextBytes(bArr);
                    this.f3946h = i(bArr);
                }
                this.f3947i = null;
                if (strH6.equalsIgnoreCase("MD5-sess")) {
                    sb2.setLength(0);
                    sb2.append(name);
                    sb2.append(':');
                    sb2.append(strH2);
                    sb2.append(':');
                    sb2.append(strA);
                    String strI = i(messageDigest.digest(c.a.D(sb2.toString(), strH8)));
                    sb2.setLength(0);
                    sb2.append(strI);
                    sb2.append(':');
                    sb2.append(strH3);
                    sb2.append(':');
                    strA = this.f3946h;
                } else {
                    sb2.setLength(0);
                    sb2.append(name);
                    sb2.append(':');
                    sb2.append(strH2);
                    sb2.append(':');
                }
                sb2.append(strA);
                String strI2 = i(messageDigest.digest(c.a.D(sb2.toString(), strH8)));
                byte b8 = b7;
                if (b8 == 2) {
                    sb = new StringBuilder();
                    sb.append(strH5);
                    sb.append(':');
                    str3 = strH;
                } else {
                    if (b8 == 1) {
                        t2.j jVarE = pVar instanceof t2.k ? ((t2.k) pVar).e() : null;
                        if (jVarE != null && !jVarE.isRepeatable()) {
                            if (!hashSet.contains("auth")) {
                                throw new u2.f("Qop auth-int cannot be used with a non-repeatable entity");
                            }
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append(strH5);
                            sb3.append(':');
                            str3 = strH;
                            sb3.append(str3);
                            this.f3947i = sb3.toString();
                            b8 = 2;
                            String strI3 = i(messageDigest.digest(c.a.D(this.f3947i, strH8)));
                            if (b8 == 0) {
                            }
                            sb2.append(c6);
                            sb2.append(strI3);
                            String string2 = sb2.toString();
                            c.a.Z(string2, "Input");
                            String strI4 = i(messageDigest.digest(string2.getBytes(t2.c.f4953b)));
                            a4.b bVar = new a4.b(128);
                            int i6 = this.f3941a;
                            bVar.c(i6 != 0 && i6 == 2 ? "Proxy-Authorization" : HttpHeaders.AUTHORIZATION);
                            bVar.c(": Digest ");
                            arrayList = new ArrayList(20);
                            arrayList.add(new v3.j("username", name));
                            arrayList.add(new v3.j("realm", strH2));
                            arrayList.add(new v3.j("nonce", strH3));
                            arrayList.add(new v3.j(str, str3));
                            arrayList.add(new v3.j("response", strI4));
                            if (b8 != 0) {
                            }
                            arrayList.add(new v3.j("algorithm", strH6));
                            if (strH4 != null) {
                            }
                            while (i5 < arrayList.size()) {
                            }
                            return new v3.n(bVar);
                        }
                        str3 = strH;
                        g gVar = new g(messageDigest);
                        if (jVarE != null) {
                            try {
                                jVarE.writeTo(gVar);
                            } catch (IOException e5) {
                                throw new u2.f("I/O error reading entity content", e5);
                            }
                        }
                        gVar.close();
                        sb = new StringBuilder();
                        sb.append(strH5);
                        sb.append(':');
                        sb.append(str3);
                        sb.append(':');
                        sb.append(i(gVar.f3951d));
                        this.f3947i = sb.toString();
                        String strI32 = i(messageDigest.digest(c.a.D(this.f3947i, strH8)));
                        if (b8 == 0) {
                            sb2.setLength(0);
                            sb2.append(strI2);
                            c6 = ':';
                            sb2.append(':');
                            sb2.append(strH3);
                        } else {
                            sb2.setLength(0);
                            sb2.append(strI2);
                            sb2.append(':');
                            sb2.append(strH3);
                            sb2.append(':');
                            sb2.append(string);
                            sb2.append(':');
                            sb2.append(this.f3946h);
                            sb2.append(':');
                            sb2.append(b8 == 1 ? "auth-int" : "auth");
                            c6 = ':';
                        }
                        sb2.append(c6);
                        sb2.append(strI32);
                        String string22 = sb2.toString();
                        c.a.Z(string22, "Input");
                        String strI42 = i(messageDigest.digest(string22.getBytes(t2.c.f4953b)));
                        a4.b bVar2 = new a4.b(128);
                        int i62 = this.f3941a;
                        bVar2.c(i62 != 0 && i62 == 2 ? "Proxy-Authorization" : HttpHeaders.AUTHORIZATION);
                        bVar2.c(": Digest ");
                        arrayList = new ArrayList(20);
                        arrayList.add(new v3.j("username", name));
                        arrayList.add(new v3.j("realm", strH2));
                        arrayList.add(new v3.j("nonce", strH3));
                        arrayList.add(new v3.j(str, str3));
                        arrayList.add(new v3.j("response", strI42));
                        if (b8 != 0) {
                            if (b8 == 1) {
                                str4 = str2;
                                str5 = "auth-int";
                            } else {
                                str5 = "auth";
                                str4 = str2;
                            }
                            arrayList.add(new v3.j(str4, str5));
                            arrayList.add(new v3.j("nc", string));
                            arrayList.add(new v3.j("cnonce", this.f3946h));
                        } else {
                            str4 = str2;
                        }
                        arrayList.add(new v3.j("algorithm", strH6));
                        if (strH4 != null) {
                            arrayList.add(new v3.j("opaque", strH4));
                        }
                        for (i5 = 0; i5 < arrayList.size(); i5++) {
                            v3.j jVar = (v3.j) arrayList.get(i5);
                            if (i5 > 0) {
                                bVar2.c(", ");
                            }
                            String str7 = jVar.f5345a;
                            v.a.f(bVar2, jVar, !("nc".equals(str7) || str4.equals(str7) || "algorithm".equals(str7)));
                        }
                        return new v3.n(bVar2);
                    }
                    str3 = strH;
                    sb = new StringBuilder();
                    sb.append(strH5);
                    sb.append(':');
                }
                sb.append(str3);
                this.f3947i = sb.toString();
                String strI322 = i(messageDigest.digest(c.a.D(this.f3947i, strH8)));
                if (b8 == 0) {
                }
                sb2.append(c6);
                sb2.append(strI322);
                String string222 = sb2.toString();
                c.a.Z(string222, "Input");
                String strI422 = i(messageDigest.digest(string222.getBytes(t2.c.f4953b)));
                a4.b bVar22 = new a4.b(128);
                int i622 = this.f3941a;
                bVar22.c(i622 != 0 && i622 == 2 ? "Proxy-Authorization" : HttpHeaders.AUTHORIZATION);
                bVar22.c(": Digest ");
                arrayList = new ArrayList(20);
                arrayList.add(new v3.j("username", name));
                arrayList.add(new v3.j("realm", strH2));
                arrayList.add(new v3.j("nonce", strH3));
                arrayList.add(new v3.j(str, str3));
                arrayList.add(new v3.j("response", strI422));
                if (b8 != 0) {
                }
                arrayList.add(new v3.j("algorithm", strH6));
                if (strH4 != null) {
                }
                while (i5 < arrayList.size()) {
                }
                return new v3.n(bVar22);
            } catch (Exception unused) {
                throw new n("Unsupported algorithm in HTTP Digest authentication: " + str6);
            }
        } catch (n unused2) {
            throw new u2.f("Unsuppported digest algorithm: ".concat(str6));
        }
    }

    @Override // u2.b
    public final boolean d() {
        return false;
    }

    @Override // u2.b
    public final boolean e() {
        if ("true".equalsIgnoreCase(h("stale"))) {
            return false;
        }
        return this.f3944e;
    }

    @Override // u2.b
    public final String f() {
        return "digest";
    }

    @Override // n3.a
    public final String toString() {
        return "DIGEST [complete=" + this.f3944e + ", nonce=" + this.f + ", nc=" + this.f3945g + "]";
    }

    @Override // n3.a, u2.b
    public final void b(t2.e eVar) throws u2.k {
        super.b(eVar);
        this.f3944e = true;
        if (!this.f4001c.isEmpty()) {
        } else {
            throw new u2.k("Authentication challenge is empty");
        }
    }

    @Override // n3.a, u2.h
    @Deprecated
    public final v3.n a(u2.i iVar, p pVar) {
        new ConcurrentHashMap();
        return (v3.n) a(iVar, pVar);
    }
}
