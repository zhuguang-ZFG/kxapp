package d2;

import java.io.IOException;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class n implements b2.v, Cloneable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final n f2920g = new n();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f2921a = -1.0d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2922c = 136;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f2923d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List<b2.a> f2924e = Collections.emptyList();
    public final List<b2.a> f = Collections.emptyList();

    /* JADX INFO: Add missing generic type declarations: [T] */
    public class a<T> extends b2.u<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public b2.u<T> f2925a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f2926b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f2927c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ b2.i f2928d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ h2.a f2929e;

        public a(boolean z5, boolean z6, b2.i iVar, h2.a aVar) {
            this.f2926b = z5;
            this.f2927c = z6;
            this.f2928d = iVar;
            this.f2929e = aVar;
        }

        @Override // b2.u
        public final T a(i2.a aVar) throws IOException {
            if (this.f2926b) {
                aVar.d0();
                return null;
            }
            b2.u<T> uVarG = this.f2925a;
            if (uVarG == null) {
                uVarG = this.f2928d.g(n.this, this.f2929e);
                this.f2925a = uVarG;
            }
            return uVarG.a(aVar);
        }

        @Override // b2.u
        public final void b(i2.b bVar, T t) throws IOException {
            if (this.f2927c) {
                bVar.u();
                return;
            }
            b2.u<T> uVarG = this.f2925a;
            if (uVarG == null) {
                uVarG = this.f2928d.g(n.this, this.f2929e);
                this.f2925a = uVarG;
            }
            uVarG.b(bVar, t);
        }
    }

    public final boolean c(Class<?> cls, boolean z5) {
        Iterator<b2.a> it = (z5 ? this.f2924e : this.f).iterator();
        while (it.hasNext()) {
            if (it.next().a()) {
                return true;
            }
        }
        return false;
    }

    public final Object clone() {
        try {
            return (n) super.clone();
        } catch (CloneNotSupportedException e5) {
            throw new AssertionError(e5);
        }
    }

    @Override // b2.v
    public final <T> b2.u<T> a(b2.i iVar, h2.a<T> aVar) {
        Class<? super T> cls = aVar.f3364a;
        boolean zB = b(cls);
        boolean z5 = zB || c(cls, true);
        boolean z6 = zB || c(cls, false);
        if (z5 || z6) {
            return new a(z6, z5, iVar, aVar);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003d A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(Class<?> cls) {
        boolean z5;
        if (this.f2921a != -1.0d && !d((c2.c) cls.getAnnotation(c2.c.class), (c2.d) cls.getAnnotation(c2.d.class))) {
            return true;
        }
        if (!this.f2923d) {
            if (cls.isMemberClass()) {
                if (!((cls.getModifiers() & 8) != 0)) {
                    z5 = true;
                }
                if (z5) {
                }
            } else {
                z5 = false;
                if (z5) {
                    return true;
                }
            }
        }
        return !Enum.class.isAssignableFrom(cls) && (cls.isAnonymousClass() || cls.isLocalClass());
    }

    public final boolean d(c2.c cVar, c2.d dVar) {
        double d5 = this.f2921a;
        if (cVar == null || cVar.value() <= d5) {
            return dVar == null || (dVar.value() > d5 ? 1 : (dVar.value() == d5 ? 0 : -1)) > 0;
        }
        return false;
    }
}
