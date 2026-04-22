package r4;

import android.os.Build;
import android.util.Log;
import d2.w;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.security.NoSuchAlgorithmException;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;
import k4.v;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class b extends f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Class<?> f4754c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Method f4755d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Method f4756e;
    public final Method f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Method f4757g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C0066b f4758h;

    public static final class a extends w {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Object f4759b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Method f4760c;

        public a(Object obj, Method method) {
            this.f4759b = obj;
            this.f4760c = method;
        }

        @Override // d2.w
        public final List b(String str, List list) throws SSLPeerUnverifiedException {
            try {
                return (List) this.f4760c.invoke(this.f4759b, (X509Certificate[]) list.toArray(new X509Certificate[list.size()]), "RSA", str);
            } catch (IllegalAccessException e5) {
                throw new AssertionError(e5);
            } catch (InvocationTargetException e6) {
                SSLPeerUnverifiedException sSLPeerUnverifiedException = new SSLPeerUnverifiedException(e6.getMessage());
                sSLPeerUnverifiedException.initCause(e6);
                throw sSLPeerUnverifiedException;
            }
        }

        public final boolean equals(Object obj) {
            return obj instanceof a;
        }

        public final int hashCode() {
            return 0;
        }
    }

    /* JADX INFO: renamed from: r4.b$b, reason: collision with other inner class name */
    public static final class C0066b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Method f4761a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Method f4762b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Method f4763c;

        public C0066b(Method method, Method method2, Method method3) {
            this.f4761a = method;
            this.f4762b = method2;
            this.f4763c = method3;
        }
    }

    public static final class c implements t4.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final X509TrustManager f4764a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Method f4765b;

        public c(X509TrustManager x509TrustManager, Method method) {
            this.f4765b = method;
            this.f4764a = x509TrustManager;
        }

        @Override // t4.d
        public final X509Certificate a(X509Certificate x509Certificate) {
            try {
                TrustAnchor trustAnchor = (TrustAnchor) this.f4765b.invoke(this.f4764a, x509Certificate);
                if (trustAnchor != null) {
                    return trustAnchor.getTrustedCert();
                }
            } catch (IllegalAccessException e5) {
                throw new AssertionError("unable to get issues and signature", e5);
            } catch (InvocationTargetException unused) {
            }
            return null;
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f4764a.equals(cVar.f4764a) && this.f4765b.equals(cVar.f4765b);
        }

        public final int hashCode() {
            return (this.f4765b.hashCode() * 31) + this.f4764a.hashCode();
        }
    }

    @Override // r4.f
    public final w c(X509TrustManager x509TrustManager) {
        try {
            Class<?> cls = Class.forName("android.net.http.X509TrustManagerExtensions");
            return new a(cls.getConstructor(X509TrustManager.class).newInstance(x509TrustManager), cls.getMethod("checkServerTrusted", X509Certificate[].class, String.class, String.class));
        } catch (Exception unused) {
            return super.c(x509TrustManager);
        }
    }

    @Override // r4.f
    public void g(SSLSocket sSLSocket, String str, List<v> list) {
        if (this.f4754c.isInstance(sSLSocket)) {
            if (str != null) {
                try {
                    this.f4755d.invoke(sSLSocket, Boolean.TRUE);
                    this.f4756e.invoke(sSLSocket, str);
                } catch (IllegalAccessException | InvocationTargetException e5) {
                    throw new AssertionError(e5);
                }
            }
            this.f4757g.invoke(sSLSocket, f.e(list));
        }
    }

    @Override // r4.f
    public final void h(Socket socket, InetSocketAddress inetSocketAddress, int i5) throws IOException {
        try {
            socket.connect(inetSocketAddress, i5);
        } catch (AssertionError e5) {
            if (!l4.e.p(e5)) {
                throw e5;
            }
            throw new IOException(e5);
        } catch (ClassCastException e6) {
            if (Build.VERSION.SDK_INT != 26) {
                throw e6;
            }
            throw new IOException("Exception in connect", e6);
        }
    }

    @Override // r4.f
    public final SSLContext i() {
        boolean z5 = true;
        try {
            if (Build.VERSION.SDK_INT >= 22) {
                z5 = false;
            }
        } catch (NoClassDefFoundError unused) {
        }
        if (z5) {
            try {
                return SSLContext.getInstance("TLSv1.2");
            } catch (NoSuchAlgorithmException unused2) {
            }
        }
        try {
            return SSLContext.getInstance("TLS");
        } catch (NoSuchAlgorithmException e5) {
            throw new IllegalStateException("No TLS provider", e5);
        }
    }

    @Override // r4.f
    @Nullable
    public String j(SSLSocket sSLSocket) {
        if (!this.f4754c.isInstance(sSLSocket)) {
            return null;
        }
        try {
            byte[] bArr = (byte[]) this.f.invoke(sSLSocket, new Object[0]);
            if (bArr != null) {
                return new String(bArr, StandardCharsets.UTF_8);
            }
            return null;
        } catch (IllegalAccessException | InvocationTargetException e5) {
            throw new AssertionError(e5);
        }
    }

    @Override // r4.f
    public final boolean l(String str) {
        try {
            Class<?> cls = Class.forName("android.security.NetworkSecurityPolicy");
            return o(str, cls, cls.getMethod("getInstance", new Class[0]).invoke(null, new Object[0]));
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            return true;
        } catch (IllegalAccessException e5) {
            e = e5;
            throw new AssertionError("unable to determine cleartext support", e);
        } catch (IllegalArgumentException e6) {
            e = e6;
            throw new AssertionError("unable to determine cleartext support", e);
        } catch (InvocationTargetException e7) {
            e = e7;
            throw new AssertionError("unable to determine cleartext support", e);
        }
    }

    @Override // r4.f
    public final void m(int i5, String str, @Nullable Throwable th) {
        int iMin;
        int i6 = i5 != 5 ? 3 : 5;
        if (th != null) {
            str = str + '\n' + Log.getStackTraceString(th);
        }
        int length = str.length();
        int i7 = 0;
        while (i7 < length) {
            int iIndexOf = str.indexOf(10, i7);
            if (iIndexOf == -1) {
                iIndexOf = length;
            }
            while (true) {
                iMin = Math.min(iIndexOf, i7 + 4000);
                Log.println(i6, "OkHttp", str.substring(i7, iMin));
                if (iMin >= iIndexOf) {
                    break;
                } else {
                    i7 = iMin;
                }
            }
            i7 = iMin + 1;
        }
    }

    public static boolean o(String str, Class cls, Object obj) {
        try {
            try {
                return ((Boolean) cls.getMethod("isCleartextTrafficPermitted", String.class).invoke(obj, str)).booleanValue();
            } catch (NoSuchMethodException unused) {
                return ((Boolean) cls.getMethod("isCleartextTrafficPermitted", new Class[0]).invoke(obj, new Object[0])).booleanValue();
            }
        } catch (NoSuchMethodException unused2) {
            return true;
        }
    }

    @Override // r4.f
    @Nullable
    public final Object k() {
        C0066b c0066b = this.f4758h;
        Method method = c0066b.f4761a;
        if (method == null) {
            return null;
        }
        try {
            Object objInvoke = method.invoke(null, new Object[0]);
            c0066b.f4762b.invoke(objInvoke, "response.body().close()");
            return objInvoke;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // r4.f
    public final void n(Object obj, String str) {
        C0066b c0066b = this.f4758h;
        c0066b.getClass();
        boolean z5 = false;
        if (obj != null) {
            try {
                c0066b.f4763c.invoke(obj, new Object[0]);
                z5 = true;
            } catch (Exception unused) {
            }
        }
        if (z5) {
            return;
        }
        m(5, str, null);
    }

    public b(Class cls, Method method, Method method2, Method method3, Method method4) {
        Method method5;
        Method method6;
        Method method7;
        try {
            Class<?> cls2 = Class.forName("dalvik.system.CloseGuard");
            method5 = cls2.getMethod("get", new Class[0]);
            method7 = cls2.getMethod("open", String.class);
            method6 = cls2.getMethod("warnIfOpen", new Class[0]);
        } catch (Exception unused) {
            method5 = null;
            method6 = null;
            method7 = null;
        }
        this.f4758h = new C0066b(method5, method7, method6);
        this.f4754c = cls;
        this.f4755d = method;
        this.f4756e = method2;
        this.f = method3;
        this.f4757g = method4;
    }

    @Override // r4.f
    public final t4.d d(X509TrustManager x509TrustManager) {
        try {
            Method declaredMethod = x509TrustManager.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", X509Certificate.class);
            declaredMethod.setAccessible(true);
            return new c(x509TrustManager, declaredMethod);
        } catch (NoSuchMethodException unused) {
            return new t4.b(x509TrustManager.getAcceptedIssuers());
        }
    }
}
