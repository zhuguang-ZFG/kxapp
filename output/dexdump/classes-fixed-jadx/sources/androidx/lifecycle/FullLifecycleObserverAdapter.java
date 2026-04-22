package androidx.lifecycle;

import androidx.lifecycle.f;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
class FullLifecycleObserverAdapter implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f1439a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f1440b;

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f1441a;

        static {
            int[] iArr = new int[f.b.values().length];
            f1441a = iArr;
            try {
                iArr[f.b.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1441a[f.b.ON_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1441a[f.b.ON_RESUME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f1441a[f.b.ON_PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f1441a[f.b.ON_STOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f1441a[f.b.ON_DESTROY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f1441a[f.b.ON_ANY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public FullLifecycleObserverAdapter(d dVar, h hVar) {
        this.f1439a = dVar;
        this.f1440b = hVar;
    }

    @Override // androidx.lifecycle.h
    public final void a(j jVar, f.b bVar) {
        int i5 = a.f1441a[bVar.ordinal()];
        d dVar = this.f1439a;
        switch (i5) {
            case 1:
                dVar.c();
                break;
            case 2:
                dVar.f();
                break;
            case 3:
                dVar.d();
                break;
            case 4:
                dVar.e();
                break;
            case 5:
                dVar.b();
                break;
            case 6:
                dVar.g();
                break;
            case 7:
                throw new IllegalArgumentException("ON_ANY must not been send by anybody");
        }
        h hVar = this.f1440b;
        if (hVar != null) {
            hVar.a(jVar, bVar);
        }
    }
}
