package com.kvenjoy.kdraw.font;

import com.kvenjoy.kdraw.editor.CloudSettingsDialog;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final /* synthetic */ class i implements androidx.activity.result.b, CloudSettingsDialog.OnSetListener {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ FontFragment f2652c;

    public /* synthetic */ i(FontFragment fontFragment) {
        this.f2652c = fontFragment;
    }

    @Override // androidx.activity.result.b
    public final void a(Object obj) {
        this.f2652c.lambda$onCreate$0((androidx.activity.result.a) obj);
    }

    @Override // com.kvenjoy.kdraw.editor.CloudSettingsDialog.OnSetListener
    public final void onSet() {
        this.f2652c.uploadCloud();
    }
}
