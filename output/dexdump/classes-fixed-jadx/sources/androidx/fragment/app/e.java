package androidx.fragment.app;

import android.animation.Animator;
import c0.a;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class e implements a.InterfaceC0018a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Animator f1277a;

    public e(Animator animator) {
        this.f1277a = animator;
    }

    @Override // c0.a.InterfaceC0018a
    public final void onCancel() {
        this.f1277a.end();
    }
}
