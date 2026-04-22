package com.kvenjoy.kdraw.font;

import com.kvenjoy.kdraw.machine.WifiSettingsActivity;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2640a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2641c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f2642d;

    public /* synthetic */ c(int i5, Object obj, Object obj2) {
        this.f2640a = i5;
        this.f2641c = obj;
        this.f2642d = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i5 = this.f2640a;
        Object obj = this.f2642d;
        Object obj2 = this.f2641c;
        switch (i5) {
            case 0:
                ((FontFragment) obj2).lambda$uploadCloud$12(obj);
                break;
            default:
                ((WifiSettingsActivity) obj2).lambda$new$5((String) obj);
                break;
        }
    }
}
