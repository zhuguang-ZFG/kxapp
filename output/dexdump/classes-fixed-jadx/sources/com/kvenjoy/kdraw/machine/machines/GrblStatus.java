package com.kvenjoy.kdraw.machine.machines;

import com.kvenjoy.kdraw.KDrawApp;
import com.kvenjoy.kdraw.R;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public enum GrblStatus {
    Alarm,
    Idle,
    Sleep,
    Run,
    Jog,
    Home,
    Hold,
    Door;

    @Override // java.lang.Enum
    public String toString() {
        int i5;
        switch (this) {
            case Alarm:
                i5 = R.string.alarm;
                break;
            case Idle:
                i5 = R.string.idle;
                break;
            case Sleep:
                i5 = R.string.sleep;
                break;
            case Run:
                i5 = R.string.running;
                break;
            case Jog:
                i5 = R.string.jogging;
                break;
            case Home:
                i5 = R.string.homing;
                break;
            case Hold:
                i5 = R.string.pause;
                break;
            default:
                i5 = 0;
                break;
        }
        return i5 != 0 ? KDrawApp.getContext().getString(i5) : super.toString();
    }
}
