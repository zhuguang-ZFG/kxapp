package k4;

import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;
import k4.p;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class t extends y {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final s f3688e = s.a("multipart/mixed");
    public static final s f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final byte[] f3689g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final byte[] f3690h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final byte[] f3691i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u4.g f3692a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s f3693b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<a> f3694c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f3695d = -1;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public final p f3696a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final y f3697b;

        public a(@Nullable p pVar, y yVar) {
            this.f3696a = pVar;
            this.f3697b = yVar;
        }

        public static a a(@Nullable p pVar, y yVar) {
            if (yVar == null) {
                throw new NullPointerException("body == null");
            }
            if (pVar != null && pVar.c(HttpHeaders.CONTENT_TYPE) != null) {
                throw new IllegalArgumentException("Unexpected header: Content-Type");
            }
            if (pVar == null || pVar.c(HttpHeaders.CONTENT_LENGTH) == null) {
                return new a(pVar, yVar);
            }
            throw new IllegalArgumentException("Unexpected header: Content-Length");
        }

        public static a b(String str, @Nullable String str2, y yVar) {
            if (str == null) {
                throw new NullPointerException("name == null");
            }
            StringBuilder sb = new StringBuilder("form-data; name=");
            t.a(sb, str);
            if (str2 != null) {
                sb.append("; filename=");
                t.a(sb, str2);
            }
            p.a aVar = new p.a();
            String string = sb.toString();
            p.a(HttpHeaders.CONTENT_DISPOSITION);
            aVar.a(HttpHeaders.CONTENT_DISPOSITION, string);
            return a(new p(aVar), yVar);
        }
    }

    static {
        s.a("multipart/alternative");
        s.a("multipart/digest");
        s.a("multipart/parallel");
        f = s.a("multipart/form-data");
        f3689g = new byte[]{58, 32};
        f3690h = new byte[]{13, 10};
        f3691i = new byte[]{45, 45};
    }

    public t(u4.g gVar, s sVar, ArrayList arrayList) {
        this.f3692a = gVar;
        this.f3693b = s.a(sVar + "; boundary=" + gVar.m());
        this.f3694c = l4.e.m(arrayList);
    }

    public static void a(StringBuilder sb, String str) {
        String str2;
        sb.append('\"');
        int length = str.length();
        for (int i5 = 0; i5 < length; i5++) {
            char cCharAt = str.charAt(i5);
            if (cCharAt == '\n') {
                str2 = "%0A";
            } else if (cCharAt == '\r') {
                str2 = "%0D";
            } else if (cCharAt != '\"') {
                sb.append(cCharAt);
            } else {
                str2 = "%22";
            }
            sb.append(str2);
        }
        sb.append('\"');
    }

    @Override // k4.y
    public final long contentLength() {
        long j5 = this.f3695d;
        if (j5 != -1) {
            return j5;
        }
        long jB = b(null, true);
        this.f3695d = jB;
        return jB;
    }

    @Override // k4.y
    public final s contentType() {
        return this.f3693b;
    }

    @Override // k4.y
    public final void writeTo(u4.e eVar) {
        b(eVar, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long b(@Nullable u4.e eVar, boolean z5) {
        u4.d dVar;
        u4.e dVar2;
        if (z5) {
            dVar2 = new u4.d();
            dVar = dVar2;
        } else {
            dVar = 0;
            dVar2 = eVar;
        }
        List<a> list = this.f3694c;
        int size = list.size();
        long j5 = 0;
        int i5 = 0;
        while (true) {
            u4.g gVar = this.f3692a;
            byte[] bArr = f3691i;
            byte[] bArr2 = f3690h;
            if (i5 >= size) {
                dVar2.write(bArr);
                dVar2.f(gVar);
                dVar2.write(bArr);
                dVar2.write(bArr2);
                if (!z5) {
                    return j5;
                }
                long j6 = j5 + dVar.f5137c;
                dVar.a();
                return j6;
            }
            a aVar = list.get(i5);
            p pVar = aVar.f3696a;
            dVar2.write(bArr);
            dVar2.f(gVar);
            dVar2.write(bArr2);
            if (pVar != null) {
                int length = pVar.f3666a.length / 2;
                for (int i6 = 0; i6 < length; i6++) {
                    dVar2.R(pVar.d(i6)).write(f3689g).R(pVar.g(i6)).write(bArr2);
                }
            }
            y yVar = aVar.f3697b;
            s sVarContentType = yVar.contentType();
            if (sVarContentType != null) {
                dVar2.R("Content-Type: ").R(sVarContentType.f3685a).write(bArr2);
            }
            long jContentLength = yVar.contentLength();
            if (jContentLength != -1) {
                dVar2.R("Content-Length: ").T(jContentLength).write(bArr2);
            } else if (z5) {
                dVar.a();
                return -1L;
            }
            dVar2.write(bArr2);
            if (z5) {
                j5 += jContentLength;
            } else {
                yVar.writeTo(dVar2);
            }
            dVar2.write(bArr2);
            i5++;
        }
    }
}
