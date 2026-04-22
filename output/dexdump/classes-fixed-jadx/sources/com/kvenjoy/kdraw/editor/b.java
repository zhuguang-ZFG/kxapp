package com.kvenjoy.kdraw.editor;

import com.kvenjoy.drawsoft.lib.font.c;
import com.kvenjoy.kdraw.editor.NewFontDialog;
import com.kvenjoy.kdraw.net.NetUtils;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final /* synthetic */ class b implements NetUtils.DataCallback, NewFontDialog.Callback, c.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2585c;

    public /* synthetic */ b(Object obj) {
        this.f2585c = obj;
    }

    @Override // com.kvenjoy.kdraw.editor.NewFontDialog.Callback
    public final void create(com.kvenjoy.drawsoft.lib.font.c cVar) {
        ((FontEditorHomeActivity) this.f2585c).lambda$onCreate$3(cVar);
    }

    @Override // com.kvenjoy.kdraw.net.NetUtils.DataCallback
    public final void httpCallback(Object obj) {
        ((CloudSettingsDialog) this.f2585c).lambda$doRegister$3(obj);
    }
}
