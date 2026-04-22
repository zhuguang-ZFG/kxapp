package androidx.fragment.app;

import androidx.lifecycle.f;
import java.util.ArrayList;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public abstract class e0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1279b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1280c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1281d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1282e;
    public int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f1283g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f1284h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1285i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public CharSequence f1286j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f1287k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public CharSequence f1288l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ArrayList<String> f1289m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ArrayList<String> f1290n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<a> f1278a = new ArrayList<>();
    public boolean o = false;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1291a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Fragment f1292b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1293c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f1294d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f1295e;
        public int f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public f.c f1296g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public f.c f1297h;

        public a() {
        }

        public a(Fragment fragment, int i5) {
            this.f1291a = i5;
            this.f1292b = fragment;
            f.c cVar = f.c.RESUMED;
            this.f1296g = cVar;
            this.f1297h = cVar;
        }
    }

    public final void b(a aVar) {
        this.f1278a.add(aVar);
        aVar.f1293c = this.f1279b;
        aVar.f1294d = this.f1280c;
        aVar.f1295e = this.f1281d;
        aVar.f = this.f1282e;
    }

    public abstract void c(int i5, Fragment fragment, String str, int i6);

    public final void d(Fragment fragment, int i5) {
        if (i5 == 0) {
            throw new IllegalArgumentException("Must use non-zero containerViewId");
        }
        c(i5, fragment, null, 2);
    }
}
