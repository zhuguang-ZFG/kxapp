package e2;

import b2.c;
import b2.u;
import b2.v;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class j implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d2.f f3071a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b2.d f3072c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d2.n f3073d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f3074e;
    public final g2.b f;

    public static final class a<T> extends u<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final d2.r<T> f3075a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Map<String, b> f3076b;

        public a(d2.r rVar, LinkedHashMap linkedHashMap) {
            this.f3075a = rVar;
            this.f3076b = linkedHashMap;
        }

        @Override // b2.u
        public final T a(i2.a aVar) throws IOException {
            if (aVar.Y() == 9) {
                aVar.K();
                return null;
            }
            T tE = this.f3075a.e();
            try {
                aVar.b();
                while (aVar.u()) {
                    b bVar = this.f3076b.get(aVar.F());
                    if (bVar == null || !bVar.f3079c) {
                        aVar.d0();
                    } else {
                        bVar.a(aVar, tE);
                    }
                }
                aVar.k();
                return tE;
            } catch (IllegalAccessException e5) {
                throw new AssertionError(e5);
            } catch (IllegalStateException e6) {
                throw new b2.s(e6);
            }
        }

        @Override // b2.u
        public final void b(i2.b bVar, T t) throws IOException {
            if (t == null) {
                bVar.u();
                return;
            }
            bVar.d();
            try {
                for (b bVar2 : this.f3076b.values()) {
                    if (bVar2.c(t)) {
                        bVar.o(bVar2.f3077a);
                        bVar2.b(bVar, t);
                    }
                }
                bVar.k();
            } catch (IllegalAccessException e5) {
                throw new AssertionError(e5);
            }
        }
    }

    public static abstract class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f3077a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f3078b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f3079c;

        public b(String str, boolean z5, boolean z6) {
            this.f3077a = str;
            this.f3078b = z5;
            this.f3079c = z6;
        }

        public abstract void a(i2.a aVar, Object obj);

        public abstract void b(i2.b bVar, Object obj);

        public abstract boolean c(Object obj);
    }

    public j(d2.f fVar, d2.n nVar, d dVar) {
        c.a aVar = b2.c.f1903a;
        this.f = g2.b.f3256a;
        this.f3071a = fVar;
        this.f3072c = aVar;
        this.f3073d = nVar;
        this.f3074e = dVar;
    }

    /*  JADX ERROR: NullPointerException in pass: ConstructorVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.RegisterArg.sameRegAndSVar(jadx.core.dex.instructions.args.InsnArg)" because "resultArg" is null
        	at jadx.core.dex.visitors.MoveInlineVisitor.processMove(MoveInlineVisitor.java:52)
        	at jadx.core.dex.visitors.MoveInlineVisitor.moveInline(MoveInlineVisitor.java:41)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:43)
        */
    @Override // b2.v
    public final <T> b2.u<T> a(
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r34v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:224)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:169)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:407)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:337)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:303)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
        */
    /*  JADX ERROR: NullPointerException in pass: ConstructorVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.RegisterArg.sameRegAndSVar(jadx.core.dex.instructions.args.InsnArg)" because "resultArg" is null
        	at jadx.core.dex.visitors.MoveInlineVisitor.processMove(MoveInlineVisitor.java:52)
        	at jadx.core.dex.visitors.MoveInlineVisitor.moveInline(MoveInlineVisitor.java:41)
        */

    /* JADX WARN: Removed duplicated region for block: B:31:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ae A[EDGE_INSN: B:54:0x00ae->B:56:0x00b1 BREAK  A[LOOP:0: B:50:0x009c->B:61:?]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(Field field, boolean z5) {
        boolean z6;
        boolean z7;
        boolean z8;
        List<b2.a> list;
        boolean z9;
        boolean z10;
        Class<?> type = field.getType();
        d2.n nVar = this.f3073d;
        if (!nVar.b(type) && !nVar.c(type, z5)) {
            z6 = false;
        } else {
            z6 = true;
        }
        if (z6) {
            return false;
        }
        if ((field.getModifiers() & nVar.f2922c) == 0 && ((nVar.f2921a == -1.0d || nVar.d((c2.c) field.getAnnotation(c2.c.class), (c2.d) field.getAnnotation(c2.d.class))) && !field.isSynthetic())) {
            if (!nVar.f2923d) {
                Class<?> type2 = field.getType();
                if (type2.isMemberClass()) {
                    if ((type2.getModifiers() & 8) != 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (!z10) {
                        z9 = true;
                    }
                    if (z9) {
                    }
                } else {
                    z9 = false;
                    if (z9) {
                        Class<?> type3 = field.getType();
                        if (!Enum.class.isAssignableFrom(type3) && (type3.isAnonymousClass() || type3.isLocalClass())) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        if (!z8) {
                            if (z5) {
                                list = nVar.f2924e;
                            } else {
                                list = nVar.f;
                            }
                            if (!list.isEmpty()) {
                                Iterator<b2.a> it = list.iterator();
                                while (it.hasNext()) {
                                    if (it.next().b()) {
                                        z7 = true;
                                        break;
                                    }
                                }
                            }
                            z7 = false;
                        }
                    } else {
                        z7 = true;
                        break;
                    }
                }
            }
        }
        if (z7) {
            return false;
        }
        return true;
    }
}
