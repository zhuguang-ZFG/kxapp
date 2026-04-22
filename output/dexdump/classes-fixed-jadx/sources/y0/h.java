package y0;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f6071a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f6072b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TimeInterpolator f6073c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6074d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6075e;

    public h(long j5) {
        this.f6071a = 0L;
        this.f6072b = 300L;
        this.f6073c = null;
        this.f6074d = 0;
        this.f6075e = 1;
        this.f6071a = j5;
        this.f6072b = 150L;
    }

    public h(long j5, long j6, TimeInterpolator timeInterpolator) {
        this.f6071a = 0L;
        this.f6072b = 300L;
        this.f6073c = null;
        this.f6074d = 0;
        this.f6075e = 1;
        this.f6071a = j5;
        this.f6072b = j6;
        this.f6073c = timeInterpolator;
    }

    public final TimeInterpolator b() {
        TimeInterpolator timeInterpolator = this.f6073c;
        return timeInterpolator != null ? timeInterpolator : a.f6058b;
    }

    public final void a(Animator animator) {
        animator.setStartDelay(this.f6071a);
        animator.setDuration(this.f6072b);
        animator.setInterpolator(b());
        if (animator instanceof ValueAnimator) {
            ValueAnimator valueAnimator = (ValueAnimator) animator;
            valueAnimator.setRepeatCount(this.f6074d);
            valueAnimator.setRepeatMode(this.f6075e);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        if (this.f6071a == hVar.f6071a && this.f6072b == hVar.f6072b && this.f6074d == hVar.f6074d && this.f6075e == hVar.f6075e) {
            return b().getClass().equals(hVar.b().getClass());
        }
        return false;
    }

    public final int hashCode() {
        long j5 = this.f6071a;
        long j6 = this.f6072b;
        return ((((b().getClass().hashCode() + (((((int) (j5 ^ (j5 >>> 32))) * 31) + ((int) (j6 ^ (j6 >>> 32)))) * 31)) * 31) + this.f6074d) * 31) + this.f6075e;
    }

    public final String toString() {
        return "\n" + h.class.getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " delay: " + this.f6071a + " duration: " + this.f6072b + " interpolator: " + b().getClass() + " repeatCount: " + this.f6074d + " repeatMode: " + this.f6075e + "}\n";
    }
}
