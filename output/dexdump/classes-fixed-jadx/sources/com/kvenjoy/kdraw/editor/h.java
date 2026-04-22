package com.kvenjoy.kdraw.editor;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final /* synthetic */ class h implements androidx.activity.result.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f2596c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.appcompat.app.i f2597d;

    public /* synthetic */ h(androidx.appcompat.app.i iVar, int i5) {
        this.f2596c = i5;
        this.f2597d = iVar;
    }

    @Override // androidx.activity.result.b
    public final void a(Object obj) {
        int i5 = this.f2596c;
        androidx.appcompat.app.i iVar = this.f2597d;
        switch (i5) {
            case 0:
                ((FontEditorActivity) iVar).lambda$onCreate$2((androidx.activity.result.a) obj);
                break;
            default:
                ((FontEditorFullScreenActivity) iVar).lambda$onCreate$0((androidx.activity.result.a) obj);
                break;
        }
    }
}
