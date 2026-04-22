package com.kvenjoy.kdraw.editor;

import android.content.DialogInterface;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final /* synthetic */ class e implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2590a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ FontEditorActivity f2591c;

    public /* synthetic */ e(FontEditorActivity fontEditorActivity, int i5) {
        this.f2590a = i5;
        this.f2591c = fontEditorActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i5) {
        int i6 = this.f2590a;
        FontEditorActivity fontEditorActivity = this.f2591c;
        switch (i6) {
            case 0:
                fontEditorActivity.lambda$onBackPressed$10(dialogInterface, i5);
                break;
            default:
                fontEditorActivity.lambda$initFont$5(dialogInterface, i5);
                break;
        }
    }
}
