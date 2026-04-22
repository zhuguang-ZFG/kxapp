package o0;

import android.view.animation.Interpolator;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public abstract class d implements Interpolator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f4078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f4079b;

    public d(float[] fArr) {
        this.f4078a = fArr;
        this.f4079b = 1.0f / (fArr.length - 1);
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        if (f >= 1.0f) {
            return 1.0f;
        }
        if (f <= 0.0f) {
            return 0.0f;
        }
        float[] fArr = this.f4078a;
        int iMin = Math.min((int) ((fArr.length - 1) * f), fArr.length - 2);
        float f5 = this.f4079b;
        float f6 = (f - (iMin * f5)) / f5;
        float f7 = fArr[iMin];
        return androidx.activity.b.g(fArr[iMin + 1], f7, f6, f7);
    }
}
