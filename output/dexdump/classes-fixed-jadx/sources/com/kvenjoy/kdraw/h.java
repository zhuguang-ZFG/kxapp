package com.kvenjoy.kdraw;

import android.content.DialogInterface;
import com.kvenjoy.kdraw.grid.EditGridFormatFragment;
import com.kvenjoy.kdraw.machine.PrintListFragment;
import com.kvenjoy.kdraw.machine.connectFragment.BluetoothConnectFragment;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final /* synthetic */ class h implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2686a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2687c;

    public /* synthetic */ h(int i5, Object obj) {
        this.f2686a = i5;
        this.f2687c = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i5) {
        int i6 = this.f2686a;
        Object obj = this.f2687c;
        switch (i6) {
            case 0:
                ((HomeActivity) obj).lambda$onBackPressed$5(dialogInterface, i5);
                break;
            case 1:
                ((SplashActivity) obj).lambda$init$7(dialogInterface, i5);
                break;
            case 2:
                ((EditGridFormatFragment) obj).lambda$onClickDelete$3(dialogInterface, i5);
                break;
            case 3:
                ((PrintListFragment) obj).lambda$clickDeleteCloud$2(dialogInterface, i5);
                break;
            default:
                ((BluetoothConnectFragment) obj).lambda$check$0(dialogInterface, i5);
                break;
        }
    }
}
