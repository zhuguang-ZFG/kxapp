package androidx.appcompat.app;

import android.view.View;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f195a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f196c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AlertController f197d;

    public f(AlertController alertController, View view, View view2) {
        this.f197d = alertController;
        this.f195a = view;
        this.f196c = view2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AlertController.b(this.f197d.f147g, this.f195a, this.f196c);
    }
}
