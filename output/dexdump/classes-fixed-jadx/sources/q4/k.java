package q4;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class k extends l4.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f4622c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f4623d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(f fVar, Object[] objArr, int i5, int i6) {
        super("OkHttp %s Push Reset[%s]", objArr);
        this.f4623d = fVar;
        this.f4622c = i5;
    }

    @Override // l4.b
    public final void a() {
        this.f4623d.f4587k.getClass();
        synchronized (this.f4623d) {
            this.f4623d.f4598x.remove(Integer.valueOf(this.f4622c));
        }
    }
}
