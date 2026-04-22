package n4;

import java.io.IOException;
import java.net.Socket;
import java.util.ArrayList;
import java.util.NoSuchElementException;
import k4.b0;
import k4.n;
import n4.h;
import n4.i;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f4020a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k4.a f4021b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f4022c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k4.d f4023d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final n f4024e;
    public h.a f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final h f4025g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public e f4026h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f4027i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public b0 f4028j;

    public d(i iVar, f fVar, k4.a aVar, k4.d dVar, n nVar) {
        this.f4020a = iVar;
        this.f4022c = fVar;
        this.f4021b = aVar;
        this.f4023d = dVar;
        this.f4024e = nVar;
        this.f4025g = new h(aVar, fVar.f4048e, dVar, nVar);
    }

    public final e b(int i5, int i6, int i7, int i8, boolean z5, boolean z6) throws Throwable {
        while (true) {
            e eVarA = a(z5, i5, i6, i7, i8);
            synchronized (this.f4022c) {
                try {
                    if (eVarA.f4039m == 0) {
                        if (!(eVarA.f4034h != null)) {
                            return eVarA;
                        }
                    }
                    if (eVarA.g(z6)) {
                        return eVarA;
                    }
                    eVarA.i();
                } finally {
                }
            }
        }
    }

    public final void e() {
        synchronized (this.f4022c) {
            this.f4027i = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final e a(boolean z5, int i5, int i6, int i7, int i8) throws Throwable {
        e eVar;
        Socket socket;
        Socket socketG;
        e eVar2;
        b0 b0Var;
        boolean z6;
        boolean z7;
        ArrayList arrayList;
        synchronized (this.f4022c) {
            if (this.f4020a.d()) {
                throw new IOException("Canceled");
            }
            this.f4027i = false;
            i iVar = this.f4020a;
            eVar = iVar.f4067i;
            socket = null;
            socketG = (eVar == null || !eVar.f4037k) ? null : iVar.g();
            i iVar2 = this.f4020a;
            eVar2 = iVar2.f4067i;
            if (eVar2 != null) {
                eVar = null;
            } else {
                eVar2 = null;
            }
            if (eVar2 != null) {
                b0Var = null;
                z6 = false;
            } else if (this.f4022c.d(this.f4021b, iVar2, null, false)) {
                eVar2 = this.f4020a.f4067i;
                b0Var = null;
                z6 = true;
            } else {
                b0Var = this.f4028j;
                if (b0Var != null) {
                    this.f4028j = null;
                } else if (d()) {
                    b0Var = this.f4020a.f4067i.f4030c;
                }
                z6 = false;
            }
        }
        l4.e.e(socketG);
        if (eVar != null) {
            this.f4024e.getClass();
        }
        if (z6) {
            this.f4024e.getClass();
        }
        if (eVar2 != null) {
            return eVar2;
        }
        if (b0Var != null) {
            z7 = false;
        } else {
            h.a aVar = this.f;
            if (aVar != null) {
                if (!(aVar.f4059b < aVar.f4058a.size())) {
                }
            }
            this.f = this.f4025g.a();
            z7 = true;
        }
        synchronized (this.f4022c) {
            if (this.f4020a.d()) {
                throw new IOException("Canceled");
            }
            if (z7) {
                h.a aVar2 = this.f;
                aVar2.getClass();
                arrayList = new ArrayList(aVar2.f4058a);
                if (this.f4022c.d(this.f4021b, this.f4020a, arrayList, false)) {
                    eVar2 = this.f4020a.f4067i;
                    z6 = true;
                }
            } else {
                arrayList = null;
            }
            if (!z6) {
                if (b0Var == null) {
                    h.a aVar3 = this.f;
                    if (!(aVar3.f4059b < aVar3.f4058a.size())) {
                        throw new NoSuchElementException();
                    }
                    int i9 = aVar3.f4059b;
                    aVar3.f4059b = i9 + 1;
                    b0Var = aVar3.f4058a.get(i9);
                }
                eVar2 = new e(this.f4022c, b0Var);
                this.f4026h = eVar2;
            }
        }
        if (!z6) {
            eVar2.c(i5, i6, i7, i8, z5, this.f4024e);
            this.f4022c.f4048e.b(eVar2.f4030c);
            synchronized (this.f4022c) {
                this.f4026h = null;
                if (this.f4022c.d(this.f4021b, this.f4020a, arrayList, true)) {
                    eVar2.f4037k = true;
                    socket = eVar2.f4032e;
                    e eVar3 = this.f4020a.f4067i;
                    this.f4028j = b0Var;
                    eVar2 = eVar3;
                } else {
                    f fVar = this.f4022c;
                    if (!fVar.f) {
                        fVar.f = true;
                        f.f4043g.execute(fVar.f4046c);
                    }
                    fVar.f4047d.add(eVar2);
                    i iVar3 = this.f4020a;
                    if (iVar3.f4067i != null) {
                        throw new IllegalStateException();
                    }
                    iVar3.f4067i = eVar2;
                    eVar2.f4041p.add(new i.b(iVar3, iVar3.f));
                }
            }
            l4.e.e(socket);
        }
        this.f4024e.getClass();
        return eVar2;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x002e A[Catch: all -> 0x0051, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0008, B:8:0x000a, B:10:0x0010, B:11:0x0018, B:13:0x001a, B:15:0x001f, B:33:0x004f, B:20:0x002e, B:25:0x003f), top: B:38:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c() {
        synchronized (this.f4022c) {
            boolean z5 = true;
            if (this.f4028j != null) {
                return true;
            }
            if (d()) {
                this.f4028j = this.f4020a.f4067i.f4030c;
                return true;
            }
            h.a aVar = this.f;
            if (aVar == null) {
                h hVar = this.f4025g;
                if (!((hVar.f < hVar.f4055e.size()) || !hVar.f4057h.isEmpty())) {
                    z5 = false;
                }
            } else {
                if (!(aVar.f4059b < aVar.f4058a.size())) {
                }
            }
            return z5;
        }
    }

    public final boolean d() {
        e eVar = this.f4020a.f4067i;
        return eVar != null && eVar.f4038l == 0 && l4.e.r(eVar.f4030c.f3581a.f3563a, this.f4021b.f3563a);
    }
}
