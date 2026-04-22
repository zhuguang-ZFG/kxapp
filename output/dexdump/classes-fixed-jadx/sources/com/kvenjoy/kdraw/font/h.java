package com.kvenjoy.kdraw.font;

import android.content.Context;
import android.view.View;
import com.kvenjoy.kdraw.gcode.GcodeCreaterDialog;
import com.kvenjoy.kdraw.grid.EditGridFormatFragment;
import com.kvenjoy.kdraw.machine.WifiSettingsActivity;
import com.kvenjoy.kdraw.note.EditNoteForamtFragment;
import com.kvenjoy.kdraw.picture.CreateTextPicture;
import com.kvenjoy.kdraw.teach.EditTeachContentFragment;
import com.kvenjoy.kdraw.teach.EditTeachFormatFragment;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final /* synthetic */ class h implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2650a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2651c;

    public /* synthetic */ h(int i5, Object obj) {
        this.f2650a = i5;
        this.f2651c = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i5 = this.f2650a;
        Object obj = this.f2651c;
        switch (i5) {
            case 0:
                ((FontFragment) obj).delFormCloud(view);
                break;
            case 1:
                ((GcodeCreaterDialog) obj).clickCancel(view);
                break;
            case 2:
                ((EditGridFormatFragment) obj).onClickNew(view);
                break;
            case 3:
                ((WifiSettingsActivity) obj).lambda$onCreate$3(view);
                break;
            case 4:
                ((EditNoteForamtFragment) obj).onClickNew(view);
                break;
            case 5:
                CreateTextPicture.lambda$new$8((Context) obj, view);
                break;
            case 6:
                ((EditTeachContentFragment) obj).clickAdd(view);
                break;
            default:
                ((EditTeachFormatFragment) obj).onClickDelete(view);
                break;
        }
    }
}
