package androidx.activity.result;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class d extends c<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f119a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f120b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b.a f121c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f122d;

    public d(f fVar, String str, int i5, b.a aVar) {
        this.f122d = fVar;
        this.f119a = str;
        this.f120b = i5;
        this.f121c = aVar;
    }

    @Override // androidx.activity.result.c
    public final void a(Object obj) {
        f fVar = this.f122d;
        fVar.f131e.add(this.f119a);
        fVar.b(this.f120b, this.f121c, obj);
    }
}
