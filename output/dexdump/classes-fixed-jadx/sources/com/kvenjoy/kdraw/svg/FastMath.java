package com.kvenjoy.kdraw.svg;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class FastMath {
    public static int round(float f) {
        return (int) ((((long) (f * 1.6777216E7f)) + 8388608) >> 24);
    }
}
