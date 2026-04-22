package com.kvenjoy.kdraw.net;

import android.content.Context;
import com.kvenjoy.kdraw.HomeActivity;
import com.kvenjoy.kdraw.net.NetUtils;
import com.kvenjoy.kdraw.settings.SoftwareHandler;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final /* synthetic */ class a implements NetUtils.JsonCallback {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f2751c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f2752d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f2753e;
    public final /* synthetic */ Object f;

    public /* synthetic */ a(Object obj, Object obj2, Object obj3, int i5) {
        this.f2751c = i5;
        this.f2752d = obj;
        this.f2753e = obj2;
        this.f = obj3;
    }

    @Override // com.kvenjoy.kdraw.net.NetUtils.JsonCallback
    public final void httpCallback(JSONObject jSONObject) {
        int i5 = this.f2751c;
        Object obj = this.f;
        Object obj2 = this.f2753e;
        Object obj3 = this.f2752d;
        switch (i5) {
            case 0:
                ((NetUtils) obj3).lambda$asyncLogin$0((String) obj2, (NetUtils.JsonCallback) obj, jSONObject);
                break;
            default:
                ((SoftwareHandler) obj3).lambda$new$3((HomeActivity) obj2, (Context) obj, jSONObject);
                break;
        }
    }
}
