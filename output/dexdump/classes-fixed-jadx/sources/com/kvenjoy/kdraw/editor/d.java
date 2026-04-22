package com.kvenjoy.kdraw.editor;

import android.content.DialogInterface;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final /* synthetic */ class d implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2588a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.appcompat.app.i f2589c;

    public /* synthetic */ d(androidx.appcompat.app.i iVar, int i5) {
        this.f2588a = i5;
        this.f2589c = iVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i5) {
        int i6 = this.f2588a;
        androidx.appcompat.app.i iVar = this.f2589c;
        switch (i6) {
            case 0:
                ((FontEditorActivity) iVar).lambda$selectBackground$6(dialogInterface, i5);
                break;
            default:
                ((FontEditorFullScreenActivity) iVar).lambda$onBackPressed$2(dialogInterface, i5);
                break;
        }
    }
}
