package com.kvenjoy.kdraw.svg.text;

import com.kvenjoy.drawsoft.lib.data.PageInfo;
import com.kvenjoy.drawsoft.lib.font.f;
import com.kvenjoy.drawsoft.lib.font.j;
import com.kvenjoy.kdraw.data.Settings;
import com.kvenjoy.kdraw.svg.SVG;
import java.util.ArrayList;
import java.util.List;
import o2.b;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class GFontTextCreater implements TextCreater {
    @Override // com.kvenjoy.kdraw.svg.text.TextCreater
    public final /* synthetic */ void applyAnchor(List list, SVG.Style.TextAnchor textAnchor) {
        a.a(this, list, textAnchor);
    }

    @Override // com.kvenjoy.kdraw.svg.text.TextCreater
    public List<j> createSpan(String str, b bVar, float f, String str2, SVG.Style.TextAnchor textAnchor) {
        ArrayList arrayList = new ArrayList();
        PageInfo pageInfo = new PageInfo();
        pageInfo.pageWidth = 2.14748365E9f;
        pageInfo.pageHeight = 2.14748365E9f;
        pageInfo.fontSize = 100.0f;
        pageInfo.lineGap = f;
        Settings.getInst().applyFontToPage(pageInfo);
        f.e(str, pageInfo, arrayList);
        if (arrayList.isEmpty()) {
            return null;
        }
        c.a.j(arrayList, bVar);
        applyAnchor(arrayList, textAnchor);
        return arrayList;
    }

    @Override // com.kvenjoy.kdraw.svg.text.TextCreater
    public final /* synthetic */ void endText() {
        a.b(this);
    }

    @Override // com.kvenjoy.kdraw.svg.text.TextCreater
    public final /* synthetic */ void startText(String str, float f, b bVar) {
        a.c(this, str, f, bVar);
    }
}
