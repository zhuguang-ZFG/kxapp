package com.kvenjoy.kdraw;

import com.alibaba.sdk.android.oss.model.GetObjectResult;
import com.alibaba.sdk.android.oss.model.ListObjectsResult;
import com.kvenjoy.kdraw.HomeActivity;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final /* synthetic */ class l implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2713a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2714c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f2715d;

    public /* synthetic */ l(int i5, Object obj, Object obj2) {
        this.f2713a = i5;
        this.f2714c = obj;
        this.f2715d = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i5 = this.f2713a;
        Object obj = this.f2715d;
        Object obj2 = this.f2714c;
        switch (i5) {
            case 0:
                ((HomeActivity.AnonymousClass1) obj2).lambda$onSuccess$0((ListObjectsResult) obj);
                break;
            case 1:
                ((HomeActivity.AnonymousClass2) obj2).lambda$onSuccess$0((GetObjectResult) obj);
                break;
            default:
                ((LoginActivity) obj2).lambda$onLoginCallback$7((JSONObject) obj);
                break;
        }
    }
}
