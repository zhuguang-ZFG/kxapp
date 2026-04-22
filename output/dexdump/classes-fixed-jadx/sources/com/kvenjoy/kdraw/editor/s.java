package com.kvenjoy.kdraw.editor;

import android.view.View;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final /* synthetic */ class s implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2621a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2622c;

    public /* synthetic */ s(int i5, Object obj) {
        this.f2621a = i5;
        this.f2622c = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i5 = this.f2621a;
        Object obj = this.f2622c;
        switch (i5) {
            case 0:
                ((LocalFontActionDialog) obj).lambda$new$1(view);
                break;
            case 1:
                ((AddCharsDialog) obj).clickImport(view);
                break;
            default:
                ((CloudSettingsDialog) obj).lambda$new$1(view);
                break;
        }
    }
}
