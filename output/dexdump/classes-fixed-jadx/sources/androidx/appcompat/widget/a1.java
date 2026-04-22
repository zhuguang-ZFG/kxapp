package androidx.appcompat.widget;

import android.view.View;
import android.view.Window;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class a1 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i.a f697a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b1 f698c;

    public a1(b1 b1Var) {
        this.f698c = b1Var;
        this.f697a = new i.a(b1Var.f712a.getContext(), b1Var.f719i);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        b1 b1Var = this.f698c;
        Window.Callback callback = b1Var.f722l;
        if (callback == null || !b1Var.f723m) {
            return;
        }
        callback.onMenuItemSelected(0, this.f697a);
    }
}
