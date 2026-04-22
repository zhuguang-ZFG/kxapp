package com.kvenjoy.kdraw;

import com.alibaba.sdk.android.oss.internal.OSSAsyncTask;
import com.kvenjoy.kdraw.WaitingDialog;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final /* synthetic */ class j implements WaitingDialog.OnCancelListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2705a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ OSSAsyncTask f2706b;

    public /* synthetic */ j(OSSAsyncTask oSSAsyncTask, int i5) {
        this.f2705a = i5;
        this.f2706b = oSSAsyncTask;
    }

    @Override // com.kvenjoy.kdraw.WaitingDialog.OnCancelListener
    public final void onCancel() {
        int i5 = this.f2705a;
        OSSAsyncTask oSSAsyncTask = this.f2706b;
        switch (i5) {
            case 0:
                oSSAsyncTask.cancel();
                break;
            default:
                oSSAsyncTask.cancel();
                break;
        }
    }
}
