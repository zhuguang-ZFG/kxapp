package o4;

import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.logging.Logger;
import k4.a0;
import k4.n;
import k4.r;
import k4.x;
import k4.y;
import k4.z;
import n4.c;
import n4.c.a;
import n4.c.b;
import u4.p;
import u4.s;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class b implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f4150a;

    public b(boolean z5) {
        this.f4150a = z5;
    }

    @Override // k4.r
    public final z intercept(r.a aVar) throws Throwable {
        boolean z5;
        z.a aVar2;
        z.a aVarB;
        f fVar = (f) aVar;
        n4.c cVar = fVar.f4154c;
        if (cVar == null) {
            throw new IllegalStateException();
        }
        c cVar2 = cVar.f4011e;
        n nVar = cVar.f4009c;
        x xVar = fVar.f4156e;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            nVar.getClass();
            cVar2.a(xVar);
            boolean zC0 = c.a.c0(xVar.f3758b);
            z.a aVarB2 = null;
            n4.i iVar = cVar.f4007a;
            y yVar = xVar.f3760d;
            if (!zC0 || yVar == null) {
                iVar.c(cVar, true, false, null);
                z5 = false;
            } else {
                if ("100-continue".equalsIgnoreCase(xVar.a("Expect"))) {
                    try {
                        cVar2.f();
                        nVar.getClass();
                        aVarB = cVar.b(true);
                        z5 = true;
                    } catch (IOException e5) {
                        nVar.getClass();
                        cVar.c(e5);
                        throw e5;
                    }
                } else {
                    z5 = false;
                    aVarB = null;
                }
                if (aVarB != null) {
                    iVar.c(cVar, true, false, null);
                    if (!(cVar.a().f4034h != null)) {
                        cVar2.h().i();
                    }
                } else if (yVar.isDuplex()) {
                    try {
                        cVar2.f();
                        cVar.f = true;
                        long jContentLength = yVar.contentLength();
                        nVar.getClass();
                        c.a aVar3 = cVar.new a(cVar2.b(xVar, jContentLength), jContentLength);
                        Logger logger = p.f5157a;
                        yVar.writeTo(new u4.r(aVar3));
                    } catch (IOException e6) {
                        nVar.getClass();
                        cVar.c(e6);
                        throw e6;
                    }
                } else {
                    cVar.f = false;
                    long jContentLength2 = yVar.contentLength();
                    nVar.getClass();
                    c.a aVar4 = cVar.new a(cVar2.b(xVar, jContentLength2), jContentLength2);
                    Logger logger2 = p.f5157a;
                    u4.r rVar = new u4.r(aVar4);
                    yVar.writeTo(rVar);
                    rVar.close();
                }
                aVarB2 = aVarB;
            }
            if (yVar == null || !yVar.isDuplex()) {
                try {
                    cVar2.e();
                } catch (IOException e7) {
                    nVar.getClass();
                    cVar.c(e7);
                    throw e7;
                }
            }
            if (!z5) {
                nVar.getClass();
            }
            if (aVarB2 == null) {
                aVarB2 = cVar.b(false);
            }
            aVarB2.f3787a = xVar;
            aVarB2.f3791e = cVar.a().f;
            aVarB2.f3796k = jCurrentTimeMillis;
            aVarB2.f3797l = System.currentTimeMillis();
            z zVarA = aVarB2.a();
            int i5 = zVarA.f3777d;
            if (i5 == 100) {
                z.a aVarB3 = cVar.b(false);
                aVarB3.f3787a = xVar;
                aVarB3.f3791e = cVar.a().f;
                aVarB3.f3796k = jCurrentTimeMillis;
                aVarB3.f3797l = System.currentTimeMillis();
                zVarA = aVarB3.a();
                i5 = zVarA.f3777d;
            }
            nVar.getClass();
            if (this.f4150a && i5 == 101) {
                aVar2 = new z.a(zVarA);
                aVar2.f3792g = l4.e.f3824d;
            } else {
                aVar2 = new z.a(zVarA);
                try {
                    String strA = zVarA.a(HttpHeaders.CONTENT_TYPE);
                    long jD = cVar2.d(zVarA);
                    c.b bVar = cVar.new b(cVar2.c(zVarA), jD);
                    Logger logger3 = p.f5157a;
                    aVar2.f3792g = new g(strA, jD, new s(bVar));
                } catch (IOException e8) {
                    cVar.c(e8);
                    throw e8;
                }
            }
            z zVarA2 = aVar2.a();
            if (c4.a.CLOSE.equalsIgnoreCase(zVarA2.f3775a.a("Connection")) || c4.a.CLOSE.equalsIgnoreCase(zVarA2.a("Connection"))) {
                cVar2.h().i();
            }
            if (i5 == 204 || i5 == 205) {
                a0 a0Var = zVarA2.f3780h;
                if (a0Var.contentLength() > 0) {
                    throw new ProtocolException("HTTP " + i5 + " had non-zero Content-Length: " + a0Var.contentLength());
                }
            }
            return zVarA2;
        } catch (IOException e9) {
            nVar.getClass();
            cVar.c(e9);
            throw e9;
        }
    }
}
