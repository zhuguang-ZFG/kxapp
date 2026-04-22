package u2;

import java.util.Queue;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5119a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b f5120b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public i f5121c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Queue<a> f5122d;

    public final void a() {
        this.f5119a = 1;
        this.f5122d = null;
        this.f5120b = null;
        this.f5121c = null;
    }

    public final void b(int i5) {
        if (i5 == 0) {
            i5 = 1;
        }
        this.f5119a = i5;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("state:");
        sb.append(androidx.activity.b.y(this.f5119a));
        sb.append(";");
        if (this.f5120b != null) {
            sb.append("auth scheme:");
            sb.append(this.f5120b.f());
            sb.append(";");
        }
        if (this.f5121c != null) {
            sb.append("credentials present");
        }
        return sb.toString();
    }
}
