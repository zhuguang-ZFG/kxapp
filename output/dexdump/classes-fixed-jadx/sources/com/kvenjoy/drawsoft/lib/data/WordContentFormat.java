package com.kvenjoy.drawsoft.lib.data;

import d4.b;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
@m2.a
public class WordContentFormat {
    public transient int firstLineEndIndex;
    public String charset = "GBK";
    public boolean autoGp = true;
    public int gpNum = 1;
    public LineAlign firstLineAlign = LineAlign.NONE;

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public WordContentFormat m3clone() {
        WordContentFormat wordContentFormat = new WordContentFormat();
        wordContentFormat.charset = this.charset;
        wordContentFormat.autoGp = this.autoGp;
        wordContentFormat.gpNum = this.gpNum;
        wordContentFormat.firstLineAlign = this.firstLineAlign;
        return wordContentFormat;
    }

    public void write(b bVar) {
        bVar.m(this.charset);
        bVar.f2962a.o(this.autoGp ? (byte) 1 : (byte) 0);
        bVar.l(this.gpNum);
        bVar.m(this.firstLineAlign.name());
    }

    public void read(b bVar) {
        boolean z5;
        this.charset = bVar.f();
        if (bVar.f2962a.d() != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.autoGp = z5;
        this.gpNum = bVar.e();
        this.firstLineAlign = LineAlign.valueOf(bVar.f());
    }
}
