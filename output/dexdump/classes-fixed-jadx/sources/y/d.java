package y;

import java.util.ArrayList;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f6048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float[] f6049b;

    public d(int i5, int i6) {
        this.f6048a = new int[]{i5, i6};
        this.f6049b = new float[]{0.0f, 1.0f};
    }

    public d(int i5, int i6, int i7) {
        this.f6048a = new int[]{i5, i6, i7};
        this.f6049b = new float[]{0.0f, 0.5f, 1.0f};
    }

    public d(ArrayList arrayList, ArrayList arrayList2) {
        int size = arrayList.size();
        this.f6048a = new int[size];
        this.f6049b = new float[size];
        for (int i5 = 0; i5 < size; i5++) {
            this.f6048a[i5] = ((Integer) arrayList.get(i5)).intValue();
            this.f6049b[i5] = ((Float) arrayList2.get(i5)).floatValue();
        }
    }
}
