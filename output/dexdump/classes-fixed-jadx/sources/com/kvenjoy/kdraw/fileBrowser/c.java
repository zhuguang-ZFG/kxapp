package com.kvenjoy.kdraw.fileBrowser;

import android.content.DialogInterface;
import com.kvenjoy.kdraw.machine.connectFragment.NetConnectFragment;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final /* synthetic */ class c implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2633a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f2634c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f2635d;

    public /* synthetic */ c(int i5, int i6, Object obj) {
        this.f2633a = i6;
        this.f2635d = obj;
        this.f2634c = i5;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i5) {
        int i6 = this.f2633a;
        int i7 = this.f2634c;
        Object obj = this.f2635d;
        switch (i6) {
            case 0:
                ((FileBrowserDialog) obj).lambda$onItemLongClick$1(i7, dialogInterface, i5);
                break;
            default:
                ((NetConnectFragment) obj).lambda$onCreateView$1(i7, dialogInterface, i5);
                break;
        }
    }
}
