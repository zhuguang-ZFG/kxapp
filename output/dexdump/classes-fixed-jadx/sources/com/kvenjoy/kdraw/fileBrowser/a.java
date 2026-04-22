package com.kvenjoy.kdraw.fileBrowser;

import com.kvenjoy.kdraw.font.FontAdapter;
import java.util.Comparator;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final /* synthetic */ class a implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2629a;

    public /* synthetic */ a(int i5) {
        this.f2629a = i5;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f2629a) {
            case 0:
                return FileAdapter.lambda$new$0((FileItem) obj, (FileItem) obj2);
            default:
                return FontAdapter.lambda$sort$0((com.kvenjoy.drawsoft.lib.font.c) obj, (com.kvenjoy.drawsoft.lib.font.c) obj2);
        }
    }
}
