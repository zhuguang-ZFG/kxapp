package com.kvenjoy.kdraw.editor;

import com.kvenjoy.kdraw.editor.LoadTask;
import java.util.Map;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final /* synthetic */ class k implements LoadTask.Callback, androidx.activity.result.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f2605c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.appcompat.app.i f2606d;

    public /* synthetic */ k(androidx.appcompat.app.i iVar, int i5) {
        this.f2605c = i5;
        this.f2606d = iVar;
    }

    @Override // androidx.activity.result.b
    public final void a(Object obj) {
        int i5 = this.f2605c;
        androidx.appcompat.app.i iVar = this.f2606d;
        switch (i5) {
            case 1:
                ((AddCharsDialog) iVar).lambda$onCreate$0((androidx.activity.result.a) obj);
                break;
            case 2:
                ((FontEditorActivity) iVar).lambda$onCreate$1((androidx.activity.result.a) obj);
                break;
            default:
                ((FontEditorHomeActivity) iVar).lambda$onCreate$0((androidx.activity.result.a) obj);
                break;
        }
    }

    @Override // com.kvenjoy.kdraw.editor.LoadTask.Callback
    public final void onLoaded(Map map, boolean z5) {
        ((FontEditorFullScreenActivity) this.f2606d).lambda$load$1(map, z5);
    }
}
