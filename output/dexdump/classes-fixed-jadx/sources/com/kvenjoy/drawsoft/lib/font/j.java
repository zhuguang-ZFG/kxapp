package com.kvenjoy.drawsoft.lib.font;

import com.kvenjoy.drawsoft.lib.font.i;
import com.kvenjoy.kdraw.AndroidMatrix;
import java.util.Arrays;
import o2.d;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2535a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2536b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float[] f2537c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f2538d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f2539e;
    public float f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public a f2540g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2541h;

    public interface a {
    }

    public interface b {
    }

    public static class c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final int[] f2542d = {2, 2, 6};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2543a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f2544b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final j f2545c;

        public c(j jVar) {
            this.f2545c = jVar;
        }

        public final byte b(float[] fArr) {
            j jVar = this.f2545c;
            byte b6 = jVar.f2538d[this.f2543a];
            int i5 = f2542d[b6];
            for (int i6 = 0; i6 < i5; i6++) {
                fArr[i6] = jVar.f2537c[this.f2544b + i6];
            }
            a(fArr);
            return b6;
        }

        public final boolean c() {
            return this.f2543a >= this.f2545c.f2536b;
        }

        public final void d() {
            byte[] bArr = this.f2545c.f2538d;
            int i5 = this.f2543a;
            this.f2543a = i5 + 1;
            this.f2544b += f2542d[bArr[i5]];
        }

        public void a(float[] fArr) {
            a aVar = this.f2545c.f2540g;
            if (aVar != null) {
                l2.c cVar = (l2.c) aVar;
                boolean z5 = cVar.f3814c;
                boolean z6 = cVar.f3813b;
                boolean z7 = cVar.f3812a;
                if (z7 || z6 || z5) {
                    int length = fArr.length;
                    for (int i5 = 0; i5 < length; i5 += 2) {
                        float f = fArr[i5];
                        int i6 = i5 + 1;
                        float f5 = fArr[i6];
                        if (z7) {
                            f5 = f;
                            f = f5;
                        }
                        if (z6) {
                            f *= -1.0f;
                        }
                        if (z5) {
                            f5 *= -1.0f;
                        }
                        fArr[i5] = f;
                        fArr[i6] = f5;
                    }
                }
            }
        }
    }

    public j() {
        this(new float[10], new byte[10], 0, 0);
    }

    public j(float[] fArr, byte[] bArr) {
        this(fArr, bArr, fArr.length, bArr.length);
    }

    public j(float[] fArr, byte[] bArr, int i5, int i6) {
        this.f2537c = fArr;
        this.f2538d = bArr;
        this.f2535a = i5;
        this.f2536b = i6;
    }

    public static float c(o2.a<o2.j> aVar) {
        float fDst = 0.0f;
        for (int i5 = 0; i5 < 30; i5++) {
            aVar.f4099c.set(aVar.f4100d);
            aVar.a(aVar.f4100d, i5 / (30 - 1.0f));
            if (i5 > 0) {
                fDst = aVar.f4099c.dst(aVar.f4100d) + fDst;
            }
        }
        return 1.0f / (fDst * 3.0f);
    }

    public static void h(o2.i iVar, float f, float f5) {
        float f6 = iVar.f4110a;
        if (f6 > f || Float.isNaN(f6)) {
            iVar.f4110a = f;
        }
        float f7 = iVar.f4112c;
        if (f7 < f || Float.isNaN(f7)) {
            iVar.f4112c = f;
        }
        float f8 = iVar.f4111b;
        if (f8 > f5 || Float.isNaN(f8)) {
            iVar.f4111b = f5;
        }
        float f9 = iVar.f4113d;
        if (f9 < f5 || Float.isNaN(f9)) {
            iVar.f4113d = f5;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static j r(j jVar, float f) {
        if (f <= 0.0f) {
            return jVar;
        }
        j jVar2 = new j();
        float[] fArr = new float[6];
        r2.b bVar = new r2.b();
        c cVarJ = jVar.j();
        while (!cVarJ.c()) {
            byte b6 = cVarJ.b(fArr);
            if (b6 == 0) {
                if (!(bVar.f4749b == 0)) {
                    r2.b bVarA = o2.g.a(bVar, f);
                    for (int i5 = 0; i5 < bVarA.f4749b - 1; i5 += 2) {
                        jVar2.k(bVarA.b(i5), bVarA.b(i5 + 1));
                    }
                    bVar.f4749b = 0;
                }
                if (b6 == 2) {
                    jVar2.f(fArr[0], fArr[1], fArr[2], fArr[3], fArr[4], fArr[5]);
                } else {
                    jVar2.l(fArr[0], fArr[1]);
                }
            } else if (b6 == 1) {
                bVar.a(fArr[0], fArr[1]);
            } else if (b6 != 2) {
            }
            cVarJ.d();
        }
        if (!(bVar.f4749b == 0)) {
            r2.b bVarA2 = o2.g.a(bVar, f);
            for (int i6 = 0; i6 < bVarA2.f4749b - 1; i6 += 2) {
                jVar2.k(bVarA2.b(i6), bVarA2.b(i6 + 1));
            }
            bVar.f4749b = 0;
        }
        return jVar2;
    }

    public void a(o2.b bVar) {
        bVar.mapPoints(this.f2537c);
    }

    public final void b(float f, float f5, float f6, boolean z5, boolean z6, float f7, float f8) {
        float f9;
        float f10;
        float f11;
        double d5;
        float f12 = f6;
        if (this.f2539e == f7 && this.f == f8) {
            return;
        }
        if (f == 0.0f || f5 == 0.0f) {
            k(f7, f8);
            return;
        }
        float fAbs = Math.abs(f);
        float fAbs2 = Math.abs(f5);
        double radians = (float) Math.toRadians(((double) f12) % 360.0d);
        float fCos = (float) Math.cos(radians);
        float fSin = (float) Math.sin(radians);
        float f13 = (this.f2539e - f7) / 2.0f;
        float f14 = (this.f - f8) / 2.0f;
        float f15 = (fSin * f14) + (fCos * f13);
        float f16 = (f14 * fCos) + ((-fSin) * f13);
        float f17 = fAbs * fAbs;
        float f18 = fAbs2 * fAbs2;
        float f19 = f15 * f15;
        float f20 = f16 * f16;
        float f21 = (f20 / f18) + (f19 / f17);
        if (f21 > 1.0f) {
            double d6 = f21;
            f9 = fCos;
            fAbs *= (float) Math.sqrt(d6);
            fAbs2 *= (float) Math.sqrt(d6);
            f17 = fAbs * fAbs;
            f18 = fAbs2 * fAbs2;
        } else {
            f9 = fCos;
        }
        float f22 = z5 == z6 ? -1 : 1;
        float f23 = f17 * f18;
        float f24 = f17 * f20;
        float f25 = f18 * f19;
        float f26 = ((f23 - f24) - f25) / (f24 + f25);
        if (f26 < 0.0f) {
            f26 = 0.0f;
        }
        float fSqrt = (float) (Math.sqrt(f26) * ((double) f22));
        float f27 = ((fAbs * f16) / fAbs2) * fSqrt;
        float f28 = fSqrt * (-((fAbs2 * f15) / fAbs));
        float f29 = ((f9 * f27) - (fSin * f28)) + ((this.f2539e + f7) / 2.0f);
        float f30 = (f9 * f28) + (fSin * f27) + ((this.f + f8) / 2.0f);
        float f31 = (f15 - f27) / fAbs;
        float f32 = (f16 - f28) / fAbs2;
        float f33 = ((-f15) - f27) / fAbs;
        float f34 = ((-f16) - f28) / fAbs2;
        float f35 = fAbs;
        float fSqrt2 = (float) Math.sqrt((f32 * f32) + (f31 * f31));
        if (f32 < 0.0f) {
            f10 = f34;
            f11 = -1.0f;
        } else {
            f10 = f34;
            f11 = 1.0f;
        }
        float degrees = (float) Math.toDegrees(Math.acos(f31 / fSqrt2) * ((double) f11));
        double degrees2 = Math.toDegrees(Math.acos(((f32 * f10) + (f31 * f33)) / ((float) Math.sqrt(((f10 * f10) + (f33 * f33)) * r14))) * ((double) ((f31 * f10) - (f32 * f33) < 0.0f ? -1.0f : 1.0f)));
        if (z6 || degrees2 <= 0.0d) {
            d5 = 360.0d;
            if (z6 && degrees2 < 0.0d) {
                degrees2 += 360.0d;
            }
        } else {
            d5 = 360.0d;
            degrees2 -= 360.0d;
        }
        double d7 = degrees2 % d5;
        int iCeil = (int) Math.ceil(Math.abs(d7) / 90.0d);
        double radians2 = Math.toRadians(degrees % 360.0f);
        float radians3 = (float) (Math.toRadians(d7) / ((double) iCeil));
        double d8 = radians3;
        double d9 = d8 / 2.0d;
        double dSin = (Math.sin(d9) * 1.3333333333333333d) / (Math.cos(d9) + 1.0d);
        int i5 = iCeil * 6;
        float[] fArr = new float[i5];
        int i6 = 0;
        int i7 = 0;
        while (i6 < iCeil) {
            double d10 = ((double) (i6 * radians3)) + radians2;
            double dCos = Math.cos(d10);
            double dSin2 = Math.sin(d10);
            int i8 = i7 + 1;
            double d11 = radians2;
            fArr[i7] = (float) (dCos - (dSin * dSin2));
            int i9 = i8 + 1;
            fArr[i8] = (float) ((dCos * dSin) + dSin2);
            double d12 = d10 + d8;
            double dCos2 = Math.cos(d12);
            double dSin3 = Math.sin(d12);
            int i10 = i9 + 1;
            float f36 = radians3;
            fArr[i9] = (float) ((dSin * dSin3) + dCos2);
            int i11 = i10 + 1;
            fArr[i10] = (float) (dSin3 - (dSin * dCos2));
            int i12 = i11 + 1;
            fArr[i11] = (float) dCos2;
            i7 = i12 + 1;
            fArr[i12] = (float) dSin3;
            i6++;
            fAbs2 = fAbs2;
            f12 = f6;
            radians2 = d11;
            iCeil = iCeil;
            radians3 = f36;
            d8 = d8;
        }
        if (i5 == 0) {
            k(f7, f8);
            return;
        }
        ((androidx.activity.b) com.kvenjoy.drawsoft.lib.font.c.matrixCreater).getClass();
        AndroidMatrix androidMatrix = new AndroidMatrix();
        androidMatrix.postScale(f35, fAbs2);
        androidMatrix.postRotate(f12);
        androidMatrix.postTranslate(f29, f30);
        androidMatrix.mapPoints(fArr);
        fArr[i5 - 2] = f7;
        fArr[i5 - 1] = f8;
        for (int i13 = 0; i13 < i5; i13 += 6) {
            f(fArr[i13], fArr[i13 + 1], fArr[i13 + 2], fArr[i13 + 3], fArr[i13 + 4], fArr[i13 + 5]);
        }
    }

    @Override // 
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public j clone() {
        j jVar = new j();
        int i5 = this.f2535a;
        float[] fArr = new float[i5];
        byte[] bArr = new byte[this.f2536b];
        System.arraycopy(this.f2537c, 0, fArr, 0, i5);
        System.arraycopy(this.f2538d, 0, bArr, 0, this.f2536b);
        jVar.f2537c = fArr;
        jVar.f2538d = bArr;
        jVar.f2535a = this.f2535a;
        jVar.f2536b = this.f2536b;
        jVar.f2541h = this.f2541h;
        return jVar;
    }

    public final void e(float f, float f5, float f6, float f7, float f8, float f9) {
        if (this.f2536b == 0) {
            l(f, f5);
        }
        o2.a aVar = new o2.a(new o2.j(this.f2539e, this.f), new o2.j(f, f5), new o2.j(f6, f7), new o2.j(f8, f9));
        float fC = c(aVar);
        o2.j jVar = new o2.j();
        float f10 = fC;
        while (true) {
            aVar.a(jVar, f10 <= 1.0f ? f10 : 1.0f);
            k(jVar.f4114a, jVar.f4115c);
            this.f2539e = jVar.f4114a;
            this.f = jVar.f4115c;
            if (f10 >= 1.0f) {
                return;
            } else {
                f10 += fC;
            }
        }
    }

    public final void f(float f, float f5, float f6, float f7, float f8, float f9) {
        if (this.f2536b == 0) {
            l(f, f5);
        }
        m(6, true);
        byte[] bArr = this.f2538d;
        int i5 = this.f2536b;
        this.f2536b = i5 + 1;
        bArr[i5] = 2;
        float[] fArr = this.f2537c;
        int i6 = this.f2535a;
        int i7 = i6 + 1;
        fArr[i6] = f;
        int i8 = i7 + 1;
        fArr[i7] = f5;
        int i9 = i8 + 1;
        fArr[i8] = f6;
        int i10 = i9 + 1;
        fArr[i9] = f7;
        int i11 = i10 + 1;
        fArr[i10] = f8;
        this.f2535a = i11 + 1;
        fArr[i11] = f9;
        this.f2539e = f8;
        this.f = f9;
    }

    public final void g(float f, float f5, float f6, float f7, float f8) {
        float f9 = 0.0f;
        while (f9 <= 6.2831855f) {
            o2.h hVar = o2.d.f4101a;
            float[] fArr = d.a.f4102a;
            float f10 = (fArr[((int) ((1.5707964f + f9) * 2607.5945f)) & 16383] * f6) + f;
            float f11 = (fArr[((int) (2607.5945f * f9)) & 16383] * f7) + f5;
            if (f9 == 0.0f) {
                l(f10, f11);
            } else {
                k(f10, f11);
            }
            f9 = (f9 == 6.2831855f || f9 + f8 <= 6.2831855f) ? f9 + f8 : 6.2831855f;
        }
    }

    public final o2.i i() {
        o2.i iVar = new o2.i(Float.NaN, Float.NaN, Float.NaN, Float.NaN);
        float[] fArr = new float[6];
        c cVarJ = j();
        float f = 0.0f;
        float f5 = 0.0f;
        while (!cVarJ.c()) {
            byte b6 = cVarJ.b(fArr);
            if (b6 == 0 || b6 == 1) {
                f = fArr[0];
                f5 = fArr[1];
                h(iVar, f, f5);
            } else if (b6 == 2) {
                o2.a aVar = new o2.a(new o2.j(f, f5), new o2.j(fArr[0], fArr[1]), new o2.j(fArr[2], fArr[3]), new o2.j(fArr[4], fArr[5]));
                float fC = c(aVar);
                o2.j jVar = new o2.j();
                float f6 = fC;
                while (true) {
                    aVar.a(jVar, f6 <= 1.0f ? f6 : 1.0f);
                    h(iVar, jVar.f4114a, jVar.f4115c);
                    if (f6 >= 1.0f) {
                        break;
                    }
                    f6 += fC;
                }
                f = fArr[4];
                f5 = fArr[5];
            }
            cVarJ.d();
        }
        return iVar;
    }

    public c j() {
        return new c(this);
    }

    public final void k(float f, float f5) {
        m(2, true);
        byte[] bArr = this.f2538d;
        int i5 = this.f2536b;
        this.f2536b = i5 + 1;
        bArr[i5] = 1;
        float[] fArr = this.f2537c;
        int i6 = this.f2535a;
        int i7 = i6 + 1;
        fArr[i6] = f;
        this.f2535a = i7 + 1;
        fArr[i7] = f5;
        this.f2539e = f;
        this.f = f5;
    }

    public final void l(float f, float f5) {
        int i5 = this.f2536b;
        if (i5 <= 0 || this.f2538d[i5 - 1] != 0) {
            m(2, false);
            byte[] bArr = this.f2538d;
            int i6 = this.f2536b;
            this.f2536b = i6 + 1;
            bArr[i6] = 0;
            float[] fArr = this.f2537c;
            int i7 = this.f2535a;
            int i8 = i7 + 1;
            fArr[i7] = f;
            this.f2535a = i8 + 1;
            fArr[i8] = f5;
        } else {
            float[] fArr2 = this.f2537c;
            int i9 = this.f2535a;
            fArr2[i9 - 2] = f;
            fArr2[i9 - 1] = f5;
        }
        this.f2539e = f;
        this.f = f5;
    }

    public final void m(int i5, boolean z5) {
        if (z5 && this.f2536b == 0) {
            throw new RuntimeException("missing initial moveto in path definition");
        }
        byte[] bArr = this.f2538d;
        int length = bArr.length;
        if (this.f2536b >= length) {
            this.f2538d = Arrays.copyOf(bArr, length + (i5 <= 500 ? i5 : 500));
        }
        float[] fArr = this.f2537c;
        int length2 = fArr.length;
        if (this.f2535a + i5 > length2) {
            int i6 = i5 <= 1000 ? i5 : 1000;
            if (i6 >= i5) {
                i5 = i6;
            }
            this.f2537c = Arrays.copyOf(fArr, length2 + i5);
        }
    }

    public final j n(float f, float f5, float f6) {
        int i5;
        byte b6;
        boolean z5;
        j jVar;
        float[] fArr;
        i.a aVar;
        j jVar2;
        float fSqrt;
        float f7;
        j jVar3;
        float f8;
        c cVar;
        j jVar4;
        int i6;
        AndroidMatrix androidMatrix;
        int i7;
        float f9;
        float f10;
        boolean z6;
        float f11;
        boolean z7;
        float[] fArr2;
        j jVar5 = this;
        float f12 = 0.0f;
        if (f5 == 0.0f) {
            return jVar5;
        }
        byte b7 = 0;
        int i8 = 0;
        while (true) {
            i5 = 2;
            b6 = 1;
            if (i8 >= jVar5.f2536b) {
                z5 = false;
                break;
            }
            if (jVar5.f2538d[i8] == 2) {
                z5 = true;
                break;
            }
            i8++;
            jVar5 = this;
            f12 = 0.0f;
            b7 = 0;
        }
        int i9 = 6;
        if (z5) {
            j jVar6 = new j();
            i.a aVar2 = new i.a((i) jVar5);
            float[] fArr3 = new float[6];
            while (!aVar2.c()) {
                byte b8 = aVar2.b(fArr3);
                if (b8 == 0) {
                    fArr = fArr3;
                    aVar = aVar2;
                    jVar6.l(fArr[0], fArr[1]);
                } else if (b8 == 1) {
                    fArr = fArr3;
                    aVar = aVar2;
                    jVar6.k(fArr[0], fArr[1]);
                } else if (b8 != 2) {
                    fArr = fArr3;
                    aVar = aVar2;
                } else {
                    fArr = fArr3;
                    aVar = aVar2;
                    jVar6.e(fArr3[0], fArr3[1], fArr3[2], fArr3[3], fArr3[4], fArr3[5]);
                }
                aVar.d();
                aVar2 = aVar;
                fArr3 = fArr;
                f12 = 0.0f;
                b7 = 0;
                i5 = 2;
                b6 = 1;
                i9 = 6;
            }
            jVar = jVar6;
        } else {
            jVar = jVar5;
        }
        if (f <= f12 || jVar.f2536b == 0) {
            jVar2 = jVar;
        } else {
            int i10 = 0;
            while (true) {
                if (i10 >= jVar.f2536b) {
                    z7 = false;
                    break;
                }
                if (jVar.f2538d[i10] == i5) {
                    z7 = true;
                    break;
                }
                i10++;
                b6 = 1;
                i9 = 6;
            }
            if (z7) {
                throw new Error("curve path cant simplify");
            }
            r2.b bVar = new r2.b(100, 100);
            c cVarJ = jVar.j();
            float[] fArr4 = new float[i9];
            byte[] bArr = null;
            float[] fArr5 = null;
            while (!cVarJ.c()) {
                if (cVarJ.b(fArr4) == 0 || cVarJ.f2543a == jVar.f2536b - b6) {
                    if (cVarJ.f2543a == jVar.f2536b - b6) {
                        float[] fArr6 = new float[i5];
                        fArr6[b7] = fArr4[b7];
                        fArr6[b6] = fArr4[b6];
                        bVar.a(fArr6);
                    }
                    if (!(bVar.f4749b == 0)) {
                        float[] fArrC = o2.g.a(bVar, f).c();
                        int length = fArrC.length / i5;
                        byte[] bArr2 = new byte[length];
                        Arrays.fill(bArr2, b6);
                        bArr2[b7] = b7;
                        if (fArr5 == null) {
                            fArr2 = fArrC;
                        } else {
                            int length2 = fArr5.length;
                            float[] fArrCopyOf = Arrays.copyOf(fArr5, fArrC.length + length2);
                            int length3 = fArrCopyOf.length;
                            for (int i11 = length2; i11 < length3; i11++) {
                                fArrCopyOf[i11] = fArrC[i11 - length2];
                            }
                            fArr2 = fArrCopyOf;
                        }
                        if (bArr != null) {
                            int length4 = bArr.length;
                            byte[] bArrCopyOf = Arrays.copyOf(bArr, length + length4);
                            int length5 = bArrCopyOf.length;
                            for (int i12 = length4; i12 < length5; i12++) {
                                bArrCopyOf[i12] = bArr2[i12 - length4];
                            }
                            bArr2 = bArrCopyOf;
                        }
                        bArr = bArr2;
                        fArr5 = fArr2;
                    }
                    bVar.f4749b = b7;
                }
                float[] fArr7 = new float[i5];
                fArr7[b7] = fArr4[b7];
                fArr7[1] = fArr4[1];
                bVar.a(fArr7);
                cVarJ.d();
                b6 = 1;
            }
            jVar2 = new j(fArr5, bArr);
        }
        j jVar7 = new j();
        ((androidx.activity.b) com.kvenjoy.drawsoft.lib.font.c.matrixCreater).getClass();
        AndroidMatrix androidMatrix2 = new AndroidMatrix();
        c cVarJ2 = jVar2.j();
        float[] fArr8 = new float[6];
        float f13 = 0.0f;
        float f14 = 0.0f;
        int i13 = 0;
        float f15 = 0.0f;
        float f16 = 0.0f;
        while (!cVarJ2.c()) {
            byte b9 = cVarJ2.b(fArr8);
            if (b9 == 0) {
                f15 = fArr8[b7];
                f16 = fArr8[1];
                jVar7.l(f15, f16);
                f13 = f15;
                f14 = f16;
            } else {
                if (b9 == 1 || b9 == i5) {
                    float f17 = fArr8[b7];
                    float f18 = fArr8[1];
                    if (b9 == i5) {
                        f17 = fArr8[4];
                        f18 = fArr8[5];
                    }
                    float f19 = f17 - f15;
                    float f20 = f18 - f16;
                    AndroidMatrix androidMatrix3 = androidMatrix2;
                    float f21 = f14;
                    float fAtan2 = ((float) Math.atan2(f20, f19)) * 57.295776f;
                    if (fAtan2 < 0.0f) {
                        fAtan2 += 360.0f;
                    }
                    float fNextInt = ((o2.d.f4101a.nextInt(3) - 1) * f5) + fAtan2;
                    double d5 = (f20 * f20) + (f19 * f19);
                    float f22 = f13;
                    float fB = (o2.d.b(-0.3f, 1.0f) * ((float) Math.sqrt(d5)) * f6) + ((float) Math.sqrt(d5));
                    if (2.0f == fB * fB) {
                        fSqrt = 1.0f;
                        f7 = 1.0f;
                    } else {
                        fSqrt = ((float) Math.sqrt(r4 / 2.0f)) * 1.0f;
                        f7 = fSqrt;
                    }
                    float fSqrt2 = (float) Math.sqrt((f7 * f7) + (fSqrt * fSqrt));
                    double d6 = fNextInt * 0.017453292f;
                    jVar3 = jVar2;
                    float fCos = (float) Math.cos(d6);
                    float fSin = (float) Math.sin(d6);
                    float f23 = ((fSqrt2 * fCos) - (fSin * 0.0f)) + f22;
                    f8 = (fCos * 0.0f) + (fSqrt2 * fSin) + f21;
                    j jVar8 = new j();
                    c cVarJ3 = jVar.j();
                    boolean z8 = false;
                    boolean z9 = true;
                    while (true) {
                        if (cVarJ3.c()) {
                            cVar = cVarJ2;
                            jVar4 = jVar;
                            break;
                        }
                        int i14 = i13 - 1;
                        if (i14 < 0) {
                            boolean z10 = z8;
                            byte b10 = cVarJ3.b(fArr8);
                            i7 = i14;
                            if (b10 == 2) {
                                f9 = fArr8[4];
                                f10 = fArr8[5];
                            } else {
                                f9 = fArr8[0];
                                f10 = fArr8[1];
                            }
                            jVar4 = jVar;
                            float f24 = f9;
                            float f25 = f10;
                            z6 = (f24 == f15 && f25 == f16) ? true : z10;
                            cVar = cVarJ2;
                            if (z6) {
                                if (b10 != 0) {
                                    if (b10 == 1) {
                                        if (!z9) {
                                            jVar8.k(f24, f25);
                                        }
                                        jVar8.l(f24, f25);
                                    } else if (b10 == 2) {
                                        if (z9) {
                                            jVar8.l(f24, f25);
                                        } else {
                                            jVar8.f(fArr8[0], fArr8[1], fArr8[2], fArr8[3], fArr8[4], fArr8[5]);
                                        }
                                    }
                                    z9 = false;
                                } else {
                                    jVar8.l(f24, f25);
                                    z9 = false;
                                }
                            }
                            if (f24 == f17 && f25 == f18) {
                                break;
                            }
                            f11 = f21;
                        } else {
                            f11 = f21;
                            z6 = z8;
                            cVar = cVarJ2;
                            i7 = i14;
                            jVar4 = jVar;
                        }
                        AndroidMatrix androidMatrix4 = androidMatrix3;
                        float f26 = f22;
                        cVarJ3.d();
                        f22 = f26;
                        androidMatrix3 = androidMatrix4;
                        f21 = f11;
                        i13 = i7;
                        jVar = jVar4;
                        z8 = z6;
                        cVarJ2 = cVar;
                    }
                    int i15 = cVarJ3.f2543a;
                    if (jVar8.f2535a > 0) {
                        float f27 = f23 - f22;
                        float f28 = f8 - f21;
                        i6 = i15;
                        float fSqrt3 = ((float) Math.sqrt((f28 * f28) + (f27 * f27))) / ((float) Math.sqrt(d5));
                        float fAtan22 = ((float) Math.atan2((f19 * f28) - (f20 * f27), (f20 * f28) + (f19 * f27))) * 57.295776f;
                        androidMatrix3.reset();
                        androidMatrix = androidMatrix3;
                        androidMatrix.postTranslate(-f15, -f16);
                        androidMatrix.postRotate(fAtan22, 0.0f, 0.0f);
                        androidMatrix.postScale(fSqrt3, fSqrt3);
                        androidMatrix.postTranslate(f22, f21);
                        androidMatrix.mapPoints(jVar8.f2537c);
                        float[] fArrCopyOf2 = Arrays.copyOf(jVar7.f2537c, jVar7.f2535a + jVar8.f2535a);
                        jVar7.f2537c = fArrCopyOf2;
                        System.arraycopy(jVar8.f2537c, 0, fArrCopyOf2, jVar7.f2535a, jVar8.f2535a);
                        jVar7.f2535a += jVar8.f2535a;
                        byte[] bArrCopyOf2 = Arrays.copyOf(jVar7.f2538d, jVar7.f2536b + jVar8.f2536b);
                        jVar7.f2538d = bArrCopyOf2;
                        System.arraycopy(jVar8.f2538d, 0, bArrCopyOf2, jVar7.f2536b, jVar8.f2536b);
                        byte[] bArr3 = jVar7.f2538d;
                        int i16 = jVar7.f2536b;
                        bArr3[i16] = 1;
                        jVar7.f2536b = i16 + jVar8.f2536b;
                    } else {
                        i6 = i15;
                        androidMatrix = androidMatrix3;
                    }
                    jVar7.k(f23, f8);
                    f13 = f23;
                    f15 = f17;
                    f16 = f18;
                }
                cVar.d();
                f14 = f8;
                androidMatrix2 = androidMatrix;
                jVar2 = jVar3;
                i13 = i6;
                jVar = jVar4;
                cVarJ2 = cVar;
                b7 = 0;
                i5 = 2;
            }
            jVar3 = jVar2;
            f8 = f14;
            cVar = cVarJ2;
            i6 = i13;
            jVar4 = jVar;
            androidMatrix = androidMatrix2;
            cVar.d();
            f14 = f8;
            androidMatrix2 = androidMatrix;
            jVar2 = jVar3;
            i13 = i6;
            jVar = jVar4;
            cVarJ2 = cVar;
            b7 = 0;
            i5 = 2;
        }
        jVar2.f2537c = null;
        jVar2.f2538d = null;
        jVar2.f2540g = null;
        return jVar7;
    }

    public void o() {
        this.f2535a = 0;
        this.f2536b = 0;
        this.f2540g = null;
    }

    public void p(float f, float f5) {
        if (f == 0.0f) {
            return;
        }
        ((androidx.activity.b) com.kvenjoy.drawsoft.lib.font.c.matrixCreater).getClass();
        AndroidMatrix androidMatrix = new AndroidMatrix();
        androidMatrix.preRotate(f, f5, 0.0f);
        androidMatrix.mapPoints(this.f2537c);
    }

    public void q(float f, float f5) {
        if (f == 1.0f && f5 == 1.0f) {
            return;
        }
        ((androidx.activity.b) com.kvenjoy.drawsoft.lib.font.c.matrixCreater).getClass();
        AndroidMatrix androidMatrix = new AndroidMatrix();
        androidMatrix.preScale(f, f5);
        androidMatrix.mapPoints(this.f2537c);
    }

    public void s(float f, float f5) {
        ((androidx.activity.b) com.kvenjoy.drawsoft.lib.font.c.matrixCreater).getClass();
        AndroidMatrix androidMatrix = new AndroidMatrix();
        androidMatrix.preTranslate(f, f5);
        androidMatrix.mapPoints(this.f2537c);
    }
}
