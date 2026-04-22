package androidx.activity.result;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class e extends c<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f123a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f124b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b.a f125c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f126d;

    public e(f fVar, String str, int i5, b.a aVar) {
        this.f126d = fVar;
        this.f123a = str;
        this.f124b = i5;
        this.f125c = aVar;
    }

    @Override // androidx.activity.result.c
    public final void a(Object obj) {
        f fVar = this.f126d;
        fVar.f131e.add(this.f123a);
        fVar.b(this.f124b, this.f125c, obj);
    }

    public final void b() {
        this.f126d.f(this.f123a);
    }
}
