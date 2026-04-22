package com.kvenjoy.kdraw;

import com.kvenjoy.kdraw.net.NetUtils;
import q1.g;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final /* synthetic */ class f implements g.b, NetUtils.DataCallback {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ HomeActivity f2626c;

    public /* synthetic */ f(HomeActivity homeActivity) {
        this.f2626c = homeActivity;
    }

    @Override // com.kvenjoy.kdraw.net.NetUtils.DataCallback
    public final void httpCallback(Object obj) {
        this.f2626c.lambda$checkErrorLog$7(obj);
    }
}
