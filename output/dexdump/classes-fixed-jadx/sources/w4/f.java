package w4;

import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import java.util.zip.ZipException;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ConcurrentHashMap f5888a = new ConcurrentHashMap();

    static {
        c(b.class);
        c(x.class);
        c(y.class);
        c(h.class);
        c(m.class);
        c(l.class);
        c(z.class);
        c(r.class);
        c(s.class);
        c(t.class);
        c(u.class);
        c(v.class);
        c(w.class);
    }

    public static void c(Class<?> cls) {
        try {
            f5888a.put(((g0) cls.newInstance()).a(), cls);
        } catch (ClassCastException unused) {
            throw new RuntimeException(cls + " doesn't implement ZipExtraField");
        } catch (IllegalAccessException unused2) {
            throw new RuntimeException(cls + "'s no-arg constructor is not public");
        } catch (InstantiationException unused3) {
            throw new RuntimeException(cls + " is not a concrete class");
        }
    }

    public static g0 a(k0 k0Var) {
        Class cls = (Class) f5888a.get(k0Var);
        if (cls != null) {
            return (g0) cls.newInstance();
        }
        o oVar = new o();
        oVar.f5954a = k0Var;
        return oVar;
    }

    public static g0[] b(byte[] bArr, boolean z5) throws ZipException {
        ArrayList arrayList = new ArrayList();
        int i5 = 0;
        while (true) {
            if (i5 > bArr.length - 4) {
                break;
            }
            k0 k0Var = new k0(bArr, i5);
            int iC = k0.c(bArr, i5 + 2);
            int i6 = i5 + 4;
            if (i6 + iC > bArr.length) {
                n nVar = new n();
                if (z5) {
                    nVar.d(i5, bArr.length - i5, bArr);
                } else {
                    nVar.c(i5, bArr.length - i5, bArr);
                }
                arrayList.add(nVar);
            } else {
                try {
                    g0 g0VarA = a(k0Var);
                    if (z5) {
                        g0VarA.d(i6, iC, bArr);
                    } else {
                        g0VarA.c(i6, iC, bArr);
                    }
                    arrayList.add(g0VarA);
                    i5 += iC + 4;
                } catch (IllegalAccessException e5) {
                    throw ((ZipException) new ZipException(e5.getMessage()).initCause(e5));
                } catch (InstantiationException e6) {
                    throw ((ZipException) new ZipException(e6.getMessage()).initCause(e6));
                }
            }
        }
        return (g0[]) arrayList.toArray(new g0[arrayList.size()]);
    }
}
