package com.kvenjoy.kdraw.editor;

import com.kvenjoy.kdraw.editor.LoadTask;
import java.util.Map;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final /* synthetic */ class g implements LoadTask.Callback, androidx.activity.result.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ FontEditorActivity f2595c;

    public /* synthetic */ g(FontEditorActivity fontEditorActivity) {
        this.f2595c = fontEditorActivity;
    }

    @Override // androidx.activity.result.b
    public final void a(Object obj) {
        this.f2595c.lambda$onCreate$0((androidx.activity.result.a) obj);
    }

    @Override // com.kvenjoy.kdraw.editor.LoadTask.Callback
    public final void onLoaded(Map map, boolean z5) {
        this.f2595c.lambda$load$4(map, z5);
    }
}
