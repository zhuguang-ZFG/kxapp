package androidx.appcompat.widget;

import android.content.ClipData;
import android.content.ClipDescription;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.InputContentInfo;
import g0.c;
import i0.f;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class t implements i0.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f909a;

    public t(View view) {
        this.f909a = view;
    }

    public final boolean a(i0.f fVar, int i5, Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 25 && (i5 & 1) != 0) {
            try {
                fVar.f3411a.d();
                InputContentInfo inputContentInfo = (InputContentInfo) fVar.f3411a.b();
                bundle = bundle == null ? new Bundle() : new Bundle(bundle);
                bundle.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", inputContentInfo);
            } catch (Exception e5) {
                Log.w("ReceiveContent", "Can't insert content from IME; requestPermission() failed", e5);
                return false;
            }
        }
        ClipDescription clipDescriptionA = fVar.f3411a.a();
        f.c cVar = fVar.f3411a;
        c.a aVar = new c.a(new ClipData(clipDescriptionA, new ClipData.Item(cVar.c())), 2);
        aVar.f3190d = cVar.e();
        aVar.f3191e = bundle;
        return g0.p.j(this.f909a, new g0.c(aVar)) == null;
    }
}
