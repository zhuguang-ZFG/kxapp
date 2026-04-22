package com.kvenjoy.kdraw.editor;

import com.kvenjoy.kdraw.font.FontFragment;
import com.kvenjoy.kdraw.font.FontLocation;
import com.kvenjoy.kdraw.net.NetUtils;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final /* synthetic */ class q implements NetUtils.DataCallback {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f2616c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FontLocation f2617d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f2618e;

    public /* synthetic */ q(Object obj, FontLocation fontLocation, int i5) {
        this.f2616c = i5;
        this.f2618e = obj;
        this.f2617d = fontLocation;
    }

    @Override // com.kvenjoy.kdraw.net.NetUtils.DataCallback
    public final void httpCallback(Object obj) {
        int i5 = this.f2616c;
        FontLocation fontLocation = this.f2617d;
        Object obj2 = this.f2618e;
        switch (i5) {
            case 0:
                ((FontEditorHomeActivity) obj2).lambda$loadFont$9(fontLocation, obj);
                break;
            default:
                ((FontFragment) obj2).lambda$loadFont$6(fontLocation, obj);
                break;
        }
    }
}
