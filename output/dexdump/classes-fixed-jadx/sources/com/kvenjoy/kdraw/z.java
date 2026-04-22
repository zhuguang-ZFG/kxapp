package com.kvenjoy.kdraw;

import android.view.View;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final /* synthetic */ class z implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2840a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2841c;

    public /* synthetic */ z(int i5, Object obj) {
        this.f2840a = i5;
        this.f2841c = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i5 = this.f2840a;
        Object obj = this.f2841c;
        switch (i5) {
            case 0:
                ((LoginDialog) obj).clickLogin(view);
                break;
            case 1:
                ((LoseCharsDialog) obj).lambda$onCreateView$0(view);
                break;
            default:
                ((SubmitActivity) obj).clickClose(view);
                break;
        }
    }
}
