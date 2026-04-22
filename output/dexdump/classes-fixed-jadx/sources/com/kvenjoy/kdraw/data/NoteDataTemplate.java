package com.kvenjoy.kdraw.data;

import com.kvenjoy.drawsoft.lib.data.PageInfo;
import com.kvenjoy.drawsoft.lib.data.WordContentFormat;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
@m2.a
public class NoteDataTemplate extends BasicPageData {
    public WordContentFormat contentFormat = new WordContentFormat();

    @Override // com.kvenjoy.kdraw.data.BasicPageData
    public PageInfo[] createDefaultPage() {
        PageInfo pageInfo = new PageInfo("默认模板", 209.0f, 296.0f, 31.8f, 31.8f, 25.4f, 25.4f, 20, 95.0f, true);
        pageInfo.contentDir = 3;
        pageInfo.numShowPage = 1;
        pageInfo.showPageGap = 10;
        return new PageInfo[]{pageInfo};
    }
}
