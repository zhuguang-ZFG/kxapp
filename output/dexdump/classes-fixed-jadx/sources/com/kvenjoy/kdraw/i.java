package com.kvenjoy.kdraw;

import android.content.DialogInterface;
import com.kvenjoy.kdraw.data.SplashData;
import java.util.List;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final /* synthetic */ class i implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2691a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ HomeActivity f2692c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f2693d;

    public /* synthetic */ i(HomeActivity homeActivity, Object obj, int i5) {
        this.f2691a = i5;
        this.f2692c = homeActivity;
        this.f2693d = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i5) {
        int i6 = this.f2691a;
        HomeActivity homeActivity = this.f2692c;
        Object obj = this.f2693d;
        switch (i6) {
            case 0:
                homeActivity.lambda$showConfigDialog$3((List) obj, dialogInterface, i5);
                break;
            default:
                homeActivity.lambda$showChooseLanguage$2((SplashData) obj, dialogInterface, i5);
                break;
        }
    }
}
