package com.kvenjoy.kdraw.gcode.sender;

import c4.d;
import com.kvenjoy.kdraw.machine.MachineFragment;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final /* synthetic */ class c implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2674a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2675c;

    public /* synthetic */ c(int i5, Object obj) {
        this.f2674a = i5;
        this.f2675c = obj;
    }

    @Override // c4.d
    public final void onEvent(c4.a aVar) {
        int i5 = this.f2674a;
        Object obj = this.f2675c;
        switch (i5) {
            case 0:
                ((CommandsSender) obj).provideNextCommand(aVar);
                break;
            default:
                ((MachineFragment) obj).lambda$new$6(aVar);
                break;
        }
    }
}
