package k4;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.annotation.Nullable;
import k4.p;
import k4.q;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f3757a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3758b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p f3759c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final y f3760d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map<Class<?>, Object> f3761e;

    @Nullable
    public volatile c f;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public q f3762a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f3763b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public p.a f3764c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        public y f3765d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Map<Class<?>, Object> f3766e;

        public a() {
            this.f3766e = Collections.emptyMap();
            this.f3763b = "GET";
            this.f3764c = new p.a();
        }

        public a(x xVar) {
            this.f3766e = Collections.emptyMap();
            this.f3762a = xVar.f3757a;
            this.f3763b = xVar.f3758b;
            this.f3765d = xVar.f3760d;
            Map<Class<?>, Object> map = xVar.f3761e;
            this.f3766e = map.isEmpty() ? Collections.emptyMap() : new LinkedHashMap(map);
            this.f3764c = xVar.f3759c.e();
        }

        public final x a() {
            if (this.f3762a != null) {
                return new x(this);
            }
            throw new IllegalStateException("url == null");
        }

        public final void c(String str) {
            this.f3764c.b(str);
        }

        public final void b(String str, @Nullable y yVar) {
            if (str == null) {
                throw new NullPointerException("method == null");
            }
            if (str.length() == 0) {
                throw new IllegalArgumentException("method.length() == 0");
            }
            if (yVar != null && !c.a.c0(str)) {
                throw new IllegalArgumentException(androidx.activity.b.l("method ", str, " must not have a request body."));
            }
            if (yVar == null) {
                if (str.equals("POST") || str.equals("PUT") || str.equals("PATCH") || str.equals("PROPPATCH") || str.equals("REPORT")) {
                    throw new IllegalArgumentException(androidx.activity.b.l("method ", str, " must have a request body."));
                }
            }
            this.f3763b = str;
            this.f3765d = yVar;
        }

        public final void d(String str) {
            StringBuilder sb;
            int i5;
            if (str == null) {
                throw new NullPointerException("url == null");
            }
            if (!str.regionMatches(true, 0, "ws:", 0, 3)) {
                if (str.regionMatches(true, 0, "wss:", 0, 4)) {
                    sb = new StringBuilder("https:");
                    i5 = 4;
                }
                q.a aVar = new q.a();
                aVar.b(null, str);
                this.f3762a = aVar.a();
            }
            sb = new StringBuilder("http:");
            i5 = 3;
            sb.append(str.substring(i5));
            str = sb.toString();
            q.a aVar2 = new q.a();
            aVar2.b(null, str);
            this.f3762a = aVar2.a();
        }
    }

    @Nullable
    public final String a(String str) {
        return this.f3759c.c(str);
    }

    public final String toString() {
        return "Request{method=" + this.f3758b + ", url=" + this.f3757a + ", tags=" + this.f3761e + '}';
    }

    public x(a aVar) {
        Map<Class<?>, Object> mapUnmodifiableMap;
        this.f3757a = aVar.f3762a;
        this.f3758b = aVar.f3763b;
        p.a aVar2 = aVar.f3764c;
        aVar2.getClass();
        this.f3759c = new p(aVar2);
        this.f3760d = aVar.f3765d;
        byte[] bArr = l4.e.f3821a;
        Map<Class<?>, Object> map = aVar.f3766e;
        if (map.isEmpty()) {
            mapUnmodifiableMap = Collections.emptyMap();
        } else {
            mapUnmodifiableMap = Collections.unmodifiableMap(new LinkedHashMap(map));
        }
        this.f3761e = mapUnmodifiableMap;
    }
}
