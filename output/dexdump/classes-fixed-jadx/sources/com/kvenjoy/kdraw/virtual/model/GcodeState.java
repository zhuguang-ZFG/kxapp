package com.kvenjoy.kdraw.virtual.model;

import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import o2.k;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class GcodeState {
    public k currentPoint;
    public Plane plane;
    public float speed;
    public boolean isMetric = true;
    public boolean inAbsoluteMode = true;
    public boolean inAbsoluteIJKMode = false;
    public String lastGcodeCommand = GcodePreprocessorUtils.EMPTY;
    public int commandNumber = 0;

    public GcodeState copy() {
        GcodeState gcodeState = new GcodeState();
        gcodeState.plane = this.plane;
        gcodeState.isMetric = this.isMetric;
        gcodeState.inAbsoluteMode = this.inAbsoluteMode;
        gcodeState.inAbsoluteIJKMode = this.inAbsoluteIJKMode;
        gcodeState.lastGcodeCommand = this.lastGcodeCommand;
        if (this.currentPoint != null) {
            k kVar = this.currentPoint;
            gcodeState.currentPoint = new k(kVar.f4116x, kVar.f4117y, kVar.f4118z);
        }
        gcodeState.speed = this.speed;
        gcodeState.commandNumber = this.commandNumber;
        return gcodeState;
    }
}
