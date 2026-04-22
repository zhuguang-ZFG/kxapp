package com.kvenjoy.kdraw;

import android.graphics.Bitmap;
import android.view.KeyEvent;
import com.kvenjoy.kdraw.VeryImage;
import com.kvenjoy.kdraw.net.NetUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final /* synthetic */ class u implements androidx.activity.result.b, NetUtils.JsonCallback, VeryImage.Callback {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ KeyEvent.Callback f2831c;

    public /* synthetic */ u(KeyEvent.Callback callback) {
        this.f2831c = callback;
    }

    @Override // androidx.activity.result.b
    public final void a(Object obj) {
        ((LoginActivity) this.f2831c).lambda$onCreate$5((androidx.activity.result.a) obj);
    }

    @Override // com.kvenjoy.kdraw.net.NetUtils.JsonCallback
    public final void httpCallback(JSONObject jSONObject) {
        ((LoginActivity) this.f2831c).onLoginCallback(jSONObject);
    }

    @Override // com.kvenjoy.kdraw.VeryImage.Callback
    public final void setImageBitmap(Bitmap bitmap) {
        ((VeryImage) this.f2831c).setImageBitmap(bitmap);
    }
}
