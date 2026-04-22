package p;

import com.kvenjoy.kdraw.virtual.GcodePreprocessorUtils;
import java.util.Arrays;
import p.b;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class a implements b.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f4176b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final u.a f4177c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4175a = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4178d = 8;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[] f4179e = new int[8];
    public int[] f = new int[8];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float[] f4180g = new float[8];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4181h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4182i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f4183j = false;

    public a(b bVar, u.a aVar) {
        this.f4176b = bVar;
        this.f4177c = aVar;
    }

    @Override // p.b.a
    public final float a(int i5) {
        int i6 = this.f4181h;
        for (int i7 = 0; i6 != -1 && i7 < this.f4175a; i7++) {
            if (i7 == i5) {
                return this.f4180g[i6];
            }
            i6 = this.f[i6];
        }
        return 0.0f;
    }

    @Override // p.b.a
    public final float b(b bVar, boolean z5) {
        float fI = i(bVar.f4184a);
        c(bVar.f4184a, z5);
        b.a aVar = bVar.f4187d;
        int iG = aVar.g();
        for (int i5 = 0; i5 < iG; i5++) {
            g gVarH = aVar.h(i5);
            f(gVarH, aVar.i(gVarH) * fI, z5);
        }
        return fI;
    }

    @Override // p.b.a
    public final float c(g gVar, boolean z5) {
        int i5 = this.f4181h;
        if (i5 == -1) {
            return 0.0f;
        }
        int i6 = 0;
        int i7 = -1;
        while (i5 != -1 && i6 < this.f4175a) {
            if (this.f4179e[i5] == gVar.f4213b) {
                if (i5 == this.f4181h) {
                    this.f4181h = this.f[i5];
                } else {
                    int[] iArr = this.f;
                    iArr[i7] = iArr[i5];
                }
                if (z5) {
                    gVar.b(this.f4176b);
                }
                gVar.f4222l--;
                this.f4175a--;
                this.f4179e[i5] = -1;
                if (this.f4183j) {
                    this.f4182i = i5;
                }
                return this.f4180g[i5];
            }
            i6++;
            i7 = i5;
            i5 = this.f[i5];
        }
        return 0.0f;
    }

    @Override // p.b.a
    public final void clear() {
        int i5 = this.f4181h;
        for (int i6 = 0; i5 != -1 && i6 < this.f4175a; i6++) {
            g gVar = ((g[]) this.f4177c.f5019d)[this.f4179e[i5]];
            if (gVar != null) {
                gVar.b(this.f4176b);
            }
            i5 = this.f[i5];
        }
        this.f4181h = -1;
        this.f4182i = -1;
        this.f4183j = false;
        this.f4175a = 0;
    }

    @Override // p.b.a
    public final void d(g gVar, float f) {
        if (f == 0.0f) {
            c(gVar, true);
            return;
        }
        int i5 = this.f4181h;
        b bVar = this.f4176b;
        if (i5 == -1) {
            this.f4181h = 0;
            this.f4180g[0] = f;
            this.f4179e[0] = gVar.f4213b;
            this.f[0] = -1;
            gVar.f4222l++;
            gVar.a(bVar);
            this.f4175a++;
            if (this.f4183j) {
                return;
            }
            int i6 = this.f4182i + 1;
            this.f4182i = i6;
            int[] iArr = this.f4179e;
            if (i6 >= iArr.length) {
                this.f4183j = true;
                this.f4182i = iArr.length - 1;
                return;
            }
            return;
        }
        int i7 = -1;
        for (int i8 = 0; i5 != -1 && i8 < this.f4175a; i8++) {
            int i9 = this.f4179e[i5];
            int i10 = gVar.f4213b;
            if (i9 == i10) {
                this.f4180g[i5] = f;
                return;
            }
            if (i9 < i10) {
                i7 = i5;
            }
            i5 = this.f[i5];
        }
        int length = this.f4182i;
        int i11 = length + 1;
        if (this.f4183j) {
            int[] iArr2 = this.f4179e;
            if (iArr2[length] != -1) {
                length = iArr2.length;
            }
        } else {
            length = i11;
        }
        int[] iArr3 = this.f4179e;
        if (length >= iArr3.length && this.f4175a < iArr3.length) {
            int i12 = 0;
            while (true) {
                int[] iArr4 = this.f4179e;
                if (i12 >= iArr4.length) {
                    break;
                }
                if (iArr4[i12] == -1) {
                    length = i12;
                    break;
                }
                i12++;
            }
        }
        int[] iArr5 = this.f4179e;
        if (length >= iArr5.length) {
            length = iArr5.length;
            int i13 = this.f4178d * 2;
            this.f4178d = i13;
            this.f4183j = false;
            this.f4182i = length - 1;
            this.f4180g = Arrays.copyOf(this.f4180g, i13);
            this.f4179e = Arrays.copyOf(this.f4179e, this.f4178d);
            this.f = Arrays.copyOf(this.f, this.f4178d);
        }
        this.f4179e[length] = gVar.f4213b;
        this.f4180g[length] = f;
        int[] iArr6 = this.f;
        if (i7 != -1) {
            iArr6[length] = iArr6[i7];
            iArr6[i7] = length;
        } else {
            iArr6[length] = this.f4181h;
            this.f4181h = length;
        }
        gVar.f4222l++;
        gVar.a(bVar);
        int i14 = this.f4175a + 1;
        this.f4175a = i14;
        if (!this.f4183j) {
            this.f4182i++;
        }
        int[] iArr7 = this.f4179e;
        if (i14 >= iArr7.length) {
            this.f4183j = true;
        }
        if (this.f4182i >= iArr7.length) {
            this.f4183j = true;
            this.f4182i = iArr7.length - 1;
        }
    }

    @Override // p.b.a
    public final boolean e(g gVar) {
        int i5 = this.f4181h;
        if (i5 == -1) {
            return false;
        }
        for (int i6 = 0; i5 != -1 && i6 < this.f4175a; i6++) {
            if (this.f4179e[i5] == gVar.f4213b) {
                return true;
            }
            i5 = this.f[i5];
        }
        return false;
    }

    @Override // p.b.a
    public final void f(g gVar, float f, boolean z5) {
        if (f <= -0.001f || f >= 0.001f) {
            int i5 = this.f4181h;
            b bVar = this.f4176b;
            if (i5 == -1) {
                this.f4181h = 0;
                this.f4180g[0] = f;
                this.f4179e[0] = gVar.f4213b;
                this.f[0] = -1;
                gVar.f4222l++;
                gVar.a(bVar);
                this.f4175a++;
                if (this.f4183j) {
                    return;
                }
                int i6 = this.f4182i + 1;
                this.f4182i = i6;
                int[] iArr = this.f4179e;
                if (i6 >= iArr.length) {
                    this.f4183j = true;
                    this.f4182i = iArr.length - 1;
                    return;
                }
                return;
            }
            int i7 = -1;
            for (int i8 = 0; i5 != -1 && i8 < this.f4175a; i8++) {
                int i9 = this.f4179e[i5];
                int i10 = gVar.f4213b;
                if (i9 == i10) {
                    float[] fArr = this.f4180g;
                    float f5 = fArr[i5] + f;
                    if (f5 > -0.001f && f5 < 0.001f) {
                        f5 = 0.0f;
                    }
                    fArr[i5] = f5;
                    if (f5 == 0.0f) {
                        if (i5 == this.f4181h) {
                            this.f4181h = this.f[i5];
                        } else {
                            int[] iArr2 = this.f;
                            iArr2[i7] = iArr2[i5];
                        }
                        if (z5) {
                            gVar.b(bVar);
                        }
                        if (this.f4183j) {
                            this.f4182i = i5;
                        }
                        gVar.f4222l--;
                        this.f4175a--;
                        return;
                    }
                    return;
                }
                if (i9 < i10) {
                    i7 = i5;
                }
                i5 = this.f[i5];
            }
            int length = this.f4182i;
            int i11 = length + 1;
            if (this.f4183j) {
                int[] iArr3 = this.f4179e;
                if (iArr3[length] != -1) {
                    length = iArr3.length;
                }
            } else {
                length = i11;
            }
            int[] iArr4 = this.f4179e;
            if (length >= iArr4.length && this.f4175a < iArr4.length) {
                int i12 = 0;
                while (true) {
                    int[] iArr5 = this.f4179e;
                    if (i12 >= iArr5.length) {
                        break;
                    }
                    if (iArr5[i12] == -1) {
                        length = i12;
                        break;
                    }
                    i12++;
                }
            }
            int[] iArr6 = this.f4179e;
            if (length >= iArr6.length) {
                length = iArr6.length;
                int i13 = this.f4178d * 2;
                this.f4178d = i13;
                this.f4183j = false;
                this.f4182i = length - 1;
                this.f4180g = Arrays.copyOf(this.f4180g, i13);
                this.f4179e = Arrays.copyOf(this.f4179e, this.f4178d);
                this.f = Arrays.copyOf(this.f, this.f4178d);
            }
            this.f4179e[length] = gVar.f4213b;
            this.f4180g[length] = f;
            int[] iArr7 = this.f;
            if (i7 != -1) {
                iArr7[length] = iArr7[i7];
                iArr7[i7] = length;
            } else {
                iArr7[length] = this.f4181h;
                this.f4181h = length;
            }
            gVar.f4222l++;
            gVar.a(bVar);
            this.f4175a++;
            if (!this.f4183j) {
                this.f4182i++;
            }
            int i14 = this.f4182i;
            int[] iArr8 = this.f4179e;
            if (i14 >= iArr8.length) {
                this.f4183j = true;
                this.f4182i = iArr8.length - 1;
            }
        }
    }

    @Override // p.b.a
    public final int g() {
        return this.f4175a;
    }

    @Override // p.b.a
    public final g h(int i5) {
        int i6 = this.f4181h;
        for (int i7 = 0; i6 != -1 && i7 < this.f4175a; i7++) {
            if (i7 == i5) {
                return ((g[]) this.f4177c.f5019d)[this.f4179e[i6]];
            }
            i6 = this.f[i6];
        }
        return null;
    }

    @Override // p.b.a
    public final float i(g gVar) {
        int i5 = this.f4181h;
        for (int i6 = 0; i5 != -1 && i6 < this.f4175a; i6++) {
            if (this.f4179e[i5] == gVar.f4213b) {
                return this.f4180g[i5];
            }
            i5 = this.f[i5];
        }
        return 0.0f;
    }

    @Override // p.b.a
    public final void j(float f) {
        int i5 = this.f4181h;
        for (int i6 = 0; i5 != -1 && i6 < this.f4175a; i6++) {
            float[] fArr = this.f4180g;
            fArr[i5] = fArr[i5] / f;
            i5 = this.f[i5];
        }
    }

    @Override // p.b.a
    public final void k() {
        int i5 = this.f4181h;
        for (int i6 = 0; i5 != -1 && i6 < this.f4175a; i6++) {
            float[] fArr = this.f4180g;
            fArr[i5] = fArr[i5] * (-1.0f);
            i5 = this.f[i5];
        }
    }

    public final String toString() {
        int i5 = this.f4181h;
        String str = GcodePreprocessorUtils.EMPTY;
        for (int i6 = 0; i5 != -1 && i6 < this.f4175a; i6++) {
            str = (f.c(str, " -> ") + this.f4180g[i5] + " : ") + ((g[]) this.f4177c.f5019d)[this.f4179e[i5]];
            i5 = this.f[i5];
        }
        return str;
    }
}
