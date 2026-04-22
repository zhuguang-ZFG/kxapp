package f0;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class d implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3143a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f3144b;

    public /* synthetic */ d(int i5) {
        if (i5 <= 0) {
            throw new IllegalArgumentException("The max pool size must be > 0");
        }
        this.f3144b = new Object[i5];
    }

    @Override // f0.c
    public boolean a(Object obj) {
        int i5;
        Object obj2;
        boolean z5;
        int i6 = 0;
        while (true) {
            i5 = this.f3143a;
            obj2 = this.f3144b;
            if (i6 >= i5) {
                z5 = false;
                break;
            }
            if (((Object[]) obj2)[i6] == obj) {
                z5 = true;
                break;
            }
            i6++;
        }
        if (z5) {
            throw new IllegalStateException("Already in the pool!");
        }
        if (i5 >= ((Object[]) obj2).length) {
            return false;
        }
        ((Object[]) obj2)[i5] = obj;
        this.f3143a = i5 + 1;
        return true;
    }

    @Override // f0.c
    public Object b() {
        int i5 = this.f3143a;
        if (i5 <= 0) {
            return null;
        }
        int i6 = i5 - 1;
        Object obj = this.f3144b;
        Object obj2 = ((Object[]) obj)[i6];
        ((Object[]) obj)[i6] = null;
        this.f3143a = i5 - 1;
        return obj2;
    }

    public final int c() {
        if ((this.f3143a & 128) != 0) {
            return ((int[]) this.f3144b)[7];
        }
        return 65535;
    }

    public final void d(int i5, int i6) {
        if (i5 >= 0) {
            int[] iArr = (int[]) this.f3144b;
            if (i5 >= iArr.length) {
                return;
            }
            this.f3143a = (1 << i5) | this.f3143a;
            iArr[i5] = i6;
        }
    }
}
