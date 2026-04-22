package com.kvenjoy.kdraw.editor;

import android.content.DialogInterface;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final /* synthetic */ class p implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2613a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ FontEditorHomeActivity f2614c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.kvenjoy.drawsoft.lib.font.c f2615d;

    public /* synthetic */ p(FontEditorHomeActivity fontEditorHomeActivity, com.kvenjoy.drawsoft.lib.font.c cVar, int i5) {
        this.f2613a = i5;
        this.f2614c = fontEditorHomeActivity;
        this.f2615d = cVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i5) {
        int i6 = this.f2613a;
        com.kvenjoy.drawsoft.lib.font.c cVar = this.f2615d;
        FontEditorHomeActivity fontEditorHomeActivity = this.f2614c;
        switch (i6) {
            case 0:
                fontEditorHomeActivity.lambda$delFormCloud$10(cVar, dialogInterface, i5);
                break;
            default:
                fontEditorHomeActivity.lambda$showCloudFontMenu$6(cVar, dialogInterface, i5);
                break;
        }
    }
}
