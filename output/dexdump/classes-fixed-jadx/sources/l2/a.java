package l2;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3805a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3806b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3807c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3808d;

    public a(int i5, int i6) {
        if (i5 < 0) {
            throw new IndexOutOfBoundsException("Lower bound cannot be negative");
        }
        if (i5 > i6) {
            throw new IndexOutOfBoundsException("Lower bound cannot be greater then upper bound");
        }
        this.f3806b = i5;
        this.f3807c = i6;
        this.f3808d = i5;
    }

    public final boolean a() {
        return this.f3808d >= this.f3807c;
    }

    public final void b(int i5) {
        int i6 = this.f3806b;
        if (i5 < i6) {
            throw new IndexOutOfBoundsException("pos: " + i5 + " < lowerBound: " + i6);
        }
        int i7 = this.f3807c;
        if (i5 <= i7) {
            this.f3808d = i5;
            return;
        }
        throw new IndexOutOfBoundsException("pos: " + i5 + " > upperBound: " + i7);
    }

    public a(int i5, int i6, int i7) {
        this.f3806b = i5;
        this.f3807c = i6;
        this.f3808d = i7;
    }

    public final String toString() {
        switch (this.f3805a) {
            case 1:
                return "[" + Integer.toString(this.f3806b) + '>' + Integer.toString(this.f3808d) + '>' + Integer.toString(this.f3807c) + ']';
            default:
                return super.toString();
        }
    }
}
