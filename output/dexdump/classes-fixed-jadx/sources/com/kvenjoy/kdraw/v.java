package com.kvenjoy.kdraw;

import com.kvenjoy.kdraw.grid.EditGridFormatFragment;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final /* synthetic */ class v implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2832a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2833c;

    public /* synthetic */ v(int i5, Object obj) {
        this.f2832a = i5;
        this.f2833c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i5 = this.f2832a;
        Object obj = this.f2833c;
        switch (i5) {
            case 0:
                LoginActivity.lambda$getNotice$8(obj);
                break;
            default:
                ((EditGridFormatFragment) obj).lambda$onCreateView$1();
                break;
        }
    }
}
