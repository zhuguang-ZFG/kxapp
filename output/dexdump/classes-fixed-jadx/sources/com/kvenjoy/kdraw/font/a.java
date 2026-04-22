package com.kvenjoy.kdraw.font;

import android.content.DialogInterface;
import com.kvenjoy.kdraw.BasicFragment;
import com.kvenjoy.kdraw.note.EditNoteForamtFragment;
import com.kvenjoy.kdraw.teach.EditTeachFormatFragment;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final /* synthetic */ class a implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2636a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ BasicFragment f2637c;

    public /* synthetic */ a(BasicFragment basicFragment, int i5) {
        this.f2636a = i5;
        this.f2637c = basicFragment;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i5) {
        int i6 = this.f2636a;
        BasicFragment basicFragment = this.f2637c;
        switch (i6) {
            case 0:
                ((FontFragment) basicFragment).lambda$delFormCloud$7(dialogInterface, i5);
                break;
            case 1:
                ((EditNoteForamtFragment) basicFragment).lambda$onClickDelete$2(dialogInterface, i5);
                break;
            default:
                ((EditTeachFormatFragment) basicFragment).lambda$onClickDelete$2(dialogInterface, i5);
                break;
        }
    }
}
