package b2;

import com.kvenjoy.drawsoft.lib.data.KATMachineSettings;
import e2.o;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ThreadLocal<Map<h2.a<?>, a<?>>> f1907a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f1908b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d2.f f1909c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e2.d f1910d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List<v> f1911e;
    public final boolean f;

    public static class a<T> extends u<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public u<T> f1912a;

        @Override // b2.u
        public final T a(i2.a aVar) {
            u<T> uVar = this.f1912a;
            if (uVar != null) {
                return uVar.a(aVar);
            }
            throw new IllegalStateException();
        }

        @Override // b2.u
        public final void b(i2.b bVar, T t) {
            u<T> uVar = this.f1912a;
            if (uVar == null) {
                throw new IllegalStateException();
            }
            uVar.b(bVar, t);
        }
    }

    static {
        new h2.a(Object.class);
    }

    public static void a(i2.a aVar, Object obj) {
        if (obj != null) {
            try {
                if (aVar.Y() == 10) {
                } else {
                    throw new n("JSON document was not fully consumed.");
                }
            } catch (i2.c e5) {
                throw new s(e5);
            } catch (IOException e6) {
                throw new n(e6);
            }
        }
    }

    public static void b(double d5) {
        if (Double.isNaN(d5) || Double.isInfinite(d5)) {
            throw new IllegalArgumentException(d5 + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
        }
    }

    public final <T> u<T> g(v vVar, h2.a<T> aVar) {
        List<v> list = this.f1911e;
        if (!list.contains(vVar)) {
            vVar = this.f1910d;
        }
        boolean z5 = false;
        for (v vVar2 : list) {
            if (z5) {
                u<T> uVarA = vVar2.a(this, aVar);
                if (uVarA != null) {
                    return uVarA;
                }
            } else if (vVar2 == vVar) {
                z5 = true;
            }
        }
        throw new IllegalArgumentException("GSON cannot serialize " + aVar);
    }

    public final String toString() {
        return "{serializeNulls:false,factories:" + this.f1911e + ",instanceCreators:" + this.f1909c + "}";
    }

    public i() {
        d2.n nVar = d2.n.f2920g;
        Map mapEmptyMap = Collections.emptyMap();
        Collections.emptyList();
        Collections.emptyList();
        List listEmptyList = Collections.emptyList();
        this.f1907a = new ThreadLocal<>();
        this.f1908b = new ConcurrentHashMap();
        d2.f fVar = new d2.f(mapEmptyMap);
        this.f1909c = fVar;
        this.f = true;
        ArrayList arrayList = new ArrayList();
        arrayList.add(e2.o.B);
        arrayList.add(e2.h.f3064b);
        arrayList.add(nVar);
        arrayList.addAll(listEmptyList);
        arrayList.add(e2.o.f3105p);
        arrayList.add(e2.o.f3097g);
        arrayList.add(e2.o.f3095d);
        arrayList.add(e2.o.f3096e);
        arrayList.add(e2.o.f);
        o.b bVar = e2.o.f3101k;
        arrayList.add(new e2.q(Long.TYPE, Long.class, bVar));
        arrayList.add(new e2.q(Double.TYPE, Double.class, new e()));
        arrayList.add(new e2.q(Float.TYPE, Float.class, new f()));
        arrayList.add(e2.o.f3102l);
        arrayList.add(e2.o.f3098h);
        arrayList.add(e2.o.f3099i);
        arrayList.add(new e2.p(AtomicLong.class, new t(new g(bVar))));
        arrayList.add(new e2.p(AtomicLongArray.class, new t(new h(bVar))));
        arrayList.add(e2.o.f3100j);
        arrayList.add(e2.o.f3103m);
        arrayList.add(e2.o.f3106q);
        arrayList.add(e2.o.f3107r);
        arrayList.add(new e2.p(BigDecimal.class, e2.o.f3104n));
        arrayList.add(new e2.p(BigInteger.class, e2.o.o));
        arrayList.add(e2.o.f3108s);
        arrayList.add(e2.o.t);
        arrayList.add(e2.o.f3110v);
        arrayList.add(e2.o.f3111w);
        arrayList.add(e2.o.f3114z);
        arrayList.add(e2.o.f3109u);
        arrayList.add(e2.o.f3093b);
        arrayList.add(e2.c.f3047b);
        arrayList.add(e2.o.f3113y);
        arrayList.add(e2.l.f3082b);
        arrayList.add(e2.k.f3080b);
        arrayList.add(e2.o.f3112x);
        arrayList.add(e2.a.f3041c);
        arrayList.add(e2.o.f3092a);
        arrayList.add(new e2.b(fVar));
        arrayList.add(new e2.g(fVar));
        e2.d dVar = new e2.d(fVar);
        this.f1910d = dVar;
        arrayList.add(dVar);
        arrayList.add(e2.o.C);
        arrayList.add(new e2.j(fVar, nVar, dVar));
        this.f1911e = Collections.unmodifiableList(arrayList);
    }

    public final <T> T c(i2.a aVar, Type type) {
        boolean z5 = aVar.f3419c;
        boolean z6 = true;
        aVar.f3419c = true;
        try {
            try {
                try {
                    aVar.Y();
                    z6 = false;
                    T tA = f(new h2.a<>(type)).a(aVar);
                    aVar.f3419c = z5;
                    return tA;
                } catch (AssertionError e5) {
                    AssertionError assertionError = new AssertionError("AssertionError (GSON 2.8.6): " + e5.getMessage());
                    assertionError.initCause(e5);
                    throw assertionError;
                } catch (IllegalStateException e6) {
                    throw new s(e6);
                }
            } catch (EOFException e7) {
                if (!z6) {
                    throw new s(e7);
                }
                aVar.f3419c = z5;
                return null;
            } catch (IOException e8) {
                throw new s(e8);
            }
        } catch (Throwable th) {
            aVar.f3419c = z5;
            throw th;
        }
    }

    public final Object d(InputStreamReader inputStreamReader, Class cls) {
        i2.a aVar = new i2.a(inputStreamReader);
        aVar.f3419c = false;
        Object objC = c(aVar, cls);
        a(aVar, objC);
        return c.a.r0(cls).cast(objC);
    }

    public final Object e(String str) {
        i2.a aVar = new i2.a(new StringReader(str));
        aVar.f3419c = false;
        Object objC = c(aVar, KATMachineSettings.class);
        a(aVar, objC);
        return c.a.r0(KATMachineSettings.class).cast(objC);
    }

    public final <T> u<T> f(h2.a<T> aVar) {
        boolean z5;
        ConcurrentHashMap concurrentHashMap = this.f1908b;
        u<T> uVar = (u) concurrentHashMap.get(aVar);
        if (uVar != null) {
            return uVar;
        }
        ThreadLocal<Map<h2.a<?>, a<?>>> threadLocal = this.f1907a;
        Map<h2.a<?>, a<?>> map = threadLocal.get();
        if (map == null) {
            map = new HashMap<>();
            threadLocal.set(map);
            z5 = true;
        } else {
            z5 = false;
        }
        a<?> aVar2 = map.get(aVar);
        if (aVar2 != null) {
            return aVar2;
        }
        try {
            a<?> aVar3 = new a<>();
            map.put(aVar, aVar3);
            Iterator<v> it = this.f1911e.iterator();
            while (it.hasNext()) {
                u<T> uVarA = it.next().a(this, aVar);
                if (uVarA != null) {
                    if (aVar3.f1912a != null) {
                        throw new AssertionError();
                    }
                    aVar3.f1912a = uVarA;
                    concurrentHashMap.put(aVar, uVarA);
                    return uVarA;
                }
            }
            throw new IllegalArgumentException("GSON (2.8.6) cannot handle " + aVar);
        } finally {
            map.remove(aVar);
            if (z5) {
                threadLocal.remove();
            }
        }
    }

    public final i2.b h(Writer writer) {
        i2.b bVar = new i2.b(writer);
        bVar.f3439i = false;
        return bVar;
    }

    public final String i(Object obj) {
        if (obj != null) {
            return j(obj, obj.getClass());
        }
        o oVar = o.f1914a;
        StringWriter stringWriter = new StringWriter();
        try {
            k(oVar, h(stringWriter));
            return stringWriter.toString();
        } catch (IOException e5) {
            throw new n(e5);
        }
    }

    public final String j(Object obj, Type type) {
        StringWriter stringWriter = new StringWriter();
        try {
            l(obj, type, h(stringWriter));
            return stringWriter.toString();
        } catch (IOException e5) {
            throw new n(e5);
        }
    }

    public final void k(o oVar, i2.b bVar) {
        boolean z5 = bVar.f;
        bVar.f = true;
        boolean z6 = bVar.f3437g;
        bVar.f3437g = this.f;
        boolean z7 = bVar.f3439i;
        bVar.f3439i = false;
        try {
            try {
                e2.o.A.b(bVar, oVar);
            } catch (IOException e5) {
                throw new n(e5);
            } catch (AssertionError e6) {
                AssertionError assertionError = new AssertionError("AssertionError (GSON 2.8.6): " + e6.getMessage());
                assertionError.initCause(e6);
                throw assertionError;
            }
        } finally {
            bVar.f = z5;
            bVar.f3437g = z6;
            bVar.f3439i = z7;
        }
    }

    public final void l(Object obj, Type type, i2.b bVar) {
        u uVarF = f(new h2.a(type));
        boolean z5 = bVar.f;
        bVar.f = true;
        boolean z6 = bVar.f3437g;
        bVar.f3437g = this.f;
        boolean z7 = bVar.f3439i;
        bVar.f3439i = false;
        try {
            try {
                try {
                    uVarF.b(bVar, obj);
                } catch (IOException e5) {
                    throw new n(e5);
                }
            } catch (AssertionError e6) {
                AssertionError assertionError = new AssertionError("AssertionError (GSON 2.8.6): " + e6.getMessage());
                assertionError.initCause(e6);
                throw assertionError;
            }
        } finally {
            bVar.f = z5;
            bVar.f3437g = z6;
            bVar.f3439i = z7;
        }
    }
}
