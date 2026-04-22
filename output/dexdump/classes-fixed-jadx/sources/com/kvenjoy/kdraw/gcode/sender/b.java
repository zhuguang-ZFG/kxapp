package com.kvenjoy.kdraw.gcode.sender;

import c4.d;
import com.kvenjoy.kdraw.machine.WifiSettingsActivity;
import com.kvenjoy.kdraw.settings.machineSettings.ControllerFragment;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final /* synthetic */ class b implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2672a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2673c;

    public /* synthetic */ b(int i5, Object obj) {
        this.f2672a = i5;
        this.f2673c = obj;
    }

    @Override // c4.d
    public final void onEvent(c4.a aVar) {
        int i5 = this.f2672a;
        Object obj = this.f2673c;
        switch (i5) {
            case 0:
                ((CommandsSender) obj).provideNextCommand(aVar);
                break;
            case 1:
                ((WifiSettingsActivity) obj).lambda$onCreate$1(aVar);
                break;
            default:
                ((ControllerFragment) obj).lambda$new$0(aVar);
                break;
        }
    }
}
