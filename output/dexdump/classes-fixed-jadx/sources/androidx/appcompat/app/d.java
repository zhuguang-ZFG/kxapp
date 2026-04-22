package androidx.appcompat.app;

import android.view.View;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f190a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f191c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AlertController f192d;

    public d(AlertController alertController, View view, View view2) {
        this.f192d = alertController;
        this.f190a = view;
        this.f191c = view2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AlertController.b(this.f192d.f161w, this.f190a, this.f191c);
    }
}
