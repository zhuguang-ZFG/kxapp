package com.alibaba.sdk.android.oss.model;

import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class Range {
    public static final long INFINITE = -1;
    private long begin;
    private long end;

    public Range(long j5, long j6) {
        setBegin(j5);
        setEnd(j6);
    }

    public boolean checkIsValid() {
        long j5 = this.begin;
        if (j5 >= -1) {
            long j6 = this.end;
            if (j6 >= -1) {
                return j5 < 0 || j6 < 0 || j5 <= j6;
            }
        }
        return false;
    }

    public long getBegin() {
        return this.begin;
    }

    public long getEnd() {
        return this.end;
    }

    public void setBegin(long j5) {
        this.begin = j5;
    }

    public void setEnd(long j5) {
        this.end = j5;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("bytes=");
        long j5 = this.begin;
        String strValueOf = GcodePreprocessorUtils.EMPTY;
        sb.append(j5 == -1 ? GcodePreprocessorUtils.EMPTY : String.valueOf(j5));
        sb.append("-");
        long j6 = this.end;
        if (j6 != -1) {
            strValueOf = String.valueOf(j6);
        }
        sb.append(strValueOf);
        return sb.toString();
    }
}
