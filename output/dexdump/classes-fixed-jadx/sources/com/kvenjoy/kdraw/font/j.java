package com.kvenjoy.kdraw.font;

import android.app.AlertDialog;
import android.view.View;
import com.kvenjoy.kdraw.picture.ProcessorDialog;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final /* synthetic */ class j implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2653a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View.OnCreateContextMenuListener f2654c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f2655d;

    public /* synthetic */ j(View.OnCreateContextMenuListener onCreateContextMenuListener, Object obj, int i5) {
        this.f2653a = i5;
        this.f2654c = onCreateContextMenuListener;
        this.f2655d = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i5 = this.f2653a;
        Object obj = this.f2655d;
        View.OnCreateContextMenuListener onCreateContextMenuListener = this.f2654c;
        switch (i5) {
            case 0:
                ((FontFragment) onCreateContextMenuListener).lambda$clickAction$10((AlertDialog) obj, view);
                break;
            default:
                ((ProcessorDialog) onCreateContextMenuListener).lambda$new$0((ProcessorDialog.Callback) obj, view);
                break;
        }
    }
}
