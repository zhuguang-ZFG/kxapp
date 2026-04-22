package r4;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.ssl.SSLSocket;
import k4.v;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class d extends f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Method f4766c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Method f4767d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Method f4768e;
    public final Class<?> f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Class<?> f4769g;

    public static class a implements InvocationHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<String> f4770a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f4771b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f4772c;

        public a(ArrayList arrayList) {
            this.f4770a = arrayList;
        }

        @Override // java.lang.reflect.InvocationHandler
        public final Object invoke(Object obj, Method method, Object[] objArr) {
            String name = method.getName();
            Class<?> returnType = method.getReturnType();
            if (objArr == null) {
                objArr = l4.e.f3822b;
            }
            if (name.equals("supports") && Boolean.TYPE == returnType) {
                return Boolean.TRUE;
            }
            if (name.equals("unsupported") && Void.TYPE == returnType) {
                this.f4771b = true;
                return null;
            }
            boolean zEquals = name.equals("protocols");
            List<String> list = this.f4770a;
            if (zEquals && objArr.length == 0) {
                return list;
            }
            if ((name.equals("selectProtocol") || name.equals("select")) && String.class == returnType && objArr.length == 1) {
                Object obj2 = objArr[0];
                if (obj2 instanceof List) {
                    List list2 = (List) obj2;
                    int size = list2.size();
                    for (int i5 = 0; i5 < size; i5++) {
                        String str = (String) list2.get(i5);
                        if (list.contains(str)) {
                            this.f4772c = str;
                            return str;
                        }
                    }
                    String str2 = list.get(0);
                    this.f4772c = str2;
                    return str2;
                }
            }
            if ((!name.equals("protocolSelected") && !name.equals("selected")) || objArr.length != 1) {
                return method.invoke(this, objArr);
            }
            this.f4772c = (String) objArr[0];
            return null;
        }
    }

    public d(Method method, Method method2, Method method3, Class<?> cls, Class<?> cls2) {
        this.f4766c = method;
        this.f4767d = method2;
        this.f4768e = method3;
        this.f = cls;
        this.f4769g = cls2;
    }

    @Override // r4.f
    public final void a(SSLSocket sSLSocket) {
        try {
            this.f4768e.invoke(null, sSLSocket);
        } catch (IllegalAccessException | InvocationTargetException e5) {
            throw new AssertionError("failed to remove ALPN", e5);
        }
    }

    @Override // r4.f
    public final void g(SSLSocket sSLSocket, String str, List<v> list) {
        try {
            this.f4766c.invoke(null, sSLSocket, Proxy.newProxyInstance(f.class.getClassLoader(), new Class[]{this.f, this.f4769g}, new a(f.b(list))));
        } catch (IllegalAccessException | InvocationTargetException e5) {
            throw new AssertionError("failed to set ALPN", e5);
        }
    }

    @Override // r4.f
    @Nullable
    public final String j(SSLSocket sSLSocket) {
        try {
            a aVar = (a) Proxy.getInvocationHandler(this.f4767d.invoke(null, sSLSocket));
            boolean z5 = aVar.f4771b;
            if (!z5 && aVar.f4772c == null) {
                f.f4775a.m(4, "ALPN callback dropped: HTTP/2 is disabled. Is alpn-boot on the boot class path?", null);
                return null;
            }
            if (z5) {
                return null;
            }
            return aVar.f4772c;
        } catch (IllegalAccessException | InvocationTargetException e5) {
            throw new AssertionError("failed to get ALPN selected protocol", e5);
        }
    }
}
