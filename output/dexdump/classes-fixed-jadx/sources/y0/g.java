package y0;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.Log;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import java.util.ArrayList;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n.h<String, h> f6069a = new n.h<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n.h<String, PropertyValuesHolder[]> f6070b = new n.h<>();

    public static g a(Context context, TypedArray typedArray, int i5) {
        int resourceId;
        if (!typedArray.hasValue(i5) || (resourceId = typedArray.getResourceId(i5, 0)) == 0) {
            return null;
        }
        return b(context, resourceId);
    }

    public static g b(Context context, int i5) {
        try {
            Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(context, i5);
            if (animatorLoadAnimator instanceof AnimatorSet) {
                return c(((AnimatorSet) animatorLoadAnimator).getChildAnimations());
            }
            if (animatorLoadAnimator == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(animatorLoadAnimator);
            return c(arrayList);
        } catch (Exception e5) {
            Log.w("MotionSpec", "Can't load animation resource ID #0x" + Integer.toHexString(i5), e5);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof g) {
            return this.f6069a.equals(((g) obj).f6069a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f6069a.hashCode();
    }

    public final String toString() {
        return "\n" + g.class.getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " timings: " + this.f6069a + "}\n";
    }

    public static g c(ArrayList arrayList) {
        g gVar = new g();
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            Animator animator = (Animator) arrayList.get(i5);
            if (!(animator instanceof ObjectAnimator)) {
                throw new IllegalArgumentException("Animator must be an ObjectAnimator: " + animator);
            }
            ObjectAnimator objectAnimator = (ObjectAnimator) animator;
            gVar.f6070b.put(objectAnimator.getPropertyName(), objectAnimator.getValues());
            String propertyName = objectAnimator.getPropertyName();
            long startDelay = objectAnimator.getStartDelay();
            long duration = objectAnimator.getDuration();
            TimeInterpolator interpolator = objectAnimator.getInterpolator();
            if ((interpolator instanceof AccelerateDecelerateInterpolator) || interpolator == null) {
                interpolator = a.f6058b;
            } else if (interpolator instanceof AccelerateInterpolator) {
                interpolator = a.f6059c;
            } else if (interpolator instanceof DecelerateInterpolator) {
                interpolator = a.f6060d;
            }
            h hVar = new h(startDelay, duration, interpolator);
            hVar.f6074d = objectAnimator.getRepeatCount();
            hVar.f6075e = objectAnimator.getRepeatMode();
            gVar.f6069a.put(propertyName, hVar);
        }
        return gVar;
    }

    public final h d(String str) {
        n.h<String, h> hVar = this.f6069a;
        if (hVar.getOrDefault(str, null) != null) {
            return hVar.getOrDefault(str, null);
        }
        throw new IllegalArgumentException();
    }
}
