package m1;

import android.content.Context;
import android.graphics.Color;
import android.util.TypedValue;
import com.kvenjoy.kdraw.R;
import s1.b;

/* JADX INFO: loaded from: D:\GIT\kxapp\output\dexdump\manual-pid-20260421-182140\classes.fixed.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f3870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3871b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3872c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f3873d;

    public final int a(float f, int i5) {
        if (this.f3870a) {
            if (z.a.c(i5, 255) == this.f3872c) {
                float fMin = 0.0f;
                if (this.f3873d > 0.0f && f > 0.0f) {
                    fMin = Math.min(((((float) Math.log1p(f / r1)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
                }
                return z.a.c(c.a.S(z.a.c(i5, 255), this.f3871b, fMin), Color.alpha(i5));
            }
        }
        return i5;
    }

    public a(Context context) {
        boolean z5;
        int i5;
        TypedValue typedValueA = b.a(context, R.attr.elevationOverlayEnabled);
        if (typedValueA != null && typedValueA.type == 18 && typedValueA.data != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.f3870a = z5;
        TypedValue typedValueA2 = b.a(context, R.attr.elevationOverlayColor);
        if (typedValueA2 != null) {
            i5 = typedValueA2.data;
        } else {
            i5 = 0;
        }
        this.f3871b = i5;
        TypedValue typedValueA3 = b.a(context, R.attr.colorSurface);
        this.f3872c = typedValueA3 != null ? typedValueA3.data : 0;
        this.f3873d = context.getResources().getDisplayMetrics().density;
    }
}
