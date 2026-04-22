package z;

import android.graphics.Path;
import android.util.Log;
import com.kvenjoy.kdraw.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class c {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public char f6174a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final float[] f6175b;

        public a(char c6, float[] fArr) {
            this.f6174a = c6;
            this.f6175b = fArr;
        }

        public a(a aVar) {
            this.f6174a = aVar.f6174a;
            float[] fArr = aVar.f6175b;
            this.f6175b = c.b(fArr, fArr.length);
        }

        public static void a(Path path, float f, float f5, float f6, float f7, float f8, float f9, float f10, boolean z5, boolean z6) {
            double d5;
            double d6;
            double radians = Math.toRadians(f10);
            double dCos = Math.cos(radians);
            double dSin = Math.sin(radians);
            double d7 = f;
            double d8 = f5;
            double d9 = (d8 * dSin) + (d7 * dCos);
            double d10 = d7;
            double d11 = f8;
            double d12 = d9 / d11;
            double d13 = f9;
            double d14 = ((d8 * dCos) + (((double) (-f)) * dSin)) / d13;
            double d15 = d8;
            double d16 = f7;
            double d17 = ((d16 * dSin) + (((double) f6) * dCos)) / d11;
            double d18 = ((d16 * dCos) + (((double) (-f6)) * dSin)) / d13;
            double d19 = d12 - d17;
            double d20 = d14 - d18;
            double d21 = (d12 + d17) / 2.0d;
            double d22 = (d14 + d18) / 2.0d;
            double d23 = (d20 * d20) + (d19 * d19);
            if (d23 == 0.0d) {
                Log.w("PathParser", " Points are coincident");
                return;
            }
            double d24 = (1.0d / d23) - 0.25d;
            if (d24 < 0.0d) {
                Log.w("PathParser", "Points are too far apart " + d23);
                float fSqrt = (float) (Math.sqrt(d23) / 1.99999d);
                a(path, f, f5, f6, f7, f8 * fSqrt, f9 * fSqrt, f10, z5, z6);
                return;
            }
            double dSqrt = Math.sqrt(d24);
            double d25 = d19 * dSqrt;
            double d26 = dSqrt * d20;
            if (z5 == z6) {
                d5 = d21 - d26;
                d6 = d22 + d25;
            } else {
                d5 = d21 + d26;
                d6 = d22 - d25;
            }
            double dAtan2 = Math.atan2(d14 - d6, d12 - d5);
            double dAtan22 = Math.atan2(d18 - d6, d17 - d5) - dAtan2;
            int i5 = 0;
            if (z6 != (dAtan22 >= 0.0d)) {
                dAtan22 = dAtan22 > 0.0d ? dAtan22 - 6.283185307179586d : dAtan22 + 6.283185307179586d;
            }
            double d27 = d5 * d11;
            double d28 = d6 * d13;
            double d29 = (d27 * dCos) - (d28 * dSin);
            double d30 = (d28 * dCos) + (d27 * dSin);
            int iCeil = (int) Math.ceil(Math.abs((dAtan22 * 4.0d) / 3.141592653589793d));
            double dCos2 = Math.cos(radians);
            double dSin2 = Math.sin(radians);
            double dCos3 = Math.cos(dAtan2);
            double dSin3 = Math.sin(dAtan2);
            double d31 = -d11;
            double d32 = d31 * dCos2;
            double d33 = d13 * dSin2;
            double d34 = (d32 * dSin3) - (d33 * dCos3);
            double d35 = d31 * dSin2;
            double d36 = d13 * dCos2;
            double d37 = (dCos3 * d36) + (dSin3 * d35);
            double d38 = dAtan22 / ((double) iCeil);
            double d39 = dAtan2;
            while (i5 < iCeil) {
                double d40 = d39 + d38;
                double dSin4 = Math.sin(d40);
                double dCos4 = Math.cos(d40);
                double d41 = d38;
                double d42 = (((d11 * dCos2) * dCos4) + d29) - (d33 * dSin4);
                double d43 = d29;
                double d44 = (d36 * dSin4) + (d11 * dSin2 * dCos4) + d30;
                double d45 = (d32 * dSin4) - (d33 * dCos4);
                double d46 = (dCos4 * d36) + (dSin4 * d35);
                double d47 = d40 - d39;
                double dTan = Math.tan(d47 / 2.0d);
                double dSqrt2 = ((Math.sqrt(((dTan * 3.0d) * dTan) + 4.0d) - 1.0d) * Math.sin(d47)) / 3.0d;
                path.rLineTo(0.0f, 0.0f);
                path.cubicTo((float) ((d34 * dSqrt2) + d10), (float) ((d37 * dSqrt2) + d15), (float) (d42 - (dSqrt2 * d45)), (float) (d44 - (dSqrt2 * d46)), (float) d42, (float) d44);
                i5++;
                d36 = d36;
                d35 = d35;
                iCeil = iCeil;
                dCos2 = dCos2;
                d39 = d40;
                d11 = d11;
                d37 = d46;
                d34 = d45;
                d10 = d42;
                d15 = d44;
                d38 = d41;
                d29 = d43;
            }
        }

        public static void b(a[] aVarArr, Path path) {
            int i5;
            int i6;
            char c6;
            a aVar;
            int i7;
            float f;
            float f5;
            float f6;
            float f7;
            float f8;
            float f9;
            float f10;
            float f11;
            float f12;
            float f13;
            float f14;
            float f15;
            float f16;
            float f17;
            float f18;
            float f19;
            float f20;
            float f21;
            float f22;
            float f23;
            float f24;
            a[] aVarArr2 = aVarArr;
            float[] fArr = new float[6];
            char c7 = 'm';
            char c8 = 0;
            char c9 = 'm';
            int i8 = 0;
            while (i8 < aVarArr2.length) {
                a aVar2 = aVarArr2[i8];
                char c10 = aVar2.f6174a;
                float f25 = fArr[c8];
                float f26 = fArr[1];
                float f27 = fArr[2];
                float f28 = fArr[3];
                float f29 = fArr[4];
                float f30 = fArr[5];
                switch (c10) {
                    case 'A':
                    case 'a':
                        i5 = 7;
                        break;
                    case 'C':
                    case 'c':
                        i5 = 6;
                        break;
                    case 'H':
                    case 'V':
                    case 'h':
                    case R.styleable.AppCompatTheme_windowActionBarOverlay /* 118 */:
                        i5 = 1;
                        break;
                    case 'Q':
                    case 'S':
                    case R.styleable.AppCompatTheme_toolbarStyle /* 113 */:
                    case R.styleable.AppCompatTheme_tooltipFrameBackground /* 115 */:
                        i5 = 4;
                        break;
                    case 'Z':
                    case R.styleable.AppCompatTheme_windowFixedWidthMajor /* 122 */:
                        path.close();
                        path.moveTo(f29, f30);
                        f25 = f29;
                        f27 = f25;
                        f26 = f30;
                        f28 = f26;
                    default:
                        i5 = 2;
                        break;
                }
                float f31 = f29;
                float f32 = f30;
                float f33 = f25;
                float f34 = f26;
                int i9 = 0;
                while (true) {
                    float[] fArr2 = aVar2.f6175b;
                    if (i9 < fArr2.length) {
                        if (c10 != 'A') {
                            if (c10 != 'C') {
                                if (c10 == 'H') {
                                    i6 = i9;
                                    c6 = c10;
                                    aVar = aVar2;
                                    i7 = i8;
                                    int i10 = i6 + 0;
                                    path.lineTo(fArr2[i10], f34);
                                    f33 = fArr2[i10];
                                } else if (c10 == 'Q') {
                                    i6 = i9;
                                    c6 = c10;
                                    aVar = aVar2;
                                    i7 = i8;
                                    int i11 = i6 + 0;
                                    int i12 = i6 + 1;
                                    int i13 = i6 + 2;
                                    int i14 = i6 + 3;
                                    path.quadTo(fArr2[i11], fArr2[i12], fArr2[i13], fArr2[i14]);
                                    f = fArr2[i11];
                                    f5 = fArr2[i12];
                                    f33 = fArr2[i13];
                                    f34 = fArr2[i14];
                                } else if (c10 == 'V') {
                                    i6 = i9;
                                    c6 = c10;
                                    aVar = aVar2;
                                    i7 = i8;
                                    int i15 = i6 + 0;
                                    path.lineTo(f33, fArr2[i15]);
                                    f34 = fArr2[i15];
                                } else if (c10 != 'a') {
                                    if (c10 != 'c') {
                                        if (c10 == 'h') {
                                            i6 = i9;
                                            int i16 = i6 + 0;
                                            path.rLineTo(fArr2[i16], 0.0f);
                                            f33 += fArr2[i16];
                                        } else if (c10 != 'q') {
                                            if (c10 != 'v') {
                                                if (c10 != 'L') {
                                                    if (c10 == 'M') {
                                                        i6 = i9;
                                                        f15 = fArr2[i6 + 0];
                                                        f16 = fArr2[i6 + 1];
                                                        if (i6 > 0) {
                                                            path.lineTo(f15, f16);
                                                        } else {
                                                            path.moveTo(f15, f16);
                                                            f31 = f15;
                                                            f32 = f16;
                                                        }
                                                    } else if (c10 == 'S') {
                                                        i6 = i9;
                                                        float f35 = f34;
                                                        float f36 = f33;
                                                        if (c9 == 'c' || c9 == 's' || c9 == 'C' || c9 == 'S') {
                                                            f17 = (f35 * 2.0f) - f28;
                                                            f18 = (f36 * 2.0f) - f27;
                                                        } else {
                                                            f18 = f36;
                                                            f17 = f35;
                                                        }
                                                        int i17 = i6 + 0;
                                                        int i18 = i6 + 1;
                                                        int i19 = i6 + 2;
                                                        int i20 = i6 + 3;
                                                        path.cubicTo(f18, f17, fArr2[i17], fArr2[i18], fArr2[i19], fArr2[i20]);
                                                        float f37 = fArr2[i17];
                                                        float f38 = fArr2[i18];
                                                        f12 = fArr2[i19];
                                                        f11 = fArr2[i20];
                                                        f27 = f37;
                                                        f28 = f38;
                                                        f33 = f12;
                                                        f34 = f11;
                                                    } else if (c10 == 'T') {
                                                        i6 = i9;
                                                        float f39 = f34;
                                                        float f40 = f33;
                                                        if (c9 == 'q' || c9 == 't' || c9 == 'Q' || c9 == 'T') {
                                                            f19 = (f40 * 2.0f) - f27;
                                                            f20 = (f39 * 2.0f) - f28;
                                                        } else {
                                                            f19 = f40;
                                                            f20 = f39;
                                                        }
                                                        int i21 = i6 + 0;
                                                        int i22 = i6 + 1;
                                                        path.quadTo(f19, f20, fArr2[i21], fArr2[i22]);
                                                        f28 = f20;
                                                        f27 = f19;
                                                        c6 = c10;
                                                        aVar = aVar2;
                                                        i7 = i8;
                                                        f33 = fArr2[i21];
                                                        f34 = fArr2[i22];
                                                    } else if (c10 == 'l') {
                                                        i6 = i9;
                                                        f13 = f34;
                                                        int i23 = i6 + 0;
                                                        float f41 = fArr2[i23];
                                                        int i24 = i6 + 1;
                                                        path.rLineTo(f41, fArr2[i24]);
                                                        f33 += fArr2[i23];
                                                        f14 = fArr2[i24];
                                                    } else if (c10 == c7) {
                                                        i6 = i9;
                                                        float f42 = fArr2[i6 + 0];
                                                        f33 += f42;
                                                        float f43 = fArr2[i6 + 1];
                                                        f34 += f43;
                                                        if (i6 > 0) {
                                                            path.rLineTo(f42, f43);
                                                        } else {
                                                            path.rMoveTo(f42, f43);
                                                            f32 = f34;
                                                            f31 = f33;
                                                        }
                                                    } else if (c10 != 's') {
                                                        if (c10 == 't') {
                                                            if (c9 == 'q' || c9 == 't' || c9 == 'Q' || c9 == 'T') {
                                                                f23 = f33 - f27;
                                                                f24 = f34 - f28;
                                                            } else {
                                                                f24 = 0.0f;
                                                                f23 = 0.0f;
                                                            }
                                                            int i25 = i9 + 0;
                                                            int i26 = i9 + 1;
                                                            path.rQuadTo(f23, f24, fArr2[i25], fArr2[i26]);
                                                            float f44 = f23 + f33;
                                                            float f45 = f24 + f34;
                                                            f33 += fArr2[i25];
                                                            f34 += fArr2[i26];
                                                            f28 = f45;
                                                            f27 = f44;
                                                        }
                                                        i6 = i9;
                                                    } else {
                                                        if (c9 == 'c' || c9 == 's' || c9 == 'C' || c9 == 'S') {
                                                            float f46 = f33 - f27;
                                                            f21 = f34 - f28;
                                                            f22 = f46;
                                                        } else {
                                                            f21 = 0.0f;
                                                            f22 = 0.0f;
                                                        }
                                                        int i27 = i9 + 0;
                                                        int i28 = i9 + 1;
                                                        int i29 = i9 + 2;
                                                        int i30 = i9 + 3;
                                                        i6 = i9;
                                                        f6 = f34;
                                                        float f47 = f33;
                                                        path.rCubicTo(f22, f21, fArr2[i27], fArr2[i28], fArr2[i29], fArr2[i30]);
                                                        f7 = fArr2[i27] + f47;
                                                        f8 = fArr2[i28] + f6;
                                                        f9 = f47 + fArr2[i29];
                                                        f10 = fArr2[i30];
                                                    }
                                                    f33 = f31;
                                                    f34 = f32;
                                                } else {
                                                    i6 = i9;
                                                    int i31 = i6 + 0;
                                                    int i32 = i6 + 1;
                                                    path.lineTo(fArr2[i31], fArr2[i32]);
                                                    f15 = fArr2[i31];
                                                    f16 = fArr2[i32];
                                                }
                                                f33 = f15;
                                                f34 = f16;
                                            } else {
                                                i6 = i9;
                                                f13 = f34;
                                                int i33 = i6 + 0;
                                                path.rLineTo(0.0f, fArr2[i33]);
                                                f14 = fArr2[i33];
                                            }
                                            f34 = f13 + f14;
                                        } else {
                                            i6 = i9;
                                            f6 = f34;
                                            float f48 = f33;
                                            int i34 = i6 + 0;
                                            float f49 = fArr2[i34];
                                            int i35 = i6 + 1;
                                            int i36 = i6 + 2;
                                            int i37 = i6 + 3;
                                            path.rQuadTo(f49, fArr2[i35], fArr2[i36], fArr2[i37]);
                                            f7 = fArr2[i34] + f48;
                                            f8 = fArr2[i35] + f6;
                                            float f50 = f48 + fArr2[i36];
                                            float f51 = fArr2[i37];
                                            f9 = f50;
                                            f10 = f51;
                                        }
                                        c6 = c10;
                                        aVar = aVar2;
                                        i7 = i8;
                                    } else {
                                        i6 = i9;
                                        f6 = f34;
                                        float f52 = f33;
                                        int i38 = i6 + 2;
                                        int i39 = i6 + 3;
                                        int i40 = i6 + 4;
                                        int i41 = i6 + 5;
                                        path.rCubicTo(fArr2[i6 + 0], fArr2[i6 + 1], fArr2[i38], fArr2[i39], fArr2[i40], fArr2[i41]);
                                        f7 = fArr2[i38] + f52;
                                        f8 = fArr2[i39] + f6;
                                        f9 = f52 + fArr2[i40];
                                        f10 = fArr2[i41];
                                    }
                                    f11 = f6 + f10;
                                    f27 = f7;
                                    f28 = f8;
                                    f12 = f9;
                                    f33 = f12;
                                    f34 = f11;
                                    c6 = c10;
                                    aVar = aVar2;
                                    i7 = i8;
                                } else {
                                    i6 = i9;
                                    float f53 = f34;
                                    float f54 = f33;
                                    int i42 = i6 + 5;
                                    int i43 = i6 + 6;
                                    c6 = c10;
                                    aVar = aVar2;
                                    i7 = i8;
                                    a(path, f54, f53, fArr2[i42] + f54, fArr2[i43] + f53, fArr2[i6 + 0], fArr2[i6 + 1], fArr2[i6 + 2], fArr2[i6 + 3] != 0.0f, fArr2[i6 + 4] != 0.0f);
                                    f33 = f54 + fArr2[i42];
                                    f34 = f53 + fArr2[i43];
                                }
                                i9 = i6 + i5;
                                aVar2 = aVar;
                                c9 = c6;
                                c10 = c9;
                                i8 = i7;
                                c7 = 'm';
                            } else {
                                i6 = i9;
                                c6 = c10;
                                aVar = aVar2;
                                i7 = i8;
                                int i44 = i6 + 2;
                                int i45 = i6 + 3;
                                int i46 = i6 + 4;
                                int i47 = i6 + 5;
                                path.cubicTo(fArr2[i6 + 0], fArr2[i6 + 1], fArr2[i44], fArr2[i45], fArr2[i46], fArr2[i47]);
                                float f55 = fArr2[i46];
                                float f56 = fArr2[i47];
                                f = fArr2[i44];
                                f33 = f55;
                                f34 = f56;
                                f5 = fArr2[i45];
                            }
                            f27 = f;
                            f28 = f5;
                            i9 = i6 + i5;
                            aVar2 = aVar;
                            c9 = c6;
                            c10 = c9;
                            i8 = i7;
                            c7 = 'm';
                        } else {
                            i6 = i9;
                            c6 = c10;
                            aVar = aVar2;
                            i7 = i8;
                            int i48 = i6 + 5;
                            int i49 = i6 + 6;
                            a(path, f33, f34, fArr2[i48], fArr2[i49], fArr2[i6 + 0], fArr2[i6 + 1], fArr2[i6 + 2], fArr2[i6 + 3] != 0.0f, fArr2[i6 + 4] != 0.0f);
                            f33 = fArr2[i48];
                            f34 = fArr2[i49];
                        }
                        f28 = f34;
                        f27 = f33;
                        i9 = i6 + i5;
                        aVar2 = aVar;
                        c9 = c6;
                        c10 = c9;
                        i8 = i7;
                        c7 = 'm';
                    }
                }
                int i50 = i8;
                fArr[0] = f33;
                fArr[1] = f34;
                fArr[2] = f27;
                fArr[3] = f28;
                fArr[4] = f31;
                fArr[5] = f32;
                i8 = i50 + 1;
                c9 = aVarArr[i50].f6174a;
                c7 = 'm';
                c8 = 0;
                aVarArr2 = aVarArr;
            }
        }
    }

    public static boolean a(a[] aVarArr, a[] aVarArr2) {
        if (aVarArr == null || aVarArr2 == null || aVarArr.length != aVarArr2.length) {
            return false;
        }
        for (int i5 = 0; i5 < aVarArr.length; i5++) {
            a aVar = aVarArr[i5];
            char c6 = aVar.f6174a;
            a aVar2 = aVarArr2[i5];
            if (c6 != aVar2.f6174a || aVar.f6175b.length != aVar2.f6175b.length) {
                return false;
            }
        }
        return true;
    }

    public static float[] b(float[] fArr, int i5) {
        if (i5 < 0) {
            throw new IllegalArgumentException();
        }
        int length = fArr.length;
        if (length < 0) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int i6 = i5 - 0;
        int iMin = Math.min(i6, length - 0);
        float[] fArr2 = new float[i6];
        System.arraycopy(fArr, 0, fArr2, 0, iMin);
        return fArr2;
    }

    public static a[] e(a[] aVarArr) {
        if (aVarArr == null) {
            return null;
        }
        a[] aVarArr2 = new a[aVarArr.length];
        for (int i5 = 0; i5 < aVarArr.length; i5++) {
            aVarArr2[i5] = new a(aVarArr[i5]);
        }
        return aVarArr2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x008b, code lost:
    
        if (r13 == false) goto L42;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0098 A[Catch: NumberFormatException -> 0x00b9, LOOP:3: B:29:0x006d->B:49:0x0098, LOOP_END, TryCatch #0 {NumberFormatException -> 0x00b9, blocks: (B:26:0x005a, B:29:0x006d, B:31:0x0073, B:36:0x0081, B:49:0x0098, B:51:0x009d, B:54:0x00ad, B:56:0x00b1), top: B:71:0x005a }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x009d A[Catch: NumberFormatException -> 0x00b9, TryCatch #0 {NumberFormatException -> 0x00b9, blocks: (B:26:0x005a, B:29:0x006d, B:31:0x0073, B:36:0x0081, B:49:0x0098, B:51:0x009d, B:54:0x00ad, B:56:0x00b1), top: B:71:0x005a }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ad A[Catch: NumberFormatException -> 0x00b9, TryCatch #0 {NumberFormatException -> 0x00b9, blocks: (B:26:0x005a, B:29:0x006d, B:31:0x0073, B:36:0x0081, B:49:0x0098, B:51:0x009d, B:54:0x00ad, B:56:0x00b1), top: B:71:0x005a }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d6 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0097 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static a[] c(String str) {
        String strTrim;
        float[] fArrB;
        int i5;
        if (str == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int i6 = 0;
        int i7 = 1;
        int i8 = 0;
        while (i7 < str.length()) {
            while (i7 < str.length()) {
                char cCharAt = str.charAt(i7);
                if ((cCharAt - 'Z') * (cCharAt - 'A') > 0) {
                    if ((cCharAt - 'z') * (cCharAt - 'a') > 0) {
                        continue;
                    }
                    i7++;
                }
                if (cCharAt == 'e' || cCharAt == 'E') {
                    i7++;
                } else {
                    strTrim = str.substring(i8, i7).trim();
                    if (strTrim.length() > 0) {
                        if (strTrim.charAt(i6) == 'z' || strTrim.charAt(i6) == 'Z') {
                            fArrB = new float[i6];
                        } else {
                            try {
                                float[] fArr = new float[strTrim.length()];
                                int length = strTrim.length();
                                int i9 = 0;
                                for (int i10 = 1; i10 < length; i10 = i5) {
                                    boolean z5 = false;
                                    boolean z6 = false;
                                    boolean z7 = false;
                                    boolean z8 = false;
                                    i5 = i10;
                                    while (i5 < strTrim.length()) {
                                        char cCharAt2 = strTrim.charAt(i5);
                                        if (cCharAt2 != ' ') {
                                            if (cCharAt2 == 'E' || cCharAt2 == 'e') {
                                                z8 = true;
                                                if (z5) {
                                                    if (i10 < i5) {
                                                        fArr[i9] = Float.parseFloat(strTrim.substring(i10, i5));
                                                        i9++;
                                                    }
                                                    if (z6) {
                                                        i5++;
                                                    }
                                                } else {
                                                    i5++;
                                                }
                                            } else {
                                                switch (cCharAt2) {
                                                    case '-':
                                                        if (i5 != i10) {
                                                        }
                                                        break;
                                                    case '.':
                                                        if (!z7) {
                                                            z7 = true;
                                                        }
                                                        z6 = true;
                                                        break;
                                                }
                                                z8 = false;
                                                if (z5) {
                                                }
                                            }
                                        }
                                        z5 = true;
                                        z8 = false;
                                        if (z5) {
                                        }
                                    }
                                    if (i10 < i5) {
                                    }
                                    if (z6) {
                                    }
                                }
                                fArrB = b(fArr, i9);
                                i6 = 0;
                            } catch (NumberFormatException e5) {
                                throw new RuntimeException(androidx.activity.b.l("error in parsing \"", strTrim, "\""), e5);
                            }
                        }
                        arrayList.add(new a(strTrim.charAt(i6), fArrB));
                    }
                    i8 = i7;
                    i7++;
                    i6 = 0;
                }
            }
            strTrim = str.substring(i8, i7).trim();
            if (strTrim.length() > 0) {
            }
            i8 = i7;
            i7++;
            i6 = 0;
        }
        if (i7 - i8 == 1 && i8 < str.length()) {
            arrayList.add(new a(str.charAt(i8), new float[0]));
        }
        return (a[]) arrayList.toArray(new a[arrayList.size()]);
    }

    public static Path d(String str) {
        Path path = new Path();
        a[] aVarArrC = c(str);
        if (aVarArrC == null) {
            return null;
        }
        try {
            a.b(aVarArrC, path);
            return path;
        } catch (RuntimeException e5) {
            throw new RuntimeException(androidx.activity.b.k("Error in parsing ", str), e5);
        }
    }
}
