package com.kvenjoy.kdraw;

import android.view.View;
import com.kvenjoy.kdraw.gcode.GcodeCreaterDialog;
import com.kvenjoy.kdraw.grid.EditGridFormatFragment;
import com.kvenjoy.kdraw.note.EditNoteContentFragment;
import com.kvenjoy.kdraw.note.EditNoteForamtFragment;
import com.kvenjoy.kdraw.picture.PictureFragment;
import com.kvenjoy.kdraw.teach.EditTeachContentFragment;
import com.kvenjoy.kdraw.teach.EditTeachFormatFragment;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final /* synthetic */ class b0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2568a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2569c;

    public /* synthetic */ b0(int i5, Object obj) {
        this.f2568a = i5;
        this.f2569c = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i5 = this.f2568a;
        Object obj = this.f2569c;
        switch (i5) {
            case 0:
                ((LoseCharsDialog) obj).lambda$onCreateView$1(view);
                break;
            case 1:
                ((ToolsFragment) obj).clickGrid(view);
                break;
            case 2:
                ((VeryImage) obj).lambda$init$0(view);
                break;
            case 3:
                ((GcodeCreaterDialog) obj).clickRetry(view);
                break;
            case 4:
                ((EditGridFormatFragment) obj).onClickDelete(view);
                break;
            case 5:
                ((EditNoteContentFragment) obj).clickSave(view);
                break;
            case 6:
                ((EditNoteForamtFragment) obj).onClickDelete(view);
                break;
            case 7:
                ((PictureFragment) obj).clickButton(view);
                break;
            case 8:
                ((EditTeachContentFragment) obj).clickClear(view);
                break;
            default:
                ((EditTeachFormatFragment) obj).clickOk(view);
                break;
        }
    }
}
