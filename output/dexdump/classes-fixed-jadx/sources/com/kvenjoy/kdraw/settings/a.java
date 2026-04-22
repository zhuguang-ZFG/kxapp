package com.kvenjoy.kdraw.settings;

import android.view.View;
import com.kvenjoy.kdraw.HomeActivity;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final /* synthetic */ class a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2775a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2776c;

    public /* synthetic */ a(int i5, Object obj) {
        this.f2775a = i5;
        this.f2776c = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i5 = this.f2775a;
        Object obj = this.f2776c;
        switch (i5) {
            case 0:
                ((AxesHandler) obj).clickReset(view);
                break;
            case 1:
                ((CharsHandler) obj).clickRecommendFontMatrix(view);
                break;
            default:
                SoftwareHandler.lambda$new$6((HomeActivity) obj, view);
                break;
        }
    }
}
