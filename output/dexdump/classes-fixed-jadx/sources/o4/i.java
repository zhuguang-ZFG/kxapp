package o4;

import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import k4.b0;
import k4.q;
import k4.r;
import k4.u;
import k4.x;
import k4.y;
import k4.z;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class i implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f4164a;

    public i(u uVar) {
        this.f4164a = uVar;
    }

    public static int b(z zVar, int i5) {
        String strA = zVar.a("Retry-After");
        if (strA == null) {
            return i5;
        }
        if (strA.matches("\\d+")) {
            return Integer.valueOf(strA).intValue();
        }
        return Integer.MAX_VALUE;
    }

    public final boolean a(IOException iOException, n4.i iVar, boolean z5, x xVar) {
        boolean z6;
        if (!this.f4164a.f3715v) {
            return false;
        }
        if (z5) {
            y yVar = xVar.f3760d;
            if ((yVar != null && yVar.isOneShot()) || (iOException instanceof FileNotFoundException)) {
                return false;
            }
        }
        if (!(!(iOException instanceof ProtocolException) && (!(iOException instanceof InterruptedIOException) ? ((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException) : !((iOException instanceof SocketTimeoutException) && !z5)))) {
            return false;
        }
        n4.d dVar = iVar.f4066h;
        synchronized (dVar.f4022c) {
            z6 = dVar.f4027i;
        }
        return z6 && iVar.f4066h.c();
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x0128, code lost:
    
        if (b(r11, 0) > 0) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0154, code lost:
    
        if (b(r11, Integer.MAX_VALUE) != 0) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0156, code lost:
    
        r10 = r3;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01a6 A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x01f7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x016e  */
    /* JADX WARN: Type inference failed for: r18v0 */
    /* JADX WARN: Type inference failed for: r18v1, types: [javax.net.ssl.SSLSocketFactory] */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r18v3 */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1, types: [javax.net.ssl.HostnameVerifier] */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r19v3 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r20v0 */
    /* JADX WARN: Type inference failed for: r20v1, types: [k4.f] */
    /* JADX WARN: Type inference failed for: r20v2 */
    /* JADX WARN: Type inference failed for: r2v1, types: [o4.f] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.io.IOException, n4.d] */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r6v10, types: [o4.i] */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v6, types: [o4.i] */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8, types: [o4.i] */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r9v0, types: [n4.i] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // k4.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final z intercept(r.a aVar) throws Throwable {
        boolean zEquals;
        ?? r20;
        ?? r19;
        ?? r18;
        int i5;
        ?? r6;
        x xVarA;
        boolean z5;
        String strA;
        q.a aVar2;
        k4.b bVar;
        x xVar = ((f) aVar).f4156e;
        ?? r22 = (f) aVar;
        ?? r9 = r22.f4153b;
        ?? r3 = 0;
        x xVar2 = xVar;
        z zVar = null;
        int i6 = 0;
        while (true) {
            x xVar3 = r9.f4065g;
            if (xVar3 == null) {
                r9.f4065g = xVar2;
                n4.f fVar = r9.f4061b;
                q qVar = xVar2.f3757a;
                zEquals = qVar.f3669a.equals("https");
                u uVar = r9.f4060a;
                if (zEquals) {
                    ?? r182 = r3;
                    ?? r192 = r182;
                    r20 = r192;
                    r18 = r182;
                    r19 = r192;
                } else {
                    r18 = uVar.f3707l;
                    r19 = uVar.f3709n;
                    r20 = uVar.o;
                }
                i5 = i6;
                r9.f4066h = new n4.d(r9, fVar, new k4.a(qVar.f3672d, qVar.f3673e, uVar.f3713s, uVar.f3706k, r18, r19, r20, uVar.f3710p, uVar.f3699c, uVar.f3700d, uVar.f3701e, uVar.f3704i), r9.f4062c, r9.f4063d);
            } else if (l4.e.r(xVar3.f3757a, xVar2.f3757a) && r9.f4066h.c()) {
                i5 = i6;
            } else {
                if (r9.f4068j != null) {
                    throw new IllegalStateException();
                }
                if (r9.f4066h != null) {
                    r9.e(r3, true);
                    r9.f4066h = r3;
                }
                r9.f4065g = xVar2;
                n4.f fVar2 = r9.f4061b;
                q qVar2 = xVar2.f3757a;
                zEquals = qVar2.f3669a.equals("https");
                u uVar2 = r9.f4060a;
                if (zEquals) {
                }
                i5 = i6;
                r9.f4066h = new n4.d(r9, fVar2, new k4.a(qVar2.f3672d, qVar2.f3673e, uVar2.f3713s, uVar2.f3706k, r18, r19, r20, uVar2.f3710p, uVar2.f3699c, uVar2.f3700d, uVar2.f3701e, uVar2.f3704i), r9.f4062c, r9.f4063d);
            }
            if (r9.d()) {
                throw new IOException("Canceled");
            }
            Object obj = null;
            try {
                try {
                    z zVarB = r22.b(xVar2, r9, null);
                    if (zVar != null) {
                        z.a aVar3 = new z.a(zVarB);
                        z.a aVar4 = new z.a(zVar);
                        aVar4.f3792g = null;
                        z zVarA = aVar4.a();
                        if (zVarA.f3780h != null) {
                            throw new IllegalArgumentException("priorResponse.body != null");
                        }
                        aVar3.f3795j = zVarA;
                        zVarB = aVar3.a();
                    }
                    zVar = zVarB;
                    l4.a.f3817a.getClass();
                    n4.c cVar = zVar.f3786n;
                    b0 b0Var = cVar != null ? cVar.a().f4030c : null;
                    x xVar4 = zVar.f3775a;
                    String str = xVar4.f3758b;
                    r6 = this;
                    u uVar3 = r6.f4164a;
                    int i7 = zVar.f3777d;
                    if (i7 != 307 && i7 != 308) {
                        if (i7 != 401) {
                            z zVar2 = zVar.f3783k;
                            if (i7 != 503) {
                                if (i7 != 407) {
                                    if (i7 != 408) {
                                        switch (i7) {
                                        }
                                        xVar2 = xVarA;
                                        if (xVar2 != null) {
                                        }
                                    } else if (uVar3.f3715v) {
                                        y yVar = xVar4.f3760d;
                                        if (yVar == null) {
                                            if (zVar2 != null) {
                                                if (zVar2.f3777d != 408) {
                                                }
                                            }
                                        } else if (!yVar.isOneShot()) {
                                        }
                                    }
                                    xVarA = null;
                                    xVar2 = xVarA;
                                    if (xVar2 != null) {
                                    }
                                } else {
                                    if ((b0Var != null ? b0Var.f3582b : uVar3.f3699c).type() != Proxy.Type.HTTP) {
                                        throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                                    }
                                    bVar = uVar3.f3710p;
                                }
                            } else if (zVar2 != null) {
                                if (zVar2.f3777d != 503) {
                                }
                                xVarA = null;
                                xVar2 = xVarA;
                                if (xVar2 != null) {
                                }
                            }
                        } else {
                            bVar = uVar3.f3711q;
                        }
                        bVar.getClass();
                        xVarA = null;
                        xVar2 = xVarA;
                        if (xVar2 != null) {
                        }
                    } else if (str.equals("GET") || str.equals("HEAD")) {
                        if (uVar3.f3714u && (strA = zVar.a(HttpHeaders.LOCATION)) != null) {
                            q qVar3 = xVar4.f3757a;
                            qVar3.getClass();
                            try {
                                aVar2 = new q.a();
                                aVar2.b(qVar3, strA);
                            } catch (IllegalArgumentException unused) {
                                aVar2 = null;
                            }
                            q qVarA = aVar2 != null ? aVar2.a() : null;
                            if (qVarA == null) {
                                xVarA = null;
                                xVar2 = xVarA;
                                if (xVar2 != null) {
                                    if (cVar != null && cVar.f) {
                                        if (r9.f4072n) {
                                            throw new IllegalStateException();
                                        }
                                        r9.f4072n = true;
                                        r9.f4064e.l();
                                    }
                                    return zVar;
                                }
                                y yVar2 = xVar2.f3760d;
                                if (yVar2 != null && yVar2.isOneShot()) {
                                    return zVar;
                                }
                                l4.e.d(zVar.f3780h);
                                synchronized (r9.f4061b) {
                                    z5 = r9.f4068j != null;
                                }
                                if (z5) {
                                    cVar.f4011e.cancel();
                                    cVar.f4007a.c(cVar, true, true, null);
                                    obj = null;
                                } else {
                                    obj = null;
                                }
                                i6 = i5 + 1;
                                if (i6 > 20) {
                                    throw new ProtocolException(androidx.activity.b.i("Too many follow-up requests: ", i6));
                                }
                            } else {
                                if (qVarA.f3669a.equals(xVar4.f3757a.f3669a) || uVar3.t) {
                                    x.a aVar5 = new x.a(xVar4);
                                    if (c.a.c0(str)) {
                                        boolean zEquals2 = str.equals("PROPFIND");
                                        if (!str.equals("PROPFIND")) {
                                            aVar5.b("GET", null);
                                        } else {
                                            aVar5.b(str, zEquals2 ? xVar4.f3760d : null);
                                        }
                                        if (!zEquals2) {
                                            aVar5.c("Transfer-Encoding");
                                            aVar5.c(HttpHeaders.CONTENT_LENGTH);
                                            aVar5.c(HttpHeaders.CONTENT_TYPE);
                                        }
                                    }
                                    if (!l4.e.r(xVar4.f3757a, qVarA)) {
                                        aVar5.c(HttpHeaders.AUTHORIZATION);
                                    }
                                    aVar5.f3762a = qVarA;
                                    xVarA = aVar5.a();
                                }
                                xVar2 = xVarA;
                                if (xVar2 != null) {
                                }
                            }
                        }
                    }
                } catch (n4.g e5) {
                    ?? r62 = this;
                    boolean zA = r62.a(e5.f4050c, r9, false, xVar2);
                    r6 = r62;
                    if (!zA) {
                        throw e5.f4049a;
                    }
                    r9.b();
                    i6 = i5;
                    r3 = obj;
                }
            } catch (IOException e6) {
                ?? r63 = this;
                try {
                    if (!r63.a(e6, r9, !(e6 instanceof q4.a), xVar2)) {
                        throw e6;
                    }
                    r6 = r63;
                    r9.b();
                    i6 = i5;
                    r3 = obj;
                } catch (Throwable th) {
                    th = th;
                    r9.b();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                r9.b();
                throw th;
            }
            r3 = obj;
        }
    }
}
