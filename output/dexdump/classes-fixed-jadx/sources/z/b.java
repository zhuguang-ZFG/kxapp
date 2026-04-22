package z;

import android.graphics.Insets;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f6169e = new b(0, 0, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6170a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6171b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f6172c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f6173d;

    public b(int i5, int i6, int i7, int i8) {
        this.f6170a = i5;
        this.f6171b = i6;
        this.f6172c = i7;
        this.f6173d = i8;
    }

    public static b a(int i5, int i6, int i7, int i8) {
        return (i5 == 0 && i6 == 0 && i7 == 0 && i8 == 0) ? f6169e : new b(i5, i6, i7, i8);
    }

    public final Insets b() {
        return Insets.of(this.f6170a, this.f6171b, this.f6172c, this.f6173d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return this.f6173d == bVar.f6173d && this.f6170a == bVar.f6170a && this.f6172c == bVar.f6172c && this.f6171b == bVar.f6171b;
    }

    public final int hashCode() {
        return (((((this.f6170a * 31) + this.f6171b) * 31) + this.f6172c) * 31) + this.f6173d;
    }

    public final String toString() {
        return "Insets{left=" + this.f6170a + ", top=" + this.f6171b + ", right=" + this.f6172c + ", bottom=" + this.f6173d + '}';
    }
}
