package androidx.appcompat.widget;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f901a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f902b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f903c = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f904d = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f905e = 0;
    public int f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f906g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f907h = false;

    public final void a(int i5, int i6) {
        this.f903c = i5;
        this.f904d = i6;
        this.f907h = true;
        if (this.f906g) {
            if (i6 != Integer.MIN_VALUE) {
                this.f901a = i6;
            }
            if (i5 != Integer.MIN_VALUE) {
                this.f902b = i5;
                return;
            }
            return;
        }
        if (i5 != Integer.MIN_VALUE) {
            this.f901a = i5;
        }
        if (i6 != Integer.MIN_VALUE) {
            this.f902b = i6;
        }
    }
}
