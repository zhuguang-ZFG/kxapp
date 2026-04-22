package s3;

import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import com.kvenjoy.kdraw.svg.SVG;
import e3.b;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.InetAddress;
import java.util.Arrays;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import o3.m;
import p3.l;
import t2.k;
import t2.p;
import t2.r;
import v2.j;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class d implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c.a f4836a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final y3.e f4837b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d3.f f4838c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final t2.b f4839d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d3.b f4840e;
    public final y3.f f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final v2.b f4841g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final v2.b f4842h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final n3.f f4843i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final j f4844j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final c.a f4845k;

    public d(y3.e eVar, l lVar, y3.f fVar, m mVar, o3.j jVar) {
        c.a aVar = c.a.F;
        c.a aVar2 = c.a.L;
        c.a aVar3 = c.a.M;
        this.f4836a = new c.a(d.class);
        c.a.Z(mVar, "Target authentication strategy");
        c.a.Z(jVar, "Proxy authentication strategy");
        this.f4843i = new n3.f();
        this.f4845k = new c.a();
        this.f4837b = eVar;
        this.f4838c = lVar;
        this.f4839d = aVar;
        this.f4840e = aVar2;
        this.f = fVar;
        this.f4841g = mVar;
        this.f4842h = jVar;
        this.f4844j = aVar3;
    }

    public final boolean c(u2.e eVar, u2.e eVar2, e3.a aVar, r rVar, z2.a aVar2) {
        if (!aVar2.e().f5823k) {
            return false;
        }
        t2.m mVarC = aVar2.c();
        t2.m mVar = aVar.f3130a;
        if (mVarC == null) {
            mVarC = mVar;
        }
        if (mVarC.f4957d < 0) {
            mVarC = new t2.m(mVarC.f4955a, mVar.f4957d, mVarC.f4958e);
        }
        boolean zC = this.f4843i.c(mVarC, rVar, this.f4841g, eVar, aVar2);
        t2.m mVarE = aVar.e();
        if (mVarE == null) {
            mVarE = mVar;
        }
        boolean zC2 = this.f4843i.c(mVarE, rVar, this.f4842h, eVar2, aVar2);
        if (zC) {
            return this.f4843i.b(mVarC, rVar, this.f4841g, eVar, aVar2);
        }
        if (!zC2) {
            return false;
        }
        return this.f4843i.b(mVarE, rVar, this.f4842h, eVar2, aVar2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // s3.a
    public final c a(e3.a aVar, y2.i iVar, z2.a aVar2, y2.d dVar) throws t2.l, IOException {
        b bVar;
        int i5;
        b bVar2;
        c.a aVar3;
        w2.a aVar4;
        Object obj;
        p3.c cVar;
        r rVar;
        Object objD;
        b bVar3;
        u2.b bVar4;
        u2.b bVar5;
        k kVar;
        t2.j jVarE;
        y2.d dVar2 = dVar;
        u2.e eVar = (u2.e) aVar2.b(u2.e.class, "http.auth.target-scope");
        if (eVar == null) {
            eVar = new u2.e();
            aVar2.a(eVar, "http.auth.target-scope");
        }
        u2.e eVar2 = eVar;
        u2.e eVar3 = (u2.e) aVar2.b(u2.e.class, "http.auth.proxy-scope");
        if (eVar3 == null) {
            eVar3 = new u2.e();
            aVar2.a(eVar3, "http.auth.proxy-scope");
        }
        u2.e eVar4 = eVar3;
        if ((iVar instanceof k) && (jVarE = (kVar = (k) iVar).e()) != null && !jVarE.isRepeatable() && !(jVarE instanceof f)) {
            kVar.b(new f(jVarE));
        }
        Object objF = aVar2.f();
        d3.f fVar = this.f4838c;
        p3.k kVarH = fVar.h(aVar, objF);
        if (dVar2 != null) {
            if (dVar.d()) {
                kVarH.cancel();
                throw new e();
            }
            dVar2.f(kVarH);
        }
        w2.a aVarE = aVar2.e();
        try {
            int i6 = aVarE.f5826n;
            p3.c cVarA = kVarH.a(i6 > 0 ? i6 : 0L, TimeUnit.MILLISECONDS);
            aVar2.a(cVarA, "http.connection");
            boolean z5 = aVarE.f5818e;
            c.a aVar5 = this.f4836a;
            if (z5 && cVarA.isOpen()) {
                aVar5.getClass();
                if (cVarA.X()) {
                    cVarA.close();
                }
            }
            b bVar6 = new b(aVar5, fVar, cVarA);
            if (dVar2 != null) {
                try {
                    try {
                        dVar2.f(bVar6);
                    } catch (p3.d e5) {
                        InterruptedIOException interruptedIOException = new InterruptedIOException("Connection has been shut down");
                        interruptedIOException.initCause(e5);
                        throw interruptedIOException;
                    }
                } catch (IOException e6) {
                    e = e6;
                    bVar = bVar6;
                    bVar.a();
                    throw e;
                } catch (RuntimeException e7) {
                    e = e7;
                    bVar = bVar6;
                    bVar.a();
                    throw e;
                } catch (t2.l e8) {
                    e = e8;
                    bVar = bVar6;
                    bVar.a();
                    throw e;
                }
            }
            int i7 = 1;
            int i8 = 1;
            while (true) {
                if (i8 > i7 && !f.a(iVar)) {
                    throw new v2.g();
                }
                if (dVar2 != null && dVar.d()) {
                    throw new e();
                }
                if (cVarA.isOpen()) {
                    i5 = i8;
                    bVar2 = bVar6;
                    aVar3 = aVar5;
                    aVar4 = aVarE;
                    obj = objF;
                    cVar = cVarA;
                } else {
                    aVar.toString();
                    aVar5.getClass();
                    i5 = i8;
                    aVar3 = aVar5;
                    obj = objF;
                    cVar = cVarA;
                    bVar2 = bVar6;
                    aVar4 = aVarE;
                    try {
                        try {
                            b(eVar4, cVarA, aVar, iVar, aVar2);
                        } catch (i e9) {
                            rVar = e9.f4852a;
                            bVar = bVar2;
                        }
                    } catch (IOException e10) {
                        e = e10;
                        bVar = bVar2;
                        bVar.a();
                        throw e;
                    } catch (RuntimeException e11) {
                        e = e11;
                        bVar = bVar2;
                        bVar.a();
                        throw e;
                    } catch (t2.l e12) {
                        e = e12;
                        bVar = bVar2;
                        bVar.a();
                        throw e;
                    }
                }
                int i9 = aVar4.f5827p;
                if (i9 >= 0) {
                    cVar.i(i9);
                }
                if (dVar2 != null && dVar.d()) {
                    throw new e();
                }
                aVar3.getClass();
                boolean zF = iVar.F(HttpHeaders.AUTHORIZATION);
                n3.f fVar2 = this.f4843i;
                if (!zF) {
                    fVar2.a(iVar, eVar2, aVar2);
                }
                if (!iVar.F("Proxy-Authorization") && !aVar.c()) {
                    fVar2.a(iVar, eVar4, aVar2);
                }
                r rVarD = this.f4837b.d(iVar, cVar, aVar2);
                if (this.f4839d.f(rVarD, aVar2)) {
                    try {
                        bVar3 = bVar2;
                    } catch (IOException e13) {
                        e = e13;
                        bVar3 = bVar2;
                    } catch (RuntimeException e14) {
                        e = e14;
                        bVar3 = bVar2;
                    } catch (t2.l e15) {
                        e = e15;
                        bVar3 = bVar2;
                    }
                    try {
                        bVar3.d(((c.a) this.f4840e).G(rVarD), TimeUnit.MILLISECONDS);
                        bVar3.f4830e = true;
                    } catch (IOException e16) {
                        e = e16;
                        bVar = bVar3;
                        bVar.a();
                        throw e;
                    } catch (RuntimeException e17) {
                        e = e17;
                        bVar = bVar3;
                        bVar.a();
                        throw e;
                    } catch (t2.l e18) {
                        e = e18;
                        bVar = bVar3;
                        bVar.a();
                        throw e;
                    }
                } else {
                    bVar3 = bVar2;
                    bVar3.f4830e = false;
                }
                bVar = bVar3;
                try {
                    if (!c(eVar2, eVar4, aVar, rVarD, aVar2)) {
                        rVar = rVarD;
                        break;
                    }
                    t2.j jVarE2 = rVarD.e();
                    if (bVar.f4830e) {
                        c.a.w(jVarE2);
                    } else {
                        cVar.close();
                        if (eVar4.f5119a == 5 && (bVar5 = eVar4.f5120b) != null && bVar5.d()) {
                            eVar4.a();
                        }
                        if (eVar2.f5119a == 5 && (bVar4 = eVar2.f5120b) != null && bVar4.d()) {
                            eVar2.a();
                        }
                    }
                    p pVar = iVar.f6121d;
                    if (!pVar.F(HttpHeaders.AUTHORIZATION)) {
                        iVar.A(HttpHeaders.AUTHORIZATION);
                    }
                    if (!pVar.F("Proxy-Authorization")) {
                        iVar.A("Proxy-Authorization");
                    }
                    i8 = i5 + 1;
                    bVar6 = bVar;
                    cVarA = cVar;
                    aVarE = aVar4;
                    aVar5 = aVar3;
                    objF = obj;
                    i7 = 1;
                    dVar2 = dVar;
                } catch (IOException e19) {
                    e = e19;
                    bVar.a();
                    throw e;
                } catch (RuntimeException e20) {
                    e = e20;
                    bVar.a();
                    throw e;
                } catch (t2.l e21) {
                    e = e21;
                    bVar.a();
                    throw e;
                }
            }
            if (obj == null) {
                objD = this.f4844j.d(aVar2);
                aVar2.a(objD, "http.user-token");
            } else {
                objD = obj;
            }
            if (objD != null) {
                bVar.f = objD;
            }
            t2.j jVarE3 = rVar.e();
            if (jVarE3 != null && jVarE3.isStreaming()) {
                return new c(rVar, bVar);
            }
            bVar.b();
            return new c(rVar, null);
        } catch (InterruptedException e22) {
            Thread.currentThread().interrupt();
            throw new e("Request aborted", e22);
        } catch (ExecutionException e23) {
            e = e23;
            Throwable cause = e.getCause();
            if (cause != null) {
                e = cause;
            }
            throw new e("Request execution failed", e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:145:0x02f7 A[LOOP:0: B:3:0x0023->B:145:0x02f7, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02f6 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(u2.e eVar, p3.c cVar, e3.a aVar, p pVar, z2.a aVar2) throws t2.l, IOException {
        b.EnumC0040b enumC0040b;
        boolean z5;
        t2.m[] mVarArr;
        InetAddress inetAddress;
        int i5;
        boolean z6;
        t2.m mVar;
        w2.a aVar3;
        t2.m[] mVarArr2;
        t2.m[] mVarArr3;
        t2.m mVar2;
        w2.a aVar4;
        r rVar;
        t2.m[] mVarArr4;
        y3.e eVar2;
        w2.a aVar5;
        boolean z7;
        InetAddress inetAddress2;
        int iB;
        int iB2;
        w2.a aVarE = aVar2.e();
        t2.m mVar3 = aVar.f3130a;
        c.a.Z(mVar3, "Target host");
        InetAddress inetAddress3 = aVar.f3131c;
        b.EnumC0040b enumC0040b2 = b.EnumC0040b.PLAIN;
        b.a aVar6 = b.a.PLAIN;
        t2.m[] mVarArr5 = null;
        boolean z8 = false;
        boolean z9 = false;
        while (true) {
            e3.a aVar7 = z9 ? new e3.a(mVar3, inetAddress3, mVarArr5 != null ? Arrays.asList(mVarArr5) : null, z8, enumC0040b2, aVar6) : null;
            this.f4845k.getClass();
            b.a aVar8 = b.a.LAYERED;
            boolean z10 = aVar.f3134g;
            if (aVar7 == null || aVar7.b() < 1) {
                enumC0040b = enumC0040b2;
                z5 = z8;
                mVarArr = mVarArr5;
                inetAddress = inetAddress3;
                i5 = aVar.b() > 1 ? 2 : 1;
            } else {
                int iB3 = aVar.b();
                enumC0040b = enumC0040b2;
                boolean z11 = aVar7.f3134g;
                z5 = z8;
                t2.m mVar4 = aVar7.f3130a;
                if (iB3 <= 1) {
                    mVarArr = mVarArr5;
                    inetAddress = inetAddress3;
                    i5 = (aVar7.b() <= 1 && mVar3.equals(mVar4) && z10 == z11 && ((inetAddress2 = aVar.f3131c) == null || inetAddress2.equals(aVar7.f3131c))) ? 0 : -1;
                } else if (aVar7.b() > 1 && mVar3.equals(mVar4) && (iB = aVar.b()) >= (iB2 = aVar7.b())) {
                    int i6 = 0;
                    while (true) {
                        mVarArr = mVarArr5;
                        if (i6 < iB2 - 1) {
                            inetAddress = inetAddress3;
                            if (aVar.f(i6).equals(aVar7.f(i6))) {
                                i6++;
                                mVarArr5 = mVarArr;
                                inetAddress3 = inetAddress;
                            }
                        } else {
                            inetAddress = inetAddress3;
                            if (iB > iB2) {
                                i5 = 4;
                            } else if (!aVar7.c() || aVar.c()) {
                                b.a aVar9 = aVar7.f;
                                boolean z12 = aVar9 == aVar8;
                                b.a aVar10 = aVar.f;
                                if (z12) {
                                    if (!(aVar10 == aVar8)) {
                                    }
                                } else if (!aVar.c() || aVar7.c()) {
                                    if (aVar10 == aVar8) {
                                        if (!(aVar9 == aVar8)) {
                                            i5 = 5;
                                        }
                                    }
                                    if (z10 != z11) {
                                    }
                                } else {
                                    i5 = 3;
                                }
                            }
                        }
                    }
                } else {
                    mVarArr = mVarArr5;
                    inetAddress = inetAddress3;
                }
            }
            d3.f fVar = this.f4838c;
            int i7 = aVarE.o;
            switch (i5) {
                case SVG.Style.FONT_WEIGHT_LIGHTER /* -1 */:
                    throw new t2.l("Unable to establish route: planned = " + aVar + "; current = " + aVar7);
                case 0:
                    z6 = z9;
                    mVar = mVar3;
                    aVar3 = aVarE;
                    mVarArr2 = mVarArr;
                    fVar.d(cVar, aVar);
                    z8 = z5;
                    mVarArr5 = mVarArr2;
                    z9 = z6;
                    enumC0040b2 = enumC0040b;
                    if (i5 > 0) {
                        return;
                    }
                    inetAddress3 = inetAddress;
                    aVarE = aVar3;
                    mVar3 = mVar;
                    break;
                case 1:
                    boolean z13 = z9;
                    mVar = mVar3;
                    aVar3 = aVarE;
                    mVarArr3 = mVarArr;
                    if (i7 <= 0) {
                        i7 = 0;
                    }
                    fVar.e(cVar, aVar, i7, aVar2);
                    c.a.o("Already connected", !z13);
                    mVarArr5 = mVarArr3;
                    z8 = z10;
                    enumC0040b2 = enumC0040b;
                    z9 = true;
                    if (i5 > 0) {
                    }
                    break;
                case 2:
                    boolean z14 = z9;
                    mVar = mVar3;
                    aVar3 = aVarE;
                    if (i7 <= 0) {
                        i7 = 0;
                    }
                    fVar.e(cVar, aVar, i7, aVar2);
                    t2.m mVarE = aVar.e();
                    c.a.Z(mVarE, "Proxy host");
                    c.a.o("Already connected", !z14);
                    mVarArr3 = new t2.m[]{mVarE};
                    z10 = false;
                    mVarArr5 = mVarArr3;
                    z8 = z10;
                    enumC0040b2 = enumC0040b;
                    z9 = true;
                    if (i5 > 0) {
                    }
                    break;
                case 3:
                    w2.a aVarE2 = aVar2.e();
                    t2.m mVarE2 = aVar.e();
                    v3.f fVar2 = new v3.f(mVar3.a(), pVar.a());
                    y3.e eVar3 = this.f4837b;
                    eVar3.getClass();
                    y3.f fVar3 = this.f;
                    c.a.Z(fVar3, "HTTP processor");
                    aVar2.a(fVar2, "http.request");
                    fVar3.a(fVar2, aVar2);
                    while (true) {
                        r rVar2 = null;
                        while (true) {
                            c.a aVar11 = this.f4836a;
                            if (rVar2 != null) {
                                boolean z15 = z9;
                                mVar = mVar3;
                                aVar3 = aVarE;
                                t2.m[] mVarArr6 = mVarArr;
                                if (rVar2.S().b() > 299) {
                                    t2.j jVarE = rVar2.e();
                                    if (jVarE != null) {
                                        rVar2.b(new cz.msebera.android.httpclient.entity.c(jVarE));
                                    }
                                    cVar.close();
                                    throw new i("CONNECT refused by proxy: " + rVar2.S(), rVar2);
                                }
                                aVar11.getClass();
                                c.a.o("No tunnel unless connected", z15);
                                c.a.a0(mVarArr6, "No tunnel without proxy");
                                enumC0040b2 = b.EnumC0040b.TUNNELLED;
                                mVarArr5 = mVarArr6;
                                z9 = z15;
                                z8 = false;
                            } else {
                                if (!cVar.isOpen()) {
                                    int i8 = aVarE2.o;
                                    if (i8 <= 0) {
                                        i8 = 0;
                                    }
                                    fVar.e(cVar, aVar, i8, aVar2);
                                }
                                fVar2.A("Proxy-Authorization");
                                this.f4843i.a(fVar2, eVar, aVar2);
                                r rVarD = eVar3.d(fVar2, cVar, aVar2);
                                if (rVarD.S().b() < 200) {
                                    throw new t2.l("Unexpected response to CONNECT request: " + rVarD.S());
                                }
                                if (aVarE2.f5823k) {
                                    aVar4 = aVarE;
                                    mVarArr4 = mVarArr;
                                    aVar5 = aVarE2;
                                    z7 = z9;
                                    eVar2 = eVar3;
                                    mVar2 = mVar3;
                                    if (this.f4843i.c(mVarE2, rVarD, this.f4842h, eVar, aVar2) && this.f4843i.b(mVarE2, rVarD, this.f4842h, eVar, aVar2)) {
                                        if (this.f4839d.f(rVarD, aVar2)) {
                                            aVar11.getClass();
                                            c.a.w(rVarD.e());
                                        } else {
                                            cVar.close();
                                        }
                                        z9 = z7;
                                        eVar3 = eVar2;
                                        aVarE2 = aVar5;
                                        mVar3 = mVar2;
                                        mVarArr = mVarArr4;
                                        aVarE = aVar4;
                                    } else {
                                        rVar = rVarD;
                                    }
                                } else {
                                    mVar2 = mVar3;
                                    aVar4 = aVarE;
                                    rVar = rVarD;
                                    mVarArr4 = mVarArr;
                                    eVar2 = eVar3;
                                    aVar5 = aVarE2;
                                    z7 = z9;
                                }
                                rVar2 = rVar;
                                z9 = z7;
                                eVar3 = eVar2;
                                aVarE2 = aVar5;
                                mVar3 = mVar2;
                                mVarArr = mVarArr4;
                                aVarE = aVar4;
                            }
                            break;
                        }
                    }
                    break;
                case 4:
                    aVar7.b();
                    throw new t2.l("Proxy chains are not supported.");
                case 5:
                    fVar.b(cVar, aVar, aVar2);
                    c.a.o("No layered protocol unless connected", z9);
                    z6 = z9;
                    mVar = mVar3;
                    aVar3 = aVarE;
                    aVar6 = aVar8;
                    z8 = z10;
                    mVarArr2 = mVarArr;
                    mVarArr5 = mVarArr2;
                    z9 = z6;
                    enumC0040b2 = enumC0040b;
                    if (i5 > 0) {
                    }
                    break;
                default:
                    throw new IllegalStateException("Unknown step indicator " + i5 + " from RouteDirector.");
            }
        }
    }
}
