package r4;

import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
import k4.v;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class e extends f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Method f4773c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Method f4774d;

    public e(Method method, Method method2) {
        this.f4773c = method;
        this.f4774d = method2;
    }

    @Override // r4.f
    public final void g(SSLSocket sSLSocket, String str, List<v> list) {
        try {
            SSLParameters sSLParameters = sSLSocket.getSSLParameters();
            ArrayList arrayListB = f.b(list);
            this.f4773c.invoke(sSLParameters, arrayListB.toArray(new String[arrayListB.size()]));
            sSLSocket.setSSLParameters(sSLParameters);
        } catch (IllegalAccessException | InvocationTargetException e5) {
            throw new AssertionError("failed to set SSL parameters", e5);
        }
    }

    @Override // r4.f
    @Nullable
    public final String j(SSLSocket sSLSocket) {
        try {
            String str = (String) this.f4774d.invoke(sSLSocket, new Object[0]);
            if (str != null) {
                if (!str.equals(GcodePreprocessorUtils.EMPTY)) {
                    return str;
                }
            }
            return null;
        } catch (IllegalAccessException e5) {
            throw new AssertionError("failed to get ALPN selected protocol", e5);
        } catch (InvocationTargetException e6) {
            if (e6.getCause() instanceof UnsupportedOperationException) {
                return null;
            }
            throw new AssertionError("failed to get ALPN selected protocol", e6);
        }
    }
}
