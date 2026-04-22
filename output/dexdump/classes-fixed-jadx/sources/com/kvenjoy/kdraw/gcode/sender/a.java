package com.kvenjoy.kdraw.gcode.sender;

import c4.d;
import com.kvenjoy.kdraw.machine.CoreService;
import com.kvenjoy.kdraw.machine.WifiSettingsActivity;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final /* synthetic */ class a implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2670a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2671c;

    public /* synthetic */ a(int i5, Object obj) {
        this.f2670a = i5;
        this.f2671c = obj;
    }

    @Override // c4.d
    public final void onEvent(c4.a aVar) {
        int i5 = this.f2670a;
        Object obj = this.f2671c;
        switch (i5) {
            case 0:
                ((CommandsSender) obj).lambda$start$0(aVar);
                break;
            case 1:
                ((CoreService) obj).lambda$sendOfflinePrint$0(aVar);
                break;
            default:
                ((WifiSettingsActivity) obj).lambda$new$7(aVar);
                break;
        }
    }
}
