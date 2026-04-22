package androidx.activity;

import androidx.activity.ComponentActivity;
import androidx.activity.result.f;
import b.a;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f105a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a.C0016a f106c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ComponentActivity.b f107d;

    public c(ComponentActivity.b bVar, int i5, a.C0016a c0016a) {
        this.f107d = bVar;
        this.f105a = i5;
        this.f106c = c0016a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.lang.Runnable
    public final void run() {
        androidx.activity.result.b<O> bVar;
        T t = this.f106c.f1899a;
        ComponentActivity.b bVar2 = this.f107d;
        String str = (String) bVar2.f128b.get(Integer.valueOf(this.f105a));
        if (str == null) {
            return;
        }
        bVar2.f131e.remove(str);
        f.a aVar = (f.a) bVar2.f.get(str);
        if (aVar != null && (bVar = aVar.f134a) != 0) {
            bVar.a(t);
        } else {
            bVar2.f133h.remove(str);
            bVar2.f132g.put(str, t);
        }
    }
}
