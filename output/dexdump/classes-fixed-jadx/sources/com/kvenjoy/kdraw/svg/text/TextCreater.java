package com.kvenjoy.kdraw.svg.text;

import com.kvenjoy.drawsoft.lib.font.j;
import com.kvenjoy.kdraw.svg.SVG;
import java.util.List;
import o2.b;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public interface TextCreater {
    void applyAnchor(List<j> list, SVG.Style.TextAnchor textAnchor);

    List<j> createSpan(String str, b bVar, float f, String str2, SVG.Style.TextAnchor textAnchor);

    void endText();

    void startText(String str, float f, b bVar);
}
