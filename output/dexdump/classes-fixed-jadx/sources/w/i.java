package w;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import java.util.ArrayList;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f5384a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CharSequence f5388e;
    public PendingIntent f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5389g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Bundle f5391i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f5392j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f5393k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Notification f5394l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Deprecated
    public final ArrayList<String> f5395m;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList<h> f5385b = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList<l> f5386c = new ArrayList<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList<h> f5387d = new ArrayList<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f5390h = true;

    public i(Context context, String str) {
        Notification notification = new Notification();
        this.f5394l = notification;
        this.f5384a = context;
        this.f5392j = str;
        notification.when = System.currentTimeMillis();
        notification.audioStreamType = -1;
        this.f5389g = 0;
        this.f5395m = new ArrayList<>();
        this.f5393k = true;
    }

    public final Notification a() {
        j jVar = new j(this);
        jVar.f5397b.getClass();
        int i5 = Build.VERSION.SDK_INT;
        Notification.Builder builder = jVar.f5396a;
        if (i5 < 26 && i5 < 24) {
            builder.setExtras(jVar.f5398c);
        }
        return builder.build();
    }
}
