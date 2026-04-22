package e2;

import b2.u;
import b2.v;
import e2.o;
import java.io.EOFException;
import java.io.IOException;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class m<T> extends u<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b2.r<T> f3084a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b2.l<T> f3085b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b2.i f3086c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final h2.a<T> f3087d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final v f3088e;
    public u<T> f;

    public final class a {
    }

    public m(b2.r rVar, b2.l lVar, b2.i iVar, h2.a aVar) {
        new a();
        this.f3084a = rVar;
        this.f3085b = lVar;
        this.f3086c = iVar;
        this.f3087d = aVar;
        this.f3088e = null;
    }

    @Override // b2.u
    public final T a(i2.a aVar) {
        boolean z5;
        Object objC;
        h2.a<T> aVar2 = this.f3087d;
        b2.l<T> lVar = this.f3085b;
        if (lVar == null) {
            u<T> uVarG = this.f;
            if (uVarG == null) {
                uVarG = this.f3086c.g(this.f3088e, aVar2);
                this.f = uVarG;
            }
            return uVarG.a(aVar);
        }
        try {
            try {
                aVar.Y();
            } catch (EOFException e5) {
                e = e5;
                z5 = true;
            }
            try {
                o.A.getClass();
                objC = o.u.c(aVar);
            } catch (EOFException e6) {
                e = e6;
                z5 = false;
                if (!z5) {
                    throw new b2.s(e);
                }
                objC = b2.o.f1914a;
            }
            objC.getClass();
            if (objC instanceof b2.o) {
                return null;
            }
            Type type = aVar2.f3365b;
            return (T) lVar.a();
        } catch (i2.c e7) {
            throw new b2.s(e7);
        } catch (IOException e8) {
            throw new b2.n(e8);
        } catch (NumberFormatException e9) {
            throw new b2.s(e9);
        }
    }

    @Override // b2.u
    public final void b(i2.b bVar, T t) throws IOException {
        h2.a<T> aVar = this.f3087d;
        b2.r<T> rVar = this.f3084a;
        if (rVar == null) {
            u<T> uVarG = this.f;
            if (uVarG == null) {
                uVarG = this.f3086c.g(this.f3088e, aVar);
                this.f = uVarG;
            }
            uVarG.b(bVar, t);
            return;
        }
        if (t == null) {
            bVar.u();
            return;
        }
        Type type = aVar.f3365b;
        o.A.b(bVar, rVar.a());
    }
}
