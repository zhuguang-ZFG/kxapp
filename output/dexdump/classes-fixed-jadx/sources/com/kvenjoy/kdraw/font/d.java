package com.kvenjoy.kdraw.font;

import com.kvenjoy.kdraw.editor.CloudSettingsDialog;
import com.kvenjoy.kdraw.net.NetUtils;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final /* synthetic */ class d implements NetUtils.DataCallback, CloudSettingsDialog.OnSetListener {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ FontFragment f2643c;

    public /* synthetic */ d(FontFragment fontFragment) {
        this.f2643c = fontFragment;
    }

    @Override // com.kvenjoy.kdraw.net.NetUtils.DataCallback
    public final void httpCallback(Object obj) {
        this.f2643c.lambda$uploadCloud$13(obj);
    }

    @Override // com.kvenjoy.kdraw.editor.CloudSettingsDialog.OnSetListener
    public final void onSet() {
        this.f2643c.lambda$loadFont$3();
    }
}
