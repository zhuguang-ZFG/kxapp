package androidx.lifecycle;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f1516a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final y f1517b;

    public static class a extends d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static a f1518c;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Application f1519b;

        public a(Application application) {
            this.f1519b = application;
        }

        @Override // androidx.lifecycle.x.d, androidx.lifecycle.x.b
        public final <T extends w> T a(Class<T> cls) {
            if (!androidx.lifecycle.a.class.isAssignableFrom(cls)) {
                return (T) super.a(cls);
            }
            try {
                return cls.getConstructor(Application.class).newInstance(this.f1519b);
            } catch (IllegalAccessException e5) {
                throw new RuntimeException("Cannot create an instance of " + cls, e5);
            } catch (InstantiationException e6) {
                throw new RuntimeException("Cannot create an instance of " + cls, e6);
            } catch (NoSuchMethodException e7) {
                throw new RuntimeException("Cannot create an instance of " + cls, e7);
            } catch (InvocationTargetException e8) {
                throw new RuntimeException("Cannot create an instance of " + cls, e8);
            }
        }
    }

    public interface b {
        <T extends w> T a(Class<T> cls);
    }

    public static abstract class c extends e implements b {
        public <T extends w> T a(Class<T> cls) {
            throw new UnsupportedOperationException("create(String, Class<?>) must be called on implementaions of KeyedFactory");
        }

        public abstract w c(Class cls, String str);
    }

    public static class d implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static d f1520a;

        @Override // androidx.lifecycle.x.b
        public <T extends w> T a(Class<T> cls) {
            try {
                return cls.newInstance();
            } catch (IllegalAccessException e5) {
                throw new RuntimeException("Cannot create an instance of " + cls, e5);
            } catch (InstantiationException e6) {
                throw new RuntimeException("Cannot create an instance of " + cls, e6);
            }
        }
    }

    public static class e {
        public void b(w wVar) {
        }
    }

    public x(y yVar, b bVar) {
        this.f1516a = bVar;
        this.f1517b = yVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final <T extends w> T a(Class<T> cls) {
        w wVarA;
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            String strConcat = "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(canonicalName);
            y yVar = this.f1517b;
            T t = (T) yVar.f1521a.get(strConcat);
            boolean zIsInstance = cls.isInstance(t);
            b bVar = this.f1516a;
            if (zIsInstance) {
                if (bVar instanceof e) {
                    ((e) bVar).b(t);
                }
            } else {
                if (bVar instanceof c) {
                    wVarA = ((c) bVar).c(cls, strConcat);
                } else {
                    wVarA = bVar.a(cls);
                }
                t = (T) wVarA;
                w wVarPut = yVar.f1521a.put(strConcat, t);
                if (wVarPut != null) {
                    wVarPut.a();
                }
            }
            return t;
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }
}
