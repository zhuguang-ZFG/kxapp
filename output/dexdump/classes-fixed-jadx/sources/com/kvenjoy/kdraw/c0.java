package com.kvenjoy.kdraw;

import android.content.DialogInterface;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final /* synthetic */ class c0 implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2571a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2572c;

    public /* synthetic */ c0(int i5, Object obj) {
        this.f2571a = i5;
        this.f2572c = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i5) {
        int i6 = this.f2571a;
        Object obj = this.f2572c;
        switch (i6) {
            case 0:
                ((SplashActivity) obj).lambda$init$5(dialogInterface, i5);
                break;
            default:
                ((VersionUpdate) obj).lambda$installApk$3(dialogInterface, i5);
                break;
        }
    }
}
