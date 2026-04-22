package com.kvenjoy.kdraw;

import android.content.DialogInterface;
import android.widget.EditText;
import com.kvenjoy.kdraw.note.EditNoteForamtFragment;
import com.kvenjoy.kdraw.teach.EditTeachFormatFragment;
import java.util.List;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final /* synthetic */ class g0 implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2665a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2666c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f2667d;

    public /* synthetic */ g0(int i5, Object obj, Object obj2) {
        this.f2665a = i5;
        this.f2666c = obj;
        this.f2667d = obj2;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i5) {
        int i6 = this.f2665a;
        Object obj = this.f2667d;
        Object obj2 = this.f2666c;
        switch (i6) {
            case 0:
                ((SplashActivity) obj2).lambda$checkPermissions$4((List) obj, dialogInterface, i5);
                break;
            case 1:
                ((EditNoteForamtFragment) obj2).lambda$onClickNew$1((EditText) obj, dialogInterface, i5);
                break;
            default:
                ((EditTeachFormatFragment) obj2).lambda$onClickNew$1((EditText) obj, dialogInterface, i5);
                break;
        }
    }
}
