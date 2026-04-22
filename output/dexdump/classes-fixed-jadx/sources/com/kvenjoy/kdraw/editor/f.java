package com.kvenjoy.kdraw.editor;

import android.content.DialogInterface;
import android.widget.EditText;
import com.kvenjoy.kdraw.gcode.PrintItem;
import com.kvenjoy.kdraw.grid.EditGridFormatFragment;
import com.kvenjoy.kdraw.machine.PrintListFragment;
import java.io.File;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final /* synthetic */ class f implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2592a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2593c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f2594d;

    public /* synthetic */ f(int i5, Object obj, Object obj2) {
        this.f2592a = i5;
        this.f2593c = obj;
        this.f2594d = obj2;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i5) {
        int i6 = this.f2592a;
        Object obj = this.f2594d;
        Object obj2 = this.f2593c;
        switch (i6) {
            case 0:
                ((FontEditorActivity) obj2).lambda$showSearchDialog$8((EditText) obj, dialogInterface, i5);
                break;
            case 1:
                ((FontEditorActivity) obj2).lambda$load$3((File) obj, dialogInterface, i5);
                break;
            case 2:
                ((EditGridFormatFragment) obj2).lambda$onClickNew$2((EditText) obj, dialogInterface, i5);
                break;
            default:
                ((PrintListFragment) obj2).lambda$clickDelete$0((PrintItem) obj, dialogInterface, i5);
                break;
        }
    }
}
