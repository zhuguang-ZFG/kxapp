package r2;

import java.util.Arrays;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float[] f4748a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4749b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4750c;

    public static class a extends b {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f4751d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f4752e;

        @Override // r2.b
        public final void a(float... fArr) {
            throw null;
        }

        @Override // r2.b
        public final float b(int i5) {
            return super.b(i5 + this.f4751d);
        }

        @Override // r2.b
        public final int d() {
            return this.f4752e - this.f4751d;
        }

        @Override // r2.b
        public final a e(int i5, int i6) {
            a aVar = new a();
            aVar.f4748a = this.f4748a;
            aVar.f4751d = i5 + this.f4751d;
            aVar.f4752e = i6 + this.f4751d;
            aVar.f4749b = this.f4749b;
            return aVar;
        }

        @Override // r2.b
        public final float[] c() {
            int i5 = this.f4752e;
            int i6 = this.f4751d;
            float[] fArr = new float[i5 - i6];
            System.arraycopy(this.f4748a, i6, fArr, 0, i5 - i6);
            return fArr;
        }
    }

    public b() {
        this(10, 10);
    }

    public b(int i5, int i6) {
        this.f4748a = new float[i5];
        this.f4750c = i6;
    }

    public void a(float... fArr) {
        int length = fArr.length;
        int length2 = this.f4748a.length;
        int i5 = this.f4749b;
        if (i5 + length > length2) {
            this.f4748a = Arrays.copyOf(this.f4748a, length2 + Math.max(length2 - i5, this.f4750c));
        }
        for (float f : fArr) {
            float[] fArr2 = this.f4748a;
            int i6 = this.f4749b;
            this.f4749b = i6 + 1;
            fArr2[i6] = f;
        }
    }

    public float b(int i5) {
        if (i5 <= this.f4749b - 1) {
            return this.f4748a[i5];
        }
        StringBuilder sb = new StringBuilder("index ");
        sb.append(i5);
        sb.append(" > ");
        sb.append(this.f4749b - 1);
        throw new ArrayIndexOutOfBoundsException(sb.toString());
    }

    public float[] c() {
        int i5 = this.f4749b;
        float[] fArr = new float[i5];
        System.arraycopy(this.f4748a, 0, fArr, 0, i5);
        return fArr;
    }

    public int d() {
        return this.f4749b;
    }

    public a e(int i5, int i6) {
        a aVar = new a();
        aVar.f4748a = this.f4748a;
        aVar.f4751d = i5;
        aVar.f4752e = i6;
        aVar.f4749b = this.f4749b;
        return aVar;
    }
}
