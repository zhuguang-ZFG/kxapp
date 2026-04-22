package com.kvenjoy.kdraw;

import android.content.DialogInterface;
import com.kvenjoy.kdraw.font.FontFragment;
import com.kvenjoy.kdraw.machine.PrintListFragment;
import com.kvenjoy.kdraw.picture.PictureFragment;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final /* synthetic */ class d0 implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2575a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2576c;

    public /* synthetic */ d0(int i5, Object obj) {
        this.f2575a = i5;
        this.f2576c = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i5) {
        int i6 = this.f2575a;
        Object obj = this.f2576c;
        switch (i6) {
            case 0:
                ((SplashActivity) obj).lambda$init$6(dialogInterface, i5);
                break;
            case 1:
                ((FontFragment) obj).lambda$uploadCloud$11(dialogInterface, i5);
                break;
            case 2:
                ((PrintListFragment) obj).lambda$clickDeleteLocal$1(dialogInterface, i5);
                break;
            default:
                ((PictureFragment) obj).lambda$showChoosePicture$3(dialogInterface, i5);
                break;
        }
    }
}
