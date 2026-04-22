package com.kvenjoy.kdraw.font;

import android.content.DialogInterface;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final /* synthetic */ class k implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2656a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ FontFragment f2657c;

    public /* synthetic */ k(FontFragment fontFragment, int i5) {
        this.f2656a = i5;
        this.f2657c = fontFragment;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i5) {
        int i6 = this.f2656a;
        FontFragment fontFragment = this.f2657c;
        switch (i6) {
            case 0:
                fontFragment.lambda$loadFont$4(dialogInterface, i5);
                break;
            default:
                fontFragment.lambda$deleteFromDisk$8(dialogInterface, i5);
                break;
        }
    }
}
