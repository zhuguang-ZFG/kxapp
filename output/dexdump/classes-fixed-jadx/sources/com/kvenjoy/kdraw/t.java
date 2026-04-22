package com.kvenjoy.kdraw;

import android.view.View;
import com.kvenjoy.kdraw.draw.DrawFragment;
import com.kvenjoy.kdraw.grid.EditGridContentFragment;
import com.kvenjoy.kdraw.grid.EditGridFormatFragment;
import com.kvenjoy.kdraw.note.EditNoteContentFragment;
import com.kvenjoy.kdraw.note.EditNoteForamtFragment;
import com.kvenjoy.kdraw.teach.EditTeachContentFragment;
import com.kvenjoy.kdraw.teach.EditTeachFormatFragment;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final /* synthetic */ class t implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2827a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2828c;

    public /* synthetic */ t(int i5, Object obj) {
        this.f2827a = i5;
        this.f2828c = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i5 = this.f2827a;
        Object obj = this.f2828c;
        switch (i5) {
            case 0:
                ((LoginActivity) obj).lambda$onCreate$4(view);
                break;
            case 1:
                ((SubmitActivity) obj).clickSubmit(view);
                break;
            case 2:
                ((ToolsFragment) obj).clickTeach(view);
                break;
            case 3:
                ((WaitingDialog) obj).clickCancel(view);
                break;
            case 4:
                ((DrawFragment) obj).clickButton(view);
                break;
            case 5:
                ((EditGridContentFragment) obj).clickSave(view);
                break;
            case 6:
                ((EditGridFormatFragment) obj).clickOk(view);
                break;
            case 7:
                ((EditNoteContentFragment) obj).clickClear(view);
                break;
            case 8:
                ((EditNoteForamtFragment) obj).clickOk(view);
                break;
            case 9:
                ((EditTeachContentFragment) obj).clickSave(view);
                break;
            default:
                ((EditTeachFormatFragment) obj).onClickNew(view);
                break;
        }
    }
}
