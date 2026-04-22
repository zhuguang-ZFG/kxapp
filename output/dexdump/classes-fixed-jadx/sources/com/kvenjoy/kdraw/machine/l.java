package com.kvenjoy.kdraw.machine;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final /* synthetic */ class l implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2744a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ WifiSettingsActivity f2745c;

    public /* synthetic */ l(WifiSettingsActivity wifiSettingsActivity, int i5) {
        this.f2744a = i5;
        this.f2745c = wifiSettingsActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i5 = this.f2744a;
        WifiSettingsActivity wifiSettingsActivity = this.f2745c;
        switch (i5) {
            case 0:
                wifiSettingsActivity.lambda$onCreate$0();
                break;
            default:
                wifiSettingsActivity.lambda$new$6();
                break;
        }
    }
}
