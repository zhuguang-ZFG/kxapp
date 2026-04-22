package o2;

import java.util.ArrayList;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class g {
    public static r2.b a(r2.b bVar, float f) {
        float fB;
        float fB2;
        char c6;
        float f5;
        float f6;
        float fSqrt;
        ArrayList arrayList = new ArrayList();
        arrayList.add(bVar);
        r2.b bVar2 = new r2.b(100, 100);
        while (!arrayList.isEmpty()) {
            int i5 = 0;
            r2.b bVar3 = (r2.b) arrayList.remove(0);
            int i6 = 2;
            int iD = bVar3.d() / 2;
            float fB3 = bVar3.b(0);
            float fB4 = bVar3.b(1);
            float fB5 = bVar3.b(bVar3.d() - 2);
            float fB6 = bVar3.b(bVar3.d() - 1);
            int i7 = bVar2.f4749b;
            if (i7 >= 2) {
                fB = bVar2.b(i7 - 2);
                fB2 = bVar2.b(bVar2.f4749b - 1);
            } else {
                fB = Float.NaN;
                fB2 = Float.NaN;
            }
            if (iD < 3) {
                if (fB3 != fB || fB4 != fB2) {
                    bVar2.a(fB3, fB4);
                }
                while (i6 < bVar3.d()) {
                    bVar2.a(bVar3.b(i6));
                    i6++;
                }
            } else {
                int i8 = -1;
                float f7 = 0.0f;
                int i9 = 1;
                while (i9 < iD - 1) {
                    int i10 = i9 * 2;
                    float fB7 = bVar3.b(i10);
                    float fB8 = bVar3.b(i10 + 1);
                    if (fB3 == fB5) {
                        fSqrt = Math.abs(fB7 - fB3);
                        f5 = fB3;
                        f6 = fB4;
                    } else {
                        float f8 = (fB6 - fB4) / (fB5 - fB3);
                        float fAbs = Math.abs(((fB7 * f8) - fB8) + (fB4 - (fB3 * f8)));
                        f5 = fB3;
                        f6 = fB4;
                        fSqrt = (float) (((double) fAbs) / Math.sqrt((f8 * f8) + 1.0f));
                    }
                    if (fSqrt > f7) {
                        f7 = fSqrt;
                        i8 = i9;
                    }
                    i9++;
                    fB3 = f5;
                    fB4 = f6;
                    i5 = 0;
                    i6 = 2;
                }
                if (f7 > f) {
                    arrayList.add(i5, bVar3.e(i8 * 2, bVar3.d()));
                    arrayList.add(i5, bVar3.e(i5, (i8 + 1) * 2));
                } else {
                    if (fB == fB3 && fB2 == fB4) {
                        c6 = 1;
                    } else {
                        float[] fArr = new float[i6];
                        fArr[i5] = fB3;
                        c6 = 1;
                        fArr[1] = fB4;
                        bVar2.a(fArr);
                    }
                    float[] fArr2 = new float[i6];
                    fArr2[i5] = fB5;
                    fArr2[c6] = fB6;
                    bVar2.a(fArr2);
                }
            }
        }
        return bVar2;
    }
}
