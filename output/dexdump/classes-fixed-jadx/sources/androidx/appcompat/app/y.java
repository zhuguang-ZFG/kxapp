package androidx.appcompat.app;

import android.content.Context;
import android.location.LocationManager;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class y {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static y f300d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f301a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LocationManager f302b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f303c = new a();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f304a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f305b;
    }

    public y(Context context, LocationManager locationManager) {
        this.f301a = context;
        this.f302b = locationManager;
    }
}
