package com.kvenjoy.kdraw;

import java.util.Map;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final /* synthetic */ class e0 implements androidx.activity.result.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f2580c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SplashActivity f2581d;

    public /* synthetic */ e0(SplashActivity splashActivity, int i5) {
        this.f2580c = i5;
        this.f2581d = splashActivity;
    }

    @Override // androidx.activity.result.b
    public final void a(Object obj) {
        int i5 = this.f2580c;
        SplashActivity splashActivity = this.f2581d;
        switch (i5) {
            case 0:
                splashActivity.lambda$onCreate$0((androidx.activity.result.a) obj);
                break;
            default:
                splashActivity.lambda$onCreate$3((Map) obj);
                break;
        }
    }
}
