package com.kvenjoy.kdraw.data;

import com.kvenjoy.drawsoft.lib.data.PageInfo;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
@m2.a
public abstract class BasicPageData {
    public PageInfo[] pageInfos;
    public int selectedPageInfoIndex;

    public boolean append(PageInfo pageInfo) {
        PageInfo[] pageInfoArr = this.pageInfos;
        if (pageInfoArr == null) {
            this.pageInfos = new PageInfo[]{pageInfo};
        } else {
            for (PageInfo pageInfo2 : pageInfoArr) {
                if (pageInfo2.name.equals(pageInfo.name)) {
                    return false;
                }
            }
            ArrayList arrayList = new ArrayList(Arrays.asList(this.pageInfos));
            arrayList.add(0, pageInfo);
            PageInfo[] pageInfoArr2 = new PageInfo[arrayList.size()];
            this.pageInfos = pageInfoArr2;
            arrayList.toArray(pageInfoArr2);
        }
        return true;
    }

    public abstract PageInfo[] createDefaultPage();

    public void delete(PageInfo pageInfo) {
        if (pageInfo == null) {
            return;
        }
        ArrayList arrayList = new ArrayList(Arrays.asList(this.pageInfos));
        int iIndexOf = arrayList.indexOf(pageInfo);
        if (arrayList.remove(pageInfo)) {
            if (this.selectedPageInfoIndex == iIndexOf) {
                this.selectedPageInfoIndex = arrayList.size() - 1;
            }
            PageInfo[] pageInfoArr = new PageInfo[arrayList.size()];
            this.pageInfos = pageInfoArr;
            arrayList.toArray(pageInfoArr);
        }
    }

    public PageInfo[] getPageInfos() {
        PageInfo[] pageInfoArr = this.pageInfos;
        if (pageInfoArr == null || pageInfoArr.length == 0) {
            this.pageInfos = createDefaultPage();
        }
        return this.pageInfos;
    }

    public PageInfo getSelectedPageInfo() {
        PageInfo[] pageInfos = getPageInfos();
        int iMin = Math.min(pageInfos.length - 1, this.selectedPageInfoIndex);
        this.selectedPageInfoIndex = iMin;
        return pageInfos[iMin];
    }
}
