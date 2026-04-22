package e2;

import b2.u;
import e2.j;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class i extends j.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Field f3066d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f3067e;
    public final /* synthetic */ u f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ b2.i f3068g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ h2.a f3069h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f3070i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(String str, boolean z5, boolean z6, Field field, boolean z7, u uVar, b2.i iVar, h2.a aVar, boolean z8) {
        super(str, z5, z6);
        this.f3066d = field;
        this.f3067e = z7;
        this.f = uVar;
        this.f3068g = iVar;
        this.f3069h = aVar;
        this.f3070i = z8;
    }

    @Override // e2.j.b
    public final void a(i2.a aVar, Object obj) throws IllegalAccessException {
        Object objA = this.f.a(aVar);
        if (objA == null && this.f3070i) {
            return;
        }
        this.f3066d.set(obj, objA);
    }

    @Override // e2.j.b
    public final boolean c(Object obj) {
        return this.f3078b && this.f3066d.get(obj) != obj;
    }

    @Override // e2.j.b
    public final void b(i2.b bVar, Object obj) throws IllegalAccessException {
        Object obj2 = this.f3066d.get(obj);
        boolean z5 = this.f3067e;
        u nVar = this.f;
        if (!z5) {
            nVar = new n(this.f3068g, nVar, this.f3069h.f3365b);
        }
        nVar.b(bVar, obj2);
    }
}
