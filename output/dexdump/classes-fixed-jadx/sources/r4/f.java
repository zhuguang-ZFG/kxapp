package r4;

import android.os.Build;
import d2.w;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.AccessControlException;
import java.security.NoSuchAlgorithmException;
import java.security.Security;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.Nullable;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import k4.u;
import k4.v;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f4775a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Logger f4776b;

    public void a(SSLSocket sSLSocket) {
    }

    public w c(X509TrustManager x509TrustManager) {
        return new t4.a(d(x509TrustManager));
    }

    public t4.d d(X509TrustManager x509TrustManager) {
        return new t4.b(x509TrustManager.getAcceptedIssuers());
    }

    public void f(SSLSocketFactory sSLSocketFactory) {
    }

    public void g(SSLSocket sSLSocket, @Nullable String str, List<v> list) {
    }

    public void h(Socket socket, InetSocketAddress inetSocketAddress, int i5) throws IOException {
        socket.connect(inetSocketAddress, i5);
    }

    public SSLContext i() {
        try {
            return SSLContext.getInstance("TLS");
        } catch (NoSuchAlgorithmException e5) {
            throw new IllegalStateException("No TLS provider", e5);
        }
    }

    @Nullable
    public String j(SSLSocket sSLSocket) {
        return null;
    }

    @Nullable
    public Object k() {
        if (f4776b.isLoggable(Level.FINE)) {
            return new Throwable("response.body().close()");
        }
        return null;
    }

    public boolean l(String str) {
        return true;
    }

    public void m(int i5, String str, @Nullable Throwable th) {
        f4776b.log(i5 == 5 ? Level.WARNING : Level.INFO, str, th);
    }

    public final String toString() {
        return getClass().getSimpleName();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0037  */
    static {
        String property;
        f eVar;
        int i5;
        f dVar = null;
        if (!"Dalvik".equals(System.getProperty("java.vm.name"))) {
            byte[] bArr = l4.e.f3821a;
            try {
                property = System.getProperty("okhttp.platform");
            } catch (AccessControlException unused) {
            }
            if (property == null) {
                property = null;
            }
            if (!("conscrypt".equals(property) ? true : "Conscrypt".equals(Security.getProviders()[0].getName())) || (eVar = c.o()) == null) {
                try {
                    eVar = new e(SSLParameters.class.getMethod("setApplicationProtocols", String[].class), SSLSocket.class.getMethod("getApplicationProtocol", new Class[0]));
                } catch (NoSuchMethodException unused2) {
                    eVar = null;
                }
                if (eVar == null) {
                    try {
                        Class<?> cls = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                        dVar = new d(cls.getMethod("put", SSLSocket.class, Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null)), cls.getMethod("get", SSLSocket.class), cls.getMethod("remove", SSLSocket.class), Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null), Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null));
                    } catch (ClassNotFoundException | NoSuchMethodException unused3) {
                    }
                    eVar = dVar != null ? dVar : new f();
                }
            }
        } else if ("Dalvik".equals(System.getProperty("java.vm.name"))) {
            try {
                try {
                    i5 = Build.VERSION.SDK_INT;
                } catch (NoClassDefFoundError unused4) {
                    i5 = 0;
                }
                if (i5 >= 29) {
                    Class.forName("com.android.org.conscrypt.SSLParametersImpl");
                    eVar = new a();
                }
            } catch (ReflectiveOperationException unused5) {
            }
            if (eVar == null) {
            }
        } else {
            eVar = null;
            if (eVar == null) {
                if ("Dalvik".equals(System.getProperty("java.vm.name"))) {
                    try {
                        Class.forName("com.android.org.conscrypt.SSLParametersImpl");
                        Class<?> cls2 = Class.forName("com.android.org.conscrypt.OpenSSLSocketImpl");
                        try {
                            dVar = new b(cls2, cls2.getDeclaredMethod("setUseSessionTickets", Boolean.TYPE), cls2.getMethod("setHostname", String.class), cls2.getMethod("getAlpnSelectedProtocol", new Class[0]), cls2.getMethod("setAlpnProtocols", byte[].class));
                        } catch (NoSuchMethodException unused6) {
                            throw new IllegalStateException("Expected Android API level 21+ but was " + Build.VERSION.SDK_INT);
                        }
                    } catch (ClassNotFoundException unused7) {
                    }
                }
                if (dVar == null) {
                    throw new NullPointerException("No platform found on Android");
                }
            }
        }
        f4775a = eVar;
        f4776b = Logger.getLogger(u.class.getName());
    }

    public static ArrayList b(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i5 = 0; i5 < size; i5++) {
            v vVar = (v) list.get(i5);
            if (vVar != v.HTTP_1_0) {
                arrayList.add(vVar.f3749a);
            }
        }
        return arrayList;
    }

    public static byte[] e(List<v> list) {
        u4.d dVar = new u4.d();
        int size = list.size();
        for (int i5 = 0; i5 < size; i5++) {
            v vVar = list.get(i5);
            if (vVar != v.HTTP_1_0) {
                dVar.A(vVar.f3749a.length());
                String str = vVar.f3749a;
                dVar.L(str, 0, str.length());
            }
        }
        return dVar.t();
    }

    public void n(Object obj, String str) {
        if (obj == null) {
            str = p.f.c(str, " To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);");
        }
        m(5, str, (Throwable) obj);
    }
}
