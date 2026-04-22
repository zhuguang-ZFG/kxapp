package v3;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class d implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t2.g f5324a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p f5325c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public t2.f f5326d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a4.b f5327e;
    public l2.a f;

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f5326d == null) {
            a();
        }
        return this.f5326d != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f5326d == null) {
            a();
        }
        t2.f fVar = this.f5326d;
        if (fVar == null) {
            throw new NoSuchElementException("No more header elements available");
        }
        this.f5326d = null;
        return fVar;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Remove not supported");
    }

    public d(t2.g gVar) {
        e eVar = e.f5328a;
        this.f5326d = null;
        this.f5327e = null;
        this.f = null;
        c.a.Z(gVar, "Header iterator");
        this.f5324a = gVar;
        this.f5325c = eVar;
    }

    public final void a() {
        c cVarA;
        loop0: while (true) {
            t2.g gVar = this.f5324a;
            if (!gVar.hasNext() && this.f == null) {
                return;
            }
            l2.a aVar = this.f;
            if (aVar == null || aVar.a()) {
                this.f = null;
                this.f5327e = null;
                while (true) {
                    if (!gVar.hasNext()) {
                        break;
                    }
                    t2.e eVarB = gVar.b();
                    if (eVarB instanceof t2.d) {
                        t2.d dVar = (t2.d) eVarB;
                        a4.b bVarA = dVar.a();
                        this.f5327e = bVarA;
                        l2.a aVar2 = new l2.a(0, bVarA.f69c);
                        this.f = aVar2;
                        aVar2.b(dVar.c());
                        break;
                    }
                    String value = eVarB.getValue();
                    if (value != null) {
                        a4.b bVar = new a4.b(value.length());
                        this.f5327e = bVar;
                        bVar.c(value);
                        this.f = new l2.a(0, this.f5327e.f69c);
                        break;
                    }
                }
            }
            if (this.f != null) {
                while (!this.f.a()) {
                    cVarA = this.f5325c.a(this.f5327e, this.f);
                    if (cVarA.f5321a.length() != 0 || cVarA.f5322c != null) {
                        break loop0;
                    }
                }
                if (this.f.a()) {
                    this.f = null;
                    this.f5327e = null;
                }
            }
        }
        this.f5326d = cVarA;
    }
}
