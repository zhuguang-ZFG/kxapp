package x3;

import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class b extends e<d<Object, Object>> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f6018g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f6019h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ a f6020i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(p3.a aVar, ReentrantLock reentrantLock, Object obj, Object obj2) {
        super(reentrantLock);
        this.f6020i = aVar;
        this.f6018g = obj;
        this.f6019h = obj2;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to x3.b for r11v1 'this'  java.lang.Object
        	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
        	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
        	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
        	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    @Override // x3.e
    public final x3.d b(long r12, java.util.concurrent.TimeUnit r14) {
        /*
            Method dump skipped, instruction units count: 382
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: x3.b.b(long, java.util.concurrent.TimeUnit):x3.d");
    }
}
